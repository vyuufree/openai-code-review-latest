package zihua.lee.sdk.infrastructure.openai;

import zihua.lee.sdk.infrastructure.openai.dto.ChatCompletionRequestDTO;
import zihua.lee.sdk.infrastructure.openai.dto.ChatCompletionSyncResponseDTO;


public interface IOpenAI {

    ChatCompletionSyncResponseDTO completions(ChatCompletionRequestDTO chatCompletionRequest) throws Exception;
}
