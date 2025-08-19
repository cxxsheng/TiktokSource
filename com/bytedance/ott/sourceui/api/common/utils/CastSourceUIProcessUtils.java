package com.bytedance.ott.sourceui.api.common.utils;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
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
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.Method;
import java.util.List;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes3.dex */
public final class CastSourceUIProcessUtils {
    public static final CastSourceUIProcessUtils INSTANCE = new CastSourceUIProcessUtils();
    public static boolean hasInit;
    public static boolean isMainProcess;
    public static String sProcessName;

    /* renamed from: com_bytedance_ott_sourceui_api_common_utils_CastSourceUIProcessUtils_-405196664_android_app_ActivityManager_getRunningAppProcesses, reason: not valid java name */
    public static List m608xdc2384a1(ActivityManager activityManager) {
        if (HeliosOptimize.shouldSkip(101303, activityManager)) {
            return activityManager.getRunningAppProcesses();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101303, activityManager, objArr)) {
            return activityManager.getRunningAppProcesses();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/List;");
        extraInfo.setHashTokenValue(-405196664);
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

    public final boolean getHasInit() {
        return hasInit;
    }

    public final String getProcessName() {
        if (!hasInit) {
            return null;
        }
        return sProcessName;
    }

    public final boolean isMainProcess() {
        if (!hasInit) {
            return true;
        }
        return isMainProcess;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [T, java.lang.String] */
    private final String getProcessNameFromProc() throws IOException {
        BufferedReader bufferedReader;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        try {
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("/proc/");
            sb2.append(Process.myPid());
            sb2.append("/cmdline");
            bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(StringBuilderCache.release(sb2)), "iso-8859-1"));
            while (true) {
                try {
                    ?? line = bufferedReader.readLine();
                    objectRef.element = line;
                    if (line != 0) {
                        sb.append((String) line);
                    } else {
                        String string = sb.toString();
                        try {
                            bufferedReader.close();
                            return string;
                        } catch (IOException e) {
                            CatcherTrace.reportThrowable(e, "c.b.ott.sou1.api.com.ut.CastSourceUIProcessUtils", "getProcessNameFromProc", "java/io/IOException", ProfileManager.VERSION);
                            return string;
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    try {
                        CatcherTrace.reportThrowable(th, "c.b.ott.sou1.api.com.ut.CastSourceUIProcessUtils", "getProcessNameFromProc", "java/lang/Throwable", ProfileManager.VERSION);
                        objectRef.element = null;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.ott.sou1.api.com.ut.CastSourceUIProcessUtils", "getProcessNameFromProc", "java/io/IOException", ProfileManager.VERSION);
                            }
                        }
                        return (String) objectRef.element;
                    } catch (Throwable th2) {
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                                throw th2;
                            } catch (IOException e3) {
                                CatcherTrace.reportThrowable(e3, "c.b.ott.sou1.api.com.ut.CastSourceUIProcessUtils", "getProcessNameFromProc", "java/io/IOException", ProfileManager.VERSION);
                                throw th2;
                            }
                        }
                        throw th2;
                    }
                }
            }
        } catch (Throwable th3) {
            th = th3;
            bufferedReader = null;
        }
    }

    public final void init(Context context) {
        if (context != null) {
            hasInit = true;
            sProcessName = getProcessName(context);
            isMainProcess = TextUtils.equals(context.getPackageName(), sProcessName);
        }
    }

    private final String getProcessName(Context context) throws IOException {
        Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
        if (Build.VERSION.SDK_INT >= 28) {
            sProcessName = Application.getProcessName();
        }
        if (!TextUtils.isEmpty(sProcessName)) {
            return sProcessName;
        }
        try {
            Method method = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityThread").getDeclaredMethod("currentProcessName", new Class[0]);
            Intrinsics.checkExpressionValueIsNotNull(method, "method");
            method.setAccessible(true);
            objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, null, new Object[0]);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ott.sou1.api.com.ut.CastSourceUIProcessUtils", "getProcessName", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke != null) {
            sProcessName = (String) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
            if (!TextUtils.isEmpty(sProcessName)) {
                return sProcessName;
            }
            String processNameByAms = getProcessNameByAms(context);
            sProcessName = processNameByAms;
            if (!TextUtils.isEmpty(processNameByAms)) {
                return sProcessName;
            }
            String processNameFromProc = getProcessNameFromProc();
            sProcessName = processNameFromProc;
            if (TextUtils.isEmpty(processNameFromProc)) {
                return null;
            }
            return sProcessName;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
    }

    private final String getProcessNameByAms(Context context) {
        try {
            int iMyPid = Process.myPid();
            Object systemService = context.getSystemService("activity");
            if (systemService != null) {
                for (Object obj : m608xdc2384a1((ActivityManager) systemService)) {
                    if (obj != null) {
                        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) obj;
                        if (runningAppProcessInfo.pid == iMyPid) {
                            return runningAppProcessInfo.processName;
                        }
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type android.app.ActivityManager.RunningAppProcessInfo");
                    }
                }
                return null;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.app.ActivityManager");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ott.sou1.api.com.ut.CastSourceUIProcessUtils", "getProcessNameByAms", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }
}
