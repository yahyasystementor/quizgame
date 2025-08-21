package systementor.quizgame;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestController
public class QuizController {


      public List<Question> questionBank = List.of(
            new Question(1, "Jorden är platt", false),
            new Question(2, "Ägg är fyrkantig", false),
            new Question(3, "jag har en macbook", false),
            new Question(4, "Koda utan chatgpt är kul", false),
            new Question(5, "Hundar är bäst!", true),
            new Question(6, "Cola zero är godare än vanlig cola.", true),
            new Question(7, "Backend2 kursen är 6 veckor", false),
            new Question(8, "Iphone är sämre än Android", false),
            new Question(9, "Bordet jag står vid vinglar", true),
            new Question(10,"Mac är bättre än Windows", true),
            new Question(11,"jag börjar få slut på frågor", true),
            new Question(12,"Jobbigaste biten var att hitta på frågorna..", true)
    );



    @GetMapping("/questions")
    public List<Map<String, Object>> questions() {
        List<Map<String, Object>> result = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            Question q = questionBank.get(i);
            Map<String, Object> map = Map.of(
                    "id", q.id,
                    "text", q.text
            );
            result.add(map);
        }
        return result;

    }


    @PostMapping("/answers")
    public Map<String,Object> answers(@RequestBody Map<Integer, Boolean> input) {
        int correct = 0;
        for (int i = 0; i < questionBank.size(); i++) {
            var q = questionBank.get(i);
            if (input.containsKey(q.id) && input.get(q.id) == q.correct) {
                correct++;
            }
        }
        int percent = 100 * correct / input.size();
        return Map.of("percent korrekt", percent + "%");
    }
}
