import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.context.AnalysisContext;
import com.alibaba.excel.event.AnalysisEventListener;
import org.apache.commons.lang3.tuple.ImmutableTriple;
import org.apache.commons.lang3.tuple.Triple;
import org.junit.Test;
import java.util.ArrayList;
import java.util.List;

public class readneodata {

    public static Triple<List<neodata>,List<String>,List<String>> read(){
        String name = "neodata.xlsx";
        List<neodata> minecraft = new ArrayList<>();
        List<String> gamenames = new ArrayList<>();
        List<String> gametimes = new ArrayList<>();

        EasyExcel.read(name, neodata.class, new AnalysisEventListener<neodata>() {
            char ch;
            String str;
            @Override
            public void invoke(neodata neodata, AnalysisContext analysisContext) {
                StringBuilder a = new StringBuilder();
                StringBuilder char1 = new StringBuilder();
                StringBuilder char2 = new StringBuilder();
                a.append(neodata);
                //---------------------------------------------------------------------------------
                int times = 1;
                int long2 = a.length();
                for(int long1 = 0 ;long1<long2;long1++){

                    ch = a.charAt(0);
                    str  = String.valueOf(ch);
                    if(times%2>0){
                        if(str.equals("'")){
                            times = times+1;
                        }
                        a.delete(0,1);

                    }else if(times/2==1){

                        char1.append(str);
                        a.delete(0,1);
                        if(str.equals("'")){
                            times++;
                            char1.reverse();
                            char1.delete(0,1);
                            char1.reverse();
                        }

                    }else if(times/2==2){
                        char2.append(str);
                        a.delete(0,1);
                        if(str.equals("'")){
                            times++;
                            char2.reverse();
                            char2.delete(0,1);
                            char2.reverse();
                        }

                    }

                }
                String char11 = char1.toString();
                String char22 = char2.toString();

                neodata user = new neodata(char11,char22);

                gamenames.add(char11);
                gametimes.add(char22);
                minecraft.add(user);


            }

            @Override
            public void doAfterAllAnalysed(AnalysisContext analysisContext) {

            }
        }).sheet().doRead();

        //neodata{gamename='System', time='0'}
        //System.out.println(minecraft.get(0));
        //return minecraft;
        return ImmutableTriple.of(minecraft,gamenames,gametimes);
    }

}
