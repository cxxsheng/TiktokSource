package com.ttnet.org.chromium.base;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lancet.ProcessNameLancet;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.Method;
import java.util.List;

/* loaded from: classes3.dex */
public class TTProcessUtils {
    public static volatile String sCurProcessName;

    /* renamed from: com_ttnet_org_chromium_base_TTProcessUtils_-62596925_android_app_ActivityManager_getRunningAppProcesses, reason: not valid java name */
    public static List m1078xb023bcfd(ActivityManager activityManager) {
        if (HeliosOptimize.shouldSkip(101303, activityManager)) {
            return activityManager.getRunningAppProcesses();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101303, activityManager, objArr)) {
            return activityManager.getRunningAppProcesses();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/List;");
        extraInfo.setHashTokenValue(-62596925);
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
        return com_ttnet_org_chromium_base_TTProcessUtils_com_ss_android_ugc_aweme_lancet_ProcessNameLancet_getCurProcessName_ttnet(context);
    }

    public static String getCurrentProcessNameFromApplication() {
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                return Application.getProcessName();
            } catch (Exception e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        return null;
    }

    public static String getCurrentProcessNameFromActivityThread() {
        try {
            Method declaredMethod = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityThread", false, Application.class.getClassLoader()).getDeclaredMethod("currentProcessName", new Class[0]);
            declaredMethod.setAccessible(true);
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, null, new Object[0]);
            if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke instanceof String) {
                return (String) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
            }
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        return null;
    }

    public static String getCurProcessNameFromProc() throws IOException {
        BufferedReader bufferedReader;
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("/proc/");
            sb.append(Process.myPid());
            sb.append("/cmdline");
            bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(StringBuilderCache.release(sb)), "iso-8859-1"));
        } catch (Throwable unused) {
            bufferedReader = null;
        }
        try {
            StringBuilder sb2 = new StringBuilder();
            while (true) {
                int i = bufferedReader.read();
                if (i <= 0) {
                    break;
                }
                sb2.append((char) i);
            }
            if (Logger.debug()) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("get processName = ");
                sb3.append(sb2.toString());
                Logger.d("Process", StringBuilderCache.release(sb3));
            }
            String string = sb2.toString();
            try {
                bufferedReader.close();
            } catch (Exception unused2) {
            }
            return string;
        } catch (Throwable unused3) {
            if (bufferedReader != null) {
                try {
                    bufferedReader.close();
                } catch (Exception unused4) {
                }
            }
            return null;
        }
    }

    public static String com_ttnet_org_chromium_base_TTProcessUtils_com_ss_android_ugc_aweme_lancet_ProcessNameLancet_getCurProcessName_ttnet(Context context) {
        String curProcessNameWithCache = ProcessNameLancet.getCurProcessNameWithCache();
        if (TextUtils.isEmpty(curProcessNameWithCache)) {
            return com_ttnet_org_chromium_base_TTProcessUtils__getCurProcessName$___twin___(context);
        }
        return curProcessNameWithCache;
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

    public static String com_ttnet_org_chromium_base_TTProcessUtils__getCurProcessName$___twin___(Context context) {
        if (!TextUtils.isEmpty(sCurProcessName)) {
            return sCurProcessName;
        }
        sCurProcessName = getCurrentProcessNameFromApplication();
        if (!TextUtils.isEmpty(sCurProcessName)) {
            return sCurProcessName;
        }
        sCurProcessName = getCurrentProcessNameFromActivityThread();
        if (!TextUtils.isEmpty(sCurProcessName)) {
            return sCurProcessName;
        }
        sCurProcessName = getCurProcessNameFromProc();
        if (!TextUtils.isEmpty(sCurProcessName)) {
            return sCurProcessName;
        }
        sCurProcessName = getCurProcessNameFromActivityManager(context);
        return sCurProcessName;
    }

    public static String getCurProcessNameFromActivityManager(Context context) {
        String str = null;
        if (context == null) {
            return null;
        }
        try {
            int iMyPid = Process.myPid();
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : m1078xb023bcfd((ActivityManager) context.getSystemService("activity"))) {
                if (runningAppProcessInfo.pid == iMyPid) {
                    if (Logger.debug()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("processName = ");
                        sb.append(runningAppProcessInfo.processName);
                        Logger.d("Process", StringBuilderCache.release(sb));
                    }
                    str = runningAppProcessInfo.processName;
                }
            }
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return str;
    }
}
