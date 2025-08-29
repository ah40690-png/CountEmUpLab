package org.example;

public class Counter {
    private int count;     
    private int overflows; 

    public Counter() {
        count = 0;
        overflows = 0;
    }

    public void tens() {
        add(1000);
    }

    public void ones() {
        add(100);
    }

    public void tenths() {
        add(10);
    }

    public void hundreths() {
        add(1);
    }

    private void add(int value) {
        count = count + value;
        if (count > 9999) {
            count = count - 10000;
            overflows = overflows + 1;
        }
    }

    public String total() {
        int dollars = count / 100;
        int cents = count % 100;
        return String.format("$%d.%02d", dollars, cents);
    }

    public int overflows() {
        return overflows;
    }

    public void clear() {
        count = 0;
        overflows = 0;
    }
}