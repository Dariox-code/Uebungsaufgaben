// Die Methoden für jede Kategorie erhält eine kurze Erklärung.
// Hinter @param steht, welche Parameter die Methode bekommt. Bei uns ist das immer „gewürfelte Augenzahlen, aufsteigend sortiert“.
// Hinter @return steht, wie der Rückgabewert berechnet werden soll.

static int count(int[] dice, int value) {
    int Counter = 0;
    for (int zahlen: dice) {
        if (zahlen == value) {
            Counter += 1;
        } else {
            continue;
        }
    }
    return Counter;
}

static int Same(int[] dice) {
    int SameNumbers = 0;
    for (int IndexDice = 0; IndexDice < dice.length; IndexDice++) {
        if (dice[IndexDice] == dice[0]) {
            SameNumbers++;
        } else {
            continue;
        }
    }
    return SameNumbers;
}

/**
 * Einser
 * @param dice gewürfelte Augenzahlen, aufsteigend sortiert
 * @return die Summe der Augenzahlen aller Würfel, die eine 1 zeigen
 */
static int aces(int[] dice) {
    return count(dice, 1);
}

/**
 * Zweier
 * Achtung: Multiplikation mit der Augenzahl nicht vergessen: 1 2 2 2 3 gibt 2×3=6 Punkte.
 * @param dice gewürfelte Augenzahlen, aufsteigend sortiert
 * @return die Summe der Augenzahlen aller Würfel, die eine 2 zeigen
 */
static int twos(int[] dice) {
    return count(dice, 2) * 2;
}

/**
 * Dreier
 * @param dice gewürfelte Augenzahlen, aufsteigend sortiert
 * @return die Summe der Augenzahlen aller Würfel, die eine 3 zeigen
 */
static int threes(int[] dice) {
    return count(dice, 3) * 3;
}

/**
 * Vierer
 * @param dice gewürfelte Augenzahlen, aufsteigend sortiert
 * @return die Summe der Augenzahlen aller Würfel, die eine 4 zeigen
 */
static int fours(int[] dice) {
    return count(dice, 4) * 4;
}

/**
 * Fünfer
 * @param dice gewürfelte Augenzahlen, aufsteigend sortiert
 * @return die Summe der Augenzahlen aller Würfel, die eine 5 zeigen
 */
static int fives(int[] dice) {
    return count(dice, 5) * 5;
}

/**
 * Sechser
 * @param dice gewürfelte Augenzahlen, aufsteigend sortiert
 * @return die Summe der Augenzahlen aller Würfel, die eine 6 zeigen
 */
static int sixes(int[] dice) {
    return count(dice, 6) * 6;
}

/**
 * Dreierpasch
 * Anmerkung: Jeder Viererpasch ist auch ein Dreierpasch.
 * @param dice gewürfelte Augenzahlen, aufsteigend sortiert
 * @return Summe aller Augenzahlen, wenn mind. 3 gleiche Zahlen vorhanden, ansonsten 0 Punkte
 */
static int threeOfAKind(int[] dice) {
    int Threes = Same(dice);
    int sum = 0;
    if(Threes >= 3) {
        for (int i = 0; i < dice.length; i++) {
            sum += dice[i];
        }
        return sum;
    } else {
        return 0;
    }
}

/**
 * Viererpasch
 * @param dice gewürfelte Augenzahlen, aufsteigend sortiert
 * @return Summe aller Augenzahlen, wenn mind. 4 gleiche Zahlen vorhanden, ansonsten 0 Punkte
 */
static int fourOfAKind(int[] dice) {
    int Fours = Same(dice);
    int sum = 0;
    if(Fours >= 4) {
        for (int i = 0; i < dice.length; i++) {
            sum += dice[i];
        }
        return sum;
    } else {
        return 0;
    }
}

/**
 * Full House
 * Anmerkung: Ein Kniffel zählt nicht als Full House.
 * @param dice gewürfelte Augenzahlen, aufsteigend sortiert
 * @return 25 Punkte bei drei gleichen und zwei gleichen Zahlen, ansonsten 0 Punkte
 */
