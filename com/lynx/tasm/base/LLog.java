package com.lynx.tasm.base;

import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.service.ILynxLogService;
import com.lynx.tasm.service.LynxServiceCenter;

/* loaded from: classes26.dex */
public class LLog {
    public static final int REPORT = -1;
    public static int sALogMinLogLevel = 2;
    public static AbsLogDelegate sDebugLoggingDelegate;
    public static boolean sIsJSLogsFromExternalChannelsOpen;
    public static boolean sIsNativeLibLoad;
    public static ILynxLogService service;

    public enum LogChannel {
        INTERNAL,
        EXTERNAL
    }

    public static void DCHECK(boolean z) {
    }

    public static void DTHROW(RuntimeException runtimeException) {
    }

    public static int addLoggingDelegate(AbsLogDelegate absLogDelegate) {
        return -1;
    }

    public static int convertLLogLevelToLogLevel(int i) {
        if (i == 0) {
            return 2;
        }
        if (i == 1) {
            return 3;
        }
        if (i == 2) {
            return 4;
        }
        if (i != 3) {
            return i != 4 ? 7 : 6;
        }
        return 5;
    }

    public static void initALog(long j) {
    }

    public static void internalLog(int i, String str, String str2, LogSource logSource, Long l, int i2) {
    }

    public static boolean isLoggable(int i) {
        return false;
    }

    public static void logByAndroidUtil(int i, String str, String str2) {
    }

    public static native void nativeInitALogNative(long j);

    public static native void nativeInitLynxLoggingNative();

    public static native void nativeInternalLog(int i, String str, String str2);

    public static native void nativeSetLogOutputByPlatform();

    public static native void nativeSetNativeMinLogLevel(int i);

    public static void onEnvReady() {
    }

    public static void setLoggingDelegate(AbsLogDelegate absLogDelegate) {
    }

    public static int getMinimumLoggingLevel() {
        return sALogMinLogLevel;
    }

    public static void DTHROW() {
        DTHROW(null);
    }

    public static void initLynxLogging() {
        nativeInitLynxLoggingNative();
        detectALogDependence();
        setLogOutputChannel();
    }

    public static void setLogOutputChannel() {
        ILynxLogService iLynxLogService = service;
        if (iLynxLogService != null && iLynxLogService.isLogOutputByPlatform()) {
            nativeSetLogOutputByPlatform();
        }
    }

