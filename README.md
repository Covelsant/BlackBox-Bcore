# bcore — Android 应用虚拟化沙盒

[English](#english) | 简体中文

bcore 是一个基于 **NewBlackBox (Bcore)** 的 Android 应用虚拟化沙盒 / 虚拟环境。无需 root，即可把应用装进独立沙盒运行、多开应用、隔离数据目录，并自带一套虚拟存储映射。

本仓库是面向现代构建链修复后的**可构建分支**，已在 Android 14 真机（arm64）上验证：应用可正常导入、启动、读写虚拟存储。

> 本项目仅供学习、研究和个人用途。请遵守当地法律法规以及目标应用的服务条款。

---

## 📱 Android 版本适配

| 项目 | 说明 |
| --- | --- |
| 最低版本 | Android 7.0（API 24，`minSdk 24`） |
| 编译版本 | Android 15（`compileSdk 35`） |
| targetSdk | 28（沿用上游，旧版存储模型） |
| 实测验证 | Android 14（API 34）arm64 真机：应用导入、启动、虚拟存储读写均正常 |
| 未验证 | Android 15 / 16 / 17 未做完整测试，高版本可能存在兼容性问题 |

> 由于 `targetSdk` 为 28，应用在 Android 11+ 上仍按旧版存储模型运行，
> 可以直接访问 `/sdcard`，这也是虚拟存储重定向能正常工作的前提之一。

---

## ✨ 本分支相对上游的修复与改动

上游 NewBlackBox 源码在当前工具链下无法直接构建/运行，本分支做了以下修复：

1. **补齐 `io.vanta.R` 资源桩**
   预编译的 `VantaCore/libs/classes.jar` 引用了 `io.vanta.R$string/$layout/$id`，但该 R 类并未打进 dex。新增 `app/src/main/java/io/vanta/R.java`，运行时通过反射解析到 `top.niunaijun.blackbox.R` 的真实资源 id。

2. **补回 3 个已消失的第三方 UI 库**
   `StateView`、`CatLoadingView`、`FloatingView` 的原始仓库已不可用（JitPack 也拉不到），在相同包名下提供最小可用实现：
   - `com/github/nukc/stateview/StateView.kt`
   - `com/roger/catloadinglibrary/CatLoadingView.kt`
   - `com/imuxuan/floatingview/FloatingMagnetView.kt`、`FloatingView.kt`

3. **`ListActivity` 导出**
   便于通过 adb / 自动化工具直接调起「选择 APK 安装」界面。

4. **大体积 `Android/data` 直通（IOCore）**
   当虚拟目录为空、而宿主 `Android/data/<pkg>` 已存在数据时，自动把该目录加入透传规则，避免大型游戏/应用资源被重复拷贝，也避免应用误判「需要重新下载资源」。

5. **构建链固定**
   JDK 21 · Gradle 8.14.5 · AGP 8.13.2 · compileSdk 35 · NDK 29.0.13846066。

6. **`applicationId` 可配置**
   默认 `com.bcore.sandbox`；需要自定义时用 `-PAPP_ID=your.package` 覆盖。请勿使用他人应用的包名发布或分发。

---

## 📦 构建

### 环境要求

| 组件 | 版本 |
| --- | --- |
| JDK | 21 |
| Android SDK Platform | 35 |
| Android NDK | 29.0.13846066 |
| Gradle | 8.14.5（wrapper 自带） |

### 步骤

```bash
# 1. 配置 SDK 路径（不要提交该文件）
echo "sdk.dir=/path/to/android-sdk" > local.properties

# 2. 构建 debug APK
./gradlew assembleDebug

# 3. 产物位置
# app/build/outputs/apk/debug/BlackBox_4.0.0_arm64-v8a-debug.apk
```

可选：自定义包名

```bash
./gradlew assembleDebug -PAPP_ID=com.example.sandbox
```

> 国内网络如果下载 Gradle 发行版缓慢，可自行把 `gradle/wrapper/gradle-wrapper.properties`
> 里的 `distributionUrl` 换成可信镜像。

---

## 🚀 使用

1. 安装 APK 并打开 **bcore**；
2. 点击右下角 **+**，选择要导入的 APK；
3. 在应用列表中点击图标启动（长按可卸载/查看信息）；
4. 沙盒应用的虚拟外部存储位于：

```
/sdcard/Android/data/<applicationId>/files/nomad/storage/emulated/0/
```

沙盒内应用看到的 `/sdcard` 会被重定向到上述目录，与宿主真实存储隔离。

---

## ⚠️ 已知限制

- 仅包含 `arm64-v8a` / `armeabi-v7a`；
- `targetSdk` 为 28（与上游一致）；
- `VantaCore/libs/classes.jar` 与 `Bcore/libs/*.so` 为上游附带的预编译二进制；
- 部分系统（如华为/荣耀）对后台进程限制较严，建议为 bcore 关闭电池优化。

---

## 🙏 上游与致谢

- **NewBlackBox / Bcore** — <https://github.com/ALEX5402/NewBlackbox>
- **BlackBox** — <https://github.com/niunaijun/BlackBox>
- **VirtualApp** — <https://github.com/asLody/VirtualApp>

以及 `app/build.gradle` 中列出的所有第三方开源库。版权归各自作者所有。

---

## 📄 许可证

本项目沿用上游的 **Apache License 2.0**，见 [LICENSE](LICENSE)。

---

<a id="english"></a>
## English

**bcore** is an Android app virtualization sandbox based on **NewBlackBox (Bcore)**. It lets you run apps inside an isolated virtual environment without root, with a redirected virtual storage.

**Compatibility:** Android 7.0 (API 24) or newer; built with `compileSdk 35` and `targetSdk 28`. Verified on Android 14 (API 34) arm64. Android 15/16/17 are currently untested.

This fork fixes the upstream source so it builds and runs on a modern toolchain (JDK 21, Gradle 8.14.5, AGP 8.13.2, compileSdk 35, NDK 29.0.13846066), verified on Android 14 (arm64). Changes include the missing `io.vanta.R` resource stub, local minimal implementations of three vanished UI libraries (StateView / CatLoadingView / FloatingView), an exported `ListActivity` for automation, and a passthrough rule for large `Android/data` directories.

```bash
echo "sdk.dir=/path/to/android-sdk" > local.properties
./gradlew assembleDebug
# optional: -PAPP_ID=com.example.sandbox
```

Licensed under the Apache License 2.0 (inherited from upstream). For research and personal use only.
