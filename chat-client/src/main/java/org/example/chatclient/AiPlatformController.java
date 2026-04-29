package org.example.chatclient;

import com.alibaba.cloud.ai.dashscope.chat.DashScopeChatModel;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.prompt.ChatOptions;
import org.springframework.ai.deepseek.DeepSeekChatModel;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

import java.util.HashMap;

@RestController
public class AiPlatformController {

    private HashMap<String, ChatModel> platformMap = new HashMap<>();

    public AiPlatformController(DashScopeChatModel dashScopeChatModel, OllamaChatModel ollamaChatModel, DeepSeekChatModel deepSeekChatModel) {
        platformMap.put("dashScope", dashScopeChatModel);
        platformMap.put("ollama", ollamaChatModel);
        platformMap.put("deepSeek", deepSeekChatModel);
    }

    @RequestMapping(value="/chat", produces = "text/stream;charset=utf-8")
    public Flux<String> chat(String message, ModelOption modelOption) {
        ChatClient.Builder builder = ChatClient.builder(platformMap.get(modelOption.getPlatform()));
        ChatClient chatClient = builder.defaultOptions(ChatOptions.builder().temperature(modelOption.getTemperature()).build()).build();
        Flux<String> content = chatClient.prompt().user(message).stream().content();
        return content;
    }

}
