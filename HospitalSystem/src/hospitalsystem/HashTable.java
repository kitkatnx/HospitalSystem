package hospitalsystem;

import java.util.*;

public class HashTable {
    static class Entry {
        String key;
        Patient patient;
        Entry next;

        Entry(String key, Patient patient) {
            this.key = key;
            this.patient = patient;
        }
    }

    private Entry[] table;
    private int capacity;
    private int size;

    public HashTable(int capacity) {
        this.capacity = Math.max(8, capacity);
        table = new Entry[this.capacity];
        size = 0;
    }

    private int hash(String key) {
        return (key == null) ? 0 : Math.abs(key.hashCode() % capacity);
    }

    public Patient get(String key) {
        int idx = hash(key);
        Entry cur = table[idx];
        while (cur != null) {
            if (cur.key.equals(key)) return cur.patient;
            cur = cur.next;
        }
        return null;
    }

    public boolean containsKey(String key) {
        return get(key) != null;
    }

    public void put(String key, Patient patient) {
        int idx = hash(key);
        Entry cur = table[idx];
        while (cur != null) {
            if (cur.key.equals(key)) {
                cur.patient = patient;
                return;
            }
            cur = cur.next;
        }
        Entry e = new Entry(key, patient);
        e.next = table[idx];
        table[idx] = e;
        size++;
    }

    public boolean remove(String key) {
        int idx = hash(key);
        Entry cur = table[idx];
        Entry prev = null;
        while (cur != null) {
            if (cur.key.equals(key)) {
                if (prev == null) table[idx] = cur.next;
                else prev.next = cur.next;
                size--;
                return true;
            }
            prev = cur;
            cur = cur.next;
        }
        return false;
    }

    public Collection<Patient> allPatients() {
        List<Patient> list = new ArrayList<>();
        for (Entry e : table) {
            while (e != null) {
                list.add(e.patient);
                e = e.next;
            }
        }
        return list;
    }
}
