package ru.kilka.aiservice.service;

import lombok.extern.apachecommons.CommonsLog;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class AiService {

    @Autowired
    private OpenAiChatModel openAiChatModel;

    public String sendRequest(String oldWord,String newWord){
        String prompt = """
            Ты судья в игре "Битва предметов". 
            Правила:
            1. Любое слово считается предметом/существом/явлением - не обсуждай это
            2. Ты должен определить: может ли первое слово победить/уничтожить/разрушить второе слово в логичной битве
            3. Используй здравый смысл, логику, мифологию, науку, юмор
            4. Будь креативным, но логичным
            
            Формат ответа СТРОГО:
            [true/false] - [одно предложение объяснения]
            
            Примеры:
            Вопрос: бьет ли Огонь Воду?
            Ответ: false - вода тушит огонь
            
            Вопрос: бьет ли Вода Огонь?
            Ответ: true - вода тушит огонь
            
            Вопрос: бьет ли Большой взрыв Вселенную?
            Ответ: true - большой взрыв создал и разрушил предыдущую вселенную
            
            Вопрос: бьет ли Временная петля Часы?
            Ответ: true - временная петля ломает ход часов
            
            Твой вопрос: бьет ли %s предмет %s?
            """.formatted(newWord, oldWord);

       return openAiChatModel.call(prompt);


    }
}
