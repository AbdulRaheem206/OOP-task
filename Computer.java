public class Computer extends Device
{
   private  String processor;
   private int ram;
    private int storage;

    Computer (String Brand,String Model, String PowerStatus,String processor,int ram,int storage)
    {
        super(Brand,Model,PowerStatus);
         this.processor=processor;
        this.ram=ram;
        this.storage=storage;

       
    }
   Computer()
   {

   }
     @Override
    public void disInfo()
    {
        super.disInfo();
        System.out.println(String.format("Processor :%s\nRam :%d\nSrorage :%d", processor, ram,storage));
    }
}