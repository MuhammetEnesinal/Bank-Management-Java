/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package banka;

import java.awt.BorderLayout;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Lenovo
 */
public class BankaDB {
    
    private String kullaniciAdi = "root";
    private String parola = "";
    private String dbIsmi = "bankadb";
    private String host = "localhost";
    private int port = 3306;
    //private Statement statement = null;
    private Connection con = null;
    private PreparedStatement preparedStatement=null;
    Scanner scanner = new Scanner(System.in);


    public BankaDB() {

        String url = "jdbc:mysql://" + host + ":" + port + "/" + dbIsmi;


        try {


            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException ex) {
            System.out.println("Driver bulunamadi...");


        }


        try {
            con = DriverManager.getConnection(url, kullaniciAdi, parola);
          //  System.out.println("Baglanti basarili.");


        } catch (SQLException ex) {
            System.out.println("Baglanti basarisiz..");
            ex.printStackTrace();

        }


    }
    
    
    
    
    
 
    
    
    
    
    
    
    
    public void KayitOl(int kullaniciId,String kullaniciAd,String parola,float bakiye){
        
        
        LocalDate tarih=LocalDate.now();
           
        
      
        String sorguKayit="INSERT INTO kullanicilar(Kullanici_Id,Kullanici_Adi,Parola,Bakiye,Kayit_Tarihi) VALUES(?,?,?,?,?)";
        try {
            preparedStatement=con.prepareStatement(sorguKayit);
            
            preparedStatement.setInt(1, kullaniciId);
            preparedStatement.setString(2, kullaniciAd);
            preparedStatement.setString(3, parola);
            preparedStatement.setFloat(4, bakiye);
            preparedStatement.setString(5, String.valueOf(tarih));
            
            
            
            preparedStatement.executeUpdate();
            
        } catch (SQLException ex) {
            Logger.getLogger(BankaDB.class.getName()).log(Level.SEVERE, null, ex);
        }
    
    
    
    
    
    }
    
    
    
    public boolean KayitKontrol(int Kullanici_Id){
    
        String sorguKayit = "SELECT * FROM kullanicilar WHERE  Kullanici_Id=?"; // Kullanıcı adı ve parola kontrolü ekledim.
    
        
        int kullaniciId=0;
       
        try {
            preparedStatement = con.prepareStatement(sorguKayit);
            
            preparedStatement.setInt(1,Kullanici_Id);
             
            ResultSet rs = preparedStatement.executeQuery();
            
            
            
          while(rs.next()){
              
            kullaniciId=rs.getInt("Kullanici_Id");
           
            
          if(Kullanici_Id==kullaniciId){
          
              return  false;
          }
          
          
          }
        } catch (SQLException ex) {
            Logger.getLogger(BankaDB.class.getName()).log(Level.SEVERE, null, ex);
        }
        return true;
    
    }
    
    
    
    
    
