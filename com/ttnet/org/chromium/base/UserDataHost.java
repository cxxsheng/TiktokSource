package com.ttnet.org.chromium.base;

import android.os.Process;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class UserDataHost {
    public final long mThreadId = Process.myTid();
    public HashMap<Class<? extends UserData>, UserData> mUserDataMap = new HashMap<>();

    private void checkThreadAndState() {
        if (this.mThreadId == Process.myTid()) {
            if (this.mUserDataMap != null) {
                return;
            } else {
                throw new IllegalStateException("Operation is not allowed after destroy().");
            }
        }
        throw new IllegalStateException("UserData must only be used on a single thread.");
    }

    public void destroy() {
        checkThreadAndState();
        HashMap<Class<? extends UserData>, UserData> map = this.mUserDataMap;
        this.mUserDataMap = null;
        Iterator<UserData> it = map.values().iterator();
        while (it.hasNext()) {
            it.next().destroy();
        }
    }

    public static void checkArgument(boolean z) {
        if (z) {
        } else {
            throw new IllegalArgumentException("Neither key nor object of UserDataHost can be null.");
        }
    }

    public <T extends UserData> T getUserData(Class<T> cls) {
        boolean z;
        checkThreadAndState();
        if (cls != null) {
            z = true;
        } else {
            z = false;
        }
        checkArgument(z);
        return cls.cast(this.mUserDataMap.get(cls));
    }

    public <T extends UserData> T removeUserData(Class<T> cls) {
        boolean z;
        checkThreadAndState();
        if (cls != null) {
            z = true;
        } else {
            z = false;
        }
        checkArgument(z);
        if (this.mUserDataMap.containsKey(cls)) {
            return cls.cast(this.mUserDataMap.remove(cls));
        }
        throw new IllegalStateException("UserData for the key is not present.");
    }

    public <T extends UserData> T setUserData(Class<T> cls, T t2) {
        boolean z;
        checkThreadAndState();
        if (cls != null && t2 != null) {
            z = true;
        } else {
            z = false;
        }
        checkArgument(z);
        this.mUserDataMap.put(cls, t2);
        return (T) getUserData(cls);
    }
}
