public final class Person {
    private String surname;
    private String name;
    private int age;

    public Person(String surname, String name, int age) {
        this.surname = surname;
        this.name = name;
        this.age = age;
    }

    
    public boolean equals(Object o) {
        if (this == o) return true; 
        if (o == null || o.getClass() != this.getClass()) return false;

        Person person = (Person) o;
        if (this.age != person.age) return false;

     
        if (this.surname == null) {
            if (person.surname != null) return false;
        } else if (!this.surname.equals(person.surname)) return false;

        if (this.name == null) {
            if (person.name != null) return false;
        } else if (!this.name.equals(person.name)) return false;

        return true;
    }

   
    public int hashCode() {
        int result = 17;
        result = 31 * result + (surname == null ? 0 : surname.hashCode());
        result = 31 * result + (name == null ? 0 : name.hashCode());
        result = 31 * result + age;
        return result;
    }

    public String toString() {
        return surname + " " + name + ", " + age;
    }
}
