package StudentResultAnalyzer;

import java.util.ArrayList;
import java.util.SequencedCollection;

public class Analyzer {
    public static void main(String[] args) {
        SequencedCollection<Integer> markList = new ArrayList<>();
        markList.add(23);
        markList.add(43);
        markList.add(22);
        markList.add(21);
        markList.add(44);
        markList.add(28);
        markList.add(45);
        markList.add(43);

        var sortedMarks = markList.stream().sorted().toList();

        System.out.println("Topper mark: "+sortedMarks.getLast());
        System.out.println("Lowest mark: "+sortedMarks.getFirst());
        System.out.println("Reversed list: " + sortedMarks.reversed());
    }
}
