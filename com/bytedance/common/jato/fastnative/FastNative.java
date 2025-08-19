package com.bytedance.common.jato.fastnative;

import com.GlobalProxyLancet;
import com.bytedance.common.jato.JatoNativeLoader;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.Method;
import java.util.concurrent.ExecutorService;

/* loaded from: classes43.dex */
public class FastNative {
    public static ExecutorService executorService;

    public static native Method[] getMethodsNative(String[] strArr, String[] strArr2, String[] strArr3);

    public static native Method[] nativeModifyFastNativeInner(Method[] methodArr, boolean z, boolean z2);

    static {
        JatoNativeLoader.loadLibrary();
    }

    public static class Stub {
        public void stubMethod() {
            System.out.println("stubMethod");
        }
    }

    public static void nativeModifyFastNativeSync(String[] strArr, String[] strArr2, String[] strArr3, boolean z) {
        nativeModifyFastNativeInner(getMethodsNative(strArr, strArr2, strArr3), z, false);
    }

    public static void nativeModifyFastNativeAsync(final String[] strArr, final String[] strArr2, final String[] strArr3, final boolean z) {
        if (executorService == null) {
            executorService = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
        }
        executorService.execute(new Runnable() { // from class: com.bytedance.common.jato.fastnative.FastNative.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() throws InterruptedException {
                FastNative.nativeModifyFastNativeAsyncInner(strArr, strArr2, strArr3, z);
            }
        });
    }

    public static void nativeModifyFastNativeAsyncInner(String[] strArr, String[] strArr2, String[] strArr3, boolean z) throws InterruptedException {
        Method[] methodsNative = getMethodsNative(strArr, strArr2, strArr3);
        int i = 0;
        while (methodsNative != null && methodsNative.length > 0 && i != 3) {
            i++;
            methodsNative = nativeModifyFastNativeInner(methodsNative, z, true);
            try {
                Thread.sleep(ImSdkSlowDbOpCostLimitSettings.DEFAULT);
            } catch (InterruptedException e) {
                CatcherTrace.reportThrowable(e, "c.b.com.jat5.fastnative.FastNative", "nativeModifyFastNativeAsyncInner", "java/lang/InterruptedException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }
}
