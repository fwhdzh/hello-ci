# Hello CI/CD

用同一个 Java 项目体验 GitHub Actions 和 GitLab CI/CD。CI 编译代码、运行测试并保存网页产物。CD 把默认分支上通过测试的网页部署到对应平台的 Pages。

## 本地运行

在项目目录用 JDK 21 执行以下命令。PowerShell 和 Bash 都可以运行。

```sh
javac -d build src/HelloCi.java test/HelloCiTest.java
java -cp build HelloCiTest
java -cp build HelloCi
```

看到 `HelloCiTest passed` 后，打开生成的 `public/index.html` 就能预览页面。

## 推送到平台

在 GitHub 或 GitLab 创建一个空仓库，创建时跳过 README 初始化。以下命令适用于本项目的 `main` 分支，把 `YOUR_REPOSITORY_URL` 换成新仓库的克隆地址。

```sh
git add .
git commit -m "Add minimal CI/CD demo"
git remote add origin YOUR_REPOSITORY_URL
git push -u origin main
```

想同时体验两个平台，可以给第二个仓库添加另一个远程名，例如 `git remote add gitlab YOUR_GITLAB_URL`，然后执行 `git push gitlab main`。

### GitHub Actions

1. 在仓库的 **Settings → Pages** 中，将 **Source** 设为 **GitHub Actions**。如果第一次推送已经触发部署并失败，在 **Actions** 中重跑失败的任务。
2. 在 **Actions** 查看编译、测试和产物上传。默认分支的推送通过构建后，`deploy` 会发布网页。打开部署任务给出的页面链接。

要接收飞书通知，在 **Settings → Secrets and variables → Actions** 下创建仓库 Secret `FEISHU_WEBHOOK_URL`，值为群机器人的 Webhook 地址。默认分支每次推送后，`notify` 会发送一张状态卡片，显示分支、提交和触发者，并提供查看流水线的按钮。部署成功时，卡片还提供打开网页的按钮。机器人使用关键词校验时，可以设置为 `hello-ci`，卡片会带上仓库名。

### GitLab CI/CD

1. 在 **Build → Pipelines** 打开本次流水线。项目需要有可用的 Runner，并且 GitLab 实例需要启用 Pages。
2. 默认分支的推送通过构建后，`deploy-pages` 会发布网页。在 **Deploy → Pages** 找到访问地址。

## 体验一次失败和修复

1. 用 `git switch -c try-ci` 新建分支，仅修改 `src/HelloCi.java` 中 `<h1>` 的文字。用 `git add src/HelloCi.java` 和 `git commit -m "Change page heading"` 提交，再用 `git push -u origin try-ci` 推送。测试会失败，日志会显示它仍然期望 `Hello, CI/CD!`。
2. 更新 `test/HelloCiTest.java` 中的预期标题，用 `git add test/HelloCiTest.java` 和 `git commit -m "Update expected heading"` 提交，再用 `git push` 推送。创建 Pull Request 或 Merge Request，确认 CI 通过。
3. 合并到默认分支后，查看部署任务和 Pages 链接，确认网页上的主标题已经更新。
