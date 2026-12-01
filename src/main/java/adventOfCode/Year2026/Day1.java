package adventOfCode.Year2026;

import util.FileUtil;
import util.TimeUtil;

import java.io.IOException;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Day1 {
    public static void main(String[] args) throws IOException, URISyntaxException {
        List<String> l = FileUtil.readfile(adventOfCode.Year2026.Day1.class);
        List<String> l2 = FileUtil.readfileExempel(adventOfCode.Year2026.Day1.class);
        TimeUtil.startTime();
        oneStar(l2);
        oneStar(l);
        TimeUtil.endTime();
        TimeUtil.startTime();
        twoStar(l2);
        twoStar(l);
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
        int[] ints = new int[1000];
        for (String s : l) {
            int id = Integer.parseInt(s);
            ints[id]++;
        }
        ArrayList<Ids> commonIds = new ArrayList<>();
        int index = 0;
        for (int anInt : ints) {
            if (anInt != 0) {
                commonIds.add(new Ids(index, anInt));
            }
            index++;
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
