import java.util.Arrays;

public class MinMax {

    public static void minMax(int[] array) {
        int[] sorted = array;
        Arrays.sort(sorted);
        System.out.println(sorted[0]);
        System.out.println(sorted[sorted.length - 1]);
    }

    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("ERROR: Keine Argumente übergeben!");
            return;
        }

        /*
        for (String strgs: args) {
            System.out.print(strgs + ",");
        }
        System.out.println("");
        */

        int[] arguments = new int[args.length];
        int i = 0;

        for (String eingaben: args) {
            int conversion = Integer.parseInt(eingaben);
            arguments[i] = conversion;
            i++;
        }

        /*
        for (int arg: arguments) {
            System.out.print(arg + ", ");
        }
        */
        minMax(arguments);
    }
}
