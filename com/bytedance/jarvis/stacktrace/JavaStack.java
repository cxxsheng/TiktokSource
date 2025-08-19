package com.bytedance.jarvis.stacktrace;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public class JavaStack {
    public static volatile boolean LIZ;
    public static volatile Field LIZIZ;

    public static native long[] nativeFastGetStackTrace(int i, int i2);

    public static native long[] nativeFastGetStackTraceForTarget(Thread thread, long j, int i, int i2);

    public static native String[] nativeGetSymbols(long[] jArr, int i);

    static {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("jarvis-stacktrace");
        LIZ = true;
    }

    public static List<String> LIZIZ() {
        if (!LIZ) {
            return Collections.emptyList();
        }
        String[] strArrLIZJ = LIZJ(nativeFastGetStackTrace(258, 2));
        if (strArrLIZJ == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList(strArrLIZJ.length);
        for (String str : strArrLIZJ) {
            if (str.charAt(0) != '<') {
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    public static String[] LIZJ(long[] jArr) {
        if (jArr == null) {
            return null;
        }
        return nativeGetSymbols(jArr, jArr.length);
    }

    public static long[] LIZ(Thread thread) throws IllegalAccessException, IllegalArgumentException {
        if (!LIZ) {
            return null;
        }
        if (LIZIZ == null) {
            synchronized (JavaStack.class) {
                if (LIZIZ == null) {
                    try {
                        LIZIZ = Thread.class.getDeclaredField("nativePeer");
                        LIZIZ.setAccessible(true);
                    } catch (NoSuchFieldException e) {
                        CatcherTrace.reportThrowable(e, "c.b.ja.stacktrace.JavaStack", "fastGetStackTraceForTarget", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
                    }
                }
            }
        }
        if (LIZIZ != null) {
            try {
                long j = LIZIZ.getLong(thread);
                if (j != 0) {
                    return nativeFastGetStackTraceForTarget(thread, j, 258, 2);
                }
            } catch (IllegalAccessException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.ja.stacktrace.JavaStack", "fastGetStackTraceForTarget", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            }
        }
        return null;
    }
}
