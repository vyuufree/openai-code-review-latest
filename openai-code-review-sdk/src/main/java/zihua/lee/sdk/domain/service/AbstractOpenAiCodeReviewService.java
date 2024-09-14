package zihua.lee.sdk.domain.service;

import org.slf4j.LoggerFactory;
import zihua.lee.sdk.infrastructure.git.GitCommand;
import zihua.lee.sdk.infrastructure.openai.IOpenAI;
import zihua.lee.sdk.infrastructure.weixin.WeiXin;

import org.slf4j.Logger;

import java.io.IOException;

/**
 * \* User: 木辛桦
 * \* gitee:https://gitee.com/lzfa7
 * \* Date: 2024/9/14
 * \* Time: 8:52
 * \* Description:
 * \
 */
public abstract class AbstractOpenAiCodeReviewService implements IOpenAiCodeReviewService {

    private final Logger logger = LoggerFactory.getLogger(AbstractOpenAiCodeReviewService.class);

    protected final GitCommand gitCommand;
    protected final IOpenAI openAI;
    protected final WeiXin weiXin;

    public AbstractOpenAiCodeReviewService(GitCommand gitCommand, IOpenAI openAI, WeiXin weiXin) {
        this.gitCommand = gitCommand;
        this.openAI = openAI;
        this.weiXin = weiXin;
    }

    @Override
    public void exec() {
        try {
            // 获取提交代码
            String diffCode = getDiffCode();
            // 开始评审代码
            String recommend = codeReview(diffCode);
            // 记录评审结果；返回日志地址
            String logUrl = recordCodeReview(recommend);
            // 发送消息通知；日志地址、通知的内容
            pushMessage(logUrl);
        } catch (Exception e) {
            logger.error("openai-code-review error", e);

        }

    }

    protected abstract String getDiffCode() throws IOException, InterruptedException;

    protected abstract String codeReview(String diffCode) throws Exception;

    protected abstract String recordCodeReview(String recommend) throws Exception;

    protected abstract void pushMessage(String logUrl) throws Exception;

}
