package com.ss.android.message.util;

import O.O;
import X.C0HAY;
import X.C0HBG;
import X.C0HD8;
import X.C0HTK;
import X.C0HZA;
import X.C441120HBj;
import android.app.ActivityManager;
import android.app.AppOpsManager;
import android.app.Application;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import androidx.core.app.NotificationManagerCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.model.ProcessEnum;
import com.bytedance.common.model.PushCommonConfiguration;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.push.interfaze.IPushCommonConfiguration;
import com.bytedance.common.support.PushCommonSupport;
import com.bytedance.common.support.service.IPushConfigurationService;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.reflect.Reflect;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.settings.LocalSettings;
import com.bytedance.push.settings.PushOnlineSettings;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes3.dex */
public final class ToolUtils {
    public static String LIZ;
    public static String LIZIZ;
    public static ProcessEnum LIZJ;
    public static Boolean LIZLLL;
    public static long LJIIJ;
    public static List<ActivityManager.RunningAppProcessInfo> LJIIL;
    public static final Object LJ = new Object();
    public static final Object LJFF = new Object();
    public static boolean LJI = false;
    public static boolean LJII = false;
    public static String LJIIIIZZ = "";
    public static final Object LJIIIZ = new Object();
    public static final Object LJIIJJI = new Object();
    public static long LJIILIIL = 0;
    public static long LJIILJJIL = 0;
    public static int LJIILL = -1;

