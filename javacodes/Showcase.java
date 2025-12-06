//xavier harris
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Random;

public class Showcase {

private Prize prizes[];

public Showcase() {
// As per the requirement prize array size is 50
prizes = new Prize[50];
// read data from file
readDataFromFile();
}

public Prize[] select5RandomPrizes() {
int i;
Prize randomPrizes[] = new Prize[5];
Random rand = new Random();
for (int j = 0; j < 5; j++) {

Prize randomPrize;
while (true) {

i = rand.nextInt(50) % 50;
randomPrize = prizes[i];

boolean isExist = false;

// Loop to check to avoid duplicate gifts in the selected list
for (int k = 0; k < randomPrizes.length; k++) {
Prize prize = randomPrizes[k];
if (prize != null) {
if (randomPrize.getName().equalsIgnoreCase(
prize.getName())) {
isExist = true;
}

}
}

if (!isExist) {
break;
}
}
randomPrizes[j] = randomPrize;

}
return randomPrizes;
}

public void readDataFromFile() {

BufferedReader br = null;
int total = 0;

try {

String sCurrentLine;
br = new BufferedReader(new FileReader("prizeList.txt"));

while ((sCurrentLine = br.readLine()) != null) {

if (!sCurrentLine.trim().equals("")) {
String input[] = sCurrentLine.split("\\s+");

String prizeName = input[0] + " ";
for (int j = 1; j < input.length - 1; j++) {
prizeName = prizeName + input[j] + " ";
}
double prizeValue = Double.parseDouble(input[input.length - 1]);

prizes[total++] = new Prize(prizeName, prizeValue);

// If size reaches 50 do not read more data from file as per
// requirement
if (total == 50) {
break;
}
}
}

} catch (IOException e) {
e.printStackTrace();
} finally {
try {
if (br != null)
br.close();
} catch (IOException ex) {
ex.printStackTrace();
}
}

}

}