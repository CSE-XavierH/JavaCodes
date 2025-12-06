//xavier harris
public class Prize {

private String name;
private double prize;
//Default constructor
public Prize() {

}

//Parameterized Constructor
public Prize(String name, double prize) {
this.name = name;
this.prize = prize;
}

public String getName() {
return name;
}
public void setName(String name) {
this.name = name;
}
public double getPrize() {
return prize;
}
public void setPrize(double prize) {
this.prize = prize;
}

}