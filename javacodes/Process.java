package lab05;

//xavier Harris

//Declaration of Process class

public class Process {

//Declare name as string type attribute

private String name;

//Declare completionTime as double type attribute

private double completionTime;

//Default constructor

public Process()

{

    name = "none";

    completionTime = 0;

}

//Parameterized constructor

public Process(String name, double time)

{

    this.name = name;

    if(time >= 0)

      this.completionTime = time;

    else

      this.completionTime = 0;

}

//Accessor and Mutators

//gettter method of Name

public String getName() {

    return name;

}

//Setter method of Name

public void setName(String name) {

    this.name = name;

}

//getter method of completionTime

public double getCompletionTime() {

    return completionTime;

}

//setter method of completionTime

public void setCompletionTime(double completionTime) {

    if(completionTime >= 0)

      this.completionTime = completionTime;

    else

      this.completionTime = 0;

}

//Implementation of toString method

public String toString()

{

    return name + " [ Time: " + completionTime +"]";

}

}