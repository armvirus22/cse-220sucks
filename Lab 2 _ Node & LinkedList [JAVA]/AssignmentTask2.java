// AssignmentTask2: Sum of Nodes
public class AssignmentTask2 {
    
    // Need to submit this task
    public static int sumDist(Node head, Integer[] distArr) {
        // To Do
        int sll_sum_data = 0;
        for(int i=0; i<distArr.length; i+=1){
            sll_sum_data+=find_check_value(head,distArr[i]);
        }
        return sll_sum_data; // Remove this line.
    }
    public static int find_check_value(Node head, int loc_data){
        Node sll_data = head;
        for(int i=0; i<loc_data; i+=1){
            if(sll_data == null){
                return 0;
            }
            sll_data = sll_data.next;
        }
        return (int) sll_data.elem;
    }

    public static void main(String[] args) {
        System.out.println("=========Test Case 1=============");
        Node head1 = LinkedList.createList(new Integer[]{10, 16, -5, 9, 3, 4});
        Integer[] dist = new Integer[] {2, 0, 5, 2, 8};
	System.out.print("Given LinkedList: ");
	LinkedList.printLL(head1);
	System.out.print("Distance Array: ");
	Arr.print(dist);
        System.out.println("\nExpected Output: 4");
	int returnedValue = sumDist(head1, dist);
	System.out.println("Your Output: "+returnedValue); // This should print: Sum of Nodes: 4
    }
}
