package zihua.lee.sdk.infrastructure.openai;

import zihua.lee.sdk.infrastructure.openai.dto.ChatCompletionRequestDTO;
import zihua.lee.sdk.infrastructure.openai.dto.ChatCompletionSyncResponseDTO;

/**
 * \* User: 木辛桦
 * \* gitee:https://gitee.com/lzfa7
 * \* Date: 2024/9/13
 * \* Time: 18:35
 * \* Description:
 * \
 */
public interface IOpenAI {

    ChatCompletionSyncResponseDTO completions(ChatCompletionRequestDTO chatCompletionRequest) throws Exception;
}
