1. Alle Konstruktoren von `MaybeInt` sind privat. Wie können andere Klassen wie `ArrayTools` trotzdem Instanzen von `MaybeInt` erstellen?
Andere Klassen nutzen die in "MaybeInt" vorhandenen Klassenmethoden, die Zugriff auf den Konstruktor haben
, da private Konstruktoren nur innerhalb der eigene Klasse aufrufbar sind. Heißt andere Klassen nutzen die
für sie sichtbaren Methoden aus der Klasse, um eine Instanz zu erstellen.

2. Welchen Wert haben die Instanzvariablen von `this` in der Methode `modified` garantiert, wenn der `return this`-Fall (Zeile 24) eintritt? Finden Sie, dass der Code an dieser Stelle gut nachvollziehbar ist?
In dem Fall haben die Instanzvariablen von 'this' also 'value' und 'hasValue' garantiert 0 für ersteres und false für letzteres. Es ist ein wenig unübersichtlich, weil man hin und her springt.


3. Erklären Sie, warum der Ausdruck `avg.modified(add5).orDefault(-1)` den Wert 9 hat (Zeile 15 in der Klasse `Test`). Gehen Sie dazu auf den Datentyp und den Wert der Teilausdrücke `avg` und `avg.modified(add5)` ein.
avg ist vom Datentyp MaybeInt, welches durch verschiedene aufgerufene Methode erstellt wird. Zunächst wird der Methode average aus ArrayTools ein Array übergeben, aus dem die Methode den Durchschnitt ausrechnet. Das Ergebnis (4, da Integer durch Integer = Integer), wird genutzt, um eine MaybeInt-Instanz mit der Klassenmethode 'of' zu erstellen. Diese Instanz hat Zugriff auf die Methoden in der 'MaybeInt'-Klasse. Die 'modifided()' Methode erzeugt eine neue Instanz. Übergeben wird dabei eine Adder-Instanz, die vorher erstellt wurde und dessen Instanzvariable 'summand1' 5 ist. Mit den Aufruf der Klassenmethode 'run' wird die Instanzvariable mit einem übergebenen Wert addiert und mit return zurückgegeben. Der Wert an die Methode 'run' ist die Instanzvariable value der vorher erstellten Instanz avg. Bedeutet, dass 5 + 4 gerechnet wird, womit eine neue Instanz des Datentyps MaybeInt mit der of Methode erstellt wird, mit der Instanzvariable value = 9. Der Aufruf der Instanzmethode 'ofDefault' gibt falls, der boolean 'hasValue' der aufrufende MaybeInt-Instanz 'false' ist den übergebenen int als rückgabewert zurück, aber in diesem Fall, da es true ist den Wert der Instanzvariable 'value' also 9.


4. Zum Knobeln: Warum hat ArrayTools einen privaten Konstruktor? Was wäre, wenn wir den Konstruktor einfach weglassen? Der private Konstruktor verhindert die Erstellung einer Instanz des Datentyps ArrayTools, denn ArraysTools ist in diesem Fall lediglich eine Klasse, die mit anderen Objekten arbeiten soll und nicht mit dessen eigenen.



5. _Bonusaufgabe (beantworten, nachdem Sie die Code-Aufgaben gemacht haben):_ In der Übungsaufgabe mit den Widerständen haben wir Ihnen vom OCP erzählt. Inwiefern ist `MaybeInt` in dieser Aufgabe offen für neue Möglichkeiten gewesen, seinen Inhalt auf neue Arten zu modifizieren (quadrieren, zu Boolean umwandeln)? Wo ging das ohne Modifikation von `MaybeInt`, wo nicht? Warum ging es ggf. nicht ohne Veränderung an MaybeInt?

