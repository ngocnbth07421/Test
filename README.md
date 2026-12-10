# Bài giải mẫu SOF3041 kiểm thử nâng cao Java

Dự án Maven dùng Java 17, JUnit 5 và Selenium WebDriver. Mở thư mục dự án hoặc tệp `pom.xml` bằng IntelliJ IDEA.

## Cách trình bày theo video

Ở 12:10, giảng viên viết từng ca bằng @Test riêng, đặt hai biến mongMuon và thucTe rồi gọi assertEquals(mongMuon, thucTe). Ở 15:10 và 57:10, các ca có tiền tố HL_ và KHL_. Bài giải áp dụng cách đặt tên đó, dùng @BeforeEach để khởi tạo đối tượng và assertThrows cho dữ liệu bị từ chối.

Trong IntelliJ, bấm nút ▶ cạnh một hàm @Test để chạy riêng ca đó. Thử HL_bien1 trong TinhTongTest hoặc KHL_bienTren10 trong SinhVienServiceTest.

## Phần 1 Tính tổng mảng số nguyên

Đề có thể được hiểu theo nhiều cách. Bài giải chọn cộng mọi phần tử có giá trị trong đoạn [1, 1000], kể cả phần tử lặp. Mảng rỗng cho tổng 0, mảng null báo lỗi. Kiểu `long` giữ tổng chính xác cả khi nhiều phần tử hợp lệ cộng lại vượt giới hạn `int`.

| Kỹ thuật | Dữ liệu | Kỳ vọng |
| --- | --- | --- |
| Biên dưới | 0, 1, 2 | Tổng tương ứng 0, 1, 2 |
| Biên trên | 999, 1000, 1001 | Tổng tương ứng 999, 1000, 0 |
| Phân vùng tương đương | -50, 500, 1500 | Tổng tương ứng 0, 500, 0 |
| Mảng hỗn hợp | [-1, 0, 1, 5, 5, 1000, 1001] | 1011 |
| Dãy đầy đủ | Các số nguyên liên tiếp từ 1 đến 1000 | 500500 |
| Mảng rỗng hoặc null | [] hoặc null | 0 hoặc IllegalArgumentException |

## Phần 2 Sửa thông tin sinh viên và validate

`SinhVien` là lớp Java có sáu thuộc tính, constructor và getter. `SinhVienService` lưu sinh viên trong bộ nhớ và dùng mã sinh viên hiện có làm khóa sửa. Tuổi và kỳ học là `int`. Bài giải quy ước giá trị 0 là thiếu dữ liệu và yêu cầu cả hai lớn hơn 0. Điểm 0 hợp lệ. Điểm phải hữu hạn.

| Kỹ thuật | Dữ liệu | Kỳ vọng |
| --- | --- | --- |
| Biên dưới | -0.01, 0, 0.01 | Từ chối, chấp nhận, chấp nhận |
| Biên trên | 9.99, 10, 10.01 | Chấp nhận, chấp nhận, từ chối |
| Phân vùng tương đương | -5, 5, 15 | Từ chối, chấp nhận, từ chối |
| Điểm không hữu hạn | NaN, âm vô cực, dương vô cực | Từ chối |
| Chuỗi bắt buộc | null, chuỗi rỗng, chuỗi toàn khoảng trắng cho mã, tên và chuyên ngành | Từ chối từng trường |
| Dữ liệu khác | Tuổi 0, kỳ học 0, đối tượng null, mã chưa tồn tại | Từ chối từng trường hợp |

Ca hợp lệ đối chiếu sáu thuộc tính của sinh viên đã lưu với dữ liệu mong muốn. Ca lỗi kiểm tra ngoại lệ và xác nhận service vẫn lưu đối tượng ban đầu.

### Chạy JUnit trong IntelliJ IDEA

