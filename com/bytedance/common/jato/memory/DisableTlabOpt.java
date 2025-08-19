package com.bytedance.common.jato.memory;

import com.bytedance.common.jato.JatoNativeLoader;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class DisableTlabOpt {
    public static Field nativePeerField;

    public interface ThreadFilter {
        boolean filter(Thread thread);
    }

    public static native Thread getJavaThreadObj(long j);

    public static native long[] getNativeThreadList();

    public static native void nativeDisableTlab(long[] jArr);

    public static native void nativeEnableTlab();

    public static void enableTlab() {
        nativeEnableTlab();
    }

    public static ArrayList<Thread> getThreadList() {
        long[] nativeThreadList = getNativeThreadList();
        if (nativeThreadList == null) {
            return null;
        }
        ArrayList<Thread> arrayList = new ArrayList<>();
        for (long j : nativeThreadList) {
            Thread javaThreadObj = getJavaThreadObj(j);
            if (javaThreadObj != null) {
                arrayList.add(javaThreadObj);
            }
        }
        return arrayList;
    }

    static {
        try {
            Field declaredField = Thread.class.getDeclaredField("nativePeer");
            nativePeerField = declaredField;
            declaredField.setAccessible(true);
            JatoNativeLoader.loadLibrary();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com.jat5.mem.DisableTlabOpt", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
            nativePeerField = null;
        }
    }

    public static void disableTlab(ThreadFilter threadFilter) {
        if (nativePeerField == null) {
            return;
        }
        ArrayList<Thread> threadList = getThreadList();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < threadList.size(); i++) {
            try {
                Thread thread = threadList.get(i);
                if (threadFilter.filter(thread)) {
                    arrayList.add(Long.valueOf(nativePeerField.getLong(thread)));
                }
            } catch (IllegalAccessException e) {
                CatcherTrace.reportThrowable(e, "c.b.com.jat5.mem.DisableTlabOpt", "disableTlab", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                throw new RuntimeException(e);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        long[] jArr = new long[arrayList.size()];
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            jArr[i2] = ((Long) arrayList.get(i2)).longValue();
        }
        nativeDisableTlab(jArr);
    }
}
