English description: Quick guide for updating the VNSEEA WebView app after editing local web assets, PHP web code, or Android native files.

# Hướng dẫn cập nhật app sau khi sửa code

File này dùng cho project `D:\Duong\src\laragon\www\demo.vnseea.webview`.

## Tóm tắt nhanh

- Sửa `www/`: phải copy lại web assets vào app Android.
- Sửa `web/`: không cần build lại app nếu app đang mở web online.
- Sửa `android/`: phải sync/build lại native app.
- Sửa `capacitor.config.ts`: nên `sync` lại Android.

## 1. Nếu sửa trong `www/`

`www/` là phần local assets của app WebView, ví dụ:

- `www/index.html`
- `www/offline.html`

Sau khi sửa, chạy:

```bash
npx cap copy android
```

Sau đó:

1. Mở Android Studio.
2. Bấm `Run` lại app hoặc `Build -> Rebuild Project`.

Khi nào dùng cách này:

- đổi URL redirect trong `www/index.html`
- sửa giao diện màn `offline`
- sửa loading screen local của app

## 2. Nếu sửa trong `web/`

`web/` là code PHP/PHTML của website mà app đang mở online, ví dụ:

- `web/index.php`
- `web/themes/...`
- `web/xhr/...`

Với app hiện tại, WebView đang mở URL online kiểu:

```text
https://vnseea.vn/?source=app
```

Nên nếu anh sửa `web/` và deploy web xong thì:

- thường không cần build lại app
- chỉ cần mở lại app hoặc refresh lại nội dung web

Khi nào dùng cách này:

- ẩn footer
- ẩn cookie consent
- sửa PHTML/CSS/JS của site
- sửa logic `app mode` trong PHP

## 3. Nếu sửa trong `android/`

Ví dụ:

- `android/app/src/main/java/.../MainActivity.java`
- `AndroidManifest.xml`
- `build.gradle`
- `proguard-rules.pro`

Sau khi sửa, chạy:

```bash
npx cap sync android
```

Sau đó trong Android Studio:

1. `File -> Sync Project with Gradle Files`
2. `Build -> Rebuild Project`
3. `Run` lại app

Khi nào dùng cách này:

- đổi `User-Agent`
- thêm quyền camera/file
- sửa native Android config
- sửa Gradle

## 4. Nếu sửa `capacitor.config.ts`

Ví dụ đổi:

- `appId`
- `appName`
- `server.allowNavigation`
- `errorPath`

Sau khi sửa, chạy:

```bash
npx cap sync android
```

Rồi mở Android Studio build lại app.

## 5. Nên dùng `copy` hay `sync`?

Dùng `copy` khi:

- chỉ sửa `www/`

```bash
npx cap copy android
```

Dùng `sync` khi:

- sửa `capacitor.config.ts`
- sửa plugin Capacitor
- muốn cập nhật đầy đủ web assets + native config

```bash
npx cap sync android
```

## 6. Checklist cực ngắn

- Sửa `www/` -> `npx cap copy android`
- Sửa `web/` -> deploy web, thường không cần build app
- Sửa `android/` -> `npx cap sync android`
- Sửa `capacitor.config.ts` -> `npx cap sync android`

## 7. Bộ lệnh hay dùng

```bash
npx cap copy android
npx cap sync android
npx cap open android
```

## 8. Nếu app chưa thấy thay đổi

Làm theo thứ tự này:

1. Chạy lại `copy` hoặc `sync` đúng loại file anh vừa sửa.
2. `Run` lại app trong Android Studio.
3. Nếu vẫn chưa thấy, gỡ app khỏi máy rồi cài lại.
4. Nếu là code trong `web/`, kiểm tra xem web server đã deploy đúng chưa.
5. Nếu là nội dung online, thử đóng app rồi mở lại để WebView tải lại trang.