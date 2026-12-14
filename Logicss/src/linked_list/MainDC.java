package linked_list;

class DLLNode {
	DLLNode next;
	DLLNode prev;
	int data;
}

class DLL {
	DLLNode head, tail;
	int size;

	// Creation
	void create(int v) {
		DLLNode n = new DLLNode();
		n.data = v;
		n.next = n.prev = null;
		head = tail = n;
		size = 1;
	}

	// insertion
	void insert(int loc, int v) {
		if (head == null) {
			create(v);
			return;
		}
		DLLNode n = new DLLNode();
		if (loc == 0) {
			n.next = head;
			n.prev = null;
			head.prev = n;
			head = n;
		} else if (loc >= size) {
			n.next = null;
			n.prev = tail;
			tail.next = n;
			tail = n;
		} else {
			DLLNode temp = head;
			for (int i = 0; i < loc - 1; i++) {
				temp = temp.next;
			}
			n.next = temp.next;
			n.prev = temp;
			temp.next = n;
			n.next.prev = n;
		}
		size++;
	}

}

public class MainDC {
	public static void main(String[] args) {
		
	}
	

}