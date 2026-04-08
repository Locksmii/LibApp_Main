import java.util.ArrayList;

public class BookRepository {
    private ArrayList<Book> books = new ArrayList<>();// creates an instance of books

    public BookRepository(){
        books.add(new Book( "83471", "The dead of night", "Horror", null, "S.K. Eleton",10,7));
        books.add(new Book( "25274", "Castles and Crenellations", "Historical", null, "S.K. Johsnson",8,5));
        books.add(new Book( "51573", "The Knight's Sword", "Fantasy", null, "A.J. Cooper",12,9));
        books.add(new Book( "39662", "Time of Night", "Romance", null, "A.U. Ring",6,3));
        books.add(new Book( "48831", "Castle Siege", "Historical", null, "N.N. Blacksmith",7,2));
        books.add(new Book( "61522", "Night and Day", "Mystery", null, "Q.Z. Bizar",9,0));
        books.add(new Book( "06917", "Never Time", "Thriller", null, "P.B Jelliton",15,15));

    }

    public Book findByIsbn(String isbn){
        for(Book book : books){
            if(book.getIsbn().equals(isbn)){
                return book;
            }
        }
        return null;
    }

    public ArrayList<Book> findByTitle(String keyword){
        ArrayList<Book> booksFound = new ArrayList<>();
        for(Book book : books){
            if(book.getTitle().toLowerCase().contains(keyword.toLowerCase())){
                booksFound.add(book);
            }
        }
        return booksFound;
    }
}
