<p align="center">
  <img src="assets/icon/duearc.png" width="92" alt="刻限图标">
</p>

<h1 align="center">刻限 · DueArc</h1>

<p align="center">离截止还有多久？做完这件事，下一件是什么？</p>

<p align="center">
  <a href="https://github.com/XhesicaFrost/DueArc/releases/latest/download/DueArc.apk"><strong>下载 Android 正式版 APK</strong></a>
  &nbsp; · &nbsp;
  <a href="https://github.com/XhesicaFrost/DueArc/releases">版本记录与校验文件</a>
</p>

刻限把待办事项放进一个实时更新的任务面板。上方的圆盘追踪当前任务，时间轴标出接下来 24 小时的安排。勾掉一项，圆盘自动追踪下一项。

<p align="center">
  <img src="docs/panel.png" alt="实时倒计时、24 小时时间轴和任务卡" width="43%">
  &nbsp;
  <img src="docs/history.png" alt="翻看完成记录时，顶部仍在追踪当前任务" width="43%">
</p>

## 安装

下载 `DueArc.apk`，在 Android 7.0（API 24）及以上设备上打开安装。一个安装包包含 arm64-v8a、armeabi-v7a 和 x86_64 三种架构。

**从旧版迁移前请保留旧应用。** 刻限使用独立包名 `com.xhesica.duearc` 和独立签名，可以与原版同时安装。任务保存在各自的应用目录，旧任务不会自动转入刻限。

## 使用

- **追踪任务**　点「切换」可指定追踪对象，或恢复自动追踪。超过一天的任务保留整圈底环，亮弧表示不足一天的部分。进入最后 24 小时后，亮弧逐渐缩短。
- **查看安排**　点时间轴可展开日程。圆盘、时间轴和任务卡随截止时刻临近从冷色转向红色。卡片上 `!` 表示重要，`»` 表示紧急，`»!` 表示两者兼有。
- **安排重复任务**　在「新任务」中选择每天或每周，指定执行时间。到下一轮时自动刷新，上一轮的完成记录单独保存。
- **整理面板**　长按拖动任务，或切换到截止时间、优先级排序。左滑删除后可在回收站保留 7 天。
- **回看完成记录**　「已完成」按日期分组，点日历可按天查看。切换到完成记录时，顶部追踪仍然继续。

任务通过本地文件保存。首页的随机一句来自[一言](https://hitokoto.cn/)，请求不包含任务内容。获取失败时显示「Time is running out」。

## 开发

项目使用 Flutter 3.35.3、Dart 3.9.2 和 JDK 17。使用 Android SDK 36 编译。

```sh
git clone https://github.com/XhesicaFrost/DueArc.git
cd DueArc
flutter pub get --enforce-lockfile
flutter analyze --no-pub
flutter test --no-pub
flutter run
```

### 预览版

推送到 `main`、向 `main` 提交拉取请求或手动触发 [Android preview](https://github.com/XhesicaFrost/DueArc/actions/workflows/android.yml) 时，GitHub Actions 会执行分析和测试，构建 `com.xhesica.duearc.preview`，保留预览 APK 14 天。预览版与正式版的数据互相独立。

### 本机签名

正式签名只在本机使用。构建自己的发行版时，将 `DUEARC_KEY_PROPERTIES` 指向仓库外的签名配置文件。该文件需要 `storeFile`、`storePassword`、`keyAlias`、`keyPassword` 四项。`storeFile` 可使用绝对路径或相对于配置文件的路径。

```sh
./tool/build_release.sh
```

脚本在本机生成 `build/release/DueArc.apk` 和 `DueArc.apk.sha256`。请勿将签名文件和密码提交到仓库。

## 项目与素材

- [项目结构与本地数据](PROJECT_STRUCTURE.md)
- [图标源文件](assets/icon/duearc.svg) · [单色版](assets/icon/duearc-mono.svg)
- [Chakra Petch](assets/fonts/ChakraPetch-OFL.txt) 和 [得意黑 Smiley Sans](assets/fonts/SmileySans-OFL.txt) 随附 SIL Open Font License 1.1。
- 由 [XhesicaFrost](https://github.com/XhesicaFrost) 独立维护，源自 [Xhesica’s Todo App 的任务面板版本](https://github.com/XhesicaFrost/Xhesica-s-Todo-App/tree/4bbc51667bc030c7dd89f670a5a5ee694b4b8aef)。项目代码沿用原项目声明的 MIT 许可。
