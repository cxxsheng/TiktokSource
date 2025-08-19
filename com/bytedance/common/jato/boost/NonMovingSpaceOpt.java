package com.bytedance.common.jato.boost;

import android.os.Process;
import com.GlobalProxyLancet;
import com.bytedance.android.bytehook.ByteHook;
import com.bytedance.common.jato.JatoNativeLoader;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/* loaded from: classes.dex */
public class NonMovingSpaceOpt {
    public static native void mprotectOptInternal(long j, long j2);

    static {
        JatoNativeLoader.loadLibrary();
    }

    public static void mprotectOpt() {
        String strSubstring;
        if (!Process.is64Bit()) {
            return;
        }
        String strSubstring2 = null;
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/self/maps"));
            strSubstring = null;
            boolean z = false;
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    if (line.contains("dalvik-non moving space")) {
                        String[] strArrSplit = line.split("\\s+")[0].split(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                        if (!z) {
                            strSubstring2 = strArrSplit[0];
                            z = true;
                        }
                        strSubstring = strArrSplit[1];
                    } else if (z) {
                        break;
                    }
                } catch (IOException e) {
                    e = e;
                    CatcherTrace.reportThrowable(e, "c.b.com.jat5.boo3.NonMovingSpaceOpt", "mprotectOpt", "java/io/IOException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    if (strSubstring2 == null) {
                    } else {
                        return;
                    }
                }
            }
            bufferedReader.close();
        } catch (IOException e2) {
            e = e2;
            strSubstring = null;
        }
        if (strSubstring2 == null && strSubstring != null) {
            if (strSubstring2.startsWith("0x")) {
                strSubstring2 = strSubstring2.substring(2);
            }
            if (strSubstring.startsWith("0x")) {
                strSubstring = strSubstring.substring(2);
            }
            ByteHook.init();
            mprotectOptInternal(Long.parseLong(strSubstring2, 16), Long.parseLong(strSubstring, 16));
        }
    }
}
