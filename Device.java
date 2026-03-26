public class Device
{
   
    private String Brand;
    private String Model;
    private String PowerStatus;

    Device(){}
    Device(String Brand , String Model , String PowerStatus)
    {
        this.Brand=Brand;
        this.Model=Model;
        this.PowerStatus=PowerStatus;

    }
    public void disInfo()
    {
        
            System.out.println(String.format("Brand :%s\nModel :%s\nPower Status :%s", Brand, Model,PowerStatus));
    }
}