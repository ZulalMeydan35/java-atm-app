import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner kb = new Scanner(System.in);

        int kayitli_sifre = 1234;
        int sifre;

        double bakiye = 12000;
        double ikinci_bakiye = 10000;

        System.out.println("Merhaba Kullanici");
        System.out.println("Şifrenizi giriniz:");

        sifre = Integer.parseInt(kb.nextLine());

        if (sifre != kayitli_sifre) {
            System.out.println("Hatalı giriş yaptınız");
            return;
        }

        System.out.println("Hoşgeldiniz");

        int islem = 0;

        do {
            System.out.println("\nİşlem seçiniz:");
            System.out.println("1- Para Çek");
            System.out.println("2- Para Yatır");
            System.out.println("3- Para Gönder");
            System.out.println("4- Bakiye Görüntüle");
            System.out.println("0- Çıkış");

            islem = Integer.parseInt(kb.nextLine());

            switch (islem) {

                case 1:
                    System.out.println("Ne kadar çekmek istersiniz?");
                    double cek = Double.parseDouble(kb.nextLine());

                    bakiye -= cek;
                    System.out.println("Yeni bakiye: " + bakiye);
                    break;

                case 2:
                    System.out.println("Ne kadar yatırmak istersiniz?");
                    double yatir = Double.parseDouble(kb.nextLine());

                    bakiye += yatir;
                    System.out.println("Yeni bakiye: " + bakiye);
                    break;

                case 3:
                    System.out.println("Ne kadar göndermek istersiniz?");
                    double gonder = Double.parseDouble(kb.nextLine());

                    bakiye -= gonder;
                    ikinci_bakiye += gonder;

                    System.out.println("Yeni bakiye: " + bakiye);
                    System.out.println("Gönderilen hesap bakiye: " + ikinci_bakiye);
                    break;

                case 4:
                    System.out.println("Bakiye: " + bakiye);
                    break;

                case 0:
                    System.out.println("Çıkış yapılıyor...");
                    break;

                default:
                    System.out.println("Geçersiz işlem");
            }

        } while (islem != 0);

        kb.close();
    }
}