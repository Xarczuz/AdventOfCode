package adventOfCode.Year2026;

import util.FileUtil;
import util.TimeUtil;

import java.io.IOException;
import java.net.URISyntaxException;
import java.util.*;

public class Day1 {
    public static void main(String[] args) throws IOException, URISyntaxException {
        List<String> l = FileUtil.readfile(adventOfCode.Year2026.Day1.class);
        List<String> l2 = FileUtil.readfileExempel(adventOfCode.Year2026.Day1.class);
        TimeUtil.startTime();
        oneStar(l);
        oneStar(l2);
        TimeUtil.endTime();
        TimeUtil.startTime();
        twoStar(l);
        twoStar(l2);
        TimeUtil.endTime();
    }

    private static void twoStar(List<String> l2) {
        ArrayList<Ids> commonIds = getCommonIds(l2);
        long result = commonIds.get(0).id * commonIds.get(1).id * commonIds.get(2).id;
        System.out.println("result:" + result);
    }

    private static void oneStar(List<String> l) {
        ArrayList<Ids> commonIds = getCommonIds(l);
        List<Ids> reversed = commonIds.reversed();
        long result = reversed.get(0).id * reversed.get(1).id * reversed.get(2).id;
        System.out.println("result:" + result);
    }

    private static ArrayList<Ids> getCommonIds(List<String> l) {
        LinkedHashMap<String, Integer> stringIntegerHashMap = new LinkedHashMap<>();

        for (String s : l) {
            if (stringIntegerHashMap.containsKey(s)) {
                stringIntegerHashMap.compute(s, (k, i) -> i + 1);
            } else {
                stringIntegerHashMap.put(s, 1);
            }
        }
        ArrayList<Ids> commonIds = new ArrayList<>();
        for (Map.Entry<String, Integer> stringIntegerEntry : stringIntegerHashMap.entrySet()) {
            commonIds.add(new Ids(Long.parseLong(stringIntegerEntry.getKey()), stringIntegerEntry.getValue()));
        }
        commonIds.sort(Comparator.comparingLong(o -> o.amount));
        return commonIds;
    }

    private static class Ids {
        long id;
        long amount;

        public Ids(long id, long amount) {
            this.id = id;
            this.amount = amount;
        }

        @Override
        public String toString() {
            return "Ids{" +
                    "id=" + id +
                    ", amount=" + amount +
                    '}';
        }
    }
}
