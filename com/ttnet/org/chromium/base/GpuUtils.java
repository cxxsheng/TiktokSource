package com.ttnet.org.chromium.base;

/* loaded from: classes30.dex */
public class GpuUtils {
    public static boolean sInitialized;
    public static String TAG = "GpuUtils";
    public static String sGlVendor = "unknown";
    public static String sGlRenderer = "unknown";
    public static final Object sGpuInfoLock = new Object();

    public static String getGPUModel() {
        String str;
        synchronized (sGpuInfoLock) {
            str = sGlRenderer;
        }
        return str;
    }

    public static String getGPUVendor() {
        String str;
        synchronized (sGpuInfoLock) {
            str = sGlVendor;
        }
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:130:0x014e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean initialize() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 381
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ttnet.org.chromium.base.GpuUtils.initialize():boolean");
    }
}
