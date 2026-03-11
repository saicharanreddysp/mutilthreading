public class launchmulti1{
    public static void main(String[] args) {
        System.out.println("Thread started");
        Thread t1=Thread.currentThread();
        System.out.println(t1.getName());
        System.out.println(t1.getPriority());
        t1.setName("sai thread");
        t1.setPriority(1);
        System.out.println(t1.getName());
        System.out.println(t1.getPriority());
    }
}