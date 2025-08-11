class Solution {
    public boolean isDiv(int n){
        int num = n;
        while(num != 0){
            int a = num % 10;
            if(a == 0){
                return(false);
            }

            if(n % a != 0){
                return(false);
            }
            num = num / 10;
        }
        return(true);
    }

    public List<Integer> selfDividingNumbers(int left, int right) {
        ArrayList<Integer> list = new ArrayList<Integer>();
        for(int i = left; i <= right; i++){
            if(isDiv(i)){
                list.add(i);
            }
        }
        return(list);
    }
}
