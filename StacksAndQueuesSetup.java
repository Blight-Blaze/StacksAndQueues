public class StacksAndQueuesSetup {
    LinkedListTest Stack=new LinkedListTest();
    LinkedListTest Queue=new LinkedListTest();
    public void Push(String X){//A bunch  of setup code.
        System.out.println("Pushing Stack Data: " + X);
        StudentObject Data=new StudentObject(X,"Null",0);
        Stack.addNode(Data);
    }
    public void Pop(){
        Stack.getTail();
        System.out.println("Popping Stack Data: " + Stack.current.data.getFirstName());
        Stack.removeNode();
    }
    public void Enqueue(String X){
        System.out.println("Enqueueing Queue Data: " + X);
        StudentObject Data=new StudentObject(X,"Null",0);
        Queue.addNode(Data);
    }
    public void Dequeue(){
        Queue.getHead();
        System.out.println("Dequeuing Queue Data: " + Queue.current.data.getFirstName());
        Queue.removeNode();
    }
}