import com.alibaba.excel.EasyExcel;
import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

public class writeneodata {
    @Test
    public void write(){
        String name = "neodata.xlsx";
        List<neodata> neodata = new ArrayList<>();
        neodata user = new neodata("System","0分钟");
        neodata.add(user);
        EasyExcel.write(name,neodata.class).sheet("bin").doWrite(neodata);
    }
    //neodata{gamename='System', time='0'}
    public void morewrite(List<String> gamenames,List<String> gametimes){
        String name = "neodata.xlsx";
        //长度判断为相等
        if(gamenames.size()!=gametimes.size()){
            System.out.println("error");
        }

        List<neodata> list = new ArrayList<>();
        for (int a = 0 ; a<gamenames.size();a++){
            neodata data = new neodata(gamenames.get(a),gametimes.get(a));
            list.add(data);
        }
        EasyExcel.write(name,neodata.class).sheet("bin").doWrite(list);



    }
    public void add (List<neodata> minecraft){
        String name = "neodata.xlsx";
        EasyExcel.write(name,neodata.class).sheet("bin").doWrite(minecraft);
    }
}
