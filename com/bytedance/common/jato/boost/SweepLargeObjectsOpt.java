package com.bytedance.common.jato.boost;

import android.os.Build;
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
public class SweepLargeObjectsOpt {
    public static String mLosEndAddrStr;
    public static String mLosStartAddrStr;
    public static volatile boolean sInited;

    public static native boolean nEnable(int i, long j, long j2);

    public static native void nShowSweepLargeObjectsTime(int i, boolean z);

    static {
        JatoNativeLoader.loadLibrary();
    }

    public static void enable() {
        if (!sInited && Build.CPU_ABI.equals("arm64-v8a") && initLargeObjectSpaceAddr()) {
            try {
                nEnable(Build.VERSION.SDK_INT, Long.parseLong(mLosStartAddrStr, 16), Long.parseLong(mLosEndAddrStr, 16));
                sInited = true;
            } catch (NoSuchMethodError e) {
                CatcherTrace.reportThrowable(e, "c.b.com.jat5.boo3.SweepLargeObjectsOpt", "ena", "java/lang/NoSuchMethodError", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            } catch (UnsatisfiedLinkError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.com.jat5.boo3.SweepLargeObjectsOpt", "ena", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
        }
    }

    public static boolean initLargeObjectSpaceAddr() throws IOException {
        if (JatoNativeLoader.loadLibrary()) {
            try {
                BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/self/maps"));
                boolean z = false;
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    if (line.contains("anon:dalvik-free list large object space")) {
                        String[] strArrSplit = line.split("\\s+")[0].split(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                        if (!z) {
                            mLosStartAddrStr = strArrSplit[0];
                            z = true;
                        }
                        mLosEndAddrStr = strArrSplit[1];
                    } else if (z) {
                        break;
                    }
                }
                bufferedReader.close();
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.com.jat5.boo3.SweepLargeObjectsOpt", "initLargeObjectSpaceAddr", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            ByteHook.init();
            String str = mLosStartAddrStr;
            if (str != null && mLosEndAddrStr != null) {
                if (str.startsWith("0x")) {
                    mLosStartAddrStr = mLosStartAddrStr.substring(2);
                }
                if (mLosEndAddrStr.startsWith("0x")) {
                    mLosEndAddrStr = mLosEndAddrStr.substring(2);
                }
                return true;
            }
        }
        return false;
    }

    public static void showSweepLargeObjectsTime(boolean z) {
        nShowSweepLargeObjectsTime(Build.VERSION.SDK_INT, z);
    }
}
