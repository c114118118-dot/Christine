
package mis.javafx;

public class Bill {

    private int units;

    public void setUnits(int u) {
        units = u;
    }

    public int getFee() {

        if (units <= 120) {
            return units * 2;
        }
        else if (units <= 330) {
            return 120 * 2 + (units - 120) * 3;
        }
        else {
            return 120 * 2 + 210 * 3 + (units - 330) * 4;
        }
    }
}

