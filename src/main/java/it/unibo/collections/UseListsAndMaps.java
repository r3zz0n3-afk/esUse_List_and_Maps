package it.unibo.collections;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/**
 * Example class using {@link List} and {@link Map}.
 *
 */
public final class UseListsAndMaps {

    private UseListsAndMaps() {
    }

    /**
     * @param s
     *            unused
     */
    public static void main(final String... s) {
        /*
         * 1) Create a new ArrayList<Integer>, and populate it with the numbers
         * from 1000 (included) to 2000 (excluded).
         */
        ArrayList<Integer> arrayList = new ArrayList<>();
        for (int i = 1000; i < 2000; i++) {
            arrayList.add(i);
        }
        /*
         * 2) Create a new LinkedList<Integer> and, in a single line of code
         * without using any looping construct (for, while), populate it with
         * the same contents of the list of point 1.
         */
        List<Integer> linkedList = new LinkedList<>(arrayList);
        /*
         * 3) Using "set" and "get" and "size" methods, swap the first and last
         * element of the first list. You can not use any "magic number".
         * (Suggestion: use a temporary variable)
         */
        int firstElement = arrayList.get(0);
        int lastElement = arrayList.get(arrayList.size() - 1);
        arrayList.set(0, lastElement);
        arrayList.set(arrayList.size() - 1, firstElement);
        /*
         * 4) Using a single for-each, print the contents of the arraylist.
         */
        for (int number : arrayList) {
            System.out.print(number);
        }
        System.out.println(" ");
        /*
         * 5) Measure the performance of inserting new elements in the head of
         * the collection: measure the time required to add 100.000 elements as
         * first element of the collection for both ArrayList and LinkedList,
         * using the previous lists. In order to measure times, use as example
         * TestPerformance.java.
         */
        final int elementsToAdd = 100_000;
        long timeArrayList = System.nanoTime();
        for (int i = 0; i < elementsToAdd; i++) {
            arrayList.add(0, i);
        }
        timeArrayList = System.nanoTime() - timeArrayList;
        long timeLinkedList = System.nanoTime();
        for (int i = 0; i < elementsToAdd; i++) {
            linkedList.add(0, i);
        }
        timeLinkedList = System.nanoTime() - timeLinkedList;
        System.out.println("Inserting " + elementsToAdd + " elements at the head of ArrayList took " + timeArrayList + "ns");
        System.out.println("Inserting " + elementsToAdd + " elements at the head of LinkedList took " + timeLinkedList + "ns");
        /*
         * 6) Measure the performance of reading 1000 times an element whose
         * position is in the middle of the collection for both ArrayList and
         * LinkedList, using the collections of point 5. In order to measure
         * times, use as example TestPerformance.java.
         */
        final int reads = 1_000;
        long timeReadArrayList = System.nanoTime();
        for (int i = 0; i < reads; i++) {
            arrayList.get(arrayList.size() / 2);
        }   
        timeReadArrayList = System.nanoTime() - timeReadArrayList;
        long timeReadLinkedList = System.nanoTime();
        for (int i = 0; i < reads; i++) {
            linkedList.get(linkedList.size() / 2);
        }   
        timeReadLinkedList = System.nanoTime() - timeReadLinkedList;
        System.out.println("Reading " + reads + " times the middle element of ArrayList took " + timeReadArrayList + "ns");
        System.out.println("Reading " + reads + " times the middle element of LinkedList took " + timeReadLinkedList + "ns");
        /*
         * 7) Build a new Map that associates to each continent's name its
         * population:
         *
         * Africa -> 1,110,635,000
         *
         * Americas -> 972,005,000
         *
         * Antarctica -> 0
         *
         * Asia -> 4,298,723,000
         *
         * Europe -> 742,452,000
         *
         * Oceania -> 38,304,000
         */
        Map<String, Long> continentPopulation = Map.of(
            "Africa", 1_110_635_000L,
            "Americas", 972_005_000L,
            "Antarctica", 0L,
            "Asia", 4_298_723_000L,
            "Europe", 742_452_000L,
            "Oceania", 38_304_000L );
        /*
         * 8) Compute the population of the world
         */
        long worldPopulation = 0;
        for (long population : continentPopulation.values()) {
            worldPopulation += population;
        }
        System.out.println("The population of the world is " + worldPopulation);
    }
}
