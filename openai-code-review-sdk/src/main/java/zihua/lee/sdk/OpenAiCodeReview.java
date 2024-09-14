package zihua.lee.sdk;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import zihua.lee.sdk.domain.service.Impl.OpenAiCodeReviewService;
import zihua.lee.sdk.infrastructure.git.GitCommand;
import zihua.lee.sdk.infrastructure.openai.IOpenAI;
import zihua.lee.sdk.infrastructure.openai.impl.ChatGLM;
import zihua.lee.sdk.infrastructure.weixin.WeiXin;

/**
 * \* User: 木辛桦
 * \* gitee:https://gitee.com/lzfa7
 * \* Date: 2024/9/10
 * \* Time: 21:12
 * \* Description:
 * \
 */


public class OpenAiCodeReview {

    private static final Logger logger = LoggerFactory.getLogger(OpenAiCodeReview.class);

    // 配置配置
    private String weixin_appid = "wx051ffa932ca548e1";
    private String weixin_secret = "158a74c490dbf4db37f1bf3126b7d74d";
    private String weixin_touser = "ouOa96J9wDDbp8IGnJrSgLaW7NuQ";
    private String weixin_template_id = "gd7bj1MvEVMHhmp7jN6qgR5NGs9SWaKCjnXLlqVKSy0";

    // ChatGLM 配置
    private String chatglm_apiHost = "https://open.bigmodel.cn/api/paas/v4/chat/completions";
    private String chatglm_apiKeySecret = "";

    // Github 配置
    private String github_review_log_uri;
    private String github_token;

    // 工程配置 - 自动获取
    private String github_project;
    private String github_branch;
    private String github_author;


    public static void main(String[] args) throws Exception {
        GitCommand gitCommand = new GitCommand(
                getEnv("GITHUB_REVIEW_LOG_URI"),
                getEnv("GITHUB_TOKEN"),
                getEnv("COMMIT_PROJECT"),
                getEnv("COMMIT_BRANCH"),
                getEnv("COMMIT_AUTHOR"),
                getEnv("COMMIT_MESSAGE")
        );

        /**
         * 项目：{{repo_name.DATA}} 分支：{{branch_name.DATA}} 作者：{{commit_author.DATA}} 说明：{{commit_message.DATA}}
         */
        WeiXin weiXin = new WeiXin(
                getEnv("WEIXIN_APPID"),
                getEnv("WEIXIN_SECRET"),
                getEnv("WEIXIN_TOUSER"),
                getEnv("WEIXIN_TEMPLATE_ID")

        );



        IOpenAI openAI = new ChatGLM(getEnv("CHATGLM_APIHOST"), getEnv("CHATGLM_APIKEYSECRET"));

        OpenAiCodeReviewService openAiCodeReviewService = new OpenAiCodeReviewService(gitCommand, openAI, weiXin);
        openAiCodeReviewService.exec();

        logger.info("openai-code-review done!");
    }

    private static String getEnv(String key) {
        String value = System.getenv(key);
        System.out.println("value:"+value);
        if (null == value || value.isEmpty()) {
            throw new RuntimeException("value is null");
        }
        return value;
    }

}