     public boolean GirisKontrol(int Kullanici_Id,String Kullanici_Ad,String Parola){
    
        String sorguGiris = "SELECT * FROM kullanicilar WHERE  Kullanici_Id=? AND Kullanici_Adi=? and Parola=?" ; // Kullanıcı adı ve parola kontrolü ekledim.
    
        
        int kullaniciId=0;
        String KullaniciAd="";
        String parola="";
       
        try {
            preparedStatement = con.prepareStatement(sorguGiris);
            
            preparedStatement.setInt(1,Kullanici_Id);
            preparedStatement.setString(2, Kullanici_Ad);
            preparedStatement.setString(3,Parola);
             
            ResultSet rs = preparedStatement.executeQuery();
            
            
            
          while(rs.next()){
              
            kullaniciId=rs.getInt("Kullanici_Id");
            KullaniciAd=rs.getString("Kullanici_Adi");
            parola=rs.getString("Parola");
            
          if(Kullanici_Id==kullaniciId && Kullanici_Ad.equals(KullaniciAd)&& parola.equals(Parola)){
          
              return  true;
          }
          
          
          }
        } catch (SQLException ex) {
            Logger.getLogger(BankaDB.class.getName()).log(Level.SEVERE, null, ex);
        }
        return false;
    
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    public float BakiyeAl(int Kullanici_IdAl) {
    String Bakiyesorgu = "SELECT Bakiye FROM kullanicilar WHERE Kullanici_Id=?";
    float bakiye = 0.0f;
    
    try {
        preparedStatement = con.prepareStatement(Bakiyesorgu);
        preparedStatement.setInt(1, Kullanici_IdAl);
        ResultSet rs = preparedStatement.executeQuery();
        
        while (rs.next()) {
 
            bakiye = rs.getFloat("Bakiye");
            
            
        }
    } catch (SQLException ex) {
        Logger.getLogger(BankaDB.class.getName()).log(Level.SEVERE, null, ex);
    }
    
   
    return bakiye;
    
       
}
    
    
 
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    public void ParaCek(float paraCek,float bakiye,int Kullanici_Id){
        
        
        if(bakiye<paraCek){
        
        String message="Kullanicimizin Bakiyesinde mevcut miktarda para yoktur... ";
        
          JOptionPane.showMessageDialog(new HesapPencere(), message);  
        
        
        }else{
        
        
        
        
            try {
                float yeniBakiye=bakiye-paraCek;
                
                
                
                String sorguParaCek="UPDATE kullanicilar SET Bakiye=? WHERE Kullanici_Id=?";
                
                
               preparedStatement= con.prepareStatement(sorguParaCek);
                
                preparedStatement.setFloat(1, yeniBakiye);
                preparedStatement.setInt(2, Kullanici_Id);
                
                               
                preparedStatement.executeUpdate();
                
                
            } catch (SQLException ex) {
                Logger.getLogger(BankaDB.class.getName()).log(Level.SEVERE, null, ex);
               
            }
        
           
    
    
    
        }
    
    }
    
    public void paraYatir(float paraYatir,float bakiye,int Kullanici_Id){
    
    
     
        
        
        
        
            try {
                float yeniBakiye=bakiye+paraYatir;
                
                
                
                String sorguParaYatir="UPDATE kullanicilar SET Bakiye=? WHERE Kullanici_Id=?";
                
                
               preparedStatement= con.prepareStatement(sorguParaYatir);
                
                preparedStatement.setFloat(1, yeniBakiye);
                preparedStatement.setInt(2, Kullanici_Id);
                
                               
                preparedStatement.executeUpdate();
                
                
            } catch (SQLException ex) {
                Logger.getLogger(BankaDB.class.getName()).log(Level.SEVERE, null, ex);
               
            }
    
    
    
    
    
    
    }
    
    public void HesapHareketleriGucelle(int Kullanici_id,float toplamBakiye,float para_aktarimi){
    
    String sorguHesapHareketleri="INSERT INTO hesap_hareketleri(Kullanici_Id,Toplam_Bakiye,Para_Aktarimi,Degisiklik_Tarihi) VALUES(?,?,?,?)";
    LocalDate tarih=LocalDate.now();
    
    
        try {
            preparedStatement=con.prepareStatement(sorguHesapHareketleri);
            preparedStatement.setInt(1,Kullanici_id);
            preparedStatement.setFloat(2,toplamBakiye);
            preparedStatement.setFloat(3,para_aktarimi);
            preparedStatement.setString(4,String.valueOf(tarih));

            preparedStatement.executeUpdate();
            
        } catch (SQLException ex) {
            Logger.getLogger(BankaDB.class.getName()).log(Level.SEVERE, null, ex);
        }
    
    
    
    
    
  
    }
    
    public void KullaniciSil(int KullaniciID,String KullaniciAdi,String Parola){
    
    String kullaniciSilSorgu="Delete from kullanicilar WHERE Kullanici_Id=? AND Kullanici_Adi=? AND Parola=?";
    
        try {
            preparedStatement=con.prepareStatement(kullaniciSilSorgu);
            preparedStatement.setInt(1,KullaniciID);
            preparedStatement.setString(2, KullaniciAdi);
            preparedStatement.setString(3, Parola);
            preparedStatement.executeUpdate();
        } catch (SQLException ex) {
            Logger.getLogger(BankaDB.class.getName()).log(Level.SEVERE, null, ex);
        }
    
    
    
    
    
    
    
    }
    
    
    public void HesapKullaniciSil(int KullaniciID){
    
     String kullaniciSilSorgu="Delete from hesap_hareketleri WHERE Kullanici_Id=? ";
    
        try {
            preparedStatement=con.prepareStatement(kullaniciSilSorgu);
            preparedStatement.setInt(1,KullaniciID);
          
            preparedStatement.executeUpdate();
        } catch (SQLException ex) {
            Logger.getLogger(BankaDB.class.getName()).log(Level.SEVERE, null, ex);
        }
    
    
    }
    
    
    
 public void HesapHareketleriTabloGetir(int kullaniciId){
JFrame frame = new JFrame("Hesap Hareketleri");
DefaultTableModel model = new DefaultTableModel();
    model.addColumn("Toplam Bakiye");
    model.addColumn("Para Aktarımı");
    model.addColumn("Değişiklik Tarihi");

    String sorguHesapHareketleriTablo="SELECT * FROM hesap_hareketleri WHERE Kullanici_Id = ?";
    try {
     
         preparedStatement = con.prepareStatement(sorguHesapHareketleriTablo);
        preparedStatement.setInt(1, kullaniciId);
        ResultSet rs = preparedStatement.executeQuery();
        
        while (rs.next()) {
          
            float toplamBakiye = rs.getFloat("Toplam_Bakiye");
            float paraAktarimi = rs.getFloat("Para_Aktarimi");
            String degisiklikTarihi = rs.getString("Degisiklik_Tarihi");
            
            model.addRow(new Object[]{toplamBakiye, paraAktarimi, degisiklikTarihi});
        }
        
       
    } catch (SQLException ex) {
        Logger.getLogger(HesapPencere.class.getName()).log(Level.SEVERE, null, ex);
    }
    
    JTable table = new JTable(model);
    JScrollPane scrollPane = new JScrollPane(table);
    frame.add(scrollPane, BorderLayout.CENTER);
    frame.setSize(800, 400);
    frame.setVisible(true);


}
 
 

    
    public void KullanicilariGetirTablo(){
    
 JFrame frame = new JFrame("Kullancilar");
DefaultTableModel model = new DefaultTableModel();
    model.addColumn("Kullanici_Id");
    model.addColumn("Kullanici_Adi");
    model.addColumn("Parola");
    model.addColumn("Bakiye");
    model.addColumn("Kayit_Tarihi");

String sorguKullanicilariGetir="SELECT * FROM kullanicilar ";
    
        try {
            preparedStatement = con.prepareStatement(sorguKullanicilariGetir);
            
            
            
             
        ResultSet rs = preparedStatement.executeQuery();
        
            
            
            
              while (rs.next()) {
          
                  int Kullanici_Id=rs.getInt("Kullanici_Id");
                  String Kullanici_Adi=rs.getString("Kullanici_adi");
                  String Parola=rs.getString("Parola");
                  float Bakiye = rs.getFloat("Bakiye");
                  String Kayit_Tarihi = rs.getString("Kayit_Tarihi");
            
            model.addRow(new Object[]{Kullanici_Id,Kullanici_Adi,Parola,Bakiye,Kayit_Tarihi});
        }
        
            
        } catch (SQLException ex) {
            Logger.getLogger(BankaDB.class.getName()).log(Level.SEVERE, null, ex);
        }
      
   
    
    JTable table = new JTable(model);
    JScrollPane scrollPane = new JScrollPane(table);
    frame.add(scrollPane, BorderLayout.CENTER);
    frame.setSize(800, 400);
    frame.setVisible(true);
    
    
    
    
    }
    
    
    
    
 public void KullaniciAdiGuncelle(int KullaniciID,String YeniKullaniciAdi){
     
     String KullaniciAdiGuncelleSorgu="UPDATE kullanicilar SET Kullanici_Adi=? where Kullanici_Id=?";
     
        try {
            preparedStatement=con.prepareStatement(KullaniciAdiGuncelleSorgu);
            preparedStatement.setString(1, YeniKullaniciAdi);
            preparedStatement.setInt(2, KullaniciID);
            preparedStatement.executeUpdate();
            
            
        } catch (SQLException ex) {
            Logger.getLogger(BankaDB.class.getName()).log(Level.SEVERE, null, ex);
        }
     
     
 
 }   
    
    
     
 public void BakiyeGuncelle(int KullaniciID,float YeniBakiye){
     
     String BakiyeGuncelleSorgu="UPDATE kullanicilar SET Bakiye=? where Kullanici_Id=?";
     
        try {
            preparedStatement=con.prepareStatement(BakiyeGuncelleSorgu);
            preparedStatement.setFloat(1,YeniBakiye );
            preparedStatement.setInt(2, KullaniciID);
            preparedStatement.executeUpdate();
            
            
        } catch (SQLException ex) {
            Logger.getLogger(BankaDB.class.getName()).log(Level.SEVERE, null, ex);
        }
     
     
 
 }
 
 
 public void    ParolaGuncelle(int KullaniciID,String YeniParola){
     
     String ParolaGuncelleSorgu="UPDATE kullanicilar SET Parola=? where Kullanici_Id=?";
     
        try {
            preparedStatement=con.prepareStatement(ParolaGuncelleSorgu);
            preparedStatement.setString(1,YeniParola );
            preparedStatement.setInt(2, KullaniciID);
            preparedStatement.executeUpdate();
            
            
        } catch (SQLException ex) {
            Logger.getLogger(BankaDB.class.getName()).log(Level.SEVERE, null, ex);
        }
     
     
 
 }   
       
       
    
    
    
    
    
    
    
}
    
    
    
    
    
    

    
    
    





    
    
    
    
    
    
    
    
    
    

