package il.ac.tau.cs.software1.riddles.fourth;
import java.util.Iterator;
import java.util.NoSuchElementException;;

public class B4 implements Iterator<String> {
	private String[] strings;
    private int k;
    private int index;
    private int repetitions;

    public B4(String[] strings, int k) {
        this.strings = strings;
        this.k = k;
        this.index = 0;
        this.repetitions = 0;
    }

    @Override
    public boolean hasNext() {
        return repetitions < k && index < strings.length;
    }

    @Override
    public String next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }

        String result = strings[index];
        index++;

        if (index == strings.length) {
            index = 0;
            repetitions++;
        }
        return result;
    }
}
