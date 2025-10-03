import com.google.gson.Gson;

public class Main {
    public static void main(String[] args) {
        Gson gson = new Gson();

        Person person1 = new Person("Логвиненко", "Анастасія", 19);
        String json = gson.toJson(person1);
        System.out.println("JSON: " + json);

        Person person2 = gson.fromJson(json, Person.class);
        System.out.println("Об’єкт з JSON: " + person2);

        System.out.println("Чи рівні об’єкти? " + person1.equals(person2));
    }
}
