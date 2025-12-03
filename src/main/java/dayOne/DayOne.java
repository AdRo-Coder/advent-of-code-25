package dayOne;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class DayOne {


    public static void main(String[] args) {


        File myObj = new File("src/main/java/dayOne/DayOne.csv");

        try (Scanner myReader = new Scanner(myObj)) {

            int pointer = 50;
            int zeroCnt = 0;
            int changeCnt = 0;

            while (myReader.hasNextLine()) {
                String data = myReader.nextLine();

                int value = 0;

                try {
                    value = Integer.valueOf(data.substring(1));
                } catch (NumberFormatException e) {
                    value = Integer.valueOf(data.substring(2));
                }

                if (data.startsWith("R")) {
                    for (int i = 0; i < value; i++) {
                        pointer++;
                        if (pointer > 99) {
                            pointer = 0;
                            changeCnt++;
                        } else if (pointer == 0) {
                            zeroCnt++;
                        }
                    }
                } else {
                    for (int i = 0; i < value; i++) {
                        pointer--;
                        if (pointer < 0) {
                            pointer = 99;
                            changeCnt++;
                        } else if (pointer == 0) {
                            zeroCnt++;
                        }
                    }
                }


            }
            System.out.println("Final pointer: " + pointer);
            System.out.println("Final zero count: " + zeroCnt);
            System.out.println("Final change count: " + changeCnt);

        } catch (FileNotFoundException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }


    }

}

