package com.spring.ollama.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.stereotype.Service;

@Service
public class ChatServiceImpl implements ChatService{


    private ChatClient chatClient;

    public ChatServiceImpl(ChatClient.Builder builder){
        this.chatClient=builder.build();
    }
    @Override
    public String chat(String query) {
//        String prompt="Tell meabout virat Kohli";
//
//        //call the LLM for response
//        String content=chatClient
//                .prompt()
//                .user(prompt)
//                .system("as expert in cricket.")
//                .call()
//                .content();


//        String prompt="tell me about virat kholi";

        Prompt prompt1=new Prompt(query);
        var content=chatClient
                .prompt(prompt1)
                .call()
                .chatResponse()
                .getResult()
                .getOutput()
                .getText();
//        System.out.println(content);

        return content;
    }
}
