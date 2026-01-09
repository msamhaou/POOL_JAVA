import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Reader;
import java.util.ArrayList;
import  java.util.List;
import java.io.File;

class Program{

    private static Vector FileToVector(Reader reader) throws IOException{
        List<Integer> vector = new ArrayList<>();
        char[] Buffer = new char[4];
        int readed = reader.read(Buffer,0,4);
        while (readed != -1){
            for (int i = 0; i < Buffer.length; i++)
                vector.add((int)Buffer[i]);
            readed = reader.read(Buffer,0,4);
        }
        return new Vector(vector);
    }

    private static void size_check(File file){
        long length = file.length();
        String value = length > 1000 ? length/1000 + " MB" : length + " B";
        if (length > 10000){
            System.err.println("Ivalid file size : " + value);
            System.exit(-1);
        }
    }


    public static  void main(String[] args){

        System.out.println(System.getProperty("user.dir"));
        File f1 = new File(args[0]);
        File f2 = new File(args[1]);
        size_check(f2);
        size_check(f1);
        Dictionary dictionary = new Dictionary(f1, f2);
        
        try
        (
                FileWriter writer = new FileWriter("dictionary.txt");
                FileReader file = new FileReader(f1);
                FileReader file2 = new FileReader(f2);
        )
        {
            dictionary.Write(writer);
            Vector vectorOne = FileToVector(file);
            Vector vectorTwo = FileToVector(file2);

            double similarity = vectorOne.dot(vectorTwo) / (vectorOne.magnitude() * vectorTwo.magnitude());
            System.out.println(similarity);
        }catch(IOException E){
            System.out.println(E.getMessage());
        }
    }
}