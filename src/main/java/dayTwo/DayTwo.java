package dayTwo;

import UtilityClasses.Util;

import java.util.List;

public class DayTwo {

    public static void main(String[] args) {
        List<String> testValues = Util.readFile("src/main/java/dayTwo/DayTwoTest.csv", ",");
        List<String> values = Util.readFile("src/main/java/dayTwo/DayTwo.csv", ",");

        long partOneTest = partOne(testValues);

//        if (partOneTest == 1227775554) {
//            System.out.println("Part one: " + partOne(values));
//        } else {
//            System.out.println("Test failed");
//        }

        long partTwoTest = partTwo(testValues);

        if (partTwoTest == 4174379265L) {
            System.out.println("Part one: " + partTwo(values));
        } else {
            System.out.println("Test failed");
            System.out.println(partTwoTest);
        }


    }

    private static long partOne(List<String> values) {
        long totalInvalidId = 0;

        for (String value : values) {
            String[] arr = value.split("-");
            long starting = Long.parseLong(arr[0].trim());
            long finish = Long.parseLong(arr[1].trim());

            for (long i = starting; i <= finish; i++) {
                String s = String.valueOf(i);

                if (s.length() % 2 == 0 &&
                        s.substring(0, s.length() / 2).equals(s.substring(s.length() / 2))) {
                    totalInvalidId += i;
                }

            }
        }

        return totalInvalidId;
    }

    private static long partTwo(List<String> values) {
        long totalInvalidId = 0;


        for (String value : values) {
            String[] arr = value.split("-");
            long starting = Long.parseLong(arr[0].trim());
            long finish = Long.parseLong(arr[1].trim());
            for (long i = starting; i <= finish; i++) {
                String s = String.valueOf(i);

                for (int j = 2; j <= s.length(); j++) {

                    if (i == 111) {
                        System.out.println("something");
                    }

                    if (s.length() % j == 0) {
                        String substring = s.substring(0, s.length() / j);

                        String rest = s.substring(s.length() / j);

                        if (substring.equals(rest)) {
                            totalInvalidId += i;
                            break;
                        } else {
                           String r =  rest.replaceAll(substring, "");
                            if (r.isEmpty()) {
                                totalInvalidId+=i;
                                break;
                            }
                        }
                    }
                }
            }

        }

        return totalInvalidId;
    }

}
