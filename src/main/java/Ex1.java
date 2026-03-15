public class Ex1 {
    public  boolean isValidUsername(String username){
        if (username == null) {
            return false;
        }
        if (username.length()>20||username.length()<6){
            return false;
        }
        if(username.contains(" ")){
            return false;
        }
        return true;
    }
}