    public static void LJJIJ() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_killProcess(Process.myPid());
    }

    public static String LJIILIIL() {
        String strLJIJI = LJIJI("ro.build.version.emui");
        if (TextUtils.isEmpty(strLJIJI)) {
            return LJIJI("ro.build.version.magic");
        }
        return strLJIJI;
    }

    public static String LJIIJJI() {
        try {
            Method declaredMethod = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityThread", false, Application.class.getClassLoader()).getDeclaredMethod("currentProcessName", new Class[0]);
            declaredMethod.setAccessible(true);
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, null, new Object[0]);
            if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke instanceof String) {
                return (String) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.mes.uti.ToolUtils", "gcuprnabacth", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        return null;
    }

    public static boolean LJJ() {
        if (LJIILL == -1) {
            String strLIZ = C0HD8.LIZIZ().LIZ("log.tag.push.debug_mode");
            if (TextUtils.isEmpty(strLIZ)) {
                LJIILL = 0;
            } else {
                try {
                    LJIILL = Integer.parseInt(strLIZ);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.mes.uti.ToolUtils", "isDebugModeFromProc", "java/lang/Throwable", ProfileManager.VERSION);
                    LJIILL = 0;
                }
            }
        }
        if (LJIILL != 1) {
            return false;
        }
        return true;
    }

    public static boolean LJJI() {
        try {
            String str = Build.BRAND;
            if (StringUtils.isEmpty(str) || !str.toLowerCase().startsWith("huawei")) {
                String str2 = Build.MANUFACTURER;
                if (StringUtils.isEmpty(str2)) {
                    return false;
                }
                if (!str2.toLowerCase().startsWith("huawei")) {
                    return false;
                }
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.mes.uti.ToolUtils", "isHuaweiDevice", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    public static boolean LJJIIJ() {
        if (!LJII) {
            try {
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("miui.os.Build") != null) {
                    LJI = true;
                    LJII = true;
                    return true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.mes.uti.ToolUtils", "ismiu", "java/lang/Exception", ProfileManager.VERSION);
            }
            LJII = true;
        }
        return LJI;
    }

    public static long LJFF() {
        long j = LJIILIIL;
        if (j == 0) {
            String strLIZ = C0HD8.LIZIZ().LIZ("log.tag.push.timestamp");
            if (TextUtils.isEmpty(strLIZ)) {
                LJIILIIL = -1L;
            } else {
                try {
                    LJIILIIL = Long.parseLong(strLIZ);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.mes.uti.ToolUtils", "currentTimeMillis", "java/lang/Throwable", ProfileManager.VERSION);
                    LJIILIIL = -1L;
                }
                LJIILJJIL = System.currentTimeMillis();
                return LJIILIIL;
            }
        } else if (j != -1) {
            return j + (System.currentTimeMillis() - LJIILJJIL);
        }
        return System.currentTimeMillis();
    }

    public static List<ActivityManager.RunningAppProcessInfo> LJIIZILJ() {
        ActivityManager activityManager = (ActivityManager) C0HAY.LIZ.getSystemService("activity");
        if (!HeliosOptimize.shouldSkip(101303, activityManager)) {
            Object[] objArr = new Object[0];
            if (!HeliosOptimize.shouldSkip(101303, activityManager, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/List;");
                extraInfo.setHashTokenValue(539576745);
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
        }
        return activityManager.getRunningAppProcesses();
    }

    public static boolean LJJIIJZLJL() {
        boolean z;
        boolean z2;
        String str = Build.MANUFACTURER;
        String str2 = Build.BRAND;
        if (!TextUtils.isEmpty(str) && (str.toLowerCase().contains("oppo") || str.toLowerCase().contains("oneplus"))) {
            z = true;
        } else {
            z = false;
        }
        if (!TextUtils.isEmpty(str2) && (str2.toLowerCase().contains("oppo") || str2.toLowerCase().contains("oneplus"))) {
            z2 = true;
        } else {
            z2 = false;
        }
        C0HD8 c0hd8LIZIZ = C0HD8.LIZIZ();
        if (TextUtils.isEmpty(c0hd8LIZIZ.LJFF)) {
            c0hd8LIZIZ.LJFF = c0hd8LIZIZ.LIZ("ro.build.version.opporom");
        }
        if ((!TextUtils.isEmpty(c0hd8LIZIZ.LJFF)) || z || z2) {
            return true;
        }
        return false;
    }

    public static String LJIIIZ() throws IOException {
        BufferedReader bufferedReader;
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("/proc/");
            sb.append(Process.myPid());
            sb.append("/cmdline");
            bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(StringBuilderCache.release(sb)), "iso-8859-1"));
        } catch (Throwable th) {
            th = th;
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
            if (C0HZA.LIZ) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("get processName = ");
                sb3.append(sb2.toString());
                C0HZA.LIZIZ("Process", StringBuilderCache.release(sb3));
            }
            String string = sb2.toString();
            try {
                bufferedReader.close();
                return string;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.mes.uti.ToolUtils", "gcur1prnafpro16", "java/lang/Exception", ProfileManager.VERSION);
                return string;
            }
        } catch (Throwable th2) {
            th = th2;
            CatcherTrace.reportThrowable(th, "c.s.a.mes.uti.ToolUtils", "gcur1prnafpro16", "java/lang/Throwable", ProfileManager.VERSION);
            if (bufferedReader != null) {
                try {
                    bufferedReader.close();
                    return null;
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.mes.uti.ToolUtils", "gcur1prnafpro16", "java/lang/Exception", ProfileManager.VERSION);
                    return null;
                }
            }
            return null;
        }
    }

    public static String LJIILL() {
        boolean z;
        String strLJIILIIL;
        boolean z2;
        String str;
        StringBuilder sb = new StringBuilder();
        try {
            if (LJJIIJ()) {
                sb.append("MIUI-");
            } else {
                boolean z3 = false;
                if (Build.DISPLAY.indexOf("Flyme") < 0 && !Build.USER.equals("flyme")) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    sb.append("FLYME-");
                } else {
                    String strLJIILIIL2 = LJIILIIL();
                    if (TextUtils.isEmpty(strLJIILIIL2)) {
                        strLJIILIIL = LJIILIIL();
                    } else {
                        strLJIILIIL = strLJIILIIL2;
                    }
                    if ((!TextUtils.isEmpty(strLJIILIIL) && strLJIILIIL.toLowerCase().startsWith("emotionui")) || LJJI()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        if ("angler".equals(Build.BOARD) && (str = Build.MODEL) != null && str.toLowerCase().contains("nexus") && str.toLowerCase().contains("6p")) {
                            z3 = true;
                        }
                        if (!z3) {
                            sb.append("EMUI-");
                        }
                    }
                    if (!TextUtils.isEmpty(strLJIILIIL2)) {
                        sb.append(strLJIILIIL2);
                        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                    }
                }
            }
            sb.append(Build.VERSION.INCREMENTAL);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.mes.uti.ToolUtils", "getRomInfo", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return sb.toString();
    }

    public static List<ActivityManager.RunningAppProcessInfo> LJIILLIIL() {
        if (!LJIJJLI(C0HAY.LIZ)) {
            C0HZA.LIZIZ("ToolUtils", "[getRunningAppProcesses]return  empty running process because cur is inactive user");
            return new ArrayList();
        }
        boolean zBooleanValue = false;
        try {
            Map<String, Boolean> map = C441120HBj.LIZJ;
            Boolean bool = (Boolean) ((HashMap) map).get("opt_sensitive_api_invoke");
            if (bool != null) {
                C0HZA.LIZIZ("PushCommonSetting", "[getValueFromPushOnlineSettingsSp]return cache value for opt_sensitive_api_invoke");
                zBooleanValue = bool.booleanValue();
            } else {
                Application application = C0HAY.LIZ;
                if (application == null) {
                    C0HZA.LIZIZ("PushCommonSetting", "[getValueFromPushOnlineSettingsSp]return defaultValue because context is null");
                } else {
                    boolean z = KevaSpAopHook.getSharedPreferences(application, "push_multi_process_config", 4).getBoolean("opt_sensitive_api_invoke", false);
                    ((HashMap) map).put("opt_sensitive_api_invoke", Boolean.valueOf(z));
                    C0HZA.LIZIZ("PushCommonSetting", "[getValueFromPushOnlineSettingsSp]return " + z + " for opt_sensitive_api_invoke");
                    zBooleanValue = z;
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.pus9.set.PushCommonSetting", "getValueFromPushOnlineSettingsSp", "java/lang/Throwable", ProfileManager.VERSION);
            C0HZA.LJFF("PushCommonSetting", "[getValueFromPushOnlineSettingsSp]return defaultValue because exception ", th);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[getRunningAppProcesses]optSensitiveApiInvoke:");
        sb.append(zBooleanValue);
        C0HZA.LIZIZ("ToolUtils", StringBuilderCache.release(sb));
        if (zBooleanValue) {
            synchronized (LJIIJJI) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - LJIIJ >= 1000) {
                    C0HZA.LIZIZ("ToolUtils", "[getRunningAppProcesses]invoke getRunningAppProcess");
                    LJIIJ = jCurrentTimeMillis;
                    LJIIL = LJIIZILJ();
                } else {
                    C0HZA.LIZIZ("ToolUtils", "[getRunningAppProcesses]api invoke frequency,return lastRunningAppProcess");
                }
            }
            return LJIIL;
        }
        C0HZA.LIZIZ("ToolUtils", "[getRunningAppProcesses]invoke getRunningAppProcessesInternal without any frequency because settings of opt_sensitive_api_invoke is false");
        return LJIIZILJ();
    }

    public static ProcessEnum LJII(Context context) {
        ProcessEnum processEnum = LIZJ;
        if (processEnum != null) {
            return processEnum;
        }
        ProcessEnum process = ProcessEnum.parseProcess(LJIIIIZZ(context), context.getPackageName());
        LIZJ = process;
        return process;
    }

    public static String LJIIJ(Context context) {
        String str = LIZIZ;
        if (!StringUtils.isEmpty(str)) {
            return str;
        }
        String strLJIILJJIL = LJIILJJIL(context, LJIIIIZZ(context));
        LIZIZ = strLJIILJJIL;
        return strLJIILJJIL;
    }

    public static boolean LJIJJ(Context context) {
        List<NotificationChannel> notificationChannels;
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        if (Build.VERSION.SDK_INT < 26 || ((notificationChannels = notificationManager.getNotificationChannels()) != null && notificationChannels.size() > 0)) {
            return true;
        }
        return false;
    }

    public static boolean LJJIII(Context context) {
        String strLJIIIIZZ = LJIIIIZZ(context);
        if (strLJIIIIZZ != null && strLJIIIIZZ.endsWith(":push")) {
            LIZLLL = Boolean.FALSE;
            return true;
        }
        return false;
    }

    public static boolean LJJIIZ(Context context) {
        String strLJIIIIZZ = LJIIIIZZ(context);
        if (strLJIIIIZZ != null) {
            if (strLJIIIIZZ.endsWith(":smp") || strLJIIIIZZ.endsWith(":widgetProvider")) {
                LIZLLL = Boolean.FALSE;
                return true;
            }
            return false;
        }
        return false;
    }

    public static Map<String, String> LIZ(Map<String, String> map) {
        Map map2;
        try {
            BDNetworkTagContextProviderAdapter bDNetworkTagContextProviderAdapter = new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.message.util.ToolUtils.1
                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                public final int triggerType() {
                    return 0;
                }

                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                public boolean markAsNewUser() {
                    return super.markAsNewUser();
                }
            };
            if (map != null) {
                map2 = map;
            } else {
                map2 = new HashMap();
            }
            Pair<String, String> pairBuildBDNetworkTag = BDNetworkTagManager.getInstance().buildBDNetworkTag(bDNetworkTagContextProviderAdapter);
            map2.put(pairBuildBDNetworkTag.first, pairBuildBDNetworkTag.second);
            return map2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.mes.uti.ToolUtils", "addNetworkTagToHeader", "java/lang/Exception", ProfileManager.VERSION);
            return map;
        }
    }

    public static String LJIIL(Context context) {
        HashMap map = new HashMap();
        String string = KevaSpAopHook.getSharedPreferences(context, "push_multi_process_config", 4).getString("ssids", "");
        if (!StringUtils.isEmpty(string)) {
            StringUtils.stringToMap(string, map);
        }
        return (String) map.get("device_id");
    }

    public static boolean LJIJJLI(Context context) {
        IPushCommonConfiguration iPushCommonConfiguration;
        PushCommonConfiguration pushCommonConfiguration = PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration();
        if (pushCommonConfiguration == null || (iPushCommonConfiguration = pushCommonConfiguration.mIPushCommonConfiguration) == null || iPushCommonConfiguration.isGuestMode() || !iPushCommonConfiguration.hasAgreedForPrivacyDialog()) {
            return false;
        }
        return !TextUtils.isEmpty(LJIIL(context));
    }

    public static boolean LJJIFFI(Context context) {
        Boolean bool = LIZLLL;
        if (bool != null) {
            return bool.booleanValue();
        }
        String strLJIIIIZZ = LJIIIIZZ(context);
        boolean z = false;
        if (strLJIIIIZZ != null) {
            if (strLJIIIIZZ.contains(Constants.COLON_SEPARATOR)) {
                return false;
            }
            if (strLJIIIIZZ.equals(context.getPackageName())) {
                z = true;
            }
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        LIZLLL = boolValueOf;
        return boolValueOf.booleanValue();
    }

    public static boolean LJJIIZI(String str) {
        try {
            String str2 = Build.BRAND;
            if (StringUtils.isEmpty(str2) || !str2.toLowerCase().startsWith(str)) {
                String str3 = Build.MANUFACTURER;
                if (!StringUtils.isEmpty(str3)) {
                    if (str3.toLowerCase().startsWith(str)) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.mes.uti.ToolUtils", "isTargetBrandDevice", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    public static int LJJIJIL(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return Integer.parseInt(str);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.mes.uti.ToolUtils", "paint3", "java/lang/Throwable", ProfileManager.VERSION);
                C0HZA.LJFF("ToolUtils", "[parseLong] ", th);
                return 1;
            }
        }
        return 1;
    }

    public static String LJ(Bundle bundle) {
        Set<String> setKeySet;
        if (bundle == null || (setKeySet = bundle.keySet()) == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (String str : setKeySet) {
            Object obj = bundle.get(str);
            if (obj instanceof Intent) {
                sb.append(String.format("%s--%s\n", str, LJ(((Intent) obj).getExtras())));
            } else {
                sb.append(String.format("%s--%s\n", str, obj));
            }
        }
        return sb.toString();
    }

    public static List LJIJ(ActivityManager activityManager) {
        if (!HeliosOptimize.shouldSkip(101301, activityManager)) {
            Object[] objArr = {5};
            if (!HeliosOptimize.shouldSkip(101301, activityManager, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(I)Ljava/util/List;");
                extraInfo.setHashTokenValue(-274441062);
                extraInfo.psm = 0;
                Result resultPreInvoke = heliosApiHook.preInvoke(101301, "android/app/ActivityManager", "getRunningTasks", activityManager, objArr, "java.util.List", extraInfo);
                if (resultPreInvoke.isIntercept()) {
                    return (List) resultPreInvoke.getReturnValue();
                }
            }
        }
        return activityManager.getRunningTasks(5);
    }

    public static Boolean LJJII(Context context) {
        IPushCommonConfiguration iPushCommonConfiguration = PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration().mIPushCommonConfiguration;
        if (iPushCommonConfiguration != null && iPushCommonConfiguration.hasAgreedForPrivacyDialog()) {
            if (LJJIFFI(context)) {
                C0HZA.LIZIZ("ToolUtils", "isMainProcess return true when isMainProcessStart is invoked.");
                return Boolean.TRUE;
            }
            C0HZA.LIZIZ("ToolUtils", "getRunningAppProcesses is to be invoked when isMainProcessStart is invoked.");
            try {
                List<ActivityManager.RunningAppProcessInfo> listLJIILLIIL = LJIILLIIL();
                String packageName = context.getPackageName();
                if (listLJIILLIIL != null && !listLJIILLIIL.isEmpty()) {
                    Iterator<ActivityManager.RunningAppProcessInfo> it = listLJIILLIIL.iterator();
                    while (it.hasNext()) {
                        if (packageName.equals(it.next().processName)) {
                            return Boolean.TRUE;
                        }
                    }
                }
                return Boolean.FALSE;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.mes.uti.ToolUtils", "isMainProcessStart", "java/lang/Throwable", ProfileManager.VERSION);
                return null;
            }
        }
        C0HZA.LIZIZ("ToolUtils", "hasAgreedForPrivacyDialog return false when isMainProcessStart is invoked.");
        return null;
    }

    public static String LJJIJIIJI(List<String> list) {
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = (ArrayList) list;
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (TextUtils.isEmpty((String) it.next())) {
                    it.remove();
                }
            }
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                sb.append((String) arrayList.get(i));
                if (i < size - 1) {
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
            }
        }
        return sb.toString();
    }

    public static List<String> LJJIL(String str) {
        ArrayList arrayList = new ArrayList();
        if (str != null && str.length() > 0) {
            try {
                String[] strArrSplit = str.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                Iterator it = new ArrayList(Arrays.asList(strArrSplit)).iterator();
                while (it.hasNext()) {
                    if (TextUtils.isEmpty((String) it.next())) {
                        it.remove();
                    }
                }
                for (String str2 : strArrSplit) {
                    if (!TextUtils.isEmpty(str2) && !arrayList.contains(str2)) {
                        arrayList.add(str2);
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.mes.uti.ToolUtils", "stringDividedByCommaToList", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
        return arrayList;
    }

    public static List<Long> LJJIZ(String str) {
        ArrayList arrayList = new ArrayList();
        if (str != null && str.length() > 0) {
            try {
                String[] strArrSplit = str.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                Iterator it = new ArrayList(Arrays.asList(strArrSplit)).iterator();
                while (it.hasNext()) {
                    if (TextUtils.isEmpty((String) it.next())) {
                        it.remove();
                    }
                }
                for (String str2 : strArrSplit) {
                    if (!TextUtils.isEmpty(str2)) {
                        try {
                            arrayList.add(Long.valueOf(str2));
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.mes.uti.ToolUtils", "strtli", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                    }
                }
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.mes.uti.ToolUtils", "strtli", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
            }
        }
        return arrayList;
    }

    public static String LJJJ(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.update(str.getBytes(StandardCharsets.UTF_8));
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb = new StringBuilder();
            for (byte b : bArrDigest) {
                String hexString = Integer.toHexString(b & 255);
                if (hexString.length() == 1) {
                    sb.append('0');
                }
                sb.append(hexString);
            }
            return sb.toString();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.mes.uti.ToolUtils", "toSha256", "java/lang/Throwable", ProfileManager.VERSION);
            C0HZA.LJ("ToolUtils", "[toMd5]exception:" + th.getLocalizedMessage());
            return str;
        }
    }

    public static int LIZLLL(Context context) {
        if (context == null) {
            return -1;
        }
        if (Build.VERSION.SDK_INT >= 24) {
            try {
                if (!((Boolean) Reflect.on((NotificationManager) context.getSystemService("notification")).call("areNotificationsEnabled").get()).booleanValue()) {
                    return 0;
                }
                return 1;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.mes.uti.ToolUtils", "are2not6ena2", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        try {
            AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService("appops");
            ApplicationInfo applicationInfo = context.getApplicationInfo();
            String packageName = context.getApplicationContext().getPackageName();
            int i = applicationInfo.uid;
            Reflect reflectOn = Reflect.on(appOpsManager);
            Class<?> cls = Integer.TYPE;
            if (((Integer) reflectOn.call("checkOpNoThrow", new Class[]{cls, cls, String.class}, Integer.valueOf(((Integer) reflectOn.field(NotificationManagerCompat.OP_POST_NOTIFICATION, cls).get()).intValue()), Integer.valueOf(i), packageName).get()).intValue() != 0) {
                return 0;
            }
            return 1;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.mes.uti.ToolUtils", "are2not6ena2", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return -1;
        }
    }

    public static String LJI(Context context) {
        boolean zOptAnr;
        boolean zLIZLLL;
        PushCommonConfiguration pushCommonConfiguration;
        C0HZA.LIZIZ("ToolUtils", O.C("[getAndroidId]sAndroidId:", LJIIIIZZ, " stack:", Log.getStackTraceString(new Throwable())));
        synchronized (LJIIIZ) {
            if (!TextUtils.isEmpty(LJIIIIZZ)) {
                C0HZA.LIZIZ("ToolUtils", O.C("[getAndroidId]cur has valid android,return ", LJIIIIZZ));
                return LJIIIIZZ;
            }
            if (!LJIJJLI(context)) {
                C0HZA.LIZIZ("ToolUtils", O.C("[getAndroidId]return ", LJIIIIZZ, " because cur is guest user"));
                return LJIIIIZZ;
            }
            IPushConfigurationService pushConfigurationService = PushCommonSupport.getInstance().getPushConfigurationService();
            boolean z = false;
            if (pushConfigurationService != null && (pushCommonConfiguration = pushConfigurationService.getPushCommonConfiguration()) != null) {
                zOptAnr = pushCommonConfiguration.mIPushCommonConfiguration.optAnr();
            } else {
                zOptAnr = false;
            }
            if (!zOptAnr) {
                z = true;
            }
            if (z) {
                zLIZLLL = C0HBG.LIZLLL();
            } else {
                zLIZLLL = C0HBG.i;
            }
            if (zLIZLLL) {
                C0HZA.LIZIZ("ToolUtils", "[getAndroidId]use cache because cur is background");
                if (TextUtils.isEmpty(LJIIIIZZ) && ((PushOnlineSettings) C0HTK.LIZ(context, PushOnlineSettings.class)).LJLLJ()) {
                    LJIIIIZZ = ((LocalSettings) C0HTK.LIZ(context, LocalSettings.class)).getAndroidId();
                }
                return LJIIIIZZ;
            }
            try {
                C0HZA.LIZIZ("ToolUtils", "[getAndroidId]invoke sys api to get android_id");
                String strCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString(context.getContentResolver(), "android_id");
                LJIIIIZZ = strCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString;
                if (!TextUtils.isEmpty(strCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString)) {
                    ((LocalSettings) C0HTK.LIZ(context, LocalSettings.class)).LLIL(LJIIIIZZ);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.mes.uti.ToolUtils", "ganid", "java/lang/Throwable", ProfileManager.VERSION);
                C0HZA.LJFF("ToolUtils", "error when get android_id", th);
            }
            return LJIIIIZZ;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0051 A[Catch: all -> 0x009b, TryCatch #1 {, blocks: (B:6:0x000d, B:8:0x0011, B:9:0x0021, B:11:0x0029, B:12:0x002b, B:14:0x002d, B:16:0x0034, B:20:0x0049, B:22:0x0051, B:23:0x0053, B:25:0x0055, B:27:0x0061, B:28:0x0063, B:30:0x0065, B:32:0x0071, B:33:0x0073, B:36:0x0077, B:38:0x0081, B:39:0x0085, B:41:0x008b, B:43:0x0095, B:44:0x0097, B:45:0x0099, B:18:0x003a), top: B:55:0x000d, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0055 A[Catch: all -> 0x009b, TryCatch #1 {, blocks: (B:6:0x000d, B:8:0x0011, B:9:0x0021, B:11:0x0029, B:12:0x002b, B:14:0x002d, B:16:0x0034, B:20:0x0049, B:22:0x0051, B:23:0x0053, B:25:0x0055, B:27:0x0061, B:28:0x0063, B:30:0x0065, B:32:0x0071, B:33:0x0073, B:36:0x0077, B:38:0x0081, B:39:0x0085, B:41:0x008b, B:43:0x0095, B:44:0x0097, B:45:0x0099, B:18:0x003a), top: B:55:0x000d, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LJIIIIZZ(android.content.Context r7) {
        /*
            java.lang.String r0 = com.ss.android.ugc.aweme.lancet.ProcessNameLancet.getProcessNameFromLocal()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto La0
            java.lang.Object r6 = com.ss.android.message.util.ToolUtils.LJFF
            monitor-enter(r6)
            java.lang.String r0 = com.ss.android.message.util.ToolUtils.LIZ     // Catch: java.lang.Throwable -> L9b
            if (r0 != 0) goto L21
            com.bytedance.common.support.IPushCommonSupport r0 = com.bytedance.common.support.PushCommonSupport.getInstance()     // Catch: java.lang.Throwable -> L9b
            com.bytedance.common.support.service.IPushConfigurationService r0 = r0.getPushConfigurationService()     // Catch: java.lang.Throwable -> L9b
            com.bytedance.common.model.PushCommonConfiguration r0 = r0.getPushCommonConfiguration()     // Catch: java.lang.Throwable -> L9b
            java.lang.String r0 = r0.mProcess     // Catch: java.lang.Throwable -> L9b
            com.ss.android.message.util.ToolUtils.LIZ = r0     // Catch: java.lang.Throwable -> L9b
        L21:
            java.lang.String r0 = com.ss.android.message.util.ToolUtils.LIZ     // Catch: java.lang.Throwable -> L9b
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Throwable -> L9b
            if (r0 != 0) goto L2d
            java.lang.String r4 = com.ss.android.message.util.ToolUtils.LIZ     // Catch: java.lang.Throwable -> L9b
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L9b
            goto L9e
        L2d:
            int r1 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> L9b
            r0 = 28
            r4 = 0
            if (r1 < r0) goto L48
            java.lang.String r0 = android.app.Application.getProcessName()     // Catch: java.lang.Exception -> L39 java.lang.Throwable -> L9b
            goto L49
        L39:
            r5 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.mes.uti.ToolUtils"
            java.lang.String r0 = "gcuprnabapp2"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r1, r0, r3, r2)     // Catch: java.lang.Throwable -> L9b
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r5)     // Catch: java.lang.Throwable -> L9b
        L48:
            r0 = r4
        L49:
            com.ss.android.message.util.ToolUtils.LIZ = r0     // Catch: java.lang.Throwable -> L9b
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Throwable -> L9b
            if (r0 != 0) goto L55
            java.lang.String r4 = com.ss.android.message.util.ToolUtils.LIZ     // Catch: java.lang.Throwable -> L9b
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L9b
            goto L9e
        L55:
            java.lang.String r0 = LJIIJJI()     // Catch: java.lang.Throwable -> L9b
            com.ss.android.message.util.ToolUtils.LIZ = r0     // Catch: java.lang.Throwable -> L9b
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Throwable -> L9b
            if (r0 != 0) goto L65
            java.lang.String r4 = com.ss.android.message.util.ToolUtils.LIZ     // Catch: java.lang.Throwable -> L9b
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L9b
            goto L9e
        L65:
            java.lang.String r0 = LJIIIZ()     // Catch: java.lang.Throwable -> L9b
            com.ss.android.message.util.ToolUtils.LIZ = r0     // Catch: java.lang.Throwable -> L9b
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Throwable -> L9b
            if (r0 != 0) goto L75
            java.lang.String r4 = com.ss.android.message.util.ToolUtils.LIZ     // Catch: java.lang.Throwable -> L9b
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L9b
            goto L9e
        L75:
            if (r7 == 0) goto L97
            int r3 = android.os.Process.myPid()     // Catch: java.lang.Throwable -> L9b
            java.util.List r0 = LJIILLIIL()     // Catch: java.lang.Throwable -> L9b
            if (r0 == 0) goto L97
            java.util.Iterator r2 = r0.iterator()     // Catch: java.lang.Throwable -> L9b
        L85:
            boolean r0 = r2.hasNext()     // Catch: java.lang.Throwable -> L9b
            if (r0 == 0) goto L97
            java.lang.Object r1 = r2.next()     // Catch: java.lang.Throwable -> L9b
            android.app.ActivityManager$RunningAppProcessInfo r1 = (android.app.ActivityManager.RunningAppProcessInfo) r1     // Catch: java.lang.Throwable -> L9b
            int r0 = r1.pid     // Catch: java.lang.Throwable -> L9b
            if (r0 != r3) goto L85
            java.lang.String r4 = r1.processName     // Catch: java.lang.Throwable -> L9b
        L97:
            com.ss.android.message.util.ToolUtils.LIZ = r4     // Catch: java.lang.Throwable -> L9b
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L9b
            goto L9e
        L9b:
            r0 = move-exception
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L9b
            throw r0
        L9e:
            com.ss.android.ugc.aweme.lancet.ProcessNameLancet.sProcessName = r4
        La0:
            java.lang.String r0 = com.ss.android.ugc.aweme.lancet.ProcessNameLancet.sProcessName
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.message.util.ToolUtils.LJIIIIZZ(android.content.Context):java.lang.String");
    }

    public static String LJIJI(String str) throws IOException {
        String str2;
        BufferedReader bufferedReader = null;
        String line = null;
        try {
            Runtime runtime = Runtime.getRuntime();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getprop ");
            sb.append(str);
            Process processCom_ss_android_ugc_aweme_lancet_ExecLancet_exec = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ExecLancet_exec(runtime, StringBuilderCache.release(sb));
            BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(processCom_ss_android_ugc_aweme_lancet_ExecLancet_exec.getInputStream()), 1024);
            try {
                line = bufferedReader2.readLine();
                processCom_ss_android_ugc_aweme_lancet_ExecLancet_exec.destroy();
                try {
                    bufferedReader2.close();
                    return line;
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.mes.uti.ToolUtils", "gsyspro1", "java/io/IOException", ProfileManager.VERSION);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Exception while closing InputStream");
                    sb2.append(e.getMessage());
                    C0HZA.LJ("ToolUtils", StringBuilderCache.release(sb2));
                    return line;
                }
            } catch (Throwable th) {
                th = th;
                str2 = line;
                bufferedReader = bufferedReader2;
                try {
                    CatcherTrace.reportThrowable(th, "c.s.a.mes.uti.ToolUtils", "gsyspro1", "java/lang/Throwable", ProfileManager.VERSION);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("Unable to read sysprop ");
                    sb3.append(str);
                    sb3.append(th.getMessage());
                    C0HZA.LJ("ToolUtils", StringBuilderCache.release(sb3));
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                            return str2;
                        } catch (IOException e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.mes.uti.ToolUtils", "gsyspro1", "java/io/IOException", ProfileManager.VERSION);
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("Exception while closing InputStream");
                            sb4.append(e2.getMessage());
                            C0HZA.LJ("ToolUtils", StringBuilderCache.release(sb4));
                            return str2;
                        }
                    }
                    return str2;
                } catch (Throwable th2) {
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                            throw th2;
                        } catch (IOException e3) {
                            CatcherTrace.reportThrowable(e3, "c.s.a.mes.uti.ToolUtils", "gsyspro1", "java/io/IOException", ProfileManager.VERSION);
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("Exception while closing InputStream");
                            sb5.append(e3.getMessage());
                            C0HZA.LJ("ToolUtils", StringBuilderCache.release(sb5));
                            throw th2;
                        }
                    }
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            str2 = null;
        }
    }

    public static String LJIILJJIL(Context context, String str) {
        if (TextUtils.equals(str, context.getPackageName())) {
            return "main";
        }
        if (str.contains(Constants.COLON_SEPARATOR)) {
            return str.split(Constants.COLON_SEPARATOR)[1];
        }
        return "";
    }

    public static boolean LJJIJIIJIL(String str, boolean z) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return Boolean.parseBoolean(str);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.mes.uti.ToolUtils", "parseBool", "java/lang/Throwable", ProfileManager.VERSION);
                C0HZA.LJFF("ToolUtils", "[parseBool] ", th);
            }
        }
        return z;
    }

    public static long LJJIJL(String str, long j) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return Long.parseLong(str);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.mes.uti.ToolUtils", "palon", "java/lang/Throwable", ProfileManager.VERSION);
                C0HZA.LJFF("ToolUtils", "[parseLong] ", th);
            }
        }
        return j;
    }

    public static String LIZIZ(String str, List<Pair<String, String>> list) {
        StringBuilder sb = new StringBuilder(str);
        if (str.indexOf(63) < 0) {
            sb.append("?");
        } else {
            sb.append("&");
        }
        sb.append(NetworkUtils.format(list, "UTF-8"));
        return sb.toString();
    }

    public static String LIZJ(String str, Map<String, String> map) {
        ArrayList arrayList = new ArrayList();
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                arrayList.add(new Pair(entry.getKey(), entry.getValue()));
            }
        }
        return LIZIZ(str, arrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJIL(android.content.Context r18, java.lang.String r19) {
        /*
            r10 = 0
            r1 = r18
            if (r1 == 0) goto L88
            r2 = r19
            boolean r0 = com.bytedance.common.utility.StringUtils.isEmpty(r2)
            if (r0 != 0) goto L88
            java.lang.String r0 = "activity"
            r1.getSystemService(r0)
            java.util.List r1 = LJIILLIIL()
            if (r1 == 0) goto L88
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L88
            java.util.Iterator r1 = r1.iterator()
        L22:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L88
            java.lang.Object r6 = r1.next()
            android.app.ActivityManager$RunningAppProcessInfo r6 = (android.app.ActivityManager.RunningAppProcessInfo) r6
            java.lang.String r0 = r6.processName
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L22
            r1 = 10000003(0x989683, float:1.4012989E-38)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r6)
            if (r0 != 0) goto La0
            java.lang.Object[] r7 = new java.lang.Object[r10]
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r6, r7)
            if (r0 != 0) goto La0
            com.bytedance.helios.statichook.api.HeliosApiHook r2 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r2.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r9 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "I"
            r9.<init>(r10, r0)
            r0 = 1336252383(0x4fa597df, float:5.5563873E9)
            r9.setHashTokenValue(r0)
            r9.psm = r10
            r3 = 10000003(0x989683, float:1.4012989E-38)
            java.lang.String r4 = "android/app/ActivityManager$RunningAppProcessInfo"
            java.lang.String r5 = "importance"
            java.lang.String r8 = "int"
            com.bytedance.helios.statichook.api.Result r1 = r2.preInvoke(r3, r4, r5, r6, r7, r8, r9)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L89
            java.lang.String r4 = "android/app/ActivityManager$RunningAppProcessInfo"
            java.lang.String r5 = "importance"
            java.lang.Object r8 = r1.getReturnValue()
            r2.postInvoke(r3, r4, r5, r6, r7, r8, r9, r10)
            java.lang.Object r0 = r1.getReturnValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
        L83:
            r1 = 100
            if (r0 != r1) goto L88
            r10 = 1
        L88:
            return r10
        L89:
            int r0 = r6.importance
            java.lang.String r13 = "android/app/ActivityManager$RunningAppProcessInfo"
            java.lang.String r14 = "importance"
            java.lang.Integer r17 = java.lang.Integer.valueOf(r0)
            r19 = 1
            r11 = r2
            r12 = r3
            r15 = r6
            r16 = r7
            r18 = r9
            r11.postInvoke(r12, r13, r14, r15, r16, r17, r18, r19)
            goto L83
        La0:
            int r0 = r6.importance
            goto L83
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.message.util.ToolUtils.LJIL(android.content.Context, java.lang.String):boolean");
    }

    public static void LJJIJLIJ(Context context, String str, boolean z) {
        int i;
        ComponentName componentName = new ComponentName(context.getPackageName(), str);
        PackageManager packageManager = context.getPackageManager();
        try {
            C0HZA.LJI("", "set " + str + " enable to " + z);
            if (z) {
                i = 1;
            } else {
                i = 2;
            }
            packageManager.setComponentEnabledSetting(componentName, i, 1);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.mes.uti.ToolUtils", "setComponentEnable", "java/lang/Throwable", ProfileManager.VERSION);
            C0HZA.LIZLLL("error to set " + str + " enable to " + z);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }
}
