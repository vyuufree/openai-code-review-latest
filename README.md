# OpenAI代码自动评审工具 🔍

一款基于 AI 的代码评审工具，让你的代码漏洞无所遁形。通过集成 AI 能力，在代码提交后自动分析代码，找出潜在的安全漏洞（如 SQL 注入、XSS 攻击、命令执行、敏感信息泄露等）并生成详细报告，有效提升代码质量。


## 功能特性

- **自动触发评审**：代码提交（push 或 pull request）后自动触发分析流程
- **全面漏洞检测**：识别 SQL 注入、XSS 攻击、命令执行、敏感信息泄露等常见漏洞
- **详细报告生成**：AI 生成专业的代码评审报告，包含问题描述和改进建议
- **多平台集成**：支持通过微信公众号推送评审结果，方便及时获取反馈
- **日志持久化**：评审结果自动存储到指定的 GitHub 仓库，便于追溯管理


## 快速开始 🚀

### 1. 引入 GitHub Action 到项目

在项目根目录创建 `.github/workflows/main-remote-jar.yml` 文件，添加以下内容：

```yaml
name: Build and Run OpenAiCodeReview By Main Maven Jar

on:
  push:
    branches:
      - master
  pull_request:
    branches:
      - master

jobs:
  build:
    runs-on: ubuntu-latest

    steps:
      - name: Checkout repository
        uses: actions/checkout@v2
        with:
          fetch-depth: 2

      - name: Set up JDK 11
        uses: actions/setup-java@v2
        with:
          distribution: 'adopt'
          java-version: '11'

      - name: Build with Maven
        run: mvn clean install

      - name: Copy openai-code-review-sdk JAR
        run: mvn dependency:copy -Dartifact=zihua.lee:openai-code-review-sdk:1.0 -DoutputDirectory=./libs

      - name: Get repository name
        id: repo-name
        run: echo "REPO_NAME=${GITHUB_REPOSITORY##*/}" >> $GITHUB_ENV

      - name: Get branch name
        id: branch-name
        run: echo "BRANCH_NAME=${GITHUB_REF#refs/heads/}" >> $GITHUB_ENV

      - name: Get commit author
        id: commit-author
        run: echo "COMMIT_AUTHOR=$(git log -1 --pretty=format:'%an <%ae>')" >> $GITHUB_ENV

      - name: Get commit message
        id: commit-message
        run: echo "COMMIT_MESSAGE=$(git log -1 --pretty=format:'%s')" >> $GITHUB_ENV

      - name: Print repository, branch name, commit author, and commit message
        run: |
          echo "Repository name is ${{ env.REPO_NAME }}"
          echo "Branch name is ${{ env.BRANCH_NAME }}"
          echo "Commit author is ${{ env.COMMIT_AUTHOR }}"
          echo "Commit message is ${{ env.COMMIT_MESSAGE }}"      

      - name: Run Code Review
        run: java -jar ./libs/openai-code-review-sdk-1.0.jar
        env:
          # Github 配置
          GITHUB_REVIEW_LOG_URI: ${{ secrets.CODE_REVIEW_LOG_URI }}
          GITHUB_TOKEN: ${{ secrets.CODE_TOKEN }}
          COMMIT_PROJECT: ${{ env.REPO_NAME }}
          COMMIT_BRANCH: ${{ env.BRANCH_NAME }}
          COMMIT_AUTHOR: ${{ env.COMMIT_AUTHOR }}
          COMMIT_MESSAGE: ${{ env.COMMIT_MESSAGE }}
          # 微信配置
          WEIXIN_APPID: ${{ secrets.WEIXIN_APPID }}
          WEIXIN_SECRET: ${{ secrets.WEIXIN_SECRET }}
          WEIXIN_TOUSER: ${{ secrets.WEIXIN_TOUSER }}
          WEIXIN_TEMPLATE_ID: ${{ secrets.WEIXIN_TEMPLATE_ID }}
          # OpenAi - ChatGLM 配置
          CHATGLM_APIHOST: ${{ secrets.CHATGLM_APIHOST }}
          CHATGLM_APIKEYSECRET: ${{ secrets.CHATGLM_APIKEYSECRET }}
```


### 2. 配置微信公众号

1. 在微信公众号后台添加消息模板，配置模板 ID
2. 将模板 ID 填入 `WEIXIN_TEMPLATE_ID` 环境变量


### 3. 配置 OpenAi - ChatGLM

1. 访问 [ChatGLM 平台](https://open.bigmodel.cn/) 创建 API Key
2. 将 API Key 填入 `CHATGLM_APIKEYSECRET` 环境变量
3. 配置 API 地址到 `CHATGLM_APIHOST`（默认：`https://open.bigmodel.cn/api/paas/v4/chat/completions`）


### 4. 配置 GitHub 环境变量

在项目的 `Settings -> Secrets and variables -> Actions` 中添加以下变量：

| 变量名                | 说明                                      |
|-----------------------|-------------------------------------------|
| `APPID`               | 微信公众号 APPID                          |
| `SECRET`              | 微信公众号 Secret                         |
| `WEIXIN_TOUSER`       | 微信公众号接收消息的用户 ID               |
| `WEIXIN_TEMPLATE_ID`  | 微信公众号消息模板 ID                     |
| `GLM_API_HOST`        | ChatGLM API 地址                          |
| `GLM_API_KEY`         | ChatGLM API Key                           |
| `CODE_TOKEN`          | GitHub Token（用于提交评审日志）          |
| `CODE_REVIEW_LOG_URI` | 存储评审日志的 GitHub 仓库地址            |


### 5. 运行流程

1. 代码提交后，GitHub Action 会自动触发评审流程
2. 工具会：
   - 获取最新提交的代码差异（git diff）
   - 调用 AI 接口进行代码分析
   - 将评审结果提交到配置的日志仓库
   - 通过微信公众号推送评审通知（包含日志链接）


## 工作原理

1. **代码差异获取**：通过 `git diff` 命令获取最新提交的代码变更
2. **AI 评审**：将代码差异发送给 ChatGLM 模型，生成评审建议
3. **结果存储**：评审报告以 Markdown 格式存储到指定 GitHub 仓库
4. **消息推送**：通过微信公众号模板消息推送评审结果通知


## 注意事项

- 确保 GitHub Token 拥有足够权限（至少包含 `repo` 权限）
- 微信公众号需要已认证，且模板消息功能已开通
- 代码评审耗时取决于代码变更量和 AI 接口响应速度
- 评审结果仅作为参考，不能完全替代人工代码审查


## 许可证

本项目采用 [MIT](LICENSE) 许可证开源。