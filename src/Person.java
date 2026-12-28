public class Person implements Payable, Comparable<Person>{
    private int id;
    private String name;
    private String surname;
    private static int ID_GEN = 1;

    public Person(){
        id = ID_GEN++;
    }

    public Person(String name, String surname){
        this();
        this.name = name;
        this.surname = surname;
    }

    @Override
    public int compareTo(Person other) {
        return Double.compare(this.getPaymentAmount(), other.getPaymentAmount());
    }

    @Override
    public double getPaymentAmount() {
        return 0;
    }

    @Override
    public String toString(){
        return id + ". " + name + " " + surname;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getPosition(){
        return "Person";
    }


}
