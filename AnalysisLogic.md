# Wizard Form 3 bước (Đăng ký Nhà bán hàng)

---

## Phần 1 – Phân tích & Đề xuất giải pháp

###  Giải pháp 1: Dùng `<input type="hidden">` (Client giữ data)

#### 🔹 Cách hoạt động

* Bước 1 → submit → server trả về form Bước 2
* Data từ Bước 1 được nhét vào:

```html
<input type="hidden" name="fullName" th:value="${form.fullName}">
```

* Bước 2 → tiếp tục gửi cả data cũ + data mới lên server
* Lặp lại tới Bước 3

---

####  Ưu điểm

* Không tốn RAM server
* Dễ scale (stateless)

---

####  Nhược điểm

* Người dùng có thể:

* F12 → sửa HTML → **fake dữ liệu**
* Dữ liệu nhạy cảm → **không an toàn**

---

###  Giải pháp 2: Dùng `@SessionAttributes` (Server giữ data)

#### 🔹 Cách hoạt động

* Lưu object form vào session
* Mỗi bước chỉ cập nhật thêm dữ liệu
* Bước 3 → lấy full data → lưu DB

---

####  Ưu điểm

* Dữ liệu không lộ ra client
* Không bị sửa bằng F12

---

####  Nhược điểm

* Tốn RAM server
* Nếu không dọn → dễ **memory leak**

---

## Phần 2 – So sánh & lựa chọn

| Tiêu chí    | Hidden Input          | Session        |
| ----------- | --------------------- | -------------- |
| Bảo mật     |  Thấp (F12 sửa được) |  Cao          |
| Độ phức tạp |  Đơn giản            |  Trung bình  |
| RAM Server  |  Không tốn           |  Có thể phình |
| Dễ debug    |  Trung bình          |  Dễ           |

---

### Kết luận

 **Chọn `@SessionAttributes`**

Vì:

* Form đăng ký có nhiều dữ liệu
* Có thể chứa thông tin quan trọng
* Cần đảm bảo **toàn vẹn dữ liệu**

 Nhưng bắt buộc phải:

> Dọn session sau khi hoàn tất

---