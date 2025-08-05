// Address.java
public class Address {
    private String city;
    private String state;
    private String pin;

    // Constructor
    public Address(String city, String state, String pin) {
        this.city = city;
        this.state = state;
        this.pin = pin;
    }

    // Getters and Setters
    public String getCity() {
        return city;
    }
    public void setCity(String city) {
        this.city = city;
    }

    public String getState() {
        return state;
    }
    public void setState(String state) {
        this.state = state;
    }

    public String getPin() {
        return pin;
    }
    public void setPin(String pin) {
        this.pin = pin;
    }

    @Override
    public String toString() {
        return city + ", " + state + " - " + pin;
    }
}
