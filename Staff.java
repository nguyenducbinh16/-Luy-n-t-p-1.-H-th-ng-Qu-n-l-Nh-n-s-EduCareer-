package lt1;

public abstract class Staff implements  ICapability{
    protected int id;
    protected String name;
    protected double baseSalary;

    public Staff(int id, String name, double baseSalary) {
        this.id = id;
        this.name = name;
        this.baseSalary = baseSalary;
    }
    public abstract double calculateSalary();

    public int getId() {return id;}
    public String getName() {return name;}
    public double getBaseSalary() {return baseSalary;}

    public void setName(String name) {this.name = name;}
    public void setBaseSalary(double baseSalary) {this.baseSalary = baseSalary;}

    @Override
    public void checkPerformance() {
        System.out.println("đang kiểm tra hiệu suất của nhân viên"+name);
    }
    @Override
    public String toString() {
        return  "id: "+id +" | name: "+name +" | baseSalary: "+baseSalary;

    }
}