1. Chọn **File → Open**, mở `pom.xml` rồi chọn **Open as Project** nếu IntelliJ hỏi.
2. Chọn JDK 17 trong **File → Project Structure → Project SDK**. Đồng bộ Maven và đợi tải thư viện.
3. Trong cây thư mục, mở `src/test/java/vn/sof3041`. Bấm chuột phải vào `TinhTongTest` hoặc `SinhVienServiceTest` rồi chọn **Run**.
4. Để chạy cả hai lớp, mở cửa sổ **Maven → Lifecycle → verify** hoặc chạy `mvn verify` nếu Maven có trong PATH. Kết quả kỳ vọng là 38 lượt JUnit thành công. Báo cáo Maven nằm tại `target/surefire-reports`.

## Phần 3 Selenium đăng ký và đăng nhập Vitimex

Cài Google Chrome. Selenium Manager sẽ tìm trình điều khiển Chrome phù hợp và có thể cần mạng để tải ở lần chạy đầu. Dùng một email bạn được phép sử dụng và chưa đăng ký trên Vitimex. Mỗi lần chạy có thể tạo một tài khoản thật.

1. Trong IntelliJ, mở **Run → Edit Configurations** rồi thêm cấu hình **JUnit** cho class `vn.sof3041.VitimexAccountIT`.
2. Trong **Environment variables**, thêm `VITIMEX_RUN_LIVE=true`, `VITIMEX_EMAIL` và `VITIMEX_PASSWORD`. Giữ cấu hình này trên máy của bạn. Chọn **Run**.
3. Chrome thứ nhất mở [trang đăng ký](https://vitimex.com.vn/account/register), điền họ, tên, email và mật khẩu, gửi biểu mẫu và kiểm tra trang tài khoản có liên kết đăng xuất. Chrome thứ hai dùng phiên mới, mở [trang đăng nhập](https://vitimex.com.vn/account/login), nhập lại cùng email và mật khẩu rồi kiểm tra trang tài khoản lần nữa.
4. Nếu trang báo lỗi hoặc yêu cầu xác minh, kiểm tra giao diện thực tế. Test có thể dừng khi reCAPTCHA xuất hiện, khi website yêu cầu xác nhận email trước khi đăng nhập hoặc khi website đổi trường bắt buộc. Nếu lần chạy đã tạo tài khoản, dùng một email thử nghiệm khác cho lần chạy toàn bộ tiếp theo.

### Đối chiếu bằng tay

| Bước | Thao tác | Kỳ vọng |
| --- | --- | --- |
| 1 | Mở trang đăng ký. Điền họ, tên, email mới, mật khẩu và các trường được yêu cầu trên giao diện. Bấm **Đăng ký**. | Tạo tài khoản thành công. Hoàn tất xác minh theo hướng dẫn của website nếu được yêu cầu. |
| 2 | Đăng xuất hoặc mở cửa sổ ẩn danh mới, vào trang đăng nhập và nhập cùng thông tin. | Có thể mở trang tài khoản và thấy tùy chọn đăng xuất. |

Nếu giám khảo cần minh chứng, chụp trang tài khoản sau khi đăng nhập và cửa sổ kết quả JUnit. Che email và phần thông tin cá nhân khi chia sẻ ảnh.

## Phần 4 GitHub Actions

Workflow `.github/workflows/ci.yml` chạy `mvn -B -ntp verify` trên Ubuntu với Java 17 khi push, mở pull request hoặc kích hoạt thủ công. Maven mặc định chạy hai lớp tên `*Test`. Lớp `VitimexAccountIT` được chạy riêng từ cấu hình JUnit ở phần 3.

Thư mục dự án có Git local. Để hoàn thành phần xác nhận CI, tạo hoặc chọn một repository GitHub trống mà bạn có quyền push. Trong terminal tại thư mục dự án, thay đường dẫn ví dụ bằng địa chỉ thật rồi chạy.

```powershell
git remote add origin https://github.com/TEN_CUA_BAN/TEN_REPO.git
git push -u origin main
```

Mở tab **Actions** của repository, chọn **Build and unit test**, rồi mở job **test** và xem log bước Maven. Dấu tích xanh xác nhận workflow chạy thành công trên GitHub. Nếu nộp bài theo quy cách đề mẫu, thay tên thư mục bằng mã sinh viên và ngày thi của bạn.
