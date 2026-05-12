import com.alibaba.excel.annotation.ExcelProperty;

public class neodata {

    @ExcelProperty("进程名")
    private String gamename;
    @ExcelProperty("总时长")
    private String time;

    public neodata() {
    }

    public neodata(String gamename, String time) {
        this.gamename = gamename;
        this.time = time;
    }

    @Override
    public String toString() {
        return "neodata{" +
                "gamename='" + gamename + '\'' +
                ", time='" + time + '\'' +
                '}';
    }

    public String getGamename() {
        return gamename;
    }

    public void setGamename(String gamename) {
        this.gamename = gamename;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }
}
