class Solution {
    public boolean canAliceWin(int n) {
        
        if(n<10) return false;
        int toSub = 10;
        int num = n;

        while(num>=toSub){
            num=num-toSub;
            toSub--;
        }
        if(toSub%2==0) return false;
        return true;

    }
}