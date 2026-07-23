# AhBtMa - Device Optimizer App

Một ứng dụng tối ưu hóa thiết bị Android toàn diện với giao diện Dark Mode hiện đại.

## Các Tính Năng

### 🚀 Tối Ưu Hóa Hiệu Năng
- **Bộ Nhớ (RAM)**: Dọn dẹp và tối ưu hóa bộ nhớ RAM
- **Pin**: Giám sát và tiết kiệm pin
- **Lưu Trữ**: Quản lý không gian lưu trữ
- **Ứng Dụng**: Quản lý các ứng dụng đã cài đặt

### 🎨 Giao Diện
- Material Design 3
- Hỗ trợ Dark Mode tự động
- Navigation Bottom Bar
- Thiết kế hiện đại và thân thiện

### 📊 Thống Kê Thời Gian Thực
- Giám sát tài nguyên hệ thống
- Hiển thị chi tiết sử dụng
- Biểu đồ hiệu suất

## Cấu Trúc Dự Án

```
AhBtMa/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/ahbtma/optimizer/
│   │   │   │   ├── ui/
│   │   │   │   │   ├── activity/
│   │   │   │   │   │   └── MainActivity.kt
│   │   │   │   │   ├── fragment/
│   │   │   │   │   └── viewmodel/
│   │   │   │   ├── data/
│   │   │   │   │   ├── model/
│   │   │   │   │   │   ├── DeviceStats.kt
│   │   │   │   │   │   └── AppInfo.kt
│   │   │   │   │   └── repository/
│   │   │   │   ├── service/
│   │   │   │   │   └── OptimizerService.kt
│   │   │   │   └── utils/
│   │   │   │       └── DeviceUtils.kt
│   │   │   ├── res/
│   │   │   │   ├── layout/
│   │   │   │   ├── values/
│   │   │   │   ├── menu/
│   │   │   │   └── drawable/
│   │   │   └── AndroidManifest.xml
│   │   └── test/
│   └── build.gradle
├── build.gradle
└── settings.gradle
```

## Công Nghệ Sử Dụng

- **Kotlin** - Ngôn ngữ lập trình
- **Android Jetpack** - AndroidX Libraries
  - ViewModel & LiveData
  - WorkManager
  - Room Database
- **Material Design 3** - Design System
- **Coroutines** - Xử lý bất đồng bộ

## Yêu Cầu

- Android SDK 34 (Target)
- Min SDK 24
- Android Studio Flamingo+
- Kotlin 1.9.0+

## Cài Đặt và Build

### 1. Clone dự án
```bash
git clone https://github.com/tnguyentran800-cmyk/AhBtMa.git
cd AhBtMa
```

### 2. Mở trong Android Studio
```bash
studio .
```

### 3. Build APK
```bash
# Debug APK
./gradlew assembleDebug

# Release APK
./gradlew assembleRelease
```

APK sẽ được tạo tại: `app/build/outputs/apk/`

### 4. Cài đặt trên thiết bị
```bash
./gradlew installDebug
```

## Quyền Yêu Cầu

```xml
<uses-permission android:name="android.permission.INTERNET" />
<uses-permission android:name="android.permission.ACCESS_NETWORK_STATE" />
<uses-permission android:name="android.permission.WRITE_EXTERNAL_STORAGE" />
<uses-permission android:name="android.permission.READ_EXTERNAL_STORAGE" />
<uses-permission android:name="android.permission.PACKAGE_USAGE_STATS" />
```

## Roadmap

- [x] Cấu trúc dự án cơ bản
- [ ] Giao diện chính
- [ ] Tính năng dọn dẹp bộ nhớ
- [ ] Giám sát pin
- [ ] Quản lý lưu trữ
- [ ] Tối ưu hóa ứng dụng
- [ ] Thông báo và cảnh báo
- [ ] Cài đặt người dùng
- [ ] Dark mode hoàn chỉnh

## Đóng Góp

Chúng tôi chào đón những đóng góp! Vui lòng tạo Pull Request với các cải tiến.

## Giấy Phép

Dự án này được cấp phép dưới MIT License.

## Liên Hệ

- GitHub: [@tnguyentran800-cmyk](https://github.com/tnguyentran800-cmyk)
