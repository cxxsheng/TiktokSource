package com.ss.bytertc.engine.utils;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes48.dex */
public class LogUtil {
    public static AtomicReference<ILoggerSink> sLoggerSink = new AtomicReference<>();
    public static String sDeviceID = null;
    public static LogLevel sLogLevel = LogLevel.LOG_LEVEL_INFO;
    public static String sLogDir = null;

    public interface ILoggerSink {
        void onLoggerMessage(LogLevel logLevel, String str, Throwable th);
    }

    /* loaded from: classes8.dex */
    public enum LogLevel {
        LOG_LEVEL_TRACE,
        LOG_LEVEL_DEBUG,
        LOG_LEVEL_INFO,
        LOG_LEVEL_WARNING,
        LOG_LEVEL_ERROR
    }

    public static void setDebug(boolean z) {
    }

    public static String getDeviceID() {
        return sDeviceID;
    }

    public static LogLevel getLogLevel() {
        return sLogLevel;
    }

    public static ILoggerSink getLoggerSink() {
        return sLoggerSink.get();
    }

    public static void setDeviceID(String str) {
        sDeviceID = str;
    }

    public static void setLogLevel(LogLevel logLevel) {
        sLogLevel = logLevel;
    }

    public static void setLogDir(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(File.separator);
        sb.append("logs");
        sLogDir = StringBuilderCache.release(sb);
    }

    public static void setLoggerSink(ILoggerSink iLoggerSink) {
        if (iLoggerSink != null) {
            sLoggerSink.set(iLoggerSink);
            return;
        }
        AtomicReference<ILoggerSink> atomicReference = sLoggerSink;
        ILoggerSink loggerSink = getLoggerSink();
        while (!atomicReference.compareAndSet(loggerSink, null) && atomicReference.get() == loggerSink) {
        }
    }

    public static String getLogDir(Context context) {
        String str = sLogDir;
        if (str != null) {
            return str;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(context, null));
        String str2 = File.separator;
        sb.append(str2);
        sb.append("RTCEngine");
        sb.append(str2);
        sb.append("Log");
        sb.append(str2);
        sb.append("logs");
        String strRelease = StringBuilderCache.release(sb);
        sLogDir = strRelease;
        return strRelease;
    }

    public static void d(String str, String str2) {
        LogLevel logLevel = LogLevel.LOG_LEVEL_DEBUG;
        if (logLevel.compareTo(sLogLevel) >= 0) {
            notifyLoggerSinks(logLevel, String.format("[%s:%s]:%s", "ByteRTC", str, String.format("[msg:%s]", str2)), null);
        }
    }

    public static void e(String str, String str2) {
        LogLevel logLevel = LogLevel.LOG_LEVEL_ERROR;
        if (logLevel.compareTo(sLogLevel) >= 0) {
            notifyLoggerSinks(logLevel, String.format("[%s:%s]:%s", "ByteRTC", str, String.format("[msg:%s]", str2)), null);
        }
    }

    public static void i(String str, String str2) {
        LogLevel logLevel = LogLevel.LOG_LEVEL_INFO;
        if (logLevel.compareTo(sLogLevel) >= 0) {
            notifyLoggerSinks(logLevel, String.format("[%s:%s]:%s", "ByteRTC", str, String.format("[msg:%s]", str2)), null);
        }
    }

    public static void w(String str, String str2) {
        LogLevel logLevel = LogLevel.LOG_LEVEL_WARNING;
        if (logLevel.compareTo(sLogLevel) >= 0) {
            notifyLoggerSinks(logLevel, String.format("[%s:%s]:%s", "ByteRTC", str, String.format("[msg:%s]", str2)), null);
        }
    }

    public static void notifyLoggerSinks(LogLevel logLevel, String str, Throwable th) {
        ILoggerSink loggerSink;
        if (sLoggerSink != null && (loggerSink = getLoggerSink()) != null) {
            loggerSink.onLoggerMessage(logLevel, str, th);
        }
    }

    public static void e(String str, String str2, Throwable th) {
        LogLevel logLevel = LogLevel.LOG_LEVEL_ERROR;
        if (logLevel.compareTo(sLogLevel) >= 0) {
            notifyLoggerSinks(logLevel, String.format("[%s:%s]:%s", "ByteRTC", str, String.format("[msg:%s]", str2)), th);
        }
    }

    public static void w(String str, String str2, Throwable th) {
        LogLevel logLevel = LogLevel.LOG_LEVEL_WARNING;
        if (logLevel.compareTo(sLogLevel) >= 0) {
            notifyLoggerSinks(logLevel, String.format("[%s:%s]:%s", "ByteRTC", str, String.format("[msg:%s]", str2)), th);
        }
    }
}
