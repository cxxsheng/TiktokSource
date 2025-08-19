package com.bytedance.common.jato.jit;

import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.jato.JatoFeatureReporter;
import com.bytedance.common.jato.JatoListener;
import com.bytedance.common.jato.JatoNativeLoader;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class JitBlock {
    public static String TAG = "JitBlock";
    public static volatile boolean isDebug;
    public static volatile boolean sIsLoadError;
    public static volatile boolean sIsLoaded;
    public static JatoListener sMonitor;

    public static native int initJitBlockInternal(int i, boolean z);

    public static native void lightJitBlockStartInternal();

    public static native void lightJitBlockStopInternal();

    public static native void nativeSetInterval(long j);

    public static native void nativeSetPriority(int i);

    public static void lightJitBlockStart() {
        if (checkEnable()) {
            lightJitBlockStartInternal();
        }
    }

    public static void lightJitBlockStop() {
        if (checkEnable()) {
            lightJitBlockStopInternal();
        }
    }

    public static boolean checkEnable() {
        if (isDebug || !sIsLoaded || sIsLoadError || Build.VERSION.SDK_INT < 24) {
            return false;
        }
        return true;
    }

    public static void setDebugMode(boolean z) {
        isDebug = z;
    }

    public static void setMonitor(JatoListener jatoListener) {
        sMonitor = jatoListener;
    }

    public static void setInterval(long j) {
        if (checkEnable()) {
            nativeSetInterval(j);
        }
    }

    public static void setPriority(int i) {
        if (checkEnable() && i != -1) {
            nativeSetPriority(i);
        }
    }

    public static boolean isLoadError(boolean z) {
        if (sIsLoaded) {
            return sIsLoadError;
        }
        initJitBlock(z);
        if (sIsLoaded && !sIsLoadError) {
            return false;
        }
        return true;
    }

    public static void initJitBlock(boolean z) {
        int i;
        if (isDebug || sIsLoaded || sIsLoadError || (i = Build.VERSION.SDK_INT) < 24 || !JatoNativeLoader.loadLibrary()) {
            return;
        }
        try {
            int iInitJitBlockInternal = initJitBlockInternal(i, z);
            if (JatoFeatureReporter.isEnabled()) {
                JSONObject jSONObject = new JSONObject();
                JatoFeatureReporter.putExtra(jSONObject, "isAddref", Boolean.valueOf(z));
                JatoFeatureReporter.putExtra(jSONObject, "sdkversion", Integer.valueOf(i));
                JatoFeatureReporter.reportResult("JitBlockInit", iInitJitBlockInternal, 0L, jSONObject);
            }
            if (iInitJitBlockInternal != 0) {
                JatoListener jatoListener = sMonitor;
                if (jatoListener != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("init jit block failed:");
                    sb.append(iInitJitBlockInternal);
                    jatoListener.onDebugInfo(StringBuilderCache.release(sb));
                }
                sIsLoadError = true;
            }
            sIsLoaded = true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.com.jat5.jit.JitBlock", "initJitBlock", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }
}
