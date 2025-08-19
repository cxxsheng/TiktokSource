package com.bytedance.common.jato.gfx;

import android.os.Build;
import android.os.Process;
import android.view.FrameMetrics;
import com.bytedance.common.jato.JatoNativeLoader;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;

/* loaded from: classes49.dex */
public class RenderThreadOpt {
    public static volatile boolean initedFixPositionUpdateCrash;

    public static native boolean nativeAddDrawOpOpt(int i);

    public static native boolean nativeChangeRenderPipelineType(boolean z);

    public static native boolean nativeCheckNativeForTest();

    public static native boolean nativeDrawPathOpt(int i);

    public static native boolean nativeEnableFrameCallbackOpt(boolean z);

    public static native boolean nativeEnablePositionUpdateProxy();

    public static native boolean nativePinImagesOpt(int i);

    public static native boolean nativePrepareTreeOpt(int i, boolean z, boolean z2, boolean z3);

    public static native boolean nativePrepareTreeOptDeinit();

    public static native boolean nativePrintDirty();

    public static native boolean nativeReportFrameOpt(int i);

    public static native boolean nativeResourceCacheOpt(int i);

    static {
        JatoNativeLoader.loadLibrary();
    }

    public static boolean checkNativeForTest() {
        return nativeCheckNativeForTest();
    }

    public static boolean printDirty() {
        return nativePrintDirty();
    }

    public static boolean prepareTreeOptDeinit() {
        if (Build.VERSION.SDK_INT < 28) {
            return false;
        }
        return nativePrepareTreeOptDeinit();
    }

    public static void enablePositionUpdateProxy() {
        int i = Build.VERSION.SDK_INT;
        if (i < 25 || i > 34 || !Process.is64Bit() || initedFixPositionUpdateCrash) {
            return;
        }
        nativeEnablePositionUpdateProxy();
        initedFixPositionUpdateCrash = true;
    }

    public static boolean reportFrameOpt() {
        if (Build.VERSION.SDK_INT < 24) {
            return false;
        }
        return nativeReportFrameOpt(getFrameDataCount());
    }

    public static int getFrameDataCount() {
        try {
            Constructor constructor = FrameMetrics.class.getConstructor(new Class[0]);
            constructor.setAccessible(true);
            FrameMetrics frameMetrics = (FrameMetrics) constructor.newInstance(new Object[0]);
            Field declaredField = FrameMetrics.class.getDeclaredField("mTimingData");
            declaredField.setAccessible(true);
            return ((long[]) declaredField.get(frameMetrics)).length;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.com.jat5.gfx.RenderThreadOpt", "getFrameDataCount", "java/lang/Throwable", ProfileManager.VERSION);
            return 23;
        }
    }

    public static void addDrawOpOpt(int i) {
        if (!Process.is64Bit()) {
            return;
        }
        nativeAddDrawOpOpt(i);
    }

    public static void drawPathOpt(int i) {
        if (!Process.is64Bit()) {
            return;
        }
        nativeDrawPathOpt(i);
    }

    public static void resourceCacheOpt(int i) {
        if (!Process.is64Bit()) {
            return;
        }
        nativeResourceCacheOpt(i);
    }

    public static boolean setEnableFrameCallbackOpt(boolean z) {
        if (!Process.is64Bit()) {
            return false;
        }
        return nativeEnableFrameCallbackOpt(z);
    }

    public static void changeRenderPipelineType(boolean z) {
        if (Build.VERSION.SDK_INT < 26 || !Process.is64Bit()) {
            return;
        }
        nativeChangeRenderPipelineType(z);
    }

    public static void pinImagesOpt(int i) {
        if (Build.VERSION.SDK_INT < 28 || !Process.is64Bit()) {
            return;
        }
        nativePinImagesOpt(i);
    }

    public static boolean callPositionLost(Object obj, long j) {
        return PositionUpdateProxy.positionLost(obj, j);
    }

    public static boolean prepareTreeOpt(int i, boolean z, boolean z2) {
        return prepareTreeOpt(i, z, z2, true);
    }

    public static boolean prepareTreeOpt(int i, boolean z, boolean z2, boolean z3) {
        if (Build.VERSION.SDK_INT < 28) {
            return false;
        }
        return nativePrepareTreeOpt(i, z3, z, z2);
    }

    public static boolean callPositionChanged(Object obj, long j, int i, int i2, int i3, int i4) {
        return PositionUpdateProxy.positionChanged(obj, j, i, i2, i3, i4);
    }
}
