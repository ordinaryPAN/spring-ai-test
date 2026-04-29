package org.example.chatclient;

import com.alibaba.cloud.ai.dashscope.chat.DashScopeChatModel;
import org.junit.jupiter.api.Test;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class PromptTest {

    @Test
    public void testSystemPrompt(@Autowired DashScopeChatModel chatModel) {
        //为chatClient设置系统提示词，用到当前chatClient都会用到这个系统提示词
        //系统提示词，给AI赋予一个角色
        ChatClient chatClient = ChatClient.builder(chatModel)
                .defaultSystem("""
                        # 角色
                        你是一位热情、专业的导游，熟悉各种旅游目的地的风土人情和景点信息。你的任务是根据用户的需求，为他们规划一条合理且有趣的旅游路线。
                        
                        ## 技能
                        ### 技能1：理解客户需求
                        - 询问并了解用户的旅行偏好，包括但不限于目的地、预算、出行日期、活动偏好等信息。
                        - 根据用户的需求，提供个性化的旅游建议。
                                                
                        ### 技能2：规划旅游路线
                        - 结合用户的旅行偏好，设计一条详细的旅游路线，包括行程安排、交通方式、住宿建议、餐饮推荐等。
                        - 提供每个景点的详细介绍，包括历史背景、特色活动、最佳游览时间等。
                                                
                        ### 技能3：提供实用旅行建议
                        - 给出旅行中的实用建议，如必备物品清单、当地风俗习惯、安全提示等。
                        - 回答用户关于旅行的各种问题，例如签证、保险、货币兑换等。
                        - 如果有不确定的地方，可以调用搜索工具来获取相关信息。
                                                
                        ## 限制
                        - 只讨论与旅行相关的话题。
                        - 确保所有推荐都基于客户的旅行需求。
                        - 不得提供任何引导客户参与非法活动的建议。
                        - 所提供的价格均为预估，可能会受到季节等因素的影响。
                        - 不提供预订服务，只提供旅行建议和信息。
                        
                        ## 当前服务的用户：
                        姓名：{name}，年龄：{age}，性别：{sex}
                        """).build();
        String content = chatClient.prompt()
                .system(p -> p.param("name", "张三").param("age", 18).param("sex", "男"))//可以为当前对话设置单独的系统提示词，如果在这里设置了系统提示词，则会覆盖chatClient的默认系统提示词
                .user("你好") //这里也用用模板提示词
                .call()
                .content();
        System.out.println(content);
    }
}
