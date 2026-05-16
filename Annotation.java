import java.lang.annotation.*;
public class Annotation {
    //// Data about data - meta data ----- > Annotation
    /// in  - built annotations
    /// @Override
    /// @Deprecated
    /// @SuppressWarnings
    /// @FunctionalInterface
    /// custom annotation
    @Target(ElementType.TYPE)
    @interface ClassAnno{
         int nofields() default 1;  /// Annotation field
         int nomethods() default 1;          
    }
    /// marker - 0 af and Single member annotation - 1 af
    /// Applying annotation
    @ClassAnno(nofields = 2, nomethods = 2)
    /// target annotation
    /// to apply annotation at a particular element of code elements can be class method and field
    /// type annotation
    @Target(ElementType.TYPE_USE)  // annotation that can be applied on data types, return types, class types
    @interface MyAnno{
        String value();
    } 

    public static @MyAnno("Return type") int print(String s) {
        System.out.println("\n" + s);
        return 0;
    }
    public static void main(String[] args){
        @MyAnno("Variable type") int a = 5;
        System.out.println("All about annotation");
    }
}
/// repeatable annotation
/// to apply annotation on a particular element multiple times
@Repeatable(Roles.class)
@interface Role{
    String value();
}
@interface Roles{
    Role[] value();
}
@Role("Teacher")
@Role("Student")
class Access{
    String id;
    String name;
    public Access(String id, String name){
        this.id = id;
        this.name = name;
    }
    @Override
    public String toString(){
       return ("Name : " + name + " Id : " + id);
    }
}
