package linkedlist;

class JunaLinkedList {
    Juna head;

    public JunaLinkedList() {
        head = null;
    }

    public void tambahDepan(int data) {
        Juna newNode = new Juna(data);
        newNode.next = head;
        head = newNode;
    }

    public void cetakList() {
        Juna current = head;
        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }
        System.out.println("null");
    }

    public void tambahBelakang(int data) {
        Juna newNode = new Juna(data);
        if (head == null) {
            head = newNode;
            return;
        }
        Juna current = head;
        while (current.next != null) {
            current = current.next;
        }
        current.next = newNode;
    }

    public boolean cari(int data) {
        Juna current = head;

        while (current != null) {
            if (current.data == data) {
                return true;
            }
            current = current.next;
        }

        return false;
    }

    public void hapus(int key) {
        if (head == null) {
            System.out.println("List is empty.");
            return;
        }

        if (head.data == key) {
            head = head.next;
            return;
        }

        Juna current = head;

        while (current.next != null && current.next.data != key) {
            current = current.next;
        }

        if (current.next == null) {
            System.out.println("angka tidak ditemukan");
        } else {
            current.next = current.next.next;
        }
    }
}
