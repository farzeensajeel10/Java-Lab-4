import java.util.Scanner;

public class RectangleArea
{

    double length;
    double width;

    void getData()
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter length: ");
        length = sc.nextDouble();

        System.out.print("Enter width: ");
        width = sc.nextDouble();
    }

    double computeField()
    {
        return length * width;
    }

    void fieldDisplay()
    {
        System.out.println("Rectangle area = " + computeField());
    }
}
