package Lessons.Constructor.Circle11;

public class TestCircle
{
    public static void main(String[]args)
    {
        Circle[] circleArray = new Circle[10];

        for(int i=0; i<circleArray.length;i++) //loading Circle object into array
            circleArray[i] = new Circle(i,("color "+i));

        for(int i=0; i<circleArray.length; i++) //Printing Circle array
            System.out.println (circleArray[i].toString()); //.toString() is redundant to type
    }
}
// each loop prints the object
// and the .toString() method is called for each object
