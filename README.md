# lh55

一个基于 Java 和 AndroidX 的 Android 示例应用，用于演示多种 `AlertDialog` 对话框交互。

## 功能特性

- 普通对话框：展示标题、消息、确定和取消按钮。
- 列表对话框：展示篮球、足球、排球等列表选项。
- 单选按钮对话框：展示米饭、鸡公煲、黄焖鸡等单选项。
- 复选对话框：展示多个可勾选选项。
- Toast 反馈：用户点击或选择后显示短提示。
- Edge-to-Edge：启用沉浸式边缘布局并处理系统栏内边距。

## 截图

### 复选对话框

![复选对话框](ScreenShot_2026-06-28_120714_319.png)

### 单选按钮对话框

![单选按钮对话框](ScreenShot_2026-06-28_120731_021.png)

## 技术栈

- 语言：Java
- 构建工具：Gradle Kotlin DSL
- Android Gradle Plugin：8.6.0
- Compile SDK：34
- Min SDK：28
- Target SDK：34
- 主要依赖：AndroidX AppCompat、Material Components、Activity、ConstraintLayout

## 项目结构

```text
lh55/
├── app/
│   ├── build.gradle.kts
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── java/com/example/lh55/MainActivity.java
│       └── res/layout/activity_main.xml
├── gradle/libs.versions.toml
├── build.gradle.kts
├── settings.gradle.kts
├── gradlew
├── gradlew.bat
└── README.md
```

## 运行方式

### 使用 Android Studio

1. 使用 Android Studio 打开项目根目录。
2. 等待 Gradle Sync 完成。
3. 选择模拟器或真机。
4. 点击 Run 运行 `app` 模块。

### 使用命令行

在 Windows PowerShell 中执行：

```powershell
.\gradlew.bat assembleDebug
```

构建完成后，调试 APK 通常位于：

```text
app/build/outputs/apk/debug/app-debug.apk
```

## 核心实现

- `MainActivity.java`：初始化页面按钮，并分别触发普通、列表、单选和复选对话框。
- `activity_main.xml`：使用 `ConstraintLayout` 布局四个按钮入口。
- `AndroidManifest.xml`：声明应用入口 Activity、图标、主题和备份配置。

## 注意事项

- 本项目适合 Android 对话框组件学习和课堂演示。
- `local.properties`、构建产物和本地 IDE 缓存已通过 `.gitignore` 排除，不建议上传到仓库。
