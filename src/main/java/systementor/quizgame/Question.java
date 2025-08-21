package systementor.quizgame;

public class Question {
    int id;
    String text;
    boolean correct;


    public Question(int id, String text, boolean correct) {
        this.id = id;
        this.text = text;
        this.correct = correct;
    }
}
