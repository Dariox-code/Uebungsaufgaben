class Rectangle {
    private int width;
    private int height;

    Rectangle() {
        this.width = 0;
        this.height = 0;
    }

    Rectangle(int width, int height) {
        this.width = width;
        this.height = height;
    }

    int area() {
        return (this.width * this.height);
    }

    int perimeter() {
       return (2 * this.width + 2 * this.height); 
    }

    boolean isSquare() {
        if (this.width == this.height){
            return true;
        } else {
            return false;
        }
    }

    @Override
    public String toString() {
        String ausgabe = "";
        for (int i = 1; i <= this.height; i++) {
            for (int j = 1; j <= this.width; j++) {
                if (j < this.width) {
                    ausgabe += "* ";
                } else {
                    ausgabe += "*";
                }
            }
            if (i < this.height) {
                ausgabe += "\n";
            }
        }
        ausgabe += "\n";
        return ausgabe;
    }


    static void main(String[] args) {
        if (args.length < 2) {
            System.out.println("ERROR: Zu wenige Argumente.");
            return;
        }

        int width = Integer.parseInt(args[0]);
        int height = Integer.parseInt(args[1]);

        Rectangle Rechteck = new Rectangle(width, height);
        System.out.println(Rechteck.area());
        System.out.println(Rechteck.perimeter());
        System.out.println(Rechteck.isSquare());
        System.out.print(Rechteck);
    }
}