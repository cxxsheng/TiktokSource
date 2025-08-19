package com.bytedance.apm6.util;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.Closeable;

/* loaded from: classes3.dex */
public class IOUtils {
    public static void LIZ(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.apm6.uti.IOUtils", "safclo", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public static void closeQuietly(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.apm6.uti.IOUtils", "cloqui1", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }
}