    /* renamed from: com.lynx.tasm.base.LLog$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$lynx$tasm$base$LogSource;

        static {
            int[] iArr = new int[LogSource.values().length];
            $SwitchMap$com$lynx$tasm$base$LogSource = iArr;
            try {
                iArr[LogSource.JS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$lynx$tasm$base$LogSource[LogSource.JS_EXT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static void detectALogDependence() {
        ILynxLogService iLynxLogService = (ILynxLogService) LynxServiceCenter.inst().getService(ILynxLogService.class);
        service = iLynxLogService;
        if (iLynxLogService != null) {
            long defaultWriteFunction = iLynxLogService.getDefaultWriteFunction();
            if (defaultWriteFunction != 0) {
                nativeInitALogNative(defaultWriteFunction);
            }
        }
    }

    public static void initLynxLog() {
        try {
            if (!sIsNativeLibLoad) {
                sIsNativeLibLoad = LynxEnv.inst().isNativeLibraryLoaded();
            }
            if (sIsNativeLibLoad) {
                initLynxLogging();
            }
        } catch (ArrayIndexOutOfBoundsException unused) {
        }
    }

    public static void setDebugLoggingDelegate(AbsLogDelegate absLogDelegate) {
        sDebugLoggingDelegate = absLogDelegate;
    }

    public static void setJSLogsFromExternalChannels(boolean z) {
        sIsJSLogsFromExternalChannelsOpen = z;
    }

    public static synchronized void removeLoggingDelegate(int i) {
    }

    public static boolean isExternalChannel(LogChannel logChannel) {
        if (sIsJSLogsFromExternalChannelsOpen && logChannel.equals(LogChannel.EXTERNAL)) {
            return true;
        }
        return false;
    }

    public static void setMinimumLoggingLevel(int i) {
        try {
            if (!sIsNativeLibLoad) {
                sIsNativeLibLoad = LynxEnv.inst().isNativeLibraryLoaded();
            }
            if (sIsNativeLibLoad && sALogMinLogLevel < i) {
                sALogMinLogLevel = i;
                nativeSetNativeMinLogLevel(i);
            }
        } catch (ArrayIndexOutOfBoundsException unused) {
        }
    }

    public static void d(String str, String str2) {
        internalLog(1, str, str2);
    }

    public static void e(String str, String str2) {
        internalLog(4, str, str2);
    }

    public static void i(String str, String str2) {
        internalLog(2, str, str2);
    }

    public static void report(String str, String str2) {
        internalLog(4, str, str2);
    }

    public static void v(String str, String str2) {
        internalLog(0, str, str2);
    }

    public static void w(String str, String str2) {
        internalLog(3, str, str2);
    }

    public static void internalLog(int i, String str, String str2) {
        if (str2 != null && str != null) {
            logByDebugLoggingDelegate(i, str, str2);
            try {
                if (!sIsNativeLibLoad) {
                    boolean zIsNativeLibraryLoaded = LynxEnv.inst().isNativeLibraryLoaded();
                    sIsNativeLibLoad = zIsNativeLibraryLoaded;
                    if (!zIsNativeLibraryLoaded) {
                        logByAndroidUtil(i, str, str2);
                        return;
                    }
                }
                if (i >= sALogMinLogLevel) {
                    ILynxLogService iLynxLogService = service;
                    if (iLynxLogService != null && iLynxLogService.isLogOutputByPlatform()) {
                        service.logByPlatform(i, str, str2);
                    } else {
                        nativeInternalLog(i, str, str2);
                    }
                }
            } catch (UnsatisfiedLinkError unused) {
            }
        }
    }

    public static void logByDebugLoggingDelegate(int i, String str, String str2) {
        if (sDebugLoggingDelegate != null && LynxEnv.inst().isLynxDebugEnabled()) {
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i == 4) {
                                sDebugLoggingDelegate.e(str, str2);
                                return;
                            }
                            return;
                        }
                        sDebugLoggingDelegate.w(str, str2);
                        return;
                    }
                    sDebugLoggingDelegate.i(str, str2);
                    return;
                }
                sDebugLoggingDelegate.d(str, str2);
                return;
            }
            sDebugLoggingDelegate.v(str, str2);
        }
    }

    public static void logByte(int i, String str, byte[] bArr, int i2, long j, int i3, int i4) {
        log(i, str, new String(bArr), i2, j, i3, i4);
    }

    public static void log(int i, String str, String str2, int i2, long j, int i3, int i4) {
        int i5 = 4;
        if (i <= 4) {
            i5 = i;
        }
        try {
            ILynxLogService iLynxLogService = service;
            if (iLynxLogService != null && iLynxLogService.isLogOutputByPlatform()) {
                service.logByPlatform(i5, str, str2);
            }
            logByDebugLoggingDelegate(i5, str, str2);
            logJS(i5, str, str2, i2, j, i3, i4);
        } catch (Throwable unused) {
        }
    }

    public static void logJS(int i, String str, String str2, int i2, long j, int i3, int i4) {
        LogSource logSource = LogSource.values()[i2];
        int i5 = AnonymousClass1.$SwitchMap$com$lynx$tasm$base$LogSource[logSource.ordinal()];
        if (i5 != 1) {
            if (i5 == 2 && i == 4) {
                internalLog(i, str, str2, logSource, Long.valueOf(j), i4);
                return;
            }
            return;
        }
        if (isExternalChannel(LogChannel.values()[i3])) {
            internalLog(i, str, str2, logSource, Long.valueOf(j), i4);
        }
    }
}
