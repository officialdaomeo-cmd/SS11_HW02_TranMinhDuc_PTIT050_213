# Phân tích lý thuyết: Tại sao không dùng double/float cho bài toán tài chính?

Trong lập trình Java nói riêng và nhiều ngôn ngữ lập trình khác nói chung, kiểu dữ liệu `double` và `float` được sử dụng để biểu diễn số thực dấu phẩy động (floating-point numbers). Tuy nhiên, **tuyệt đối không được sử dụng hai kiểu dữ liệu này để tính toán các hệ thống liên quan đến tài chính, tiền tệ hoặc các phép toán yêu cầu độ chính xác tuyệt đối**.

Dưới đây là nguyên nhân chi tiết và cách giải quyết:

## 1. Bản chất của lỗi: Chuẩn biểu diễn nhị phân IEEE 754

`float` (32-bit) và `double` (64-bit) trong Java được thiết kế dựa trên tiêu chuẩn IEEE 754 để biểu diễn số dấu phẩy động. Hệ thống máy tính sử dụng hệ cơ số 2 (nhị phân) để lưu trữ mọi thứ. 

Một số giá trị thập phân (cơ số 10) có thể trông rất đơn giản như `0.1` hay `0.2` lại trở thành những phân số vô hạn tuần hoàn trong hệ nhị phân, giống như phân số `1/3 = 0.333333...` trong hệ thập phân vậy.

Ví dụ: `0.1` trong hệ nhị phân là `0.000110011001100110011...` (vô hạn).
Do bộ nhớ lưu trữ `double` chỉ có 64 bit, máy tính buộc phải cắt bớt phần đuôi (làm tròn số), dẫn đến việc giá trị được lưu trữ trong máy tính không hoàn toàn chính xác là `0.1` mà là một con số xấp xỉ: `0.100000000000000005551115123125...`

## 2. Hệ lụy khi tính toán

Vì bản chất giá trị đã bị sai lệch cực nhỏ ở các chữ số thập phân xa, khi chúng ta thực hiện các phép cộng, trừ, nhân, chia liên tiếp, các sai số này sẽ tích lũy và phình to ra.

**Ví dụ kinh điển trong Java:**
```java
double a = 0.1;
double b = 0.2;
System.out.println(a + b); 
// Kết quả in ra: 0.30000000000000004 thay vì 0.3
```

Trong bài toán tính phí LLM:
Giả sử hệ thống xử lý hàng triệu request mỗi ngày. Nếu chúng ta dùng `double` để cộng dồn chi phí `0.001485`, sai số phần thập phân vô hình chung sẽ bị cộng dồn. Theo thời gian, một hệ thống thanh toán tự động có thể bị sai lệch hàng chục, hàng trăm USD, dẫn đến hậu quả nghiêm trọng:
- Báo cáo kiểm toán (Audit) thất bại vì các con số không khớp nhau (khi đối chiếu với hóa đơn thực tế của nhà cung cấp OpenAPI / OpenRouter).
- Gây thất thoát cho doanh nghiệp hoặc tính sai phí của khách hàng.

## 3. Giải pháp: Sử dụng BigDecimal

Để giải quyết bài toán này, Java cung cấp lớp `java.math.BigDecimal`. 
`BigDecimal` biểu diễn số thực dưới dạng một số nguyên lớn (không có giới hạn hoặc giới hạn rất lớn) nhân với 10 lũy thừa âm, do đó nó hoạt động hoàn toàn trên hệ thập phân (cơ số 10) thay vì hệ nhị phân.

**Ưu điểm của BigDecimal:**
1. **Độ chính xác tuyệt đối**: `new BigDecimal("0.1")` thực sự là `0.1`.
2. **Kiểm soát việc làm tròn**: Cho phép thiết lập Scale (số lượng chữ số thập phân) và RoundingMode (cách làm tròn: làm tròn lên, làm tròn xuống, làm tròn bán phân nửa như `RoundingMode.HALF_UP`). Điều này hoàn toàn phù hợp với các chuẩn mực kế toán tài chính quốc tế.

**Lưu ý quan trọng khi dùng BigDecimal:**
Phải luôn luôn khởi tạo `BigDecimal` bằng `String` để giữ độ chính xác tuyệt đối. 
Ví dụ: 
- ✅ ĐÚNG: `new BigDecimal("0.1")`
- ❌ SAI: `new BigDecimal(0.1)` (Vì lúc truyền vào 0.1, giá trị này đã bị ép kiểu float/double và mang theo sai số).

## 4. Kết luận

Đối với hệ thống tính tiền như bài toán LLM Cost Calculation, việc sử dụng `BigDecimal` với Scale=8 và `RoundingMode.HALF_UP` là quy chuẩn kỹ thuật bắt buộc để bảo toàn nguyên vẹn số tiền chính xác đến từng micro-cent, đáp ứng tiêu chuẩn khắt khe nhất của ngành phần mềm tài chính.
