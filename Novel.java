public class Novel {

    private String title, author, genre;
    private int ISBN;
    private double price;

    public Novel() {

        title = "kesandung";
        author = "jarwo";
        genre = "aman";

        ISBN = 978-602-8519-93-9;

        price = 52.000;


    }

    public Novel(String t, String a, String g, int mpg) {
        title = t;
        author = a;
        genre = g;
    }

    //Getter
    public String getauthor() {
        return author;
    }

    public String gettitle() {
        return title;
    }

        public String getgenre() {
        return genre;
    }

        public int getISBN() {
        return ISBN;
    }

        public double getprice() {
        return price;
    }



    public void settitle(String t) {
        title = t;
    }

    public void setauthor(String a) {
        author = a;
    }

        public void setgenre(String g) {
        genre = g;
    }

        public void setISBN(int I) {
        ISBN = I;
    }

        public void setprice(double p) {
        price = p;
    }

    public void display() {
        System.out.println("title: " + title);
        System.out.println("author: " + author);
        System.out.println("genre: " + genre);
        System.out.println("ISBN: " + ISBN);
        System.out.println("price: " + price);
    }



}
    

