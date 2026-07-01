import java.util.*;
class cylenderSurface{
    private double radius;
    private double hieght;
    public double getRadius() {
        return radius;
    }
    public void setRadius(double radius) {
        this.radius = radius;
    }
    public double getHieght() {
        return hieght;
    }
    public void setHieght(double hieght) {
        this.hieght = hieght;
    }
    public double surface(){
        return 2*Math.PI*radius*hieght+2*Math.PI*radius*radius;
    }
}
    class valumeOFCylender {
        private double radius;
        private double hieght;
        public double getHieght() {
            return hieght;
        }
        public void setHieght(double hieght) {
            this.hieght = hieght;
        }
        public double getRadius() {
            return radius;
        }
        public void setRadius(double radius) {
            this.radius = radius;
        }
        public double valume(){
            return Math.PI*radius*radius*hieght;
        }    
    }
public class calculateSurfaceAreaofcylender {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        cylenderSurface cf=new cylenderSurface();
        valumeOFCylender vc=new valumeOFCylender();
        System.out.println("This is the Calculater that is Calculate  the Surface and Valume of the Cylender");
        System.out.print("Enter 1 for Calculate Surface and 0 for volume : ");
        int x=sc.nextInt();
        if (x==1) {
            System.out.println("This Gona Calculate Surface of the Cylender");
            System.out.print("Enter the Value of Radius : ");
            cf.getRadius();
            cf.setRadius(sc.nextDouble());
            System.out.print("Enter the Value of Hieght : ");
            cf.getHieght();
            cf.setHieght(sc.nextDouble());
            System.out.print("The surface of the Cylender is : "+cf.surface());
        }
        else if (x==0) {
            System.out.println("This Gona Calculate Valume of the Cylender ");
            System.out.print("Enter the Valume of Radius : ");
            vc.getRadius();
            vc.setRadius(sc.nextDouble());
            System.out.print("Enter the Value of Hieght : ");
            vc.getHieght();
            vc.setHieght(sc.nextDouble());
            System.out.print("The valume of the Cylender is : "+vc.valume());
        }
        else{
            System.out.println("   Invlaid Choice   ");
        }
        System.out.println();
        System.out.print("If you want to know the farmulas of these, Select 1 and 0 to End the Program : ");
        int z=sc.nextInt();
        if (z==1) {
            System.out.print("Click 0 to know Farmula of Suraface of the Cylender or 1 for Valume of Surface : ");
            int a=sc.nextInt();
            switch (a) {
                case 0:
                    System.out.print("The Farmula of Surface of Cylender is : A=2πrh+2πr*r");
                    break;
                case 1:
                    System.out.println("The Formula of Valume of the Cylender is : V=πr*rh ");
                    break;
                default:
                    System.out.println("   Invalid Choice   ");
                    break;
            }
        }
        else if (z==0) {
            System.out.println("   Program End  ");   
        }
        else{
            System.out.println("   Invalid choice   ");
        }
        sc.close();
}
}
