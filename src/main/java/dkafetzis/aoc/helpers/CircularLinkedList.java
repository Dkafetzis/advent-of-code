package dkafetzis.aoc.helpers;

import java.util.*;

/**
 * A circular (cyclic) linked list backed by the standard {@link LinkedList}.
 *
 * <p>A plain {@code LinkedList} is linear — its first and last nodes do not
 * point at each other. Circularity is provided by a logical {@code head}
 * index: the element the cycle "starts at". The underlying list is never
 * rearranged, so {@link #rotate(int)} and {@link #moveFirstToLast()} are O(1)
 * index adjustments instead of O(n) node splicing.
 *
 * <p>All index-based methods use logical positions (0 = head, {@code size - 1}
 * = the node before the head), and {@link #iterator()} walks the cycle once,
 * head to tail.
 *
 * <p><b>Overload warning:</b> {@code list.remove(x)} with an integer literal
 * calls {@link #remove(int)} (by index), not {@link #remove(Object)} (by
 * value) — cast to {@code Object} when you mean the latter.
 */
public final class CircularLinkedList<E> extends AbstractCollection<E> {
    private final LinkedList<E> nodes = new LinkedList<>();
    /** Physical index (in {@link #nodes}) of the logical first element; 0 when empty. */
    private int head;
    /** Structural version; bumped by every mutating operation, used for fail-fast iteration. */
    private int version;
    public CircularLinkedList() {
    }
    public CircularLinkedList(Iterable<? extends E> elements) {
        for (E e : elements) {
            add(e);
        }
    }
    // ------------------------------------------------------------------
    // Insertion
    // ------------------------------------------------------------------
    /** Inserts {@code e} as the new head of the cycle. O(1) if the head is at physical 0, O(n) otherwise. */
    public void addFirst(E e) {
        nodes.add(head, e);
        version++;
        // head index still points at the same physical position, which is now the new element
    }
    /**
     * Appends {@code e} as the logical tail of the cycle (the node before the head).
     * O(1) if the head is at physical 0, O(n) otherwise.
     */
    public void addLast(E e) {
        if (head == 0) {
            nodes.addLast(e);
        } else {
            // inserting at the head's slot pushes the head right; the new element fills the gap before it
            nodes.add(head, e);
            head++;
        }
        version++;
    }
    /** Appends {@code e} before the head. O(1). {@link Iterable#iterator()} contract. */
    @Override
    public boolean add(E e) {
        addLast(e);
        return true;
    }
    /**
     * Inserts {@code e} at logical position {@code index} (0 = before the head,
     * {@code size} = before the head as well, i.e. append). O(n).
     */
    public void add(int index, E e) {
        int n = nodes.size();
        if (index < 0 || index > n) {
            throw new IndexOutOfBoundsException("index " + index + ", size " + n);
        }
        if (index == n) {
            addLast(e);
            return;
        }
        int physical = (head + index) % n;
        nodes.add(physical, e);
        version++;
        if (physical < head) {
            head++; // the head element shifted one slot right
        }
    }
    // ------------------------------------------------------------------
    // Removal
    // ------------------------------------------------------------------
    /** Removes and returns the head of the cycle. O(1). */
    public E removeFirst() {
        if (nodes.isEmpty()) {
            throw new NoSuchElementException();
        }
        E removed = nodes.remove(head);
        version++;
        if (nodes.isEmpty()) {
            head = 0;
        } else if (head == nodes.size()) {
            head = 0; // head was the last physical element; next logical element wrapped to 0
        }
        return removed;
    }
    /** Removes and returns the node before the head in the cycle. O(1). */
    public E removeLast() {
        if (nodes.isEmpty()) {
            throw new NoSuchElementException();
        }
        int n = nodes.size();
        int physicalLast = (head + n - 1) % n;
        E removed = nodes.remove(physicalLast);
        version++;
        if (physicalLast < head) {
            head--;
        }
        if (nodes.isEmpty()) {
            head = 0;
        }
        return removed;
    }
    /** Removes and returns the element at logical position {@code index}. O(n). */
    public E remove(int index) {
        int n = nodes.size();
        if (index < 0 || index >= n) {
            throw new IndexOutOfBoundsException("index " + index + ", size " + n);
        }
        int physical = (head + index) % n;
        E removed = nodes.remove(physical);
        version++;
        if (physical < head) {
            head--;
        }
        if (nodes.isEmpty()) {
            head = 0;
        }
        return removed;
    }
    /** Removes one occurrence of {@code o}, returning whether it was found. O(n). */
    @Override
    public boolean remove(Object o) {
        int n = nodes.size();
        for (int i = 0; i < n; i++) {
            int physical = (head + i) % n;
            if (java.util.Objects.equals(nodes.get(physical), o)) {
                remove(i);
                return true;
            }
        }
        return false;
    }
    @Override
    public void clear() {
        nodes.clear();
        head = 0;
        version++;
    }
    // ------------------------------------------------------------------
    // Access
    // ------------------------------------------------------------------
    /** Returns the head of the cycle without removing it. O(1). */
    public E getFirst() {
        if (nodes.isEmpty()) {
            throw new NoSuchElementException();
        }
        return nodes.get(head);
    }
    /** Returns the node before the head in the cycle without removing it. O(1). */
    public E getLast() {
        if (nodes.isEmpty()) {
            throw new NoSuchElementException();
        }
        return nodes.get((head + nodes.size() - 1) % nodes.size());
    }
    /** Returns the element at logical position {@code index}. O(n). */
    public E get(int index) {
        int n = nodes.size();
        if (index < 0 || index >= n) {
            throw new IndexOutOfBoundsException("index " + index + ", size " + n);
        }
        return nodes.get((head + index) % n);
    }
    // ------------------------------------------------------------------
    // Rotation
    // ------------------------------------------------------------------
    /**
     * Moves the head forward {@code steps} positions (negative steps rotate
     * backwards). The elements keep their cyclic order; only which one is the
     * "first" changes. O(1).
     */
    public void rotate(int steps) {
        if (nodes.isEmpty()) {
            return;
        }
        int n = nodes.size();
        head = Math.floorMod(head + steps, n);
    }
    /** Classic circular-list move: the current head becomes the tail. O(1). */
    public void moveFirstToLast() {
        rotate(1);
    }
    // ------------------------------------------------------------------
    // Collection contract
    // ------------------------------------------------------------------
    @Override
    public int size() {
        return nodes.size();
    }
    /**
     * Returns the underlying {@link LinkedList} in physical order — not the
     * cycle. Use for diagnostics, never to mutate the structure.
     */
    public LinkedList<E> backingList() {
        return nodes;
    }
    @Override
    public Iterator<E> iterator() {
        return new CycleIterator(0);
    }
    /**
     * Walks the cycle once (head to tail). {@link ListIterator} is not
     * supported on a cycle — call {@link #toLogicalList()} and use its
     * iterator instead.
     */
    @Override
    public Spliterator<E> spliterator() {
        return Spliterators.spliterator(this, Spliterator.ORDERED | Spliterator.SIZED);
    }
    /** Returns the elements in logical cycle order as a new {@link java.util.List}. */
    public java.util.List<E> toLogicalList() {
        java.util.List<E> out = new java.util.ArrayList<>(size());
        for (E e : this) {
            out.add(e);
        }
        return out;
    }
    @Override
    public String toString() {
        return "cycle " + toLogicalList() + " (head = " + (isEmpty() ? "∅" : String.valueOf(getFirst())) + ")";
    }
    /** Single-pass forward iterator over the cycle. Fail-fast on structural change. */
    private final class CycleIterator implements Iterator<E> {
        private int position; // number of elements already returned
        private final int expectedVersion;
        CycleIterator(int startPosition) {
            this.position = startPosition;
            this.expectedVersion = version;
        }
        @Override
        public boolean hasNext() {
            return position < nodes.size();
        }
        @Override
        public E next() {
            checkForComodification();
            if (position >= nodes.size()) {
                throw new NoSuchElementException();
            }
            return nodes.get((head + position++) % nodes.size());
        }
        private void checkForComodification() {
            if (version != expectedVersion) {
                throw new java.util.ConcurrentModificationException();
            }
        }
    }
}
