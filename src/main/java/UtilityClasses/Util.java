package UtilityClasses;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Util {

    public static List<String> readFile(String path) {
        ArrayList<String> result = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            while (br.ready()) {
                result.add(br.readLine());
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return result;
    }


    public static List<String> readFile(String path, String seperationCharacter) {
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line = br.readLine();
            return Arrays.stream(line.split(seperationCharacter)).toList();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static int findPosInList(List<Integer> splittedValues, int max) {
        for (int i = 0; i < splittedValues.size(); i++) {
            if (max == splittedValues.get(i)) {
                return i;
            }
        }
        return -1;
    }

}
