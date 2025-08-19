package com.bytedance.diff.core.algorithms;

import X.C19773312Hw;
import X.C778590UZi;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.diff.core.exception.DiffFilePatchException;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.IOException;

/* loaded from: classes35.dex */
public abstract class WPPatchAlgorithm {
    public static native int patchNative(String str, String str2, String str3, int i, int i2, long j);

    public final void LIZ(File file, C19773312Hw c19773312Hw, File file2) throws IOException {
        File parentFile;
        C778590UZi c778590UZi = c19773312Hw.LJI;
        if (!file2.exists()) {
            if (file2.getParent() == null) {
                parentFile = new File(file2.getAbsolutePath()).getParentFile();
            } else {
                parentFile = file2.getParentFile();
            }
            if (parentFile.exists()) {
                if (parentFile.isFile()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("parent dir exists but not be a dir ");
                    sb.append(parentFile);
                    throw new IllegalStateException(StringBuilderCache.release(sb));
                }
            } else {
                parentFile.mkdirs();
            }
            try {
                file2.createNewFile();
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.diff.co.ut.FileUtils", "ensfiexi2", "java/io/IOException", ProfileManager.VERSION);
                throw new IllegalStateException("Failed to create a new file for " + file2, e);
            }
        }
        int iPatchNative = patchNative(file.getAbsolutePath(), c19773312Hw.LJII.getAbsolutePath(), file2.getAbsolutePath(), 67108864, c778590UZi.LIZIZ, c778590UZi.LIZ);
        if (iPatchNative == 0) {
        } else {
            throw new DiffFilePatchException(c19773312Hw, file2, iPatchNative);
        }
    }
}
