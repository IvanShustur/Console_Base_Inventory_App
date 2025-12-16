package entities;

public class Supplier {
    private String name;
    private int id;
    private String location;

    public Supplier(String name, int id, String location) {
        this.name = name;
        this.id = id;
        this.location = location;
    }

    public Supplier() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    @Override
    public String toString() {
        return "Supplier{" +
                "name='" + name + '\'' +
                ", id=" + id +
                ", location='" + location + '\'' +
                '}';
    }
}

