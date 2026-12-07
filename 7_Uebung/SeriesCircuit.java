class SeriesCircuit implements Resistor {
    private final Resistor rcs1;
    private final Resistor rcs2;

    SeriesCircuit(Resistor r1, Resistor r2) {
        this.rcs1 = r1;
        this.rcs2 = r2;
    }

    public double resistance() {
        double calc1 = rcs1.resistance();
        double calc2 = rcs2.resistance();
        double scResistance = calc1 + calc2;
        return scResistance;
    }

    public int resistorCount() {
        return rcs1.resistorCount() + rcs2.resistorCount();
    }

    public static void main(String[] args) {
        if (args.length < 2) {
            System.out.println("ERROR: Zu wenige Argumente!");
            return;
        }

        Resistor r1 = new SingleResistor(Double.parseDouble(args[0]));
        Resistor r2 = new SingleResistor(Double.parseDouble(args[1]));
        Resistor sc = new SeriesCircuit(r1, r2);

        System.out.println(sc.resistance());
        System.out.println(sc.resistorCount());
    }
}