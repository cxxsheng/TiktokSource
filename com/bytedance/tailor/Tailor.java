package com.bytedance.tailor;

import android.os.Debug;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.librarian.Librarian;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.IOException;
import java.io.RandomAccessFile;

/* loaded from: classes3.dex */
public class Tailor {
    public static native void closeTailor();

    public static native void openTailor(String str, boolean z);

    public static native void tailorHprof(String str, String str2);

    static {
        Librarian.LIZLLL("tailor");
    }

    public static boolean isHprofValid(String str) {
        RandomAccessFile randomAccessFile;
        boolean z = false;
        RandomAccessFile randomAccessFile2 = null;
        try {
            randomAccessFile = new RandomAccessFile(str, "r");
        } catch (Throwable th) {
            th = th;
        }
        try {
            randomAccessFile.seek(randomAccessFile.length() - 9);
            if (randomAccessFile.readByte() == 44) {
                z = true;
            }
            try {
                randomAccessFile.close();
                return z;
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.tailor.Tailor", "isHprofValid", "java/lang/Throwable", ProfileManager.VERSION);
                return z;
            }
        } catch (Throwable th3) {
            th = th3;
            randomAccessFile2 = randomAccessFile;
            try {
                CatcherTrace.reportThrowable(th, "c.b.tailor.Tailor", "isHprofValid", "java/lang/Throwable", ProfileManager.VERSION);
                if (randomAccessFile2 != null) {
                    try {
                        randomAccessFile2.close();
                        return false;
                    } catch (Throwable th4) {
                        CatcherTrace.reportThrowable(th4, "c.b.tailor.Tailor", "isHprofValid", "java/lang/Throwable", ProfileManager.VERSION);
                        return false;
                    }
                }
                return false;
            } catch (Throwable th5) {
                if (randomAccessFile2 != null) {
                    try {
                        randomAccessFile2.close();
                        throw th5;
                    } catch (Throwable th6) {
                        CatcherTrace.reportThrowable(th6, "c.b.tailor.Tailor", "isHprofValid", "java/lang/Throwable", ProfileManager.VERSION);
                        throw th5;
                    }
                }
                throw th5;
            }
        }
    }

    public static void dumpHprofData(String str, boolean z) throws IOException {
        openTailor(str, z);
        Debug.dumpHprofData(str);
        closeTailor();
    }
}
