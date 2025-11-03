import java.util.Arrays;

public class Farm extends Animal{
    private String address;
    private Cow[] cow;
    private Horse[] horses;
    private Sheep[] sheep;
    private String ownerName;

    public Farm() {
    }

    public Farm(String address, Cow[] cow, Horse[] horses, Sheep[] sheep, String ownerName) {
        this.address = address;
        this.cow = cow;
        this.horses = horses;
        this.sheep = sheep;
        this.ownerName = ownerName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public Cow[] getCow() {
        return cow;
    }

    public void setCow(Cow[] cow) {
        this.cow = cow;
    }

    public Sheep[] getSheep() {
        return sheep;
    }

    public void setSheep(Sheep[] sheep) {
        this.sheep = sheep;
    }

    public Horse[] getHorses() {
        return horses;
    }

    public void setHorses(Horse[] horses) {
        this.horses = horses;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    @Override
    public String toString() {
        return "Farm" +
                "\naddress='" + address +
                "\nownerName='" + ownerName ;
    }
}
