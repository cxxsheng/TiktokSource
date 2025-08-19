package com.ttnet.org.chromium.net.impl;

import android.content.Context;
import android.os.Build;
import com.GlobalProxyLancet;
import com.ttnet.org.chromium.net.impl.CronetLogger;

/* loaded from: classes41.dex */
public final class CronetLoggerFactory {
    public static final CronetLogger sDefaultLogger = new NoOpLogger();
    public static CronetLogger sTestingLogger;

    public static CronetLogger createNoOpLogger() {
        return sDefaultLogger;
    }

    public static class SwapLoggerForTesting implements AutoCloseable {
        @Override // java.lang.AutoCloseable
        public void close() {
            CronetLoggerFactory.setLoggerForTesting(null);
        }

        public SwapLoggerForTesting(CronetLogger cronetLogger) {
            CronetLoggerFactory.setLoggerForTesting(cronetLogger);
        }
    }

    public static Class<? extends CronetLogger> fetchLoggerImplClass() {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass(CronetLoggerFactory.class.getClassLoader(), "com.google.net.cronet.telemetry.CronetLoggerImpl").asSubclass(CronetLogger.class);
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    public static void setLoggerForTesting(CronetLogger cronetLogger) {
        sTestingLogger = cronetLogger;
    }

    public static CronetLogger createLogger(Context context, CronetLogger.CronetSource cronetSource) {
        CronetLogger cronetLogger = sTestingLogger;
        if (cronetLogger != null) {
            return cronetLogger;
        }
        if (CronetManifest.isAppOptedInForTelemetry(context, cronetSource) && Build.VERSION.SDK_INT >= 30) {
            Class<? extends CronetLogger> clsFetchLoggerImplClass = fetchLoggerImplClass();
            if (clsFetchLoggerImplClass == null) {
                return sDefaultLogger;
            }
            try {
                return clsFetchLoggerImplClass.getConstructor(Integer.TYPE).newInstance(1);
            } catch (Exception unused) {
                return sDefaultLogger;
            }
        }
        return sDefaultLogger;
    }
}
