package mkopec;

import java.sql.SQLException;
import java.util.Scanner;

public class Menu {
    public void Panel() throws SQLException{
        boolean prawda = true;
        KsiazkiCtrl obj = new KsiazkiCtrl();
        while (prawda) {
        System.out.println("****************");
        System.out.println("Wcisnij:");
        System.out.println("1:Select one");
        System.out.println("2:Select all");
        System.out.println("3:Insert");
        System.out.println("4:Update");
        System.out.println("5:Delete");
        System.out.println("6:Zakoncz");
        Scanner in = new Scanner(System.in);
        if(in.hasNextInt()){
            int odp = in.nextInt();
            switch (odp) {
                case 1:
                   obj.SelectOne();
                    break;
                case 2:
                    obj.SelectAll();
                    break;
                case 3:
                    obj.Insert();
                    break;
                case 4:
                   obj.Update();
                    break;
                case 5:
                    obj.Delete();
                    break;
                case 6:
                    prawda = false;
                    break;
                default:
                        System.out.println("Trzeba wpisac cyfre pomiedzy 1-6");
                        break;
            }}
            else{
                System.out.println("Trzeba wpisac cyfre pomiedzy 1-6");
            }
        }
    }

}
