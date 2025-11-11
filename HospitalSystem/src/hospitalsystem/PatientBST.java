package hospitalsystem;

import java.util.*;

public class PatientBST {
    static class Node {
        Patient patient;
        Node left, right;

        Node(Patient p) { this.patient = p; }
    }

    private Node root;

    private int cmp(Patient a, Patient b) {
        int r = a.fullName().compareToIgnoreCase(b.fullName());
        if (r == 0) return a.id.compareTo(b.id);
        return r;
    }

    public void insert(Patient p) {
        root = insert(root, p);
    }

    private Node insert(Node node, Patient p) {
        if (node == null) return new Node(p);
        int c = cmp(p, node.patient);
        if (c < 0) node.left = insert(node.left, p);
        else if (c > 0) node.right = insert(node.right, p);
        else node.patient = p;
        return node;
    }

    public void remove(Patient p) {
        root = remove(root, p);
    }

    private Node remove(Node node, Patient p) {
        if (node == null) return null;
        int c = cmp(p, node.patient);
        if (c < 0) node.left = remove(node.left, p);
        else if (c > 0) node.right = remove(node.right, p);
        else {
            if (node.left == null) return node.right;
            if (node.right == null) return node.left;
            Node min = node.right;
            while (min.left != null) min = min.left;
            node.patient = min.patient;
            node.right = remove(node.right, min.patient);
        }
        return node;
    }

    public List<Patient> findByName(String name) {
        List<Patient> result = new ArrayList<>();
        findByName(root, name.trim().toLowerCase(), result);
        return result;
    }

    private void findByName(Node node, String name, List<Patient> out) {
        if (node == null) return;
        if (node.patient.firstName.toLowerCase().equals(name) || node.patient.lastName.toLowerCase().equals(name)) {
            out.add(node.patient);
        }
        findByName(node.left, name, out);
        findByName(node.right, name, out);
    }

    public List<Patient> inorder() {
        List<Patient> out = new ArrayList<>();
        inorder(root, out);
        return out;
    }

    private void inorder(Node node, List<Patient> out) {
        if (node == null) return;
        inorder(node.left, out);
        out.add(node.patient);
        inorder(node.right, out);
    }
}