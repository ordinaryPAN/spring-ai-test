package org.example.chatclient;

import com.alibaba.cloud.ai.dashscope.chat.DashScopeChatModel;
import org.junit.jupiter.api.Test;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import reactor.core.publisher.Flux;

@SpringBootTest
public class ChatClientTest {

    //必须通过ChatClient.Builder 来进行构造
    //这种方式会在底层自动注入1个ChatModel，如果配置了多个模型依赖，会无法注入。
    @Test
    public void testChatClient(@Autowired ChatClient.Builder builder) {
        ChatClient chatClient =builder.build();
        String content = chatClient.prompt()
                .user("Hello")
                .call()
                .content();
        System.out.println(content);
    }

    //如果配置多个模型依赖，可以通过这种方式动态选择ChatModel
    @Test
    public void testChatOptions(@Autowired DashScopeChatModel chatModel) {
        ChatClient chatClient = ChatClient.builder(chatModel).build();
        String content = chatClient.prompt()
                .user("你好")
                .call()
                .content();
        System.out.println(content);
    }

    @Test
    public void testChatStream(@Autowired DashScopeChatModel chatModel) {
        ChatClient chatClient = ChatClient.builder(chatModel).build();
        Flux<String> content = chatClient.prompt()
                .user("你好")
                .stream()
                .content();
        // 阻塞输出
        content.toIterable().forEach(System.out::println);
    }
}
