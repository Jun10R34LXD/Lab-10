/**
 * FullTime class is a class for an Employee who is paid a fixed annual salary.
 *
 * @author Luis Castillo
 * @since 12/6/2026
 * @version v1.0
 */
public class FullTime extends Employee
{
    private double salary;

    public FullTime()
    {
        super();
        salary = 0.0;
    }

    public FullTime(String name, int hireYear, String idNum, double salary)
    {
        super(name, hireYear, idNum);
        this.salary = salary;
    }

    public void setSalary(double salary)
    {
        this.salary = salary;
    }

    public double getSalary()
    {
        return salary;
    }

    @Override
    public String toString()
    {
        return super.toString() + "\nSalary: " + String.format("$%,.2f", getSalary());
    }
}