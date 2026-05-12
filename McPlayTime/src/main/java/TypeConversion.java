import java.util.ArrayList;
import java.util.Arrays;
import java.util.*;
import java.util.stream.*;

public class TypeConversion {
    public static ArrayList StringtoLista(String a){
        ArrayList arrayList = new ArrayList(Arrays.asList(a.split(",")));
        System.out.println(arrayList);  //[1, 3, 5, 9]
        return arrayList;
    }
    public static List StringtoListb(String a){
        //String name="自己业务代码";
        List<String> List= Stream.iterate(0, n->++n).limit(a.length()).map(n->""+a.charAt(n)).collect(Collectors.toList());
        return  List;
    }
}
