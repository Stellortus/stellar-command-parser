# stellar-command-parser

Kotlin Multiplatform 命令解析库。命令 DSL、解析逻辑和测试在所有平台共享。

## 支持平台

- JVM（JDK 17）
- Kotlin/JS（Node.js、浏览器）
- Kotlin/Native：Windows x64、Linux x64 / ARM64、macOS x64 / ARM64

这是供 Kotlin 多平台项目使用的库；JS 产物是 Kotlin/JS 库，不提供直接供 JavaScript 调用的导出 API。

可以使用 `./gradlew jsNodeProductionLibraryDistribution jsBrowserProductionLibraryDistribution` 生成 JS 分发目录 `build/dist/js/productionLibrary/`。目前没有 `@JsExport` API，生产构建会移除未导出的解析逻辑，因此该目录暂不能作为普通 JS/TS 命令解析库使用；Kotlin/JS 项目应通过 Gradle 依赖使用本库。

## 源码

- `src/commonMain/kotlin`：共享 API 与实现
- `src/commonTest/kotlin`：共享行为测试

## 验证

Windows 使用 `gradlew.bat`，Linux / macOS 使用 `./gradlew`：

```shell
./gradlew jvmTest jsNodeTest
./gradlew mingwX64Test     # Windows
./gradlew linuxX64Test     # Linux x64
./gradlew linuxArm64Test   # Linux ARM64
./gradlew macosX64Test     # Intel macOS
./gradlew macosArm64Test   # Apple Silicon macOS
./gradlew jsBrowserTest    # 需要 Chrome
```

Native 测试需要在相应系统与架构运行。首次构建会下载 Node.js 和 Kotlin/Native 工具链。

浏览器测试默认使用无头 Chrome。Windows 上也可使用已安装的 Edge（Chromium）：

```powershell
$env:CHROME_BIN = 'C:\Program Files (x86)\Microsoft\Edge\Application\msedge.exe'
.\gradlew.bat jsBrowserTest
```

如果 Native 工具链下载超时，请检查 Java 的网络代理设置；Java 下载器未必自动使用系统代理。

## 本地发布

```shell
./gradlew publishToMavenLocal
```

KMP 消费方使用 `implementation("top.stellortus:stellar-command-parser:1.4.0")`，Gradle 会选择相应平台产物。JVM 独立产物名称为 `stellar-command-parser-jvm`。

目标与源码集配置参考 [Kotlin Multiplatform 文档](https://kotlinlang.org/docs/multiplatform/multiplatform-discover-project.html)。
