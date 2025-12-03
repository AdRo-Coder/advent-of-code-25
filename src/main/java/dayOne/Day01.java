package dayOne;

import UtilityClasses.Util;

import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static java.lang.Integer.valueOf;


public class Day01 {

    public static void main(String[] args) {
        List<String> lines = Util.readFile("src/main/java/dayOne/DayOne.csv");
        int dial = 50;
        int counter = 0;

        for (String s : lines) {
            if (s.isBlank()) {
                continue;
            }

            String direction = s.substring(0, 1);

            int number = 0;

//            Matcher matcher = Pattern.compile("\\d+").matcher(s);
//            matcher.find();
//            number  = valueOf(matcher.group());

            try {
                number = valueOf(s.substring(1));
            } catch (NumberFormatException e) {
                number = valueOf(s.substring(2));
            }

            boolean left = direction.equals("L");

            while (number > 0) {
                if (left) {
                    dial--;
                } else {
                    dial++;
                }

                if (Math.abs(dial) == 100) {
                    dial = 0;
                }

                if (dial == 0){
                    counter++;
                }
                number--;
            }

        }
        System.out.println(counter);

    }


}
