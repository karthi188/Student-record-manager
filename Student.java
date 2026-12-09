public class Student {
    private int id;
    private String name;
    private String department;
    private double cgpa;

    public Student(int id, String name, String department, double cgpa) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.cgpa = cgpa;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getDepartment() { return department; }
    public double getCgpa() { return cgpa; }

    public void setName(String name) { this.name = name; }
    public void setDepartment(String department) { this.department = department; }
    public void setCgpa(double cgpa) { this.cgpa = cgpa; }

    // Convert to a line for saving in the file
    public String toCsv() {
        return id + "," + name + "," + department + "," + cgpa;
    }

    // Build a Student from a saved line
    public static Student fromCsv(String line) {
        String[] p = line.split(",");
        return new Student(Integer.parseInt(p[0].trim()), p[1].trim(), p[2].trim(), Double.parseDouble(p[3].trim()));
    }

    @Override
    public String toString() {
        return String.format("ID: %-4d | Name: %-15s | Dept: %-6s | CGPA: %.2f", id, name, department, cgpa);
    }
}
