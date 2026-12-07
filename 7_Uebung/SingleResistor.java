class SingleResistor implements Resistor {
    private final double value;

    SingleResistor(double value) {
        this.value = value;
    }

    public double resistance() {
        return this.value;
    }

    public int resistorCount() {
        return 1;
    }
    public static void main(String[] args) {
        if (args.length < 1) {
            System.out.println("ERROR: Zu wenige oder zu viele Argumente.");
            return;
        }

        Resistor Widerstand = new SingleResistor(Double.parseDouble(args[0]));
        System.out.println("Der Widerstand hat " + Widerstand.resistance()+ " Ohm.");
    }
}