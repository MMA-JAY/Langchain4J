package prj.com.controller;

import dev.langchain4j.model.chat.ChatLanguageModel;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * ClassName: ChatController
 * Package: prj.com.controller
 * Description:
 *
 * @Author PRJ
 * @Create 2026/3/22 22:26
 * @Version 1.0
 */

@RestController
@RequestMapping("/chat")
public class ChatController {

    @Resource
    private ChatLanguageModel chatLanguageModel;

    @PostMapping("/hello")
    public String chat(){
        return chatLanguageModel.generate("hello");
    }
}
