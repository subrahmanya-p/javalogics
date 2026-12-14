package linked_list;

class Noode {
	int data;
	Noode next;
}

class Circular {
	Noode head;
	Noode tail;
	int size = 0;

	void create(int value) {
		Noode node = new Noode();
		node.data = value;
		node.next = node;
		head = tail = node;
		size = 1;		;

	}
	 void insert( int value, int loc) {
		 if(head=null) {
			  cr
			  
			  
			  
			  
		 }
		 
	 }

}

public class CircularLinkedList {

}
