package systementor.quizgame.jsondemo;

import com.fasterxml.jackson.databind.ObjectMapper;

class Person {
    public int age;
    public String name;

    public Person() {
    }

    public Person(int age, String name) {
        this.age = age;
        this.name = name;
    }

    @Override
    public String toString() {
        return "Person{name='" + name + "', age=" + age + "}";
    }


    public static void main(String[] args)  {

        ObjectMapper mapper = new ObjectMapper();
        Person person = new Person(31, "Yahya");

        try {
            String json = mapper.writeValueAsString(person);
            System.out.printf("json: %s\n", json);
            String jsonInput = "{\"name\":\"Yahya\",\"age\":31}";

            Person newPerson = mapper.readValue(jsonInput, Person.class);
            System.out.println("till object " + newPerson);
        }
        catch(Exception e) {
            e.printStackTrace();
        }
    }

}
