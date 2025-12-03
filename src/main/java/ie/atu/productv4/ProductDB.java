package ie.atu.productv4;



public class ProductDB {
    public static Product getProduct(String productCode) {

        Book myBook = null;
        Software mySoftware = null;
        Product myProduct = null;
        Music myMusic = null;


        if (productCode.equalsIgnoreCase("java")) {
            myBook = new Book();
            myBook.setCode(productCode);
            myBook.setDescription("ATU Java Programming");
            myBook.setPrice(57.50);
            myBook.setAuthor("Joe Brown");
            myProduct = myBook;
        } else if (productCode.equalsIgnoreCase("jsp")) {
            myBook = new Book();
            myBook.setCode(productCode);
            myBook.setDescription("Java Servlets and JSP");
            myBook.setPrice(57.50);
            myBook.setAuthor("Mike White");
            myProduct = myBook;

        } else if (productCode.equalsIgnoreCase("mysql")) {
            myBook = new Book();
            myBook.setCode(productCode);
            myBook.setDescription("Lennon's MySQL");
            myBook.setPrice(54.50);
            myBook.setAuthor("Jim Lennon");
            myProduct = myBook;

        }

        if (productCode.equalsIgnoreCase("studios")) {
            mySoftware = new Software();
            mySoftware.setCode(productCode);
            mySoftware.setDescription("Visual Studios");
            mySoftware.setPrice(57.50);
            mySoftware.setVersion("Microsoft 1.1");
            myProduct = mySoftware;

        } else if (productCode.equalsIgnoreCase("eclipse")) {
            mySoftware = new Software();
            mySoftware.setCode(productCode);
            mySoftware.setDescription("Build Java apps");
            mySoftware.setPrice(57.50);
            mySoftware.setVersion("Eclipse Neon");
            myProduct = mySoftware;

        } else if (productCode.equalsIgnoreCase("oracle")) {
            mySoftware = new Software();
            mySoftware.setCode(productCode);
            mySoftware.setDescription("Latest MySQL");
            mySoftware.setPrice(54.50);
            mySoftware.setVersion("Oracle 3.0");
            myProduct = mySoftware;
        }


        if (productCode.equalsIgnoreCase("pink")) {
            myMusic = new Music();
            myMusic.setCode(productCode);
            myMusic.setDescription("wish you were here");
            myMusic.setPrice(8.00);
            myMusic.setArtist("pink floyd");
            myMusic.setLabel("Part of the Columbia Group");
            myProduct = myMusic;

        } else if (productCode.equalsIgnoreCase("jammy")) {
            myMusic = new Music();
            myMusic.setCode(productCode);
            myMusic.setDescription("why so complicated");
            myMusic.setPrice(5.00);
            myMusic.setArtist("spread");
            myProduct = myMusic;

        } else if (productCode.equalsIgnoreCase("sun")) {
            myMusic = new Music();
            myMusic.setCode(productCode);
            myMusic.setDescription("light shining");
            myMusic.setPrice(6.00);
            myMusic.setArtist("bright");
            myProduct = myMusic;
        }
        return myProduct;

    }
}