package ass3;

class GenericContains {
   
    public static <T> boolean contains(T[] arr, T key) {
        for (T element : arr) {
            if (element.equals(key)) {
                return true;  
            }
        }
        return false;  
    }

    public static void main(String[] args) {
        
        Integer[] intArr = {1, 2, 3, 4, 5};
        System.out.println(contains(intArr, 3));  
        System.out.println(contains(intArr, 6));  

        
        String[] strArr = {"apple", "banana", "cherry"};
        System.out.println(contains(strArr, "banana"));  
        System.out.println(contains(strArr, "mango"));   
    }
}
