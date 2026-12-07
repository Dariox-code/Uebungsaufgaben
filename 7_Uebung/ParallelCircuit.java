class ParallelCircuit implements Resistor {
    private final Resistor rpc1;
    private final Resistor rpc2;

    ParallelCircuit(Resistor r1, Resistor r2) {
        this.rpc1 = r1;
        this.rpc2 = r2;
    }

    public double resistance() {
        double calc1 = rpc1.resistance();
        double calc2 = rpc2.resistance();
        return (calc1 * calc2) / (calc1 + calc2);
    }

    public int resistorCount() {
        return rpc1.resistorCount() + rpc2.resistorCount();
    }

    public static void main(String[] args) {
        if (args.length < 2) {
            System.out.println("ERROR: Zu wenige argumente!");
            return;
        }

        Resistor r1 = new SingleResistor(Double.parseDouble(args[0]));
        Resistor r2 = new SingleResistor(Double.parseDouble(args[1]));
        Resistor pc = new ParallelCircuit(r1, r2);

        System.out.println(pc.resistance());
        System.out.println(pc.resistorCount());
    }
}