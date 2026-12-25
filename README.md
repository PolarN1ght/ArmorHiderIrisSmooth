# 盔甲半透明光影修复 · Armor Hider Iris Smooth

**Minecraft Java 26.3 · Fabric Loader 0.20.1+ · Java 25 · Client · MIT**

[下载模组 / Download JAR](https://github.com/PolarN1ght/ArmorHiderIrisSmooth/releases/download/v1.0.0/ArmorHiderIrisSmooth-1.0.0-fabric-26.3.jar) · [发行页 / Releases](https://github.com/PolarN1ght/ArmorHiderIrisSmooth/releases) · [English](#english) · [反馈 / Issues](https://github.com/PolarN1ght/ArmorHiderIrisSmooth/issues)

![修复前、修复后与关闭光影的对比 / Before, after and shaders off](docs/before-after.png)

## 中文

如果打开 Iris 光影后，原本半透明的盔甲变成了黑块、黑边或密集的噪点，可以用这个客户端补丁。它沿用你在 Armor Hider 里设置的不透明度，不会修改 Armor Hider 的配置。

### 修复内容

- **平滑半透明**。在 Armor Hider 准备使用抖动绘制盔甲时，改用它内置的普通 Alpha 混合。低不透明度下仍能看到连续、平滑的盔甲轮廓。
- **进服提示**。修复生效时，默认隐藏 Armor Hider 关于“正在使用抖动”的那一条进服提示。其他消息照常显示。

### 安装和设置

1. 在 Fabric 26.3 客户端安装 [Armor Hider 0.17.0](https://modrinth.com/mod/zannaghs-armor-hider/version/d47ejoP8) 和 [Eunomia 0.3.19](https://modrinth.com/mod/eunomia/version/2EJHmCx8)。使用光影时还需 Iris、匹配的 Sodium 和光影包。
2. 关闭游戏，将 `ArmorHiderIrisSmooth-1.0.0-fabric-26.3.jar` 放入客户端 `mods`。有中文前缀的同版本文件也算一份，保留一个即可。服务器无需安装。
3. 首次启动会生成 `config/armorhider-iris-smooth.properties`。默认两个选项均为 `true`，修改后重启游戏。

| 设置 | 作用 |
| --- | --- |
| `enabled=false` | 停用整个补丁，恢复 Armor Hider 自己的渲染和提示设置。 |
| `hideDitherNotice=false` | 保留平滑半透明，允许 Armor Hider 显示原来的提示。 |

### 效果和限制

上图从左至右为开启光影时的原始抖动、安装补丁后的平滑半透明、关闭光影的参考图。原测试使用钻石盔甲、25% 不透明度、Iris 1.11.7、Sodium 0.9.2 和 Complementary Unbound r5.7.1。

部分延迟渲染光影包可能让盔甲下的身体也透出背景。遇到这种情况可提高盔甲不透明度，或设为 `enabled=false`。

## English

If translucent armor turns into dark patches, hard edges or speckled noise when you enable Iris shaders, this client patch keeps your chosen armor opacity and leaves Armor Hider’s own settings untouched.

### What it fixes

- **Smooth transparency**. When Armor Hider would draw armor with dithering, the patch selects its built-in alpha blending path. This keeps armor edges smooth at low opacity.
- **Join notification**. While the fix is active, it hides only the message announcing that dithering is in use. All other chat messages remain visible.

### Install and configure

1. Install [Armor Hider 0.17.0](https://modrinth.com/mod/zannaghs-armor-hider/version/d47ejoP8) and [Eunomia 0.3.19](https://modrinth.com/mod/eunomia/version/2EJHmCx8) on Fabric 26.3. For shaders, add Iris, a compatible Sodium version and a shader pack.
2. Close Minecraft and put `ArmorHiderIrisSmooth-1.0.0-fabric-26.3.jar` in the client’s `mods` folder. Keep a single copy, including any copy with a localized filename. No server installation is required.
3. The first launch creates `config/armorhider-iris-smooth.properties`. Both options default to `true`. Restart the game after editing the file.

| Setting | Effect |
| --- | --- |
| `enabled=false` | Disable the patch and restore Armor Hider’s rendering and notification settings. |
| `hideDitherNotice=false` | Keep smooth transparency and allow the original join notification. |

### Comparison and limitations

From left to right, the image shows the original dithered armor with shaders, smooth armor with the patch, and a reference with shaders off. The original test used diamond armor at 25% opacity with Iris 1.11.7, Sodium 0.9.2 and Complementary Unbound r5.7.1.

Some deferred shader packs may show the background through parts of the body behind translucent armor. If this happens, increase armor opacity or set `enabled=false`.

## 从源码构建 · Build from source

使用 JDK 25。首次构建会获取并校验 Armor Hider 和 Eunomia，依赖不随补丁分发。输出位于 `build/libs/`。若要复现 1.0.0 原始发布包，在构建后运行 `python package_original.py`，以原版清单、文件顺序和时间打包到 `build/original/`。

Use JDK 25. The first build downloads and verifies Armor Hider and Eunomia. These mods are distributed separately. The output is under `build/libs/`. To reproduce the original 1.0.0 release, run `python package_original.py` after the build. It packages the same classes and resources in `build/original/` using the original manifest, entry order and timestamps.

```powershell
# Windows
.\gradlew.bat build
```

```sh
# macOS / Linux
./gradlew build
```

**SHA-256** · `0cd40a1848fb74682485a332fee8bdbdddba3653d39c3006ed7d3e81ffb598a6`

[MIT · License](LICENSE)
