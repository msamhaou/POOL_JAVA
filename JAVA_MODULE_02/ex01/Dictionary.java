import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.io.Writer;

public class Dictionary {
    private FileData file;
    private FileData fileTwo;

    

    Dictionary(File file, File fileTwo){
        this.file = new FileData(file);
        this.fileTwo = new FileData(fileTwo);
    }


    public void Write(Writer writer){
        try(BufferedWriter bufferedWriter = new BufferedWriter(writer)){
            bufferedWriter.write(this.file.toString());
            bufferedWriter.write(this.fileTwo.toString());
        }catch(IOException exception){
            System.err.println("Error : " + exception.getMessage());
            System.exit(-1);
        }
        
    }

}
