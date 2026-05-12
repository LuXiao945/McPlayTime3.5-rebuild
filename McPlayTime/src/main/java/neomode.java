import java.io.*;

import java.util.ArrayList;

import java.util.List;
import java.util.Scanner;

public class neomode {

    public static void neomode() throws IOException {
        File F = new File("mode1.txt");
        if (!F.exists()) {
            file.filetxt();
        }



        //获取配置文件
        String[] config = file.readtxt();

        //初始化文件 a1为程序名称,a2为pid,a3为会话名
        readneodata readneodata = new readneodata();
        writeneodata writeneodata = new writeneodata();
        file file = new file();


        //检测曾经是否使用过多重记录模式,未使用则初始化
        if (config[2].equals("0")){
            //初始化时间单位
            System.out.println("由于您是第一次使用该模式，请根据提示完成初始化");
            System.out.println("请选择时间单位:1:分钟");//2:小时
            //Scanner si = new Scanner(System.in);
            //char si = new Scanner(System.in).nextInt();
            //String[] s = file.readtxt();
            config[3] = new Scanner(System.in).nextLine();
            //StringBuilder sb1 = new StringBuilder();
            //for (int sb =0 ;sb<s.length;sb++){
            //sb1.append(s[sb]);
            //}
            //file.filetxt(sb1.toString());
            //初始化表格
            writeneodata.write();
            //初始化记录时间间隔
            System.out.println("请选择记录时间间隔");
            System.out.println("数值越小cpu负载越大,时间越精确");
            System.out.println("3:1分钟 4: 3分钟 5: 5分钟 6:10分钟 7:20分钟 8:40分钟 9:1小时");//       0:15秒 1:30秒 2:45秒
            System.out.println("7;8;9不建议");
            config[4] = new Scanner(System.in).nextLine();
            //将多重记录模式检测位回写
            config[2] = "1";
            //回写配置文件
            StringBuilder number = new StringBuilder();
            for (int time = 0;time < config.length;time++){
                number.append(config[time]);
            }
            file.filetxt(number.toString());
        }


        List<String> gamenames = readneodata.read().getMiddle();
        List<String> gametimes = readneodata.read().getRight();


        //初始化时间
        //StringBuilder olddata = new StringBuilder(formattStr(new Date()));
        //olddata.delete(0,7);
        //创建数组，承接时间
        //日期,时,分
        //00,00,00
        /*
        int[] time = new int[3];
        time[0] = (olddata.charAt(8)-'0')*10+(olddata.charAt(9)-'0');
        time[1] = (olddata.charAt(11)-'0')*10+(olddata.charAt(12)-'0');
        time[2] = (olddata.charAt(14)-'0')*10+(olddata.charAt(15)-'0');
        System.out.println(olddata);
        */

        //numbers第一次读到设置为1,再次读到加时间
        //check防止在有多个名称相同的进程
        List<Integer> numbers = new ArrayList<>();
        //List<Integer> check = new ArrayList<>();
        for (int b = 0;b<gametimes.size();b++){
            //check.add(0);
            numbers.add(0);
        }
        //numbers第一次读到设置为1,再次读到加时间
        //check防止在有多个名称相同的进程
        //List<Integer> numbers = new ArrayList<>();
        List<Integer> check = new ArrayList<>();
        for (int b = 0;b<gametimes.size();b++){
            check.add(0);
            //numbers.add(0);
        }
        //软件关闭检测
        List<Integer> DetectionExeClose = new ArrayList<>();
        for (int b = 0;b<gametimes.size();b++){
            DetectionExeClose.add(0);
            //numbers.add(0);
        }



        //-----------------------------------------------------
        //计时器
        //每x秒执行一次
        long timeInterval = 0;
        switch (Integer.parseInt(config[4])){
            //0:15秒 1:30秒 2:45秒 3:1分钟 4: 3分钟 5: 5分钟 6:10分钟 7:20分钟 8:40分钟 9:1小时
            //case 0:
                //timeInterval = 15000;
                //break;
           // case 1:
                //timeInterval = 30000;
               // break;
            //case 2:
               // timeInterval = 45000;
               // break;
            case 3:
                timeInterval = 60000;
                break;
            case 4:
                timeInterval = 180000;
                break;
            case 5:
                timeInterval = 300000;
                break;
            case 6:
                timeInterval = 600000;
                break;
            case 7:
                timeInterval = 1200000;
                break;
            case 8:
                timeInterval = 2400000;
                break;
            case 9:
                timeInterval = 3600000;
                break;
        }

        long finalTimeInterval = timeInterval;
        Runnable runnable = new Runnable() {
            @Override
            public void run() {
                while(true){
                    //初始化check&DetectionExeClose
                    for (int b = 0;b<check.size();b++){
                        check.set(b,0);
                        //numbers.add(0);
                    }
                    for (int b = 0;b<DetectionExeClose.size();b++){
                        DetectionExeClose.set(b,0);

                    }


                    List<String> a1 = file.piddispose().getLeft();
                    List<String> a2 = file.piddispose().getMiddle();
                    List<String> a3 = file.piddispose().getRight();
                    //-------------------------------------------------------------------------

                    //转换时间单位
                    for (int a = 0;a<gametimes.size();a++){
                        StringBuilder sb = new StringBuilder(gametimes.get(a));
                        sb.reverse();
                        if (sb.charAt(0)=='钟'){
                            sb.delete(0,2);
                            sb.reverse();
                            String s = sb.toString();
                            double d = Double.parseDouble(s);
                            d=d*60;
                            gametimes.set(a,String.valueOf(d));
                        }else if(sb.charAt(0)=='时'){
                            sb.delete(0,2);
                            sb.reverse();
                            String s = sb.toString();
                            double d = Double.parseDouble(s);
                            d=d*3600;
                            gametimes.set(a,String.valueOf(d));
                        }
                    }
                    //-----------------------------------------------------------------------------
                    //处理所有的记录名
                    for (int a = 0;a<gamenames.size();a++){
                        //处理所有读取的进程
                        for (int number = 0;number<a1.size();number++){
                            //判断读取的进程是否和记录名相等
                            if(a1.get(number).equals(gamenames.get(a))){



                                if (DetectionExeClose.get(a).equals(0)){
                                    System.out.println("检测到有需要记录的程序");
                                    DetectionExeClose.set(a,1);
                                }
                                if ((numbers.get(a)==0)&(check.get(a)==0)){
                                    numbers.set(a,1);
                                    check.set(a,1);
                                }else if ((numbers.get(a)==1)&(check.get(a)==0)){
                                    double d = Double.parseDouble(gametimes.get(a));

                                    //计算新时间并写入list
                                    d=d+finalTimeInterval/1000;
                                    gametimes.set(a,String.valueOf(d));

                                    check.set(a,1);
                                }
                            }
                        }
                        if (DetectionExeClose.get(a).equals(0)){
                            numbers.set(a,0);
                            System.out.println("检测到有被记录的程序关闭");
                        }
                    }
                    //--------------------------------------------------------



                    //---------------------------------------------------------
                    //修改gametimes时间格式
                    String timename = new String();
                    double divisor = 0;
                    switch (Integer.parseInt(config[3])){
                        //4:时间单位 0:s异常/未配置 1:分钟 2:小时
                        case 0:
                            System.out.println("error");
                            break;
                        case 1:
                            timename = "分钟";
                            divisor = 60;
                            break;
                        case 2:
                            timename = "小时";
                            divisor = 3600;
                            break;
                    }
                    for (int a = 0;a<gametimes.size();a++){

                        double d =Double.parseDouble(String.valueOf(new StringBuilder(gametimes.get(a))));
                        double dd = d%divisor;
                        d = d-dd;
                        gametimes.set(a, String.valueOf(d/divisor)+timename);
                    }

                    //将gametimes写入excel表格
                    writeneodata.morewrite(gamenames,gametimes);

                    System.out.println("软件正在运行,关闭请点-右上角叉");

                    try {
                        //同步延迟
                        Thread.sleep(finalTimeInterval);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                    //System.out.println("2");
                }
            }
        };
        //开始创建定时器
        Thread thread = new Thread(runnable);
        //开始执行
        thread.start();


    }

}
