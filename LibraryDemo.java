
package louis.corsework1;


/**
 * 
 * @author STUDENT
 */

public class LibraryDemo {
    
    public static void main(String[] args) {
       
        Library library = new Library();        
        Member member1= new Member("Mr001","James");
        Member member2 = new Member("mr002","Tom");
        
        library.registerMember(member1);
        library.registerMember(member2);
        
        Book book1 = new Book("ISBN001","Betrayal in the city","Francis Imbuga");
        Book book2 = new Book("ISBN002","Return of Mgofu","Francis Imbuga");
        Book book3 = new Book("ISBN003","Geography of the World");
        
        library.addBook(book1);
        library.addBook(book2);
        library.addBook(book3);
        
        //Output state before excecution
        System.out.println("===Library state Before transaction");
        library.displayStatus();
        
        //excecution piprline testing system bounds
        System.out.println("===Transactions proceedings===");
        library.lendBook("Mr001","ISBN001");
        library.lendBook("Mr002","ISBN003");
        
        //Rule enforcer verification: attempting to grab a book that is already out
        System.out.println("/n[testing core restriction validation edge-case]");        
        library.lendBook("Mr002","ISBN001");
        
        //process a return
         System.out.println("/n[testing processing return pipeline]"); 
         library.lendBook("Mr001","ISBN001");
        
        //verify book availability state returns tonormal after collection
        System.out.println("/n[re-testing borrow seuence post-release]");
        library.lendBook("Mr002","ISBN001");
        
        System.out.println("===Final state after transaction===");
        library.displayStatus();
        
    }
        
    
    
}
