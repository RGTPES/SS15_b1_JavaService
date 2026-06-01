# Phan tich logic phan quyen trong Spring Security

Mac du ung dung da duoc tich hop Spring Security, tai khoan `user` van co the truy cap vao duong dan `/admin/orders` sau khi dang nhap vi cau hinh hien tai moi chi kiem tra nguoi dung da dang nhap hay chua, chu chua kiem tra nguoi dung do co vai tro gi.

Trong cau hinh ban dau, ung dung co rule:

```java
.requestMatchers("/").permitAll()
.anyRequest().authenticated()
```

Dong `.requestMatchers("/").permitAll()` cho phep moi nguoi truy cap vao trang chu ma khong can dang nhap. Sau do, dong `.anyRequest().authenticated()` co nghia la tat ca cac duong dan con lai chi can nguoi dung dang nhap thanh cong la duoc phep truy cap.

Van de nam o cho `/admin/orders` cung bi tinh la mot request binh thuong trong nhom `anyRequest()`. Vi vay, neu tai khoan `user` da dang nhap hop le, Spring Security se cho phep truy cap vao `/admin/orders`, mac du tai khoan nay chi co vai tro `USER` va khong phai la `ADMIN`.

Noi cach khac, he thong luc nay moi dung o muc xac thuc, tuc la kiem tra "ban la ai, ban da dang nhap chua". He thong chua thuc hien phan quyen dung nghia, tuc la chua kiem tra "ban co du quyen de vao khu vuc nay khong".

Nguyen nhan goc re la trong `SecurityFilterChain` chua co rule rieng cho cac duong dan quan tri nhu `/admin/**`. De dam bao chi quan tri vien moi duoc vao cac trang admin, can bo sung rule:

```java
.requestMatchers("/admin/**").hasRole("ADMIN")
```

Rule nay nen duoc dat truoc `.anyRequest().authenticated()`, vi Spring Security doc cac rule theo thu tu tu tren xuong. Neu request khop voi `/admin/**`, he thong se kiem tra nguoi dung co role `ADMIN` hay khong. Neu khong co role nay, nguoi dung se bi tu choi truy cap.

Sau khi sua cau hinh, logic phan quyen se dung voi yeu cau nghiep vu:

- Trang chu `/` va cac duong dan `/public/**` duoc truy cap cong khai.
- Cac duong dan `/admin/**` chi danh cho tai khoan co vai tro `ADMIN`.
- Cac duong dan khac yeu cau nguoi dung phai dang nhap.

Nhu vay, tai khoan `user` se khong con truy cap duoc vao `/admin/orders`, con tai khoan `admin` thi co the truy cap binh thuong.
