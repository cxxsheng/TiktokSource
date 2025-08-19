package com.bytedance.vcloud.cacheModule.utils;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vcloud.cacheModule.BuildConfig;
import com.bytedance.vcloud.cacheModule.CacheModuleLoader;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.StringWriter;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes49.dex */
public class CmLog {
    public static AlogCallback sAlogCallback;
    public static final Map<LogLevel, Boolean> sLogLevelMap = new HashMap();
    public static volatile boolean sPropLogOpened;

    public interface AlogCallback {
        void onLogCallback(LogLevel logLevel, String str, String str2);
    }

    public enum LogLevel {
        V,
        D,
        I,
        W,
        E
    }

    public static native void _log(int i, String str, String str2);

    public static native void _setAlogJavaFunc(boolean z);

    public static native void _setAlogWriteFunc(long j);

    public static native void _turnLogLevel(int i, boolean z);

    public static synchronized void initDefaultLogLevel() {
        turnLogLevelInner(LogLevel.I, true);
    }

    public static void initLogLevelFromProp() {
        ThreadMethodProxy.start(new TransmitThread(new Runnable() { // from class: com.bytedance.vcloud.cacheModule.utils.CmLog.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() throws Throwable {
                InputStreamReader inputStreamReader;
                BufferedReader bufferedReader;
                Throwable th;
                try {
                    try {
                        Process processCom_ss_android_ugc_aweme_lancet_ExecLancet_exec = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ExecLancet_exec(Runtime.getRuntime(), "getprop debug.cacheModule.log.enable");
                        if (processCom_ss_android_ugc_aweme_lancet_ExecLancet_exec == null) {
                            return;
                        }
                        inputStreamReader = new InputStreamReader(processCom_ss_android_ugc_aweme_lancet_ExecLancet_exec.getInputStream());
                        try {
                            bufferedReader = new BufferedReader(inputStreamReader);
                            try {
                                try {
                                    StringWriter stringWriter = new StringWriter();
                                    char[] cArr = new char[1024];
                                    int i = 0;
                                    do {
                                        int i2 = bufferedReader.read(cArr);
                                        if (i2 == -1) {
                                            break;
                                        } else {
                                            i += i2;
                                        }
                                    } while (bufferedReader.ready());
                                    stringWriter.write(cArr, 0, i);
                                    CmLog.sPropLogOpened = "true".equalsIgnoreCase(stringWriter.toString().replaceAll("\n", ""));
                                    if (CmLog.sPropLogOpened) {
                                        CmLog.openAllLogLevel();
                                    }
                                    try {
                                        bufferedReader.close();
                                    } catch (IOException e) {
                                        CatcherTrace.reportThrowable(e, "c.b.vcloud.cacheModule.ut.CmLog$1", "ru", "java/io/IOException", ProfileManager.VERSION);
                                    }
                                    inputStreamReader.close();
                                } catch (IOException e2) {
                                    e = e2;
                                    CatcherTrace.reportThrowable(e, "c.b.vcloud.cacheModule.ut.CmLog$1", "ru", "java/io/IOException", ProfileManager.VERSION);
                                    if (bufferedReader != null) {
                                        try {
                                            bufferedReader.close();
                                        } catch (IOException e3) {
                                            CatcherTrace.reportThrowable(e3, "c.b.vcloud.cacheModule.ut.CmLog$1", "ru", "java/io/IOException", ProfileManager.VERSION);
                                        }
                                    }
                                    if (inputStreamReader != null) {
                                        inputStreamReader.close();
                                    }
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                if (bufferedReader != null) {
                                    try {
                                        bufferedReader.close();
                                    } catch (IOException e4) {
                                        CatcherTrace.reportThrowable(e4, "c.b.vcloud.cacheModule.ut.CmLog$1", "ru", "java/io/IOException", ProfileManager.VERSION);
                                    }
                                }
                                if (inputStreamReader == null) {
                                    throw th;
                                }
                                try {
                                    inputStreamReader.close();
                                    throw th;
                                } catch (IOException e5) {
                                    CatcherTrace.reportThrowable(e5, "c.b.vcloud.cacheModule.ut.CmLog$1", "ru", "java/io/IOException", ProfileManager.VERSION);
                                    throw th;
                                }
                            }
                        } catch (IOException e6) {
                            e = e6;
                            bufferedReader = null;
                        } catch (Throwable th3) {
                            th = th3;
                            inputStreamReader.close();
                            throw th;
                        }
                    } catch (IOException e7) {
                        CatcherTrace.reportThrowable(e7, "c.b.vcloud.cacheModule.ut.CmLog$1", "ru", "java/io/IOException", ProfileManager.VERSION);
                    }
                } catch (IOException e8) {
                    e = e8;
                    inputStreamReader = null;
                    bufferedReader = null;
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }));
    }

    public static synchronized void openAllLogLevel() {
        turnLogLevelInner(LogLevel.V, true);
    }

    static {
        CacheModuleLoader.loadLibrary();
        initDefaultLogLevel();
        initLogLevelFromProp();
        sAlogCallback = null;
    }

    public static void setAlogCallback(AlogCallback alogCallback) {
        boolean z;
        sAlogCallback = alogCallback;
        if (CacheModuleLoader.inited) {
            try {
                if (sAlogCallback != null) {
                    z = true;
                } else {
                    z = false;
                }
                _setAlogJavaFunc(z);
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.b.vcloud.cacheModule.ut.CmLog", "setAlogCallback", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
            }
        }
    }

    public static void setAlogWriteFunc(long j) {
        if (CacheModuleLoader.inited) {
            try {
                _setAlogWriteFunc(j);
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.b.vcloud.cacheModule.ut.CmLog", "setAlogWriteFunc", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
            }
        }
    }

    public static LogLevel convertLevel(int i) {
        LogLevel logLevel = LogLevel.V;
        if (i == logLevel.ordinal()) {
            return logLevel;
        }
        LogLevel logLevel2 = LogLevel.D;
        if (i == logLevel2.ordinal()) {
            return logLevel2;
        }
        LogLevel logLevel3 = LogLevel.I;
        if (i == logLevel3.ordinal()) {
            return logLevel3;
        }
        LogLevel logLevel4 = LogLevel.W;
        if (i == logLevel4.ordinal()) {
            return logLevel4;
        }
        LogLevel logLevel5 = LogLevel.E;
        if (i == logLevel5.ordinal()) {
            return logLevel5;
        }
        return logLevel;
    }

    public static void turnLogLevel(LogLevel logLevel, boolean z) {
        if (sPropLogOpened) {
            return;
        }
        turnLogLevelInner(logLevel, z);
    }

    public static void d(String str, String str2) {
        Map<LogLevel, Boolean> map = sLogLevelMap;
        LogLevel logLevel = LogLevel.D;
        if (map.get(logLevel) == Boolean.TRUE) {
            log(logLevel.ordinal(), "PlaylistCacheModule", String.format("<%s>%s", str, str2));
        }
    }

    public static void e(String str, String str2) {
        Map<LogLevel, Boolean> map = sLogLevelMap;
        LogLevel logLevel = LogLevel.E;
        if (map.get(logLevel) == Boolean.TRUE) {
            log(logLevel.ordinal(), "PlaylistCacheModule", String.format("[%s]<%s>%s", BuildConfig.VERSION, str, str2));
        }
    }

    public static void i(String str, String str2) {
        Map<LogLevel, Boolean> map = sLogLevelMap;
        LogLevel logLevel = LogLevel.I;
        if (map.get(logLevel) == Boolean.TRUE) {
            log(logLevel.ordinal(), "PlaylistCacheModule", String.format("[%s]<%s>%s", BuildConfig.VERSION, str, str2));
        }
    }

    public static void v(String str, String str2) {
        Map<LogLevel, Boolean> map = sLogLevelMap;
        LogLevel logLevel = LogLevel.V;
        if (map.get(logLevel) == Boolean.TRUE) {
            log(logLevel.ordinal(), "PlaylistCacheModule", String.format("<%s>%s", str, str2));
        }
    }

    public static void w(String str, String str2) {
        Map<LogLevel, Boolean> map = sLogLevelMap;
        LogLevel logLevel = LogLevel.W;
        if (map.get(logLevel) == Boolean.TRUE) {
            log(logLevel.ordinal(), "PlaylistCacheModule", String.format("[%s]<%s>%s", BuildConfig.VERSION, str, str2));
        }
    }

    public static void turnLogLevelInner(LogLevel logLevel, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        Map<LogLevel, Boolean> map = sLogLevelMap;
        LogLevel logLevel2 = LogLevel.V;
        boolean z6 = true;
        if (z && logLevel.ordinal() <= logLevel2.ordinal()) {
            z2 = true;
        } else {
            z2 = false;
        }
        map.put(logLevel2, Boolean.valueOf(z2));
        LogLevel logLevel3 = LogLevel.D;
        if (z && logLevel.ordinal() <= logLevel3.ordinal()) {
            z3 = true;
        } else {
            z3 = false;
        }
        map.put(logLevel3, Boolean.valueOf(z3));
        LogLevel logLevel4 = LogLevel.I;
        if (z && logLevel.ordinal() <= logLevel4.ordinal()) {
            z4 = true;
        } else {
            z4 = false;
        }
        map.put(logLevel4, Boolean.valueOf(z4));
        LogLevel logLevel5 = LogLevel.W;
        if (z && logLevel.ordinal() <= logLevel5.ordinal()) {
            z5 = true;
        } else {
            z5 = false;
        }
        map.put(logLevel5, Boolean.valueOf(z5));
        LogLevel logLevel6 = LogLevel.E;
        if (!z || logLevel.ordinal() > logLevel6.ordinal()) {
            z6 = false;
        }
        map.put(logLevel6, Boolean.valueOf(z6));
        if (CacheModuleLoader.inited) {
            try {
                _turnLogLevel(logLevel.ordinal(), z);
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.b.vcloud.cacheModule.ut.CmLog", "turnLogLevelInner", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
            }
        }
    }

    public static void nOnLogCallback(int i, String str, String str2) {
        AlogCallback alogCallback = sAlogCallback;
        if (alogCallback == null) {
            return;
        }
        alogCallback.onLogCallback(convertLevel(i), str, str2);
    }

    public static void log(int i, String str, String str2) {
        try {
            _log(i, str, str2);
        } catch (UnsatisfiedLinkError e) {
            CatcherTrace.reportThrowable(e, "c.b.vcloud.cacheModule.ut.CmLog", "l", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
            defaultSystemLog(i, str, str2);
        }
    }

    public static void defaultSystemLog(int i, String str, String str2) {
        if (i != LogLevel.E.ordinal() && i != LogLevel.W.ordinal() && i != LogLevel.I.ordinal() && i != LogLevel.D.ordinal()) {
            LogLevel.V.ordinal();
        }
    }
}
