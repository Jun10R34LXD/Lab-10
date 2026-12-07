
/**
 * Adjunct class is a class for an Employee who is paid by the hour.
 * 
 * @author Luis Castillo
 * @since 12/6/2026
 * @version v1.0
 */
public class Adjunct extends Employee
{
    private double hours;
    private double hrRate;

    /**
     * Default constructor. Uses the Employee defaults with 0 hours and a 0 hourly rate.
     */
    public Adjunct()
    {
        super();
        hours = 0.0;
        hrRate = 0.0;
    }

    public Adjunct(String name, int hireYear, String idNum, double hours, double hrRate)
    {
        super(name, hireYear, idNum);
        this.hours = hours;
        this.hrRate = hrRate;
    }

    public void setHours(double hours)
    {
        this.hours = hours;
    }

    public double getHours()
    {
        return hours;
    }

    public void setHrRate(double hrRate)
    {
        this.hrRate = hrRate;
    }

    public double getHrRate()
    {
        return hrRate;
    }

    public double getSalary()
    {
        return hours * hrRate;
    }

    @Override
    public String toString()
    {
        return super.toString()
            + "\nHours: " + hours
            + ", Hourly Rate: " + String.format("%.2f", hrRate)
            + ", Salary: " + String.format("$%,.2f", getSalary());
    }
}
