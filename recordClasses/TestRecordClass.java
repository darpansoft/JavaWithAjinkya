package recordClasses;

/**
 *  
 */

public class TestRecordClass {
    public record  Tiger(int i, String name) {
        // record classes are classes need to temporary hold and send the data , 
        // Java record classes can be used as Data Transfer Objects (DTOs) and read-only query projections 
        // in a DAO layer, though they are usually 
        // not a full replacement for a DAO class itself.
}
     public static void main(String []args) {
        Tiger t= new Tiger(10, "Shrof");
        System.out.println(t);
    }


}
