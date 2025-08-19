package com.bytedance.watson.assist.utils;

import O.O;
import X.InterfaceC1281860jLx;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

/* loaded from: classes21.dex */
public class FileUtils {
    public static native void alog(int i, String str, String str2);

    public static native String parseFile(String str);

    public static native String[] parsePidFile(String str);

    public static native String[] parsePidFileWithExtra(String str);

    public static native long parseSystemPolicyTimeInSate(String str, int i);

    public static native String[] parseTidFile(String str);

    public static native String[] parseTidFileWithExtra(String str);

    static {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("watson");
    }

    public static void LIZ(BufferedReader bufferedReader) throws IOException {
        if (bufferedReader != null) {
            try {
                bufferedReader.close();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.watson.ass36.ut.FileUtils", "closeFile", "java/lang/Exception", ProfileManager.VERSION);
                DebugLog.LIZ(Log.getStackTraceString(e));
            }
        }
    }

    public static BufferedReader LIZIZ(File file) {
        if (file == null) {
            return null;
        }
        if (!file.exists()) {
            DebugLog.LJ(O.C("file:", file.getName(), " not exist"));
            return null;
        }
        if (!file.canRead()) {
            DebugLog.LJ(O.C("file:", file.getName(), " can not read"));
            return null;
        }
        try {
            return new BufferedReader(new FileReader(file), 10000);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.watson.ass36.ut.FileUtils", "opfi", "java/lang/Exception", ProfileManager.VERSION);
            DebugLog.LIZ(Log.getStackTraceString(e));
            return null;
        }
    }

    public static void LIZJ(String str, InterfaceC1281860jLx interfaceC1281860jLx) throws IOException {
        BufferedReader bufferedReaderLIZIZ;
        if (str == null || (bufferedReaderLIZIZ = LIZIZ(new File(str))) == null) {
            return;
        }
        while (true) {
            try {
                String line = bufferedReaderLIZIZ.readLine();
                if (line == null) {
                    break;
                } else {
                    interfaceC1281860jLx.LIZ(line);
                }
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.watson.ass36.ut.FileUtils", "reafi", "java/io/IOException", ProfileManager.VERSION);
                DebugLog.LIZ(Log.getStackTraceString(e));
            }
        }
        LIZ(bufferedReaderLIZIZ);
    }
}
