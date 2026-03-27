package lt1;

public class Lecturer extends Staff {
    private int teachingHours;

    public Lecturer(int id, String name, int baseSalary, int teachingHours) {
        super(id, name, baseSalary);
        this.teachingHours = teachingHours;
    }

    public int getTeachingHours() {
        return teachingHours;
        public void setTeachHours ( int teachingHours){
            this.teachingHours = teachingHours;
        }
        @Override
        public double calculateTotalSalary () {
            return baseSalary + (teachingHours * 200000);
        }
        @Override
        public String toString () {
            return super.toString() + "| giừo dạy:" + teachingHours + "|tổng lương: " + calculateTotalSalary() + " vnđ (giảng viên)";
        }
    }
}