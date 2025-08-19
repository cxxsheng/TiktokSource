package com.ss.android.ecom.pigeon.base.utils;

import android.app.ActivityManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import java.util.List;

/* loaded from: classes3.dex */
public final class ProcessUtils {
    public static final ProcessUtils INSTANCE = new ProcessUtils();
    public static String LIZ;

    public static List LIZ(ActivityManager activityManager) {
        if (HeliosOptimize.shouldSkip(101303, activityManager)) {
            return activityManager.getRunningAppProcesses();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101303, activityManager, objArr)) {
            return activityManager.getRunningAppProcesses();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/List;");
        extraInfo.setHashTokenValue(-598132716);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101303, "android/app/ActivityManager", "getRunningAppProcesses", activityManager, objArr, "java.util.List", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101303, "android/app/ActivityManager", "getRunningAppProcesses", activityManager, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (List) resultPreInvoke.getReturnValue();
        }
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager.getRunningAppProcesses();
        heliosApiHook.postInvoke(101303, "android/app/ActivityManager", "getRunningAppProcesses", activityManager, objArr, runningAppProcesses, extraInfo, true);
        return runningAppProcesses;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:68:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean isMainProcess(android.content.Context r11) throws java.io.IOException {
        /*
            r10 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r5 = "1"
            java.lang.String r4 = "java/lang/Exception"
            java.lang.String r3 = "c.s.a.eco.pig.ba.ut.pro28"
            java.lang.String r1 = com.ss.android.ecom.pigeon.base.utils.ProcessUtils.LIZ
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            r7 = 0
            if (r0 == 0) goto Lb9
            int r6 = android.os.Process.myPid()     // Catch: java.lang.Exception -> L42
            java.lang.String r0 = "activity"
            java.lang.Object r1 = r11.getSystemService(r0)     // Catch: java.lang.Exception -> L42
            java.lang.String r0 = "null cannot be cast to non-null type android.app.ActivityManager"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)     // Catch: java.lang.Exception -> L42
            android.app.ActivityManager r1 = (android.app.ActivityManager) r1     // Catch: java.lang.Exception -> L42
            java.util.List r0 = LIZ(r1)     // Catch: java.lang.Exception -> L42
            java.util.Iterator r2 = r0.iterator()     // Catch: java.lang.Exception -> L42
        L2d:
            boolean r0 = r2.hasNext()     // Catch: java.lang.Exception -> L42
            if (r0 == 0) goto L4b
            java.lang.Object r1 = r2.next()     // Catch: java.lang.Exception -> L42
            android.app.ActivityManager$RunningAppProcessInfo r1 = (android.app.ActivityManager.RunningAppProcessInfo) r1     // Catch: java.lang.Exception -> L42
            int r0 = r1.pid     // Catch: java.lang.Exception -> L42
            if (r0 != r6) goto L2d
            java.lang.String r1 = r1.processName     // Catch: java.lang.Exception -> L42
            com.ss.android.ecom.pigeon.base.utils.ProcessUtils.LIZ = r1     // Catch: java.lang.Exception -> L42
            goto Lb9
        L42:
            r1 = move-exception
            java.lang.String r0 = "getCurProcessName"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r3, r0, r4, r5)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)
        L4b:
            java.lang.String r2 = "gcur1prnafpro16"
            java.io.BufferedReader r6 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L98
            java.io.InputStreamReader r9 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L98
            java.io.FileInputStream r8 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L98
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L98
            java.lang.String r0 = "/proc/"
            r1.append(r0)     // Catch: java.lang.Throwable -> L98
            int r0 = android.os.Process.myPid()     // Catch: java.lang.Throwable -> L98
            r1.append(r0)     // Catch: java.lang.Throwable -> L98
            java.lang.String r0 = "/cmdline"
            r1.append(r0)     // Catch: java.lang.Throwable -> L98
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L98
            r8.<init>(r0)     // Catch: java.lang.Throwable -> L98
            java.lang.String r0 = "iso-8859-1"
            r9.<init>(r8, r0)     // Catch: java.lang.Throwable -> L98
            r6.<init>(r9)     // Catch: java.lang.Throwable -> L98
            kotlin.jvm.internal.Ref$IntRef r0 = new kotlin.jvm.internal.Ref$IntRef     // Catch: java.lang.Throwable -> L96
            r0.<init>()     // Catch: java.lang.Throwable -> L96
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L96
            r1.<init>()     // Catch: java.lang.Throwable -> L96
        L81:
            int r0 = r6.read()     // Catch: java.lang.Throwable -> L96
            if (r0 <= 0) goto L8c
            char r0 = (char) r0     // Catch: java.lang.Throwable -> L96
            r1.append(r0)     // Catch: java.lang.Throwable -> L96
            goto L81
        L8c:
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L96
            r6.close()     // Catch: java.lang.Exception -> L94
            goto Lb7
        L94:
            r0 = move-exception
            goto Lb4
        L96:
            r1 = move-exception
            goto L9a
        L98:
            r1 = move-exception
            r6 = r7
        L9a:
            java.lang.String r0 = "java/lang/Throwable"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r3, r2, r0, r5)     // Catch: java.lang.Throwable -> La6
            if (r6 == 0) goto La4
            r6.close()     // Catch: java.lang.Exception -> Lb2
        La4:
            r1 = r7
            goto Lb7
        La6:
            r1 = move-exception
            if (r6 == 0) goto Lb1
            r6.close()     // Catch: java.lang.Exception -> Lad
            throw r1
        Lad:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r2, r4, r5)
        Lb1:
            throw r1
        Lb2:
            r0 = move-exception
            r1 = r7
        Lb4:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r2, r4, r5)
        Lb7:
            com.ss.android.ecom.pigeon.base.utils.ProcessUtils.LIZ = r1
        Lb9:
            r3 = 0
            if (r1 == 0) goto Ld1
            java.lang.String r2 = ":"
            r0 = 2
            boolean r0 = kotlin.text.StringsKt.contains$default(r1, r2, r3, r0, r7)
            if (r0 == 0) goto Lc6
            return r3
        Lc6:
            java.lang.String r0 = r11.getPackageName()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Ld1
            r3 = 1
        Ld1:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ecom.pigeon.base.utils.ProcessUtils.isMainProcess(android.content.Context):boolean");
    }
}
