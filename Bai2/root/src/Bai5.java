interface UserActions {
    default void logActivity(String activity) {
        System.out.println(activity);
    }
}

interface AdminActions {
    default void logActivity(String activity) {
        System.out.println(activity);
    }
}

class SuperAdmin implements UserActions, AdminActions {

    @Override
    public void logActivity(String activity) {
        UserActions.super.logActivity(activity);
    }
}

public class Bai5 {
}
