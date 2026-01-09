import java.io.File;
import java.util.HashMap;
import java.util.Map;

public class FileData {
    private String name;
    private String path;
    private long size;

    private File file;

    FileData(File file){
        this.file = file;
    }

    private String getPath(){
        return this.file.getAbsolutePath();
    }

    private String getName(){
        return this.file.getName();
    }

    private long getSize(){
        return this.file.length();
    }

    // static public void printData(){
    //     System.out.println(this.toString());
    // }

    @Override
    public String toString() {
        return String.format("-----------------%s----------------\n\tpath:%s\n\tsize:%d\n", this.getName(), this.getPath(), this.getSize());
    }
}
