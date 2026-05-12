import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;

import org.apache.commons.lang3.tuple.ImmutableTriple;
import org.apache.commons.lang3.tuple.Triple;

public class file {
    //获取程序位置
    public static String file1(){
        System.out.println("请输入此程序名称,请使用复制粘贴输入,名称中需包含后缀否则无法自启动");
        Scanner name = new Scanner(System.in);
        String names = name.nextLine();
        File directory = new File(names);
        String files = directory.getAbsolutePath();
        return files ;
    }
    //处理testlist返回值
    public static Triple<List<String>,List<String>,List<String>> piddispose(){
        List<String> a1 = new ArrayList<>();
        List<String> a2 = new ArrayList<>();
        List<String> a3 = new ArrayList<>();
        List<String> a4 = new ArrayList<>();
        //List<String> a5 = new ArrayList<>();
        TypeConversion type = new TypeConversion();
        int [] c = {99,99,99,99,99};
        try {
            int number = 0;
            // 调用CMD命令
            String command1 = "tasklist" ;
            Process process = Runtime.getRuntime().exec(command1);
            // 获取命令输出结果
            InputStream inputStream = process.getInputStream();
            BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream, "GBK")); // 设置编码为GBK
            String line;
            while ((line = reader.readLine()) != null) {
                number++;
                //输出返回值
                //System.out.println(line);
                if(number==3){
                    List<String> a = type.StringtoListb(line);

                    c[4] = a.size();
                    int aa = 0;//记录已操作数量
                    int bb = 0;//记录空格数量
                    for(int asdf = 6 ; asdf != 5; asdf ++  ){
                        if (a.get(0).equals(" ")){
                            c[bb] = aa;
                            bb++;
                        }
                        aa++;
                        a.remove(0);
                        asdf = bb;

                    }

                    //System.out.println(c);
                }
                if(number>3){
                    List<String> aa = type.StringtoListb(line);
                    StringBuilder ab = new StringBuilder(new String());
                    //List ac = new ArrayList<>();
                    //ac = aa;
                    //ac.remove(c[0],)
                    //将映像名称写入a1
                    for(int www = c[0];www<c[4];www++){
                        aa.remove(c[0]);
                    }
                    for(int a = 0 ;a<aa.size();a++){
                        if(!aa.get(a).equals(" ")){
                            ab.append(aa.get(a));

                        }
                    }
                    int number1 = 0;
                    for(int www = 0;www<a1.size();www++){
                        if (a1.get(www) == ab.toString()){
                            number1++;
                        }
                    }
                    if (number1==0){
                        a1.add(ab.toString());
                    }
                    //System.out.println(a1);
                    //将pid写入a2
                    ab = new StringBuilder(new String());
                    //aa = aa;
                    aa = type.StringtoListb(line);
                    for(int www = c[1];www<c[4];www++){
                        aa.remove(c[1]);
                    }
                    for(int www = 0;www<c[0];www++){
                        aa.remove(0);
                       // if (aa.get(www).equals(" ")){
                        //
                       // }
                    }

                    for(int www = c[0];www<c[1];www++){
                        if (aa.get(0).equals(" ")){
                            aa.remove(0);
                        }
                    }
                    for(int www = 0;www<aa.size();www++){
                        if (!aa.get(www).equals(" ")){
                            ab.append(aa.get(www));
                        }
                    }
                    if (number1==0){
                        a2.add(ab.toString());
                    }
                    //System.out.println(a2);
                    //将会话名写入a3
                    ab = new StringBuilder(new String());
                    //aa = aa;
                    aa = type.StringtoListb(line);
                    for(int www = c[2];www<c[4];www++){
                        aa.remove(c[2]);
                    }
                    for(int www = 0;www<c[1];www++){
                        aa.remove(0);
                    }
                    for(int www = 0;www<aa.size();www++){
                        if (!aa.get(www).equals(" ")){
                            ab.append(aa.get(www));
                        }
                    }
                    if (number1==0){
                        a3.add(ab.toString());
                    }
                    //System.out.println(a3);
                    //将内存占用写入a4
                    ab = new StringBuilder(new String());
                    //aa = aa;
                    aa = type.StringtoListb(line);
                    for(int www = 0;www<c[3];www++){
                        aa.remove(0);
                    }
                    for(int www = 0;www<aa.size();www++){
                        if (!aa.get(www).equals(" ")&!aa.get(www).equals(",")){
                            ab.append(aa.get(www));
                        }
                    }
                    if (number1==0){
                        a4.add(ab.toString());
                    }
                    //System.out.println(a4);
                }
            }
            // 等待命令执行完成
            process.waitFor();
        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
        //不返回内存占用值
        return ImmutableTriple.of(a1,a2,a3);
    }
    //-----------------------------------------------------------------------------------------------

    public static void filetxt(String s) throws IOException{
        FileOutputStream bin = new FileOutputStream("mode1.txt");
        bin.write(s.getBytes());
    }
    public static void filetxt() throws IOException {
        FileOutputStream bin = new FileOutputStream("mode1.txt");
        //1:开机自启动2:开启服务类型程序的记录3:多重记录模式初始化信息
        /*
        * 4:时间单位 0:s异常/未配置 1:分钟 2:小时
        * 5:时间间隔 0:15秒 1:30秒 2:45秒 3:1分钟 4: 3分钟 5: 5分钟 6:10分钟 7:20分钟 8:40分钟 9:1小时
        *
        *
        *
        *
        * */
        //0==flase 1==true
        bin.write("000000000000000".getBytes());
    }
    public static String[] readtxt() throws IOException{
        FileInputStream bin = new FileInputStream("mode1.txt");
        String[] sb = new String[15];
        int a = 0;
        int number;
        while ((number=bin.read())!=-1){
            //sb.append((char)number);
            sb[a] = String.valueOf((char)number);
            a++;
        }
        //al.set(0,6);
        //System.out.println(sb);
        bin.close();
        return sb;
    }



}
