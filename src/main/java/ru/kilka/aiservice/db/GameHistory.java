package ru.kilka.aiservice.db;


import lombok.Data;
import org.springframework.stereotype.Component;

@Component
@Data
public class GameHistory {

    private String oldWord = "Бумага";
    private String newWord;
    private int wordCount;



    public void incrementWordCount(){
        wordCount++;
    }


}
