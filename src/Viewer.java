public class Viewer extends Person {
    private int age;

    public Viewer(int id, String name, int age) {
        super(id, name);
        this.age = age;
    }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public void showInfo() {
        System.out.println(this);
    }

    @Override
    public String getRole() {
        return "Viewer";
    }

    @Override
    public String toString() {
        return "Viewer{id=" + id + ", name='" + name + "', age=" + age + "}";
    }
}
