package com.ss.android.ugc.aweme.lego.utils;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Process;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.ProcessNameLancet;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.List;

/* loaded from: classes3.dex */
public class ProcessUtils {
    public static String sCurProcessName;

    /* renamed from: com_ss_android_ugc_aweme_lego_utils_ProcessUtils_-158375049_android_app_ActivityManager_getRunningAppProcesses, reason: not valid java name */
    public static List m934x570422e0(ActivityManager activityManager) {
        if (HeliosOptimize.shouldSkip(101303, activityManager)) {
            return activityManager.getRunningAppProcesses();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101303, activityManager, objArr)) {
            return activityManager.getRunningAppProcesses();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/List;");
        extraInfo.setHashTokenValue(-158375049);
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

    public static String getCurProcessName(Context context) {
        return com_ss_android_ugc_aweme_lego_utils_ProcessUtils_com_ss_android_ugc_aweme_lancet_ProcessNameLancet_getCurProcessName(context);
    }

    public static String getCurProcessNameFromProc() throws IOException {
        BufferedReader bufferedReader;
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("/proc/");
            sb.append(Process.myPid());
            sb.append("/cmdline");
            bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(StringBuilderCache.release(sb)), "iso-8859-1"));
            try {
                StringBuilder sb2 = new StringBuilder();
                while (true) {
                    int i = bufferedReader.read();
                    if (i > 0) {
                        sb2.append((char) i);
                    } else {
                        String string = sb2.toString();
                        try {
                            bufferedReader.close();
                            return string;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.leg1.ut.pro28", "gcur1prnafpro16", "java/lang/Exception", ProfileManager.VERSION);
                            return string;
                        }
                    }
                }
            } catch (Throwable th) {
                th = th;
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.leg1.ut.pro28", "gcur1prnafpro16", "java/lang/Throwable", ProfileManager.VERSION);
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                        return null;
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.leg1.ut.pro28", "gcur1prnafpro16", "java/lang/Exception", ProfileManager.VERSION);
                        return null;
                    }
                }
                return null;
            }
        } catch (Throwable th2) {
            th = th2;
            bufferedReader = null;
        }
    }

    public static String com_ss_android_ugc_aweme_lego_utils_ProcessUtils_com_ss_android_ugc_aweme_lancet_ProcessNameLancet_getCurProcessName(Context context) {
        if (TextUtils.isEmpty(ProcessNameLancet.getProcessNameFromLocal())) {
            ProcessNameLancet.sProcessName = com_ss_android_ugc_aweme_lego_utils_ProcessUtils__getCurProcessName$___twin___(context);
        }
        return ProcessNameLancet.sProcessName;
    }

    public static boolean isMainProcess(Context context) {
        String curProcessName = getCurProcessName(context);
        if (curProcessName == null || curProcessName.contains(Constants.COLON_SEPARATOR) || !curProcessName.equals(context.getPackageName())) {
            return false;
        }
        return true;
    }

    public static boolean isMessageProcess(Context context) {
        String curProcessName = getCurProcessName(context);
        if (curProcessName != null) {
            if (curProcessName.endsWith(":push") || curProcessName.endsWith(":pushservice")) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static String com_ss_android_ugc_aweme_lego_utils_ProcessUtils__getCurProcessName$___twin___(Context context) throws IOException {
        String str = sCurProcessName;
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            int iMyPid = Process.myPid();
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : m934x570422e0((ActivityManager) context.getSystemService("activity"))) {
                if (runningAppProcessInfo.pid == iMyPid) {
                    String str2 = runningAppProcessInfo.processName;
                    sCurProcessName = str2;
                    return str2;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.leg1.ut.pro28", "com_ss_android_ugc_aweme_lego_utils_ProcessUtils__getCurProcessName$___twin___", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        String curProcessNameFromProc = getCurProcessNameFromProc();
        sCurProcessName = curProcessNameFromProc;
        return curProcessNameFromProc;
    }
}
