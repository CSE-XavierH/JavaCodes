//xavier harris
import java.util.Scanner;

public class ShowcaseGame {

public static void main(String[] args) {

Scanner sc = new Scanner(System.in);
// Create Showcase object
Showcase showcase = new Showcase();

while (true) {

System.out.println("Welcome to the showcase show down! \nYour 5 prizes are: ");
System.out.println("---------------------------------------------------------");

Prize[] randomPrizes = showcase.select5RandomPrizes();
double sumPrizeValue=0;

for (int i = 0; i < randomPrizes.length; i++) {
System.out.println(randomPrizes[i].getName());
sumPrizeValue =sumPrizeValue+ randomPrizes[i].getPrize();
}

System.out.println("\n \nYou must guess the total cost of all without going over\nEnter your guess ");
int userGuessValue = sc.nextInt();

if ( Math.abs(sumPrizeValue-userGuessValue)<=1300) {
System.out.println("You guessed " + userGuessValue + " the actual price is "+ sumPrizeValue);
System.out.println("Your guess was under! You win! ");

} else {

System.out.println("You guessed " + userGuessValue + " the actual price is "+ sumPrizeValue);
System.out.println("I'm sorry but that guess was bad. You lose for being bad. ");
}

System.out.println("Would you like to play again? Enter 'no' to quit");
String sh = sc.next();

if (sh.equals("no")) {
System.out.println("Bye!");
break;
}
}
}

}