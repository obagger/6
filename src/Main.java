void main() {
    int counter1 = 0;
    int counter2 = 15;
    int counter3 = 0;
    int counter4 = 18;
    int counter5 = 0;
    int counter5n = 0;
    int counter6 = 0;
    int counter6n = 0;
    int counter7 = 0;
    int counter7n = 0;
    while (counter1 < 25)
    {
        System.out.print(counter1 + " ");
        counter1++;
    }
    System.out.println();
    System.out.println();
    while (counter2 > -1)
    {
        System.out.print(counter2 + " ");
        counter2--;
    }
    System.out.println();
    System.out.println();
    while (counter3 < 76)
    {
        System.out.print(counter3 + " ");
        counter3 += 5;
    }
    System.out.println();
    System.out.println();
    while (counter4 > -1)
    {
        System.out.print(counter4 + " ");
        counter4 -= 2;
    }
    System.out.println();
    System.out.println();
    for (counter5 = 1; counter5 <= 4; counter5++)
    {
        for (counter5n = 1; counter5n <= counter5; counter5n++)
        {
            System.out.print("*");
        }
        System.out.println();
    }
    System.out.println();
    for (counter6 = 4; counter6 >= 1; counter6--)
    {
        for (counter6n = 1; counter6n <= counter6; counter6n++)
        {
            System.out.print("*");
        }
        System.out.println();
    }
    System.out.println();
    for (counter7 = 1; counter7 <= 3; counter7++)
    {
        for (counter7n = 1; counter7n <= 5; counter7n++)
        {
            System.out.print("*");
        }
        System.out.println();
    }
}
