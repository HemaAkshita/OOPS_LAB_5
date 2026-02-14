
class Passanger
{
    String PName;
    int PAge;
    String PDestinationAddress;
    String PSourceAddress;
    String PMobileNo;

    Passanger(String PName, int PAge, String PSourceAddress, String PDestinationAddress, String PMobileNo)
    {
        this.PName = PName;
        this.PAge = PAge;
        this.PSourceAddress = PSourceAddress;
        this.PDestinationAddress = PDestinationAddress;
        this.PMobileNo = PMobileNo;
    }

}

interface Queue
{
    void enqueue(Passanger x);
    void dequeue();
    int peek();
}

class QueueDemo implements Queue
{

    int[] queue = new int[10];
    int front = -1;
    int rear = -1;
    

    public void enqueue(Passanger x)
    {
        if (rear == 9) 
        {
            System.out.println("Queue is full");
            return;
        }
        
        if (front == -1) 
        {
            front = 0;
        }

        rear++;
        queue[rear] = x.PAge;
        
    }

    public void dequeue()
    {
        if (front == -1 || front > rear) 
        {
            System.out.println("Queue is empty");
            return;
        }
        
        for(int i = 0; i < rear; i++)
        {
            queue[i] = queue[i + 1];
        }
        rear--;
    }

    public int peek()
    {
        if (front == -1 || front > rear) 
        {
            System.out.println("Queue is empty");
            return -1;
        }
        
        return (queue[front]);
    }
}

public class BusTicketCounter
{
    public static void main(String[] args) 
    {

        Passanger p1 = new Passanger("John Doe", 30, "Surat", "Mumbai", "555-1234");
        Queue queue = new QueueDemo();
        queue.enqueue(p1);
        System.out.println(queue.peek());
    }
}