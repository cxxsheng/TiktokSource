package com.bytedance.sysoptimizer;

import X.C1278600jGh;
import android.content.Context;
import com.bytedance.android.bytehook.ByteHook;
import com.bytedance.shadowhook.ShadowHook;

/* loaded from: classes21.dex */
public class ArtMProtectOpt {
    public static String TAG = "ArtMProtectOpt";

    public static native int nMemmapSetDebugNameOpt();

    public static native int nStartPharse1(int i, int i2);

    public static native int nStartPharse2();

    public static int startPharse2(Context context) {
        if (SysOptimizer.loadOptimizerLibrary(context)) {
            return nStartPharse2();
        }
        return -1;
    }

    public static int memmapSetDebugNameOpt(Context context) {
        if (SysOptimizer.loadOptimizerLibrary(context)) {
            C1278600jGh c1278600jGh = new C1278600jGh();
            c1278600jGh.LIZIZ(ShadowHook.Mode.SHARED);
            c1278600jGh.LIZIZ = true;
            ShadowHook.init(c1278600jGh.LIZ());
            return nMemmapSetDebugNameOpt();
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int startPharse1(android.content.Context r7) throws java.io.IOException {
        /*
            boolean r0 = com.bytedance.sysoptimizer.SysOptimizer.loadOptimizerLibrary(r7)
            r7 = -1
            if (r0 == 0) goto L83
            r6 = 0
            java.io.BufferedReader r4 = new java.io.BufferedReader     // Catch: java.io.IOException -> L44
            java.io.FileReader r1 = new java.io.FileReader     // Catch: java.io.IOException -> L44
            java.lang.String r0 = "/proc/self/maps"
            r1.<init>(r0)     // Catch: java.io.IOException -> L44
            r4.<init>(r1)     // Catch: java.io.IOException -> L44
            r3 = 0
            r5 = r6
            r2 = 0
        L17:
            java.lang.String r1 = r4.readLine()     // Catch: java.io.IOException -> L42
            if (r1 == 0) goto L3e
            java.lang.String r0 = "dalvik-main space"
            boolean r0 = r1.contains(r0)     // Catch: java.io.IOException -> L42
            if (r0 == 0) goto L3c
            java.lang.String r0 = "\\s+"
            java.lang.String[] r0 = r1.split(r0)     // Catch: java.io.IOException -> L42
            r1 = r0[r3]     // Catch: java.io.IOException -> L42
            java.lang.String r0 = "-"
            java.lang.String[] r1 = r1.split(r0)     // Catch: java.io.IOException -> L42
            r0 = 1
            if (r2 != 0) goto L39
            r6 = r1[r3]     // Catch: java.io.IOException -> L42
            r2 = 1
        L39:
            r5 = r1[r0]     // Catch: java.io.IOException -> L42
            goto L17
        L3c:
            if (r2 == 0) goto L17
        L3e:
            r4.close()     // Catch: java.io.IOException -> L42
            goto L54
        L42:
            r4 = move-exception
            goto L46
        L44:
            r4 = move-exception
            r5 = r6
        L46:
            java.lang.String r3 = "java/io/IOException"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.sys2.ArtMProtectOpt"
            java.lang.String r0 = "startPharse1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
        L54:
            com.bytedance.android.bytehook.ByteHook.init()
            if (r6 == 0) goto L83
            if (r5 == 0) goto L83
            java.lang.String r2 = "0x"
            boolean r0 = r6.startsWith(r2)
            r1 = 2
            if (r0 == 0) goto L68
            java.lang.String r6 = r6.substring(r1)
        L68:
            boolean r0 = r5.startsWith(r2)
            if (r0 == 0) goto L72
            java.lang.String r5 = r5.substring(r1)
        L72:
            r2 = 16
            long r0 = java.lang.Long.parseLong(r6, r2)
            int r3 = (int) r0
            long r1 = java.lang.Long.parseLong(r5, r2)
            int r0 = (int) r1
            int r0 = nStartPharse1(r3, r0)
            return r0
        L83:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sysoptimizer.ArtMProtectOpt.startPharse1(android.content.Context):int");
    }

    public static int startPharse1(Context context, int i, int i2) {
        if (SysOptimizer.loadOptimizerLibrary(context)) {
            ByteHook.init();
            return nStartPharse1(i, i2);
        }
        return -1;
    }
}
