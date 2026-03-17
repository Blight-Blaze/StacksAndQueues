import java.util.Scanner;

public class StacksAndQueuesMain {
    public static void main(String[] args){
        StacksAndQueuesSetup Setup=new StacksAndQueuesSetup();
//Part One
        System.out.println();
        System.out.println("Please enter Data for the Stack. Enter '-1' to stop.");
        Scanner Input = new Scanner(System.in);
        for (int x=0; x<1;){//Pushing all the Stack Data.
            String Data= Input.nextLine();
            if (Data.equals("-1")){
                x=1;
            }
            else {
                Setup.Push(Data);
                System.out.println();
                System.out.print("Please enter the next data point or '-1'.");
                System.out.println();
            }
        }
        for (int x=0; x<1;){//Popping all the Stack Data.
            if (Setup.Stack.head==null){
                x=1;
            }
            else {
                System.out.println();
                Setup.Pop();
            }
        }
        System.out.println();
        System.out.println("Please enter Data for the Queue. Enter '-1' to stop.");
        for (int x=0; x<1;){//Enqueueing all the Queue Data.
            String Data= Input.nextLine();
            if (Data.equals("-1")){
                x=1;
            }
            else {
                Setup.Enqueue(Data);
                System.out.println();
                System.out.print("Please enter the next data point or '-1'.");
                System.out.println();
            }
        }
        for (int x=0; x<1;){//Dequeuing all the Queue Data.
            if (Setup.Queue.head==null){
                x=1;
            }
            else {
                System.out.println();
                Setup.Dequeue();
            }
        }
        System.out.println();
        Input.close();
//Part Two

        System.out.println("Loading real life example of a Queue.");

        System.out.println("David enters the line for a restaurant.");
        Setup.Enqueue("David");
        System.out.println("Sarah enters the restaurant.");
        Setup.Enqueue("Sarah");
        System.out.println("David receives his food.");
        Setup.Dequeue();
        System.out.println("John joins the line.");
        Setup.Enqueue("John");
        System.out.println("Sarah leaves with her pickup order.");
        Setup.Dequeue();
        System.out.println("Emily enters the line.");
        Setup.Enqueue("Emily");
        System.out.println("Michael gets in the queue.");
        Setup.Enqueue("Michael");
        System.out.println("John joins David.");
        Setup.Dequeue();
        System.out.println("Emily receives her food.");
        Setup.Dequeue();
        System.out.println("Michael is kicked for breaking the fourth wall.");
        Setup.Dequeue();

        System.out.println();
    }
}