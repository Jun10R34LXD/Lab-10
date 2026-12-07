/**
 * The Person class represents a person with a name.
 * 
 * @author Luis Castillo
 * @since 12/6/2026
 * @version v1.0
 */
public class Person
{

    public static final int CURRENT_YEAR = 2026;

    private String name;

    public Person()
    {
        name = "No name yet";
    }

    public Person(String name)
    {
        this.name = name;
    }

    public void setName(String name)
    {
        this.name = name;
    }

    public String getName()
    {
        return name;
    }

    @Override
    public String toString()
    {
        return "Name: " + name;
    }
}
