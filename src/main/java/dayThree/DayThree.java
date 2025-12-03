package dayThree;

import UtilityClasses.Util;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.NoSuchElementException;

public class DayThree {

    public static void main(String[] args) {

        List<String> testLines = Util.readFile("src/main/java/dayThree/DayThreeTest.csv");
        List<String> lines = Util.readFile("src/main/java/dayThree/DayThree.csv");

        int testResultPartOne = partOne(testLines);
        if (testResultPartOne == 357) {
            System.out.println(partOne(lines));
        } else {
            System.err.println("Not correct! " + testResultPartOne);
        }

        long testResultPartTwo = partTwo(testLines);
        if (testResultPartTwo == 987654321111L) {
            System.out.println("169848882748491 to low!");
            System.out.println(partTwo(lines));
        } else {
            System.err.println("Not correct! " + testResultPartTwo);
        }

    }

    static int partOne(List<String> lines) {
        int totalVoltage = 0;

        for (String line : lines) {
            List<Integer> splittedValues = Arrays.stream(Arrays.stream(line.split("")).mapToInt(Integer::valueOf).toArray()).boxed().toList();

            int max = splittedValues.stream().mapToInt(v -> v).max().getAsInt();

            boolean isMaxLast = false;

            int posOfMax = 0;

            for (int i = 0; i < splittedValues.size(); i++) {
                if (max == splittedValues.get(i) && i == splittedValues.size() - 1) {
                    isMaxLast = true;
                } else if (max == splittedValues.get(i)) {
                    posOfMax = i;
                    break;
                }
            }

            String totalAsString;

            if (isMaxLast) {
                splittedValues = splittedValues.stream().filter(v -> v != max).toList();
                int secondLargest = splittedValues.stream().mapToInt(v -> v).max().getAsInt();
                totalAsString = secondLargest + "" + max;
            } else {
                List<Integer> copy = new ArrayList<>(splittedValues);
                copy.subList(0, posOfMax + 1).clear();
                int secondLargest = copy.stream().mapToInt(v -> v).max().getAsInt();
                totalAsString = max + "" + secondLargest;
            }
            totalVoltage += Integer.parseInt(totalAsString);
        }

        return totalVoltage;
    }

    static long partTwo(List<String> lines) {

        long totalVoltage = 0L;

        for (int y = 0; y < lines.size(); y++) {
            String line = lines.get(y);
            System.out.println(y);
            System.out.println(line);
            List<Integer> splittedValues = new ArrayList<>(Arrays.stream(Arrays.stream(line.split("")).mapToInt(Integer::valueOf).toArray()).boxed().toList());

            int maxNumber = 9;

            List<Integer> copyOfSplitted = new ArrayList<>(splittedValues);

            for (int i = 0; i < splittedValues.size(); i++) {
                if (splittedValues.get(i) == maxNumber) {
                    copyOfSplitted.subList(0, i).clear();
                    if (copyOfSplitted.size() > 12) {
                        break;
                    } else {
                        copyOfSplitted = new ArrayList<>(splittedValues);
                    }
                }

                if (i == splittedValues.size() - 1) {
                    i = -1;
                    maxNumber--;
                }
            }


            String s = String.valueOf(copyOfSplitted.getFirst());
            copyOfSplitted.removeFirst();
//            totalVoltage += Long.parseLong(getListAsString(copyOfSplitted));
            long v = Long.parseLong(handleList(copyOfSplitted, 9, s));
            totalVoltage += v;

//            while (copyOfSplitted.size() != 12) {
//                try {
//                    int min = copyOfSplitted.stream().mapToInt(v -> v).min().getAsInt();
//                    removeIntValueFromList(copyOfSplitted, min);
//                } catch (NoSuchElementException e) {
//                    System.err.println(e);
//                }
//            }
//            totalVoltage += Long.parseLong(getListAsString(copyOfSplitted));

        }

        return totalVoltage;
    }


    static String handleList(List<Integer> value, int maxValue, String voltage) {

        if (value.size() + voltage.length() == 12) {
            return voltage + getListAsString(value);
        }

        List<Integer> copyList = new ArrayList<>(value);
        int pos = Util.findPosInList(value, maxValue);

        while (pos == -1) {
            maxValue--;
            pos = Util.findPosInList(value, maxValue);
        }

        copyList.subList(0, pos).clear();


        if (voltage.length() + copyList.size() == 12) {
            return voltage + getListAsString(copyList);
        } else if (copyList.size() >= 12 || copyList.getFirst() == maxValue) {
            voltage += String.valueOf(copyList.getFirst());
            if (voltage.length() == 12) {
                return voltage;
            }
            copyList.removeFirst();
            return handleList(copyList, 9, voltage);
        } else {
            if (maxValue == 0) {
                maxValue++;
                removeIntValueFromList(copyList, maxValue);
                maxValue = 9;
            } else {
            copyList = new ArrayList<>(value);
            }
            return handleList(copyList, maxValue, voltage);
        }
    }

    static long partTwo2(List<String> lines) {
        long totalVoltage = 0L;
        for (String line : lines) {

            boolean foundTotalVoltage = false;
            List<Integer> splittedValues = new ArrayList<>(Arrays.stream(Arrays.stream(line.split("")).mapToInt(Integer::valueOf).toArray()).boxed().toList());

            while (!foundTotalVoltage) {

                int max;
                try {
                    max = splittedValues.stream().mapToInt(v -> v).max().getAsInt();
                } catch (NoSuchElementException e) {
                    System.out.println(e);
                    throw new RuntimeException();
                }

                int posOfMax = Util.findPosInList(splittedValues, max);

                if (splittedValues.size() - posOfMax >= 12) {
                    splittedValues.subList(0, posOfMax).clear();
                    totalVoltage += calculateHighestVoltage(splittedValues);
                    foundTotalVoltage = true;
                } else if (splittedValues.size() == 12) {
                    totalVoltage += Long.parseLong(getListAsString(splittedValues));
                    foundTotalVoltage = true;
                } else {
                    int min = splittedValues.stream().mapToInt(v -> v).min().getAsInt();
                    removeIntValueFromList(splittedValues, min);
                }

            }
        }
        return totalVoltage;
    }

    private static long calculateHighestVoltage(List<Integer> splittedValues) {

        List<Integer> copyList = new ArrayList<>(splittedValues);

        while (copyList.size() != 12) {
            int min = copyList.stream().mapToInt(v -> v).min().getAsInt();
            removeIntValueFromList(copyList, min);
        }

        return Long.parseLong(getListAsString(copyList));
    }

    private static String getListAsString(List<Integer> copyList) {
        StringBuilder valueAsString = new StringBuilder();
        for (Integer i : copyList) {
            valueAsString.append(i);
        }
        return valueAsString.toString();
    }


    private static void removeIntValueFromList(List<Integer> copyList, int value) {
        for (int i = 0; i < copyList.size(); i++) {
            if (value == copyList.get(i)) {
                copyList.remove(i);
                break;
            }
        }
    }


}
