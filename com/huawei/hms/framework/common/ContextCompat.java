package com.huawei.hms.framework.common;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;
import android.os.Process;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;

/* loaded from: classes3.dex */
public class ContextCompat {
    public static int com_huawei_hms_framework_common_ContextCompat_339082973_android_content_Context_checkPermission(Context context, String str, int i, int i2) {
        if (HeliosOptimize.shouldSkip(102607, context)) {
            return context.checkPermission(str, i, i2);
        }
        Object[] objArr = {str, Integer.valueOf(i), Integer.valueOf(i2)};
        if (HeliosOptimize.shouldSkip(102607, context, objArr)) {
            return context.checkPermission(str, i, i2);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;II)I");
        extraInfo.proxyCallerToken = "auto_cert_".concat(String.valueOf(339082973));
        extraInfo.setHashTokenValue(339082973);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102607, "android/content/Context", "checkPermission", context, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : context.checkPermission(str, i, i2);
    }

    public static Context getProtectedStorageContext(Context context) {
        if (context == null) {
            Logger.w("ContextCompat", "context is null");
            return null;
        }
        if (Build.VERSION.SDK_INT < 24) {
            return context;
        }
        return context.createDeviceProtectedStorageContext();
    }

    public static Object getSystemService(Context context, String str) {
        Object systemService = null;
        if (context == null) {
            Logger.w("ContextCompat", "context is null");
            return null;
        }
        try {
            systemService = context.getSystemService(str);
            return systemService;
        } catch (RuntimeException e) {
            Logger.e("ContextCompat", "SystemServer error:", e);
            return systemService;
        }
    }

    public static ComponentName startService(Context context, Intent intent) {
        ComponentName componentNameCom_ss_android_ugc_aweme_lancet_StartServiceLancet_startService = null;
        if (context == null) {
            Logger.w("ContextCompat", "context is null");
            return null;
        }
        try {
            componentNameCom_ss_android_ugc_aweme_lancet_StartServiceLancet_startService = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_startService(context, intent);
            return componentNameCom_ss_android_ugc_aweme_lancet_StartServiceLancet_startService;
        } catch (RuntimeException e) {
            Logger.e("ContextCompat", "SystemServer error:", e);
            return componentNameCom_ss_android_ugc_aweme_lancet_StartServiceLancet_startService;
        }
    }

    public static void unregisterReceiver(Context context, BroadcastReceiver broadcastReceiver) {
        if (context == null) {
            Logger.w("ContextCompat", "context is null");
            return;
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(context, broadcastReceiver);
        } catch (RuntimeException e) {
            Logger.e("ContextCompat", "SystemServer error:", e);
        }
    }

    public static boolean checkSelfPermission(Context context, String str) {
        if (context != null && str != null) {
            try {
                if (com_huawei_hms_framework_common_ContextCompat_339082973_android_content_Context_checkPermission(context, str, Process.myPid(), Process.myUid()) != 0) {
                    return false;
                }
                return true;
            } catch (RuntimeException e) {
                Logger.e("ContextCompat", "dealType rethrowFromSystemServer:", e);
                return false;
            }
        }
        Logger.w("ContextCompat", "param is null");
        return false;
    }

    public static Intent registerReceiver(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        Intent intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver = null;
        if (context == null) {
            Logger.w("ContextCompat", "context is null");
            return null;
        }
        try {
            intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, broadcastReceiver, intentFilter);
            return intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver;
        } catch (RuntimeException e) {
            Logger.e("ContextCompat", "dealType rethrowFromSystemServer:", e);
            return intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver;
        }
    }

    public static Intent registerReceiver(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, Handler handler) {
        Intent intentCom_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver = null;
        if (context == null) {
            Logger.w("ContextCompat", "context is null");
            return null;
        }
        try {
            intentCom_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, broadcastReceiver, intentFilter, str, handler);
            return intentCom_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver;
        } catch (RuntimeException e) {
            Logger.e("ContextCompat", "dealType rethrowFromSystemServer:", e);
            return intentCom_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver;
        }
    }
}
