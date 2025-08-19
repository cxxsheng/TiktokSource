package com.bytedance.common.jato.jit;

import O.O;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.common.jato.JatoNativeLoader;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;

/* loaded from: classes.dex */
public class JitCodeCacheOpt {
    public static native void enableInternal(String str, long j);

    static {
        JatoNativeLoader.loadLibrary();
    }

    public static long bootTime() {
        return System.currentTimeMillis() - SystemClock.elapsedRealtime();
    }

    public static void enable(Context context, String str, long j) {
        int i = Build.VERSION.SDK_INT;
        if (i < 30 || i > 33 || !Process.is64Bit()) {
            return;
        }
        try {
            String packageCodePath = context.getPackageCodePath();
            File file = new File(str);
            int iIndexOf = packageCodePath.indexOf("base.apk");
            boolean z = false;
            if (iIndexOf >= 0) {
                String strSubstring = packageCodePath.substring(0, iIndexOf);
                new StringBuilder();
                String strC = O.C(strSubstring, "oat/arm64/base.odex");
                new StringBuilder();
                String strC2 = O.C(strSubstring, "oat/arm64/base.art");
                File file2 = new File(strC);
                File file3 = new File(strC2);
                if (!file2.exists() || !file3.exists() || ((file.exists() && file.lastModified() < file2.lastModified()) || ((file.exists() && file.lastModified() < file3.lastModified()) || (file.exists() && file.lastModified() < bootTime())))) {
                    z = true;
                }
            }
            if (file.exists() && z) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com.jat5.jit.JitCodeCacheOpt", "ena", "java/lang/Exception", ProfileManager.VERSION);
        }
        enableInternal(str, j);
    }
}
