package com.ss.bduploader;

/* loaded from: classes41.dex */
public class BDUploadLog {
    public static int LogTurnOn = 112;
    public static ALogCallback sALogCallback;

    public interface ALogCallback {
        void onLogPrint(int i, String str, String str2);
    }

    public static native void _setLogPrintType(int i);

    public static final void d(String str, String str2) {
    }

    public static void e(String str, String str2) {
    }

    public static final void i(String str, String str2) {
    }

    public static final void k(String str, String str2) {
    }

    public static final void t(String str, String str2) {
    }

    public static final void w(String str, String str2) {
    }

    public static void setALogCallback(ALogCallback aLogCallback) {
        sALogCallback = aLogCallback;
    }

    public static void setLogPrintType(int i) {
        BDUploadUtil.initInternal(new StringBuffer());
        _setLogPrintType(i);
    }

    public static final void turnOn(int i, int i2) {
        LogTurnOn = (i2 << i) | ((~(1 << i)) & LogTurnOn);
    }

    public static void onALogCallback(int i, String str, String str2) {
        ALogCallback aLogCallback = sALogCallback;
        if (aLogCallback != null) {
            aLogCallback.onLogPrint(i, str, str2);
        }
    }
}
