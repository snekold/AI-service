package ru.kilka.aiservice.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import ru.kilka.aiservice.db.GameHistory;
import ru.kilka.aiservice.service.AiService;

@Controller
public class WordController {
    @Autowired
    private GameHistory gameHistory;
    @Autowired
    private AiService aiService;


    @GetMapping("/")
    public String index(Model model){

        model.addAttribute("OldWord",gameHistory.getOldWord());
        return "index";
    }

    @PostMapping("/post")
    public String processAnswer(@RequestParam("newWord") String newWord, Model model) {
        System.out.println(aiService.sendRequest(gameHistory.getOldWord(), newWord));


        gameHistory.setOldWord(newWord);
        model.addAttribute("OldWord",gameHistory.getOldWord());
        return "index"; // возвращает шаблон result.html
    }
}
