package com.bytedance.common.jato.gfx;

import X.C1278190jG2;
import android.os.Build;
import android.os.MessageQueue;
import com.GlobalProxyLancet;
import com.bytedance.common.jato.JatoNativeLoader;

/* loaded from: classes49.dex */
public class GraphicsUtil {
    public static boolean sGpuResCleanupEnabled;
    public static boolean sMemReduced;

    public static native void nativeEnableResourceCleanup();

    public static native void nativeReduceMemUsageForRN();

    public static void enableGpuResourceCleanup() {
        synchronized (GraphicsUtil.class) {
            if (sGpuResCleanupEnabled) {
                return;
            }
            sGpuResCleanupEnabled = true;
            if (!JatoNativeLoader.loadLibrary()) {
                return;
            }
            C1278190jG2.LIZ();
            nativeEnableResourceCleanup();
        }
    }

    public static void optimizeRenderNodeMemory() {
        int i = Build.VERSION.SDK_INT;
        if (i <= 33 && i >= 29) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper().getQueue().addIdleHandler(new MessageQueue.IdleHandler() { // from class: com.bytedance.common.jato.gfx.GraphicsUtil.1
                @Override // android.os.MessageQueue.IdleHandler
                public boolean queueIdle() {
                    GraphicsUtil.reduceMemUsageForRenderNode();
                    return false;
                }
            });
        }
    }

    public static void reduceMemUsageForRenderNode() {
        synchronized (GraphicsUtil.class) {
            if (sMemReduced) {
                return;
            }
            sMemReduced = true;
            if (!JatoNativeLoader.loadLibrary()) {
                return;
            }
            nativeReduceMemUsageForRN();
        }
    }
}
