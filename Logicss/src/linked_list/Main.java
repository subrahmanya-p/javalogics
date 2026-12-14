package linked_list;

class Node {
	int data;
	Node next;

}

class SSL {
	Node head;
	Node tail;
	int size;

	void create(int v) {
		Node n = new Node();
		n.data = v;
		n.next = null;
		head = tail = n;
		size = 1;
	}

	void insert(int loc, int v) {
		System.out.println("heyy");

		if (head == null) {
			create(v);
			return;
		}

		Node n = new Node();
		n.data = v;

		if (loc <= 0) {
			n.next = head;
			head = n;
		} else if (loc >= size) {
			tail.next = n;
			tail = n;
		} else {
			Node temp = head;

			for (int i = 0; i < loc - 1; i++) {
				temp = temp.next;
			}

			n.next = temp.next;
			temp.next = n;
		}

		size++;
	}

	void traversal() {
		Node t = head;
		System.out.print("head-->");
		while (t != null) {
			System.out.print(t.data + "-->");
			t = t.next;

		}
		System.out.println("tail");
	}

	void search(int value) {
		if (head == null) {
			System.out.println("No Values are present!");
			return;
		}

		Node temp = head;
		int i = 0;
		while (temp != null) {
			if (temp.data == value) {
				System.out.println("The Value is Present  is" + i + "loc");
				return;
			}
			temp = temp.next;
			i++;

		}
		System.out.println("The value is Not Found");

	}

	void delete(int loc) {
		if (head == null) {
			System.out.println("There are no values");
			return;
		}
		if (head == tail) {
			head = tail = null;
			size = 0;
			return;
		}

		if (loc == 0) {
			head = head.next;
			size--;
			return;
		}
		if (loc == size - 1) {
			Node temp = head;
			while (temp.next != tail) {
				temp = temp.next;
			}
			temp.next = null;
			tail = temp;
			size--;
			return;

		}
		Node temp = head;
		for (int i = 0; i < loc - 1; i++) {
			temp = temp.next;
		}
		temp.next = temp.next.next;
		size--;
		return;
	}

	void findMiddle() {
		
		Node slow = head;
		Node fast = head;
		while (fast != null && fast.next != null) {
			slow = slow.next;
			fast = fast.next.next;

		}

		System.out.println("The Middle Value id" + slow.data);
	}

	void reverse() {
		Node prev = null, next = null, cur = head;
		tail = head;
		while (cur != null) {
			next = cur.next;
			cur.next = prev;
			prev = cur;
			cur = next;

		}
		head = prev;

	}
}

public class Main {
	public static void main(String[] args) {

		SSL list = new SSL();

		list.create(10);

		list.insert(1, 20);
		list.insert(2, 30);
		list.insert(0, 5);
		list.insert(5, 40);

		list.delete(4);
		list.traversal();

		System.out.println("Size: " + list.size);
	}
}