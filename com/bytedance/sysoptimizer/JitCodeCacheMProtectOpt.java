package com.bytedance.sysoptimizer;

import android.content.Context;
import android.os.Build;

/* loaded from: classes.dex */
public class JitCodeCacheMProtectOpt {
    public static final int SDK_INT = Build.VERSION.SDK_INT;

    public static native void nStartPharse1(long j, long j2);

    public static native void nStartPharse2();

    public static void startPharse2(Context context) {
        int i = SDK_INT;
        if (i >= 24 && i <= 30 && SysOptimizer.loadOptimizerLibrary(context)) {
            nStartPharse2();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0046, code lost:
    
        r0 = r10.split("\\s+")[0].split(com.xiaomi.mipush.sdk.Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        r6 = r0[0];
        r5 = r0[1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00d1, code lost:
    
        if (r6.startsWith("0x") == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00d3, code lost:
    
        r6 = r6.substring(2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00db, code lost:
    
        if (r5.startsWith("0x") == false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00dd, code lost:
    
        r5 = r5.substring(2);
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ff A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:94:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void startPharse1(android.content.Context r15) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 271
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sysoptimizer.JitCodeCacheMProtectOpt.startPharse1(android.content.Context):void");
    }
}
