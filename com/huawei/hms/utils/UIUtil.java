package com.huawei.hms.utils;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.content.Context;
import android.os.Process;
import android.text.TextUtils;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.hms.support.common.ActivityMgr;
import com.huawei.hms.support.log.HMSLog;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public class UIUtil {
    /* renamed from: com_huawei_hms_utils_UIUtil_-493635485_android_app_ActivityManager_getRunningAppProcesses, reason: not valid java name */
    public static List m715xb2c28ce9(ActivityManager activityManager) {
        if (HeliosOptimize.shouldSkip(101303, activityManager)) {
            return activityManager.getRunningAppProcesses();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101303, activityManager, objArr)) {
            return activityManager.getRunningAppProcesses();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/List;");
        extraInfo.setHashTokenValue(-493635485);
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

    public static int com_huawei_hms_utils_UIUtil_575435966_android_app_ActivityManager$RunningAppProcessInfo_importance(ActivityManager.RunningAppProcessInfo runningAppProcessInfo) {
        if (HeliosOptimize.shouldSkip(10000003, runningAppProcessInfo)) {
            return runningAppProcessInfo.importance;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(10000003, runningAppProcessInfo, objArr)) {
            return runningAppProcessInfo.importance;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "I");
        extraInfo.setHashTokenValue(575435966);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(10000003, "android/app/ActivityManager$RunningAppProcessInfo", "importance", runningAppProcessInfo, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(10000003, "android/app/ActivityManager$RunningAppProcessInfo", "importance", runningAppProcessInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int i = runningAppProcessInfo.importance;
        heliosApiHook.postInvoke(10000003, "android/app/ActivityManager$RunningAppProcessInfo", "importance", runningAppProcessInfo, objArr, Integer.valueOf(i), extraInfo, true);
        return i;
    }

    public static List com_huawei_hms_utils_UIUtil_575435966_android_app_ActivityManager_getRunningAppProcesses(ActivityManager activityManager) {
        if (HeliosOptimize.shouldSkip(101303, activityManager)) {
            return activityManager.getRunningAppProcesses();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101303, activityManager, objArr)) {
            return activityManager.getRunningAppProcesses();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/List;");
        extraInfo.setHashTokenValue(575435966);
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

    public static boolean isActivityFullscreen(Activity activity) {
        if ((activity.getWindow().getAttributes().flags & 1024) == 1024) {
            return true;
        }
        return false;
    }

    public static boolean isBackground(Context context) {
        List listCom_huawei_hms_utils_UIUtil_575435966_android_app_ActivityManager_getRunningAppProcesses;
        boolean z;
        if (context == null) {
            return true;
        }
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        KeyguardManager keyguardManager = (KeyguardManager) context.getSystemService("keyguard");
        if (activityManager == null || keyguardManager == null || (listCom_huawei_hms_utils_UIUtil_575435966_android_app_ActivityManager_getRunningAppProcesses = com_huawei_hms_utils_UIUtil_575435966_android_app_ActivityManager_getRunningAppProcesses(activityManager)) == null) {
            return true;
        }
        String processName = getProcessName(context, Process.myPid());
        Iterator it = listCom_huawei_hms_utils_UIUtil_575435966_android_app_ActivityManager_getRunningAppProcesses.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) it.next();
            if (TextUtils.equals(runningAppProcessInfo.processName, processName)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("appProcess.importance is ");
                sb.append(com_huawei_hms_utils_UIUtil_575435966_android_app_ActivityManager$RunningAppProcessInfo_importance(runningAppProcessInfo));
                HMSLog.i("UIUtil", StringBuilderCache.release(sb));
                if (com_huawei_hms_utils_UIUtil_575435966_android_app_ActivityManager$RunningAppProcessInfo_importance(runningAppProcessInfo) == 100) {
                    z = true;
                } else {
                    z = false;
                }
                boolean zIsKeyguardLocked = keyguardManager.isKeyguardLocked();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("isForground is ");
                sb2.append(z);
                sb2.append("***  isLockedState is ");
                sb2.append(zIsKeyguardLocked);
                HMSLog.i("UIUtil", StringBuilderCache.release(sb2));
                if (!z || zIsKeyguardLocked) {
                    break;
                }
                return false;
            }
        }
        return true;
    }

    public static String getProcessName(Context context, int i) {
        ActivityManager activityManager;
        List<ActivityManager.RunningAppProcessInfo> listM715xb2c28ce9;
        if (context != null && (activityManager = (ActivityManager) context.getSystemService("activity")) != null && (listM715xb2c28ce9 = m715xb2c28ce9(activityManager)) != null) {
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : listM715xb2c28ce9) {
                if (runningAppProcessInfo.pid == i) {
                    return runningAppProcessInfo.processName;
                }
            }
        }
        return "";
    }

    public static Activity getActiveActivity(Activity activity, Context context) {
        if (isBackground(context)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isBackground");
            sb.append(isBackground(context));
            HMSLog.i("UIUtil", StringBuilderCache.release(sb));
            return null;
        }
        if (activity == null) {
            HMSLog.i("UIUtil", "activity is null");
            return ActivityMgr.INST.getCurrentActivity();
        }
        if (activity.isFinishing()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("activity isFinishing is ");
            sb2.append(activity.isFinishing());
            HMSLog.i("UIUtil", StringBuilderCache.release(sb2));
            return ActivityMgr.INST.getCurrentActivity();
        }
        return activity;
    }
}
