package com.ss.android.ugc.aweme.lancet;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.BluetoothFixHookAB;
import me.ele.lancet.base.Origin;

/* loaded from: classes3.dex */
public class BluetoothTarget34Lancet {
    public static int com_ss_android_ugc_aweme_lancet_BluetoothTarget34Lancet_1976778891_android_content_Context_checkSelfPermission(Context context, String str) {
        if (HeliosOptimize.shouldSkip(102608, context)) {
            return context.checkSelfPermission(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(102608, context, objArr)) {
            return context.checkSelfPermission(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.proxyCallerToken = "auto_cert_".concat(String.valueOf(1976778891));
        extraInfo.setHashTokenValue(1976778891);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102608, "android/content/Context", "checkSelfPermission", context, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : context.checkSelfPermission(str);
    }

    public int getProfileConnectionState(int i) {
        ALogger.w("BluetoothTarget34Lancet", "lancet getProfileConnectionState invoke");
        if (Build.VERSION.SDK_INT >= 34) {
            if (com_ss_android_ugc_aweme_lancet_BluetoothTarget34Lancet_1976778891_android_content_Context_checkSelfPermission(AppContextManager.INSTANCE.getApplicationContext(), "android.permission.BLUETOOTH_CONNECT") != 0) {
                ALogger.e("BluetoothTarget34Lancet", Log.getStackTraceString(new Throwable("invoke getProfileConnectionState without BLUETOOTH_CONNECT granted")));
            }
            if (((Boolean) BluetoothFixHookAB.LIZ.getValue()).booleanValue()) {
                try {
                    return ((Integer) Origin.call()).intValue();
                } catch (SecurityException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.blu9", "gprocon12sta1", "java/lang/SecurityException", ProfileManager.VERSION);
                    ALogger.e("BluetoothTarget34Lancet", "exception: " + e.getStackTrace());
                    return 0;
                }
            }
        }
        return ((Integer) Origin.call()).intValue();
    }
}
