package com.bytedance.hotfix.common.utils;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Process;
import android.text.TextUtils;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.ss.android.ugc.aweme.lancet.ProcessNameLancet;
import java.util.List;

/* loaded from: classes3.dex */
public class ProcessUtils {
    public static String UNKNOWN = "unknown";
    public static String processName = "unknown";

    /* renamed from: com_bytedance_hotfix_common_utils_ProcessUtils_-300285376_android_app_ActivityManager_getRunningAppProcesses, reason: not valid java name */
    public static List m413x36942cca(ActivityManager activityManager) {
        if (HeliosOptimize.shouldSkip(101303, activityManager)) {
            return activityManager.getRunningAppProcesses();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101303, activityManager, objArr)) {
            return activityManager.getRunningAppProcesses();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/List;");
        extraInfo.setHashTokenValue(-300285376);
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

    public static String getCurrentProcessName(Context context) {
        return com_bytedance_hotfix_common_utils_ProcessUtils_com_ss_android_ugc_aweme_lancet_ProcessNameLancet_getCurrentProcessName_hotfix(context);
    }

    public static String com_bytedance_hotfix_common_utils_ProcessUtils_com_ss_android_ugc_aweme_lancet_ProcessNameLancet_getCurrentProcessName_hotfix(Context context) {
        String curProcessNameWithCache = ProcessNameLancet.getCurProcessNameWithCache();
        if (TextUtils.isEmpty(curProcessNameWithCache)) {
            return com_bytedance_hotfix_common_utils_ProcessUtils__getCurrentProcessName$___twin___(context);
        }
        return curProcessNameWithCache;
    }

    public static boolean isMainProcess(Context context) {
        return TextUtils.equals(context.getPackageName(), getCurrentProcessName(context));
    }

    public static String com_bytedance_hotfix_common_utils_ProcessUtils__getCurrentProcessName$___twin___(Context context) {
        if (!TextUtils.equals(processName, UNKNOWN)) {
            return processName;
        }
        int iMyPid = Process.myPid();
        List<ActivityManager.RunningAppProcessInfo> listM413x36942cca = m413x36942cca((ActivityManager) context.getSystemService("activity"));
        if (listM413x36942cca == null) {
            String str = UNKNOWN;
            processName = str;
            return str;
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : listM413x36942cca) {
            if (runningAppProcessInfo.pid == iMyPid) {
                processName = runningAppProcessInfo.processName;
            }
        }
        return processName;
    }
}
