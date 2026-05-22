package mkopec;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Scanner;

public class KsiazkiCtrl {
    public Scanner in = new Scanner(System.in);
    public void SelectAll() throws SQLException{
        ArrayList <Ksiazki> arrayList = new ArrayList<>();
        Statement stmt = Conn.MyCon().createStatement();
        ResultSet rs = stmt.executeQuery("SELECT `id`, `id_ksiazki`, `autor`, `tytul` FROM `ksiazki`");
        while (rs.next()) {
            arrayList.add(new Ksiazki(
                rs.getInt("id"),
                rs.getInt("id_ksiazki"),
                rs.getString("autor"),
                rs.getString("tytul")
            ));
        }
        System.out.println(arrayList);
    }

    public void SelectOne() throws SQLException{
        ArrayList <Ksiazki> arrayList = new ArrayList<>();
        System.out.print("Podaj id ksiazki ktora chcesz wyswietlic:");
            if (in.hasNextInt()) {
                int id =in.nextInt();
                PreparedStatement preparedStatement = Conn.MyCon().prepareStatement("SELECT `id`, `id_ksiazki`, `autor`, `tytul` FROM `ksiazki`WHERE id_ksiazki=?");
            preparedStatement.setInt(1, id);
            ResultSet rs = preparedStatement.executeQuery();
             if (rs.next()) {
                arrayList.add(new Ksiazki(
                    rs.getInt("id"),
                    rs.getInt("id_ksiazki"),
                    rs.getString("autor"),
                    rs.getString("tytul")
                ));
                System.out.println(arrayList);
            }else{
                System.out.println("nie znaleziono takiego obiektu");
            }
            }else{
                System.out.println("Musisz wpisac cyfre");
            }
        
        
        
}
    public void Update() throws SQLException{
        System.out.println("Podaj id wiersza ktorego chcesz zmienic zawartosc:");
        if (in.hasNextInt()) {
            int id = in.nextInt();
            System.out.println("Podaj id ksiazki na jaki chcesz zmienic");
            if (in.hasNextInt()) {
                int id_ksiazki = in.nextInt();
                System.out.println("Podaj autora ksiazki na jakiego chcesz zmienic");
                in.nextLine();
                String autor = in.nextLine();
                System.out.println("Podaj tytul ksiazki na jaki chcesz zmienic");
                String tytul = in.nextLine();
                PreparedStatement preparedStatement = Conn.MyCon().prepareStatement("UPDATE `ksiazki` SET `id_ksiazki`=?,`autor`=?,`tytul`=? WHERE id=?");
                preparedStatement.setInt(1, id_ksiazki);
                preparedStatement.setString(2, autor);
                preparedStatement.setString(3, tytul);
                preparedStatement.setInt(4, id);
                preparedStatement.executeUpdate();
            }
        
        }
        
        
        
    }

    public void Insert() throws SQLException{
        System.out.println("Podaj id ksiazki ktora chcesz wpisac:");
        if (in.hasNextInt()) {
            int id_ksiazki = in.nextInt();
            System.out.println("Podaj autora ksiazki ktorego chcesz wpisac");
                in.nextLine();
                String autor = in.nextLine();
                System.out.println("Podaj tytul ksiazki ktory chcesz wpisac");
                String tytul = in.nextLine();
                PreparedStatement preparedStatement = Conn.MyCon().prepareStatement("INSERT INTO `ksiazki`(`id_ksiazki`, `autor`, `tytul`) VALUES (?,?,?)");
                preparedStatement.setInt(1, id_ksiazki);
                preparedStatement.setString(2, autor);
                preparedStatement.setString(3, tytul);
                preparedStatement.executeUpdate();
        }
        
        
        
    }


    public void Delete() throws SQLException{
        System.out.print("Podaj id ksiazki ktora chcesz usunac:");
            if (in.hasNextInt()) {
                int id = in.nextInt();
                PreparedStatement preparedStatement = Conn.MyCon().prepareStatement("DELETE FROM `ksiazki` WHERE id_ksiazki=?");
                preparedStatement.setInt(1, id);
                preparedStatement.executeUpdate();
            }else{
                System.out.println("Musisz wpisac cyfre");
            }
        
        
    }





}