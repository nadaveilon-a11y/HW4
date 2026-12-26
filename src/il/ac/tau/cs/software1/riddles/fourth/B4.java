package il.ac.tau.cs.software1.riddles.fourth;

import java.util.Iterator;

public class B4 implements Iterator<String> {

    private int ind = 0;
    private int k;
    private String[] strings;

    public B4(String[] strings, int k) {
        this.k = k;
        this.strings = strings;
    }

    @Override
    public boolean hasNext() {
        return ind < strings.length * k;
    }

    @Override
    public String next() {
        String s = strings[ind % strings.length];
        ind++;
        return s;
    }
	
}
