package com.bytedance.common.wschannel.utils;

import android.app.ActivityManager;
import android.app.Application;
import android.app.Service;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.ProcessNameLancet;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.Method;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.DateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class Utils {
    public static String sCurProcessName;

    /* renamed from: com_bytedance_common_wschannel_utils_Utils_-1309445462_android_app_ActivityManager_getRunningAppProcesses, reason: not valid java name */
    public static List m394xdeeffa16(ActivityManager activityManager) {
        if (HeliosOptimize.shouldSkip(101303, activityManager)) {
            return activityManager.getRunningAppProcesses();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101303, activityManager, objArr)) {
            return activityManager.getRunningAppProcesses();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/List;");
        extraInfo.setHashTokenValue(-1309445462);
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

    public static List com_bytedance_common_wschannel_utils_Utils_1855815707_android_app_ActivityManager_getRunningServices(ActivityManager activityManager, int i) {
        if (HeliosOptimize.shouldSkip(101302, activityManager)) {
            return activityManager.getRunningServices(i);
        }
        Object[] objArr = {Integer.valueOf(i)};
        if (HeliosOptimize.shouldSkip(101302, activityManager, objArr)) {
            return activityManager.getRunningServices(i);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(I)Ljava/util/List;");
        extraInfo.setHashTokenValue(1855815707);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101302, "android/app/ActivityManager", "getRunningServices", activityManager, objArr, "java.util.List", extraInfo);
        return resultPreInvoke.isIntercept() ? (List) resultPreInvoke.getReturnValue() : activityManager.getRunningServices(i);
    }

    public static String getCurProcessName(Context context) {
        return com_bytedance_common_wschannel_utils_Utils_com_ss_android_ugc_aweme_lancet_ProcessNameLancet_getCurProcessName_wschannel(context);
    }

    public static String getCurrentProcessNameFromApplication() {
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                return Application.getProcessName();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.com.wsc4.ut.Utils", "getCurrentProcessNameFromApplication", "java/lang/Exception", ProfileManager.VERSION);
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
            CatcherTrace.reportThrowable(th, "c.b.com.wsc4.ut.Utils", "getCurrentProcessNameFromActivityThread", "java/lang/Throwable", ProfileManager.VERSION);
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
            try {
                StringBuilder sb2 = new StringBuilder();
                while (true) {
                    int i = bufferedReader.read();
                    if (i > 0) {
                        sb2.append((char) i);
                    } else {
                        Logger.debug();
                        String string = sb2.toString();
                        try {
                            bufferedReader.close();
                            return string;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.com.wsc4.ut.Utils", "gcur1prnafpro16", "java/lang/Exception", ProfileManager.VERSION);
                            return string;
                        }
                    }
                }
            } catch (Throwable th) {
                th = th;
                CatcherTrace.reportThrowable(th, "c.b.com.wsc4.ut.Utils", "gcur1prnafpro16", "java/lang/Throwable", ProfileManager.VERSION);
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                        return null;
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.com.wsc4.ut.Utils", "gcur1prnafpro16", "java/lang/Exception", ProfileManager.VERSION);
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

    public static String byte2HexStr(byte[] bArr) {
        return byte2HexStr(bArr, " ");
    }

    public static String getTimeFormat(long j) {
        return DateFormat.getDateTimeInstance().format(new Date(j));
    }

    public static boolean isMessageProcess(String str) {
        if (str != null && str.endsWith(":push")) {
            return true;
        }
        return false;
    }

    public static String com_bytedance_common_wschannel_utils_Utils_com_ss_android_ugc_aweme_lancet_ProcessNameLancet_getCurProcessName_wschannel(Context context) {
        if (TextUtils.isEmpty(ProcessNameLancet.getProcessNameFromLocal())) {
            ProcessNameLancet.sProcessName = com_bytedance_common_wschannel_utils_Utils__getCurProcessName$___twin___(context);
        }
        return ProcessNameLancet.sProcessName;
    }

    public static String com_bytedance_common_wschannel_utils_Utils__getCurProcessName$___twin___(Context context) throws IOException {
        String str = sCurProcessName;
        if (!StringUtils.isEmpty(str)) {
            return str;
        }
        String currentProcessNameFromApplication = getCurrentProcessNameFromApplication();
        sCurProcessName = currentProcessNameFromApplication;
        if (!StringUtils.isEmpty(currentProcessNameFromApplication)) {
            return sCurProcessName;
        }
        String currentProcessNameFromActivityThread = getCurrentProcessNameFromActivityThread();
        sCurProcessName = currentProcessNameFromActivityThread;
        if (!StringUtils.isEmpty(currentProcessNameFromActivityThread)) {
            return sCurProcessName;
        }
        String curProcessNameFromProc = getCurProcessNameFromProc();
        sCurProcessName = curProcessNameFromProc;
        if (!StringUtils.isEmpty(curProcessNameFromProc)) {
            return sCurProcessName;
        }
        String curProcessNameFromActivityManager = getCurProcessNameFromActivityManager(context);
        sCurProcessName = curProcessNameFromActivityManager;
        return curProcessNameFromActivityManager;
    }

    public static String getCurProcessNameFromActivityManager(Context context) {
        String str = null;
        if (context == null) {
            return null;
        }
        try {
            int iMyPid = Process.myPid();
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : m394xdeeffa16((ActivityManager) context.getSystemService("activity"))) {
                if (runningAppProcessInfo.pid == iMyPid) {
                    Logger.debug();
                    str = runningAppProcessInfo.processName;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com.wsc4.ut.Utils", "getCurProcessNameFromActivityManager", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return str;
    }

    public static boolean isMainProcess(Context context) {
        String curProcessName = getCurProcessName(context);
        if (curProcessName == null || curProcessName.contains(Constants.COLON_SEPARATOR) || !curProcessName.equals(context.getPackageName())) {
            return false;
        }
        return true;
    }

    public static Map<String, String> jsonToMap(JSONObject jSONObject) {
        String string;
        HashMap map = new HashMap();
        if (jSONObject == null) {
            return map;
        }
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (!TextUtils.isEmpty(next)) {
                Object objOpt = jSONObject.opt(next);
                if (objOpt == null) {
                    string = null;
                } else {
                    string = objOpt.toString();
                }
                map.put(next, string);
            }
        }
        return map;
    }

    public static JSONObject mapToJson(Map<String, String> map) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (map != null && !map.isEmpty()) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (!TextUtils.isEmpty(entry.getKey())) {
                    try {
                        jSONObject.put(entry.getKey(), entry.getValue());
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.com.wsc4.ut.Utils", "matj", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }
        }
        return jSONObject;
    }

    public static String md5(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(str.getBytes());
            StringBuilder sb = new StringBuilder();
            for (byte b : bArrDigest) {
                String hexString = Integer.toHexString(b & 255);
                if (hexString.length() == 1) {
                    hexString = "0" + hexString;
                }
                sb.append(hexString);
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            CatcherTrace.reportThrowable(e, "c.b.com.wsc4.ut.Utils", "md", "java/security/NoSuchAlgorithmException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return "";
        }
    }

    public static String outputThrowableStackTrace(Throwable th) {
        PrintWriter printWriter;
        String string = null;
        if (th == null) {
            return null;
        }
        try {
            StringWriter stringWriter = new StringWriter();
            printWriter = new PrintWriter(stringWriter);
            try {
                th.printStackTrace(printWriter);
                Throwable cause = th.getCause();
                if (cause != null) {
                    cause.printStackTrace(printWriter);
                    Throwable cause2 = cause.getCause();
                    if (cause2 != null) {
                        cause2.printStackTrace(printWriter);
                    }
                }
                string = stringWriter.toString();
            } catch (Throwable th2) {
                th = th2;
                try {
                    CatcherTrace.reportThrowable(th, "c.b.com.wsc4.ut.Utils", "outthr3sta4tra1", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    return string;
                } finally {
                    if (printWriter != null) {
                        printWriter.close();
                    }
                }
            }
        } catch (Throwable th3) {
            th = th3;
            printWriter = null;
        }
        return string;
    }

    public static boolean isMainProcess(Context context, String str) {
        if (str == null || str.contains(Constants.COLON_SEPARATOR) || !str.equals(context.getPackageName())) {
            return false;
        }
        return true;
    }

    public static String byte2HexStr(byte[] bArr, String str) {
        StringBuilder sb = new StringBuilder("");
        for (byte b : bArr) {
            String hexString = Integer.toHexString(b & 255);
            if (hexString.length() == 1) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("0");
                sb2.append(hexString);
                hexString = StringBuilderCache.release(sb2);
            }
            sb.append(hexString);
            sb.append(str);
        }
        return sb.toString().toUpperCase().trim();
    }

    public static boolean isServiceRunning(Context context, Class<? extends Service> cls) {
        if (context != null && cls != null) {
            try {
                for (ActivityManager.RunningServiceInfo runningServiceInfo : com_bytedance_common_wschannel_utils_Utils_1855815707_android_app_ActivityManager_getRunningServices((ActivityManager) context.getSystemService("activity"), UserPublishActiveness.INVALID_VALUE)) {
                    if (runningServiceInfo != null && runningServiceInfo.service != null && TextUtils.equals(cls.getName(), runningServiceInfo.service.getClassName())) {
                        return true;
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.com.wsc4.ut.Utils", "isServiceRunning", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return false;
    }
}
