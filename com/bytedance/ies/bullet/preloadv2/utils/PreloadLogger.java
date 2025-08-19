package com.bytedance.ies.bullet.preloadv2.utils;

import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;

/* loaded from: classes26.dex */
public final class PreloadLogger {
    public static final PreloadLogger INSTANCE = new PreloadLogger();

    public static void LIZ(String str) {
        if (str != null) {
            HybridLogger.INSTANCE.getClass();
            HybridLogger.LIZIZ("XPreload", str, null, null);
        }
    }

    public static void LIZIZ(String str) {
        if (str != null) {
            HybridLogger.INSTANCE.e("XPreload", str, null, null);
        }
    }

    public final void i(String str) {
        if (str != null) {
            HybridLogger.INSTANCE.i("XPreload", str, null, null);
        }
    }
}
