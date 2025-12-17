public class dynamicArray {

    int size;
    int capacity = 10;
    Object[] array;

    public dynamicArray() {

        this.array = new Object[capacity];

    }
    public dynamicArray(int cap) {

        this.capacity = cap;
        this.array = new Object[capacity];
        
    }

    public void add(Object data){

        if(size >= capacity){
            grow();
        }
        array[size] = data;
        size++;

    }

    public void insert(int index, Object data){

        if(size >= capacity){
            grow();
        }
        for(int i = size; i > index; i--){
            array[i] = array[i - 1];

        }

        array[index + 1] = data;
        size++;

    }

    public void delete(Object data){
        for(int i = 0; i < size; i++){
            if(array[i].equals(data)){
                for(int j = i; j < (size - 1); j++){
                    array[j] = array[j + 1];
                }
                array[size - 1] = null;
                size--;
                if(size <= (int)(capacity/3)){
                    shrink();
                }
                break;
                
            }
        }

    }

    public int search(Object data){

        for(int i = 0; i < size; i++){
            if(array[i].equals(data)){
                return i;
            }
        }

        return -1;
    }

    public void grow(){

        int newCap = (int)(capacity * 2);
        Object[] newArray = new Object[newCap];

        for(int i  = 0; i < size; i++){
            newArray[i] = array[i];

        }
        capacity = newCap;
        array = newArray;

    }

    public void shrink(){

        int newCap = (int)(capacity / 2);
        Object[] newArray = new Object[newCap];

        for(int i  = 0; i < size; i++){
            newArray[i] = array[i];

        }
        capacity = newCap;
        array = newArray;

    }

    public boolean isEmpty(){

        return size == 0;
        
    }

    public String toString(){

        String string = "";
        for(int i = 0; i < size; i++){
            string += array[i] + ", ";

        }
        if(string != ""){
            string =  "[ " + string.substring(0, string.length() - 2) + " ]";
        }else {
            string = "[]";
        }
        return string;
    }


}