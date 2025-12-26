public class Customer {
    int id;
    String name;
    String email;
    boolean active;

    public Customer(int id, String name, String email,boolean active) {
        this.active = active;
        this.email = email;
        this.name = name;
        this.id = id;
    }//setter
//getter
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public boolean isActive() {
        return active;
    }

    @Override
    public String toString() {
        return "Customer{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", active=" + active +
                '}';
    }
}
