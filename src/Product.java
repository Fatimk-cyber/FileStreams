import java.util.Objects;

public class Product
{
    private String name;
    private String description;
    private String ID;
    private double cost;

    public Product(String name, String description, String ID, double cost)
    {
        this.name = name;
        this.description = description;
        this.ID = ID;
        this.cost = cost;
    }

    public String getName()
    {
        return name;
    }

    public void setName(String name)
    {
        this.name = name;
    }

    public String getDescription()
    {
        return description;
    }

    public void setDescription(String description)
    {
        this.description = description;
    }

    public String getID()
    {
        return ID;
    }

    public double getCost()
    {
        return cost;
    }

    public void setCost(double cost)
    {
        this.cost = cost;
    }

    @Override
    public String toString()
    {
        return "Product{" +
                "name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", ID='" + ID + '\'' +
                ", cost=" + cost +
                '}';
    }

    @Override
    public boolean equals(Object o)
    {
        if (this == o)
        {
            return true;
        }

        if (!(o instanceof Product))
        {
            return false;
        }

        Product product = (Product) o;

        return Objects.equals(ID, product.ID);
    }

    @Override
    public int hashCode()
    {
        return Objects.hash(ID);
    }

    public String toCSV()
    {
        return name + "," +
                description + "," +
                ID + "," +
                cost;
    }

    public String toJSON()
    {
        return "{\"name\":\"" + name +
                "\",\"description\":\"" + description +
                "\",\"ID\":\"" + ID +
                "\",\"cost\":" + cost + "}";
    }

    public String toXML()
    {
        return "<Product>" +
                "<name>" + name + "</name>" +
                "<description>" + description + "</description>" +
                "<ID>" + ID + "</ID>" +
                "<cost>" + cost + "</cost>" +
                "</Product>";
    }

    // Fixed field lengths for RandomAccessFile
    public static final int NAME_LENGTH = 35;
    public static final int DESCRIPTION_LENGTH = 75;
    public static final int ID_LENGTH = 6;

    // Pad a String with spaces to a fixed length
    private String padString(String value, int length) {
        if (value == null) {
            value = "";
        }

        if (value.length() > length) {
            return value.substring(0, length);
        }

        return String.format("%-" + length + "s", value);
    }

    // Return the fixed-length name
    public String getFormattedName() {
        return padString(name, NAME_LENGTH);
    }

    // Return the fixed-length description
    public String getFormattedDescription() {
        return padString(description, DESCRIPTION_LENGTH);
    }

    // Return the fixed-length ID
    public String getFormattedID() {
        return padString(ID, ID_LENGTH);
    }
}