static int fullHouse(int[] dice) {
    boolean Pair = false;
    boolean Threes = false;
    int CountF = 0;
    int CountS = 0;
    for (int i = 0; i < dice.length; i++) {
        if (dice[i] == dice[0]) {
            CountF++;
        } else if (dice[i] == dice[4]) {
            CountS++;
        }
    }
    if (CountF == 2 && CountS == 3) {
        Pair = true;
        Threes = true;
    } else if (CountF == 3 && CountS == 2) {
        Pair = true;
        Threes = true;
    }
    if (Pair && Threes) {
        return 25;
    } else {
        return 0;
    }
}

/**
 * Kleine Straße
 * Beispiel: Aus den Würfeln 1, 2, 2, 3, 4 lässt sich die kleine Straße 1, 2, 3, 4 bilden.
 * Gegenbsiepiel: Aus den Würfeln 1, 2, 4, 5, 6 und 1, 2, 2, 3, 5 lässt sich keine kleine Straße bauen.
 * @param dice gewürfelte Augenzahlen, aufsteigend sortiert
 * @return 30 Punkte, wenn vier (direkt) aufeinanderfolgenden Augenzahlen existieren (die fünfte Augenzahl ist beliebig), ansonsten 0 Punkte
 */
static int smallStraight(int[] dice) {
    boolean sStraight = false;
    int k = 0;
    for (int i = 0; i < dice.length - 1; i++) {
        if (dice[i] < dice[i + 1]) {
            k += 1;
        } else {
            continue;
        }
    }
    if (k >= 3) {
        sStraight = true;
    }
    if (sStraight) {
        return 30;
    } else {
        return 0;
    }
}

/**
 * Große Straße
 * @param dice gewürfelte Augenzahlen, aufsteigend sortiert
 * @return 40 Punkte bei fünf (direkt) aufeinanderfolgenden Augenzahlen, ansonsten 0 Punkte
 */
static int largeStraight(int[] dice) {
    boolean Straight = false;
    int k = 0;
    for (int i = 0; i < dice.length - 1; i++) {
        if (dice[i] < dice[i + 1]) {
            k += 1;
        } else {
            continue;
        }
    }
    if (k == 4) {
        Straight = true;
    }
    if (Straight) {
        return 40;
    } else {
        return 0;
    }
}

/**
 * Kniffel
 * @param dice gewürfelte Augenzahlen, aufsteigend sortiert
 * @return 50 Punkte bei fünf gleichen Zahlen, ansonsten 0 Punkte
 */
static int kniffel(int[] dice) {
    int SameNumbers = Same(dice);
    if (SameNumbers == 5) {
        return 50;
    } else {
        return 0;
    }
}

/**
 * Chance
 * @param dice gewürfelte Augenzahlen, aufsteigend sortiert
 * @return Summe aller Augenzahlen
 */
static int chance(int[] dice) {
    int chancestart = 0;
    for (int zahlen: dice) {
        chancestart += zahlen;
    }
    return chancestart;
}

static void main() {
    // Ausgabe zum Testen
    
    // gewürfelte Augenzahlen
    // (Sie dürfen die Zahlen zum Testen verändern.)
    int[] dice = {1, 2, 2, 3, 4};
    
    // Array sortieren (machen wir noch später in der Vorlesung)
    Arrays.sort(dice);

    // Ausgaben zum Testen der Methoden
    System.out.println("Einser: " + aces(dice));
    System.out.println("Zweier: " + twos(dice));
    System.out.println("Dreier: " + threes(dice));
    System.out.println("Vierer: " + fours(dice));
    System.out.println("Fünfer: " + fives(dice));
    System.out.println("Sechser: " + sixes(dice));
    System.out.println("Dreierpasch: " + threeOfAKind(dice));
    System.out.println("Viererpasch: " + fourOfAKind(dice));
    System.out.println("Full House: " + fullHouse(dice));
    System.out.println("Kleine Straße: " + smallStraight(dice));
    System.out.println("Große Straße: " + largeStraight(dice));
    System.out.println("Kniffel: " + kniffel(dice));
    System.out.println("Chance: " + chance(dice));
}
