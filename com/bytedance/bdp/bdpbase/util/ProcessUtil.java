package com.bytedance.bdp.bdpbase.util;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.ComponentName;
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
import com.tt.miniapphost.AppBrandLogger;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public class ProcessUtil {
    public static Boolean LIZ;
    public static Boolean LIZIZ;
    public static Boolean LIZJ;
    public static Boolean LIZLLL;
    public static String LJ;
    public static String LJFF;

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
        extraInfo.setHashTokenValue(-897218478);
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

    public static List LIZIZ(ActivityManager activityManager) {
        if (HeliosOptimize.shouldSkip(101303, activityManager)) {
            return activityManager.getRunningAppProcesses();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101303, activityManager, objArr)) {
            return activityManager.getRunningAppProcesses();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/List;");
        extraInfo.setHashTokenValue(-929734325);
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

    public static List LIZJ(ActivityManager activityManager) {
        if (HeliosOptimize.shouldSkip(101303, activityManager)) {
            return activityManager.getRunningAppProcesses();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101303, activityManager, objArr)) {
            return activityManager.getRunningAppProcesses();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/List;");
        extraInfo.setHashTokenValue(189672193);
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

    public static List LIZLLL(ActivityManager activityManager) {
        if (HeliosOptimize.shouldSkip(101303, activityManager)) {
            return activityManager.getRunningAppProcesses();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101303, activityManager, objArr)) {
            return activityManager.getRunningAppProcesses();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/List;");
        extraInfo.setHashTokenValue(238845656);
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

    public static boolean isMiniAppProcess(Context context) {
        Boolean bool = LIZIZ;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (context == null) {
            return false;
        }
        Boolean boolValueOf = Boolean.valueOf(isMiniAppProcess(context, getCurProcessName(context)));
        LIZIZ = boolValueOf;
        return boolValueOf.booleanValue();
    }

    public static boolean isMiniGameProcess(Context context) {
        Boolean bool = LIZJ;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (context == null) {
            return false;
        }
        Boolean boolValueOf = Boolean.valueOf(isMiniGameProcess(context, getCurProcessName(context)));
        LIZJ = boolValueOf;
        return boolValueOf.booleanValue();
    }

    public static boolean isNormalGameProcess(Context context) {
        Boolean bool = LIZLLL;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (context == null) {
            return false;
        }
        Boolean boolValueOf = Boolean.valueOf(isNormalGameProcess(getCurProcessName(context)));
        LIZLLL = boolValueOf;
        return boolValueOf.booleanValue();
    }

    public static void killCurrentProcess(Context context) throws InterruptedException {
        try {
            Thread.sleep(200L);
        } catch (InterruptedException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.bdp.uti.ProcessUtil", "killCurrentProcess", "java/lang/InterruptedException", ProfileManager.VERSION);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_killProcess(Process.myPid());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_exit(0);
    }

    public static String getCurSimpleProcessName(Context context) throws IOException {
        String str = LJFF;
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        if (isMainProcess(context)) {
            LJFF = "MAIN";
        } else {
            String curProcessName = getCurProcessName(context);
            if (curProcessName != null) {
                String[] strArrSplit = curProcessName.split(Constants.COLON_SEPARATOR);
                if (strArrSplit.length > 1) {
                    LJFF = strArrSplit[1];
                }
            }
        }
        return LJFF;
    }

    public static Map<String, ActivityManager.RunningAppProcessInfo> getRunningProcessInfoList(Context context) {
        List<ActivityManager.RunningAppProcessInfo> listLIZJ;
        try {
            listLIZJ = LIZJ((ActivityManager) context.getSystemService("activity"));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.bdp.uti.ProcessUtil", "getRunningProcessInfoList", "java/lang/Exception", ProfileManager.VERSION);
            listLIZJ = null;
        }
        HashMap map = new HashMap();
        if (listLIZJ != null && !listLIZJ.isEmpty()) {
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : listLIZJ) {
                map.put(runningAppProcessInfo.processName, runningAppProcessInfo);
            }
        }
        return map;
    }

    public static boolean isMainProcess(Context context) {
        String curProcessName;
        Boolean bool = LIZ;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (context == null || (curProcessName = getCurProcessName(context)) == null) {
            return false;
        }
        Boolean boolValueOf = Boolean.valueOf(curProcessName.equals(context.getPackageName()));
        LIZ = boolValueOf;
        if (!boolValueOf.booleanValue()) {
            return false;
        }
        return true;
    }

    public static boolean isNormalGameProcess(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (!str.endsWith(":minigame0") && !str.endsWith(":minigame1") && !str.endsWith(":minigame2") && !str.endsWith(":minigame3") && !str.endsWith(":minigame4")) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x015f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String getCurProcessName(android.content.Context r13) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 359
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.bdpbase.util.ProcessUtil.getCurProcessName(android.content.Context):java.lang.String");
    }

    public static boolean isMiniAppProcess(Context context, String str) {
        if (str != null && str.contains(":miniapp")) {
            return true;
        }
        return false;
    }

    public static boolean isMiniGameProcess(Context context, String str) {
        if (str != null && str.contains(":minigame")) {
            return true;
        }
        return false;
    }

    public static boolean checkProcessExist(Context context, String str) {
        try {
            Iterator it = LIZLLL((ActivityManager) context.getSystemService("activity")).iterator();
            while (it.hasNext()) {
                if (TextUtils.equals(((ActivityManager.RunningAppProcessInfo) it.next()).processName, str)) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.bdp.uti.ProcessUtil", "checkProcessExist", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    public static int getPidFromProcessName(Context context, String str) {
        try {
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : LIZ((ActivityManager) context.getSystemService("activity"))) {
                if (TextUtils.equals(runningAppProcessInfo.processName, str)) {
                    return runningAppProcessInfo.pid;
                }
            }
            return 0;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.bdp.uti.ProcessUtil", "getPidFromProcessName", "java/lang/Throwable", ProfileManager.VERSION);
            return 0;
        }
    }

    public static boolean checkProcessExist(Context context, int i) {
        try {
            Iterator it = LIZIZ((ActivityManager) context.getSystemService("activity")).iterator();
            while (it.hasNext()) {
                if (((ActivityManager.RunningAppProcessInfo) it.next()).pid == i) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.bdp.uti.ProcessUtil", "checkProcessExist", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    public static void finishAppTaskForProcess(Context context, Class<? extends Activity> cls) {
        try {
            for (ActivityManager.AppTask appTask : ((ActivityManager) context.getSystemService("activity")).getAppTasks()) {
                ComponentName component = appTask.getTaskInfo().baseIntent.getComponent();
                if (component != null) {
                    if (TextUtils.equals(component.getClassName(), cls.getName())) {
                        appTask.finishAndRemoveTask();
                        return;
                    }
                } else {
                    return;
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.bdp.uti.ProcessUtil", "finishAppTaskForProcess", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void killCurrentProcessActivityStack(Context context, String str) {
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager == null) {
            return;
        }
        try {
            List<ActivityManager.AppTask> appTasks = activityManager.getAppTasks();
            if (appTasks != null && appTasks.size() > 0) {
                for (ActivityManager.AppTask appTask : appTasks) {
                    ComponentName component = appTask.getTaskInfo().baseIntent.getComponent();
                    if (component != null) {
                        int iIndexOf = str.indexOf(Constants.COLON_SEPARATOR);
                        String strReplace = "";
                        if (iIndexOf >= 0) {
                            strReplace = str.substring(iIndexOf + 1).replace("minigame", "");
                        }
                        String className = component.getClassName();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("MiniGameActivity");
                        sb.append(strReplace);
                        if (!className.endsWith(StringBuilderCache.release(sb))) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("MiniGameFloatStyleActivity");
                            sb2.append(strReplace);
                            if (!className.endsWith(StringBuilderCache.release(sb2))) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("MiniGameFloatStyleHostStackActivity");
                                sb3.append(strReplace);
                                if (!className.endsWith(StringBuilderCache.release(sb3))) {
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("MiniGameInHostStackActivity");
                                    sb4.append(strReplace);
                                    if (className.endsWith(StringBuilderCache.release(sb4))) {
                                    }
                                }
                            }
                        }
                        appTask.finishAndRemoveTask();
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("remove  ");
                        sb5.append(className);
                        sb5.append("from activity stacks");
                        AppBrandLogger.i("ProcessUtil", StringBuilderCache.release(sb5));
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.bdp.uti.ProcessUtil", "killCurrentProcessActivityStack", "java/lang/Exception", ProfileManager.VERSION);
            AppBrandLogger.e("ProcessUtil", e);
        }
    }
}
