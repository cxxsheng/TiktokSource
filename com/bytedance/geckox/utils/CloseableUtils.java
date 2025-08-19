package com.bytedance.geckox.utils;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.Closeable;
import java.io.IOException;
import kotlin.jvm.JvmStatic;

/* loaded from: classes21.dex */
public final class CloseableUtils {
    public static final CloseableUtils INSTANCE = new CloseableUtils();

    @JvmStatic
    public static final boolean close(Closeable closeable) throws IOException {
        if (closeable == null) {
            return true;
        }
        try {
            closeable.close();
            return true;
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.gec5.ut.CloseableUtils", "clo", "java/io/IOException", ProfileManager.VERSION);
            GeckoLogger.LJ("close:", e);
            return false;
        }
    }
}
