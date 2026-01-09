import java.util.List;

public class Vector {
    private List<Integer> array;

    public Vector(List<Integer> arr) {
        this.array = arr;
    }

    public long dot(Vector vec){
        long res = 0;
        int i = 0;
        List<Integer> getedArray = vec.getArray();
        while (i < this.array.size() && i < getedArray.size()){
            res += (long)this.getArray().get(i) * (long)getedArray.get(i);
            i++;
        }
        return res;
    }

    public double magnitude(){
        long totalPowerOfTwo = 0;
        for (int i = 0; i < this.array.size(); i++){
            long res = (long)this.array.get(i) * (long)this.array.get(i);
            totalPowerOfTwo += res;
        }
        return Math.sqrt((double)totalPowerOfTwo);
    }

    public List<Integer> getArray(){
        return this.array;
    }

    @Override
    public String toString() {
        return this.array.toString();
    }
    
}
