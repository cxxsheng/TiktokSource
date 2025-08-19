package com.bytedance.common.profilesdk.util;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.util.zip.ZipFile;

/* loaded from: classes3.dex */
public final class IoUtil {
    public static void mkdir(String str) {
        new File(str).mkdirs();
    }

    public static void close(ZipFile zipFile) throws IOException {
        if (zipFile == null) {
            return;
        }
        try {
            zipFile.close();
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.com.pro41.uti.IoUtil", "clo", "java/io/IOException", ProfileManager.VERSION);
        }
    }

    public static void close(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.com.pro41.uti.IoUtil", "clo", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }
}
