package com.bytedance.aweme.coffee.hook.handlerthread;

import java.lang.reflect.Method;

/* loaded from: classes.dex */
public class MessageQueueNativeHook {
    public static Method LIZ = null;
    public static Method LIZIZ = null;
    public static Method LIZJ = null;
    public static Method LIZLLL = null;
    public static int LJ = -1;
    public static int LJFF = -1;

    public static native boolean hookMessageQueue(Method method, Method method2, Method method3, Method method4);

    public static native void setMessageHookStatus(int i);

    public static synchronized boolean LIZ() {
        boolean z = false;
        if (LJ != 0) {
            return false;
        }
        int i = LJFF;
        if (i != -1) {
            if (i == 0) {
                z = true;
            }
            return z;
        }
        if (hookMessageQueue(LIZ, LIZIZ, LIZJ, LIZLLL)) {
            LJFF = 0;
            return true;
        }
        LJFF = 1;
        return false;
    }

    public static void LIZIZ(int i) {
        if (LJ == 0) {
            setMessageHookStatus(i);
        }
    }
}
