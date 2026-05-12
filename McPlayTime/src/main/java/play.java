import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class play {
    public static void main(String[] args) throws IOException {
        File modeon = new File("addmode.on");
        File modeoff = new File("addmode.off");
        if (!modeon.exists()&!modeoff.exists()){
            modeoff.createNewFile();
            anvanced();
        }else if(!modeon.exists()){
            anvanced();
        }else{
            addmode();
            modeon.renameTo(modeoff);
        }



    }
    public static void anvanced() throws IOException {
        //导入全局记录模式
        neomode neomode = new neomode();
        file file = new file();
        readneodata readneodata = new readneodata();
        writeneodata writeneodata = new writeneodata();
        //初始化mode1.txt
        //file.filetxt();
        //-------------------------------------------------------------
        neomode.neomode();

    }
    public static void addmode() throws IOException{

        neomode neomode = new neomode();
        file file = new file();
        readneodata readneodata = new readneodata();
        writeneodata writeneodata = new writeneodata();

        System.out.println("配置更改模式");
        System.out.println("添加需记录的进程");
        System.out.println("请输入进程名");
        System.out.println("例如:java.exe");
        Scanner a02 = new Scanner(System.in);
        String mode02 = a02.nextLine();
        neodata user = new neodata(mode02, "0分钟");

        List<neodata> minecraft = readneodata.read().getLeft();
        minecraft.add(user);
        writeneodata.add(minecraft);
    }
}
