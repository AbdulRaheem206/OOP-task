public class Laptop extends Computer
{
    int batteryLvl;
    double screenSize;
    
    Laptop(String Brand,String Model, String PowerStatus, String processor,int ram,int storage,int batteryLvl,double screenSize)
    {
         super( Brand, Model,  PowerStatus,  processor, ram, storage);
            this.batteryLvl=batteryLvl;
            this.screenSize=screenSize;
    }
    @Override
    public void disInfo()
    {
        
        super.disInfo();
        System.out.println(String.format("Battery levels :%d\nScreen Size %f", batteryLvl,screenSize));
    }


}