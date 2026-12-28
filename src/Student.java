public class Student extends Person{
    private double gpa;

    public Student(){
        super();
    }
    public Student(String name, String surname, double gpa) {
        super(name, surname);
        setGpa(gpa);
    }

    private static final double STIPEND = 36660.00;

    @Override
    public double getPaymentAmount() {
        return gpa > 2.67 ? STIPEND : 0.0;
    }

    @Override
    public int compareTo(Person other) {
        return Double.compare(this.getPaymentAmount(), other.getPaymentAmount());
    }

    @Override
    public String toString() {
        return "Student: " + super.toString();
    }

    @Override
    public String getPosition(){
        return "Student";
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        if (gpa >= 0.0 && gpa <= 4.0) {
            this.gpa = gpa;
        }
    }


}
