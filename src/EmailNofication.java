public class EmailNofication extends Notification{
    @Override
    public void send(String mesaage){
        System.out.println("Sending EMAIL:"+mesaage);
    }
}
