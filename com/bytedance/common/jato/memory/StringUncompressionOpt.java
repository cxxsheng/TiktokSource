package com.bytedance.common.jato.memory;

import android.os.Build;
import android.os.Process;
import com.GlobalProxyLancet;
import com.bytedance.common.jato.JatoNativeLoader;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

/* loaded from: classes.dex */
public class StringUncompressionOpt {
    public static native void nDeoptimizeString();

    public static void doOptimize() {
        if (Build.VERSION.SDK_INT <= 23 || !Process.is64Bit()) {
            return;
        }
        JatoNativeLoader.loadLibrary();
        ensureJNIMethodInited();
        try {
            nDeoptimizeString();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com.jat5.mem.StringUncompressionOpt", "doOptimize", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void ensureJNIMethodInited() {
        String str = new String("ab".getBytes());
        String str2 = new String("H".getBytes(), StandardCharsets.UTF_8);
        PrintStream printStream = System.out;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("H");
        sb.append(str);
        sb.append(str2);
        sb.append("abcĩ");
        printStream.println(StringBuilderCache.release(sb));
    }
}
