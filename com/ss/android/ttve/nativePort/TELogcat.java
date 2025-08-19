package com.ss.android.ttve.nativePort;

/* loaded from: classes30.dex */
public class TELogcat {
    public static native void nativeLog(byte b, String str, String str2);

    public static native void nativeSetLogLevel(byte b);

    public static native void nativeSetLogWriteFunction(long j);

    static {
        synchronized (TECodecNativeLibsLoader.class) {
            TECodecNativeLibsLoader.LIZJ();
        }
    }

    public static void setLogLevel(byte b) {
        nativeSetLogLevel(b);
    }

    public static void setLogWriteFunction(long j) {
        nativeSetLogWriteFunction(j);
    }

    public static void Log(byte b, String str, String str2) {
        nativeLog(b, str, str2);
    }
}
