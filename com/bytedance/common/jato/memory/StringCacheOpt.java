package com.bytedance.common.jato.memory;

import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.jato.JatoNativeLoader;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.HashSet;

/* loaded from: classes.dex */
public class StringCacheOpt {
    public static native void doStringCache(boolean z, String[] strArr, String[] strArr2, String[] strArr3);

    public static void ensureJNIMethodInited() {
        String str = new String("ab");
        String str2 = new String("H".getBytes(), StandardCharsets.UTF_8);
        PrintStream printStream = System.out;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Init string jni funcs, content: ");
        sb.append("b");
        sb.append("H");
        sb.append(str2);
        sb.append(str);
        printStream.println(StringBuilderCache.release(sb));
    }

    public static void doOptimize(boolean z, String[] strArr, String[] strArr2, String[] strArr3) {
        doOptimize(z, strArr, strArr2, strArr3, true);
    }

    public static void doOptimize(boolean z, String[] strArr, String[] strArr2, String[] strArr3, boolean z2) {
        int i = Build.VERSION.SDK_INT;
        if (i <= 23) {
            return;
        }
        JatoNativeLoader.loadLibrary();
        ensureJNIMethodInited();
        try {
            if (i <= 30 && z2) {
                if (strArr2 != null) {
                    if (strArr == null) {
                        strArr = strArr2;
                    } else {
                        HashSet hashSet = new HashSet(Arrays.asList(strArr2));
                        hashSet.addAll(Arrays.asList(strArr));
                        strArr = (String[]) hashSet.toArray(new String[0]);
                    }
                }
                doStringCache(z, null, strArr, strArr3);
                return;
            }
            doStringCache(z, strArr, strArr2, strArr3);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com.jat5.mem.StringCacheOpt", "doOptimize", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
