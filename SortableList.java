//luiscarloscollazo
//nov12026
public class SortableList<T extends Comparable<T>> {
    private Node first;
    private class Node{
        T value;
        Node next;
        Node(T value){
            this.value = value;
        }
    }

    public SortableList(){
        first = null;
    }

    //adding element to the start of the list
    public void addToStart(T value){
        Node newNode = new Node(value);
        if(first == null) first = newNode;
        else{
            Node oldFirst = first; //placing the newFirst in the correct position
            first = newNode;
            first.next = oldFirst;
        }
    }

    //going through and printing the list
    public void printList(){
        Node current = first;
        while(current != null){
            System.out.print(current.value);
            if(current.next != null){
                System.out.print(" -> ");
            }
            current = current.next;
        }
        System.out.println();
    }

    //finding the end of a sorted piece in the linked list
    private Node findPieceEnd(Node start){
        Node current = start;
        while(current.next != null && current.value.compareTo(current.next.value) <= 0){
            current = current.next;
        }
        return current;
    }

    //merging two sorted linked lists
    private Node merge(Node a, Node b) {
        Node extra = new Node(null);
        Node tail = extra; //end of merged list so far

        while (a != null && b != null) {
            //a is not greater than b
            if (a.value.compareTo(b.value) <= 0) {
                tail.next = a;
                a = a.next;
            }
            //a is greater than b
            else {
                tail.next = b;
                b = b.next;
            }
            tail = tail.next;
        }

        if (a != null) tail.next = a;
        else tail.next = b;

        return extra.next; //the actual first node
    }
    //natural merge sort with the different pieces
    public void sort() {
        boolean merged = true;
        int iteration = 0; // new variable that counts the iterations of mergesort

        while (merged) {
            merged = false;
            //start and end of the list
            Node newFirst = null;
            Node newLast = null;
            Node current = first;

            while (current != null) {
                //cut off the first piece
                Node end1 = findPieceEnd(current);
                Node second = end1.next;
                end1.next = null;

                Node result;
                if (second == null) {
                    //if no second piece, this piece just carries over
                    result = current;
                    current = null;
                } else {
                    //cut off the second piece and merge both
                    Node end2 = findPieceEnd(second);
                    Node rest = end2.next;
                    end2.next = null;
                    result = merge(current, second);
                    current = rest;
                    merged = true;
                }

                //attach the result to the end of this new list
                if (newFirst == null) newFirst = result;
                else newLast.next = result;

                newLast = result;
                while (newLast.next != null) newLast = newLast.next;
            }

            first = newFirst;

            //new code that prints the mergesort list after each iteration
            if (merged) {
                iteration++; //increase the iteration counter
                System.out.println("After iteration #" + iteration + ":");
                printList(); // display the mergesort list
            }
        }
    }
}

