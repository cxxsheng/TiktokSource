package com.ss.avframework.utils;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.avframework.engine.MediaEngineFactory;
import com.ss.avframework.utils.EarlyAVLog;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes8.dex */
public class AVLog {
    public static boolean mDisableKibanaLogs;
    public static boolean mDisableLogFile;
    public static boolean mDisableLogIODevice;
    public static ILogFilter mLogConsoleFilter;
    public static ILogFilter mLogIODeviceFilter;
    public static ILogFilter mLogKibanaDeviceFilter;
    public static int mLogLevel;
    public static boolean mUsingLogSDK;
    public static Map<String, RedunancyChecker> sRedundancyCheckerMap;

    public interface ILogFilter {

        /* renamed from: com.ss.avframework.utils.AVLog$ILogFilter$-CC, reason: invalid class name */
        /* loaded from: classes39.dex */
        public final /* synthetic */ class CC {
            public static void $default$printJson(ILogFilter iLogFilter, int i, String str, String str2, String str3, Throwable th) {
            }
        }

        void print(int i, String str, String str2, String str3, Throwable th);

        void print(int i, String str, String str2, Throwable th);

        void printJson(int i, String str, String str2, String str3, Throwable th);
    }

    public interface ILogFilterInternal extends ILogFilter {
        void print(String str, String str2, String str3);
    }

    public static class RedunancyChecker {
        public long lastPrintTime;
        public int redundantCount;
    }

    public static void debugTrace(Object... objArr) {
    }

    public static native void nativePrintln(int i, String str, String str2);

    public static native void nativeSetPrintLevel(int i);

    public static ILogFilter getConsoleFilter() {
        return mLogConsoleFilter;
    }

    public static int getLevel() {
        return mLogLevel;
    }

    public static ILogFilter getLogIODevice() {
        return mLogIODeviceFilter;
    }

    public static ILogFilter getLogKibanaDevice() {
        return mLogKibanaDeviceFilter;
    }

    public static boolean isDisableLogFile() {
        boolean zIsDisableLogFile = Monitor.isDisableLogFile();
        mDisableLogFile = zIsDisableLogFile;
        return zIsDisableLogFile;
    }

    public static boolean isLogConsoleSet() {
        if (mLogConsoleFilter != null) {
            return true;
        }
        return false;
    }

    public static boolean isLogIODeviceSet() {
        if (mLogIODeviceFilter != null) {
            return true;
        }
        return false;
    }

    public static boolean isLogKibanaDeviceSet() {
        if (mLogKibanaDeviceFilter != null) {
            return true;
        }
        return false;
    }

    static {
        MediaEngineFactory.loadLibrary();
        final EarlyAVLog.IEarlyLogPrint earlyLogPrint = EarlyAVLog.getEarlyLogPrint();
        if (earlyLogPrint != null) {
            mLogIODeviceFilter = new ILogFilter() { // from class: com.ss.avframework.utils.AVLog.1
                @Override // com.ss.avframework.utils.AVLog.ILogFilter
                public void print(int i, String str, String str2, Throwable th) {
                    earlyLogPrint.print(i, str, str2, th);
                }

                @Override // com.ss.avframework.utils.AVLog.ILogFilter
                public void print(int i, String str, String str2, String str3, Throwable th) {
                    EarlyAVLog.IEarlyLogPrint iEarlyLogPrint = earlyLogPrint;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str3);
                    iEarlyLogPrint.print(i, str, StringBuilderCache.release(sb), th);
                }

                @Override // com.ss.avframework.utils.AVLog.ILogFilter
                public void printJson(int i, String str, String str2, String str3, Throwable th) {
                    EarlyAVLog.IEarlyLogPrint iEarlyLogPrint = earlyLogPrint;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str3);
                    iEarlyLogPrint.print(i, str, StringBuilderCache.release(sb), th);
                }
            };
        }
        mDisableLogFile = false;
        mDisableLogIODevice = false;
        mLogLevel = 5;
        sRedundancyCheckerMap = new ConcurrentHashMap();
    }

    public static String getLogDeRedundancyString() {
        try {
            StackTraceElement stackTraceElement = ThreadMethodProxy.currentThread().getStackTrace()[3];
            return stackTraceElement.getFileName() + Constants.COLON_SEPARATOR + stackTraceElement.getLineNumber();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.ut.AVLog", "getLogDeRedundancyString", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static void setLevel(int i) {
        mLogLevel = i;
        nativeSetPrintLevel(i);
    }

    public static ILogFilter setupConsole(ILogFilter iLogFilter) {
        ILogFilter iLogFilter2 = mLogConsoleFilter;
        mLogConsoleFilter = iLogFilter;
        return iLogFilter2;
    }

    public static ILogFilter setupLogKibanaDevice(ILogFilter iLogFilter) {
        ILogFilter iLogFilter2 = mLogKibanaDeviceFilter;
        mLogKibanaDeviceFilter = iLogFilter;
        return iLogFilter2;
    }

    public static void setUsingLogSDK(boolean z) {
        mUsingLogSDK = z;
        mLogIODeviceFilter = new ILogFilter() { // from class: com.ss.avframework.utils.AVLog.2
            @Override // com.ss.avframework.utils.AVLog.ILogFilter
            public void print(int i, String str, String str2, Throwable th) {
                VolcBaseLog.logWithLevel(i - 1, str, str2);
            }

            @Override // com.ss.avframework.utils.AVLog.ILogFilter
            public void print(int i, String str, String str2, String str3, Throwable th) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str2);
                sb.append(" ");
                sb.append(str3);
                VolcBaseLog.logWithLevel(i - 1, str, StringBuilderCache.release(sb));
            }

            @Override // com.ss.avframework.utils.AVLog.ILogFilter
            public void printJson(int i, String str, String str2, String str3, Throwable th) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str2);
                sb.append(" ");
                sb.append(str3);
                VolcBaseLog.logWithLevel(i - 1, str, StringBuilderCache.release(sb));
            }
        };
    }

    public static ILogFilter setupLogIODevice(ILogFilter iLogFilter) {
        if (mUsingLogSDK) {
            return null;
        }
        ILogFilter iLogFilter2 = mLogIODeviceFilter;
        mLogIODeviceFilter = iLogFilter;
        return iLogFilter2;
    }

    public static void disableKibanaLogs(boolean z) {
        ILogFilter iLogFilter = mLogKibanaDeviceFilter;
        if (iLogFilter != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AVLog:disableKibanaLogs : ");
            sb.append(z);
            iLogFilter.print(5, "AVLog", StringBuilderCache.release(sb), null);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("AVLog:disableKibanaLogs,disable:");
        sb2.append(z);
        Exception exc = new Exception(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("Cause: ");
        sb3.append(exc.getMessage());
        sb3.append("\n");
        sb3.append(Log.getStackTraceString(exc));
        Monitor.writeLog("AVLog", 3, StringBuilderCache.release(sb3));
        mDisableKibanaLogs = z;
    }

    public static void disableLogFile(boolean z) {
        ILogFilter iLogFilter = mLogKibanaDeviceFilter;
        if (iLogFilter != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AVLog:disableLogIODevice : ");
            sb.append(z);
            iLogFilter.print(5, "AVLog", StringBuilderCache.release(sb), null);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("AVLog:disableLogFile,disable:");
        sb2.append(z);
        Exception exc = new Exception(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("Cause: ");
        sb3.append(exc.getMessage());
        sb3.append("\n");
        sb3.append(Log.getStackTraceString(exc));
        Monitor.writeLog("AVLog", 3, StringBuilderCache.release(sb3));
        Monitor.disableLogFile(z);
        mDisableLogFile = z;
    }

    public static void disableLogIODevice(boolean z) {
        ILogFilter iLogFilter = mLogKibanaDeviceFilter;
        if (iLogFilter != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AVLog:disableLogIODevice : ");
            sb.append(z);
            iLogFilter.print(5, "AVLog", StringBuilderCache.release(sb), null);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("AVLog:disableLogIODevice,disable:");
        sb2.append(z);
        Exception exc = new Exception(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("Cause: ");
        sb3.append(exc.getMessage());
        sb3.append("\n");
        sb3.append(Log.getStackTraceString(exc));
        Monitor.writeLog("AVLog", 3, StringBuilderCache.release(sb3));
        mDisableLogIODevice = z;
    }

    public static void initLogFile(Context context, int i) {
        Monitor.initLogFile(context, i);
    }

    public static void d(String str, String str2) {
        nativePrintln(3, str, str2);
    }

    public static void e(String str, String str2) {
        nativePrintln(6, str, str2);
    }

    public static void i(String str, String str2) {
        nativePrintln(4, str, str2);
    }

    public static void iod(String str, String str2) {
        logToIODevice(3, str, str2, null);
    }

    public static void ioe(String str, String str2) {
        logToIODevice(6, str, str2, null);
    }

    public static void ioi(String str, String str2) {
        logToIODevice(4, str, str2, null);
    }

    public static void iov(String str, String str2) {
        logToIODevice(2, str, str2, null);
    }

    public static void iow(String str, String str2) {
        logToIODevice(5, str, str2, null);
    }

    public static void onLiveCoreAPI(String str, String str2) {
        logKibanaAPI(str, "live_core_api", str2);
    }

    public static void v(String str, String str2) {
        nativePrintln(2, str, str2);
    }

    public static void w(String str, String str2) {
        nativePrintln(5, str, str2);
    }

    public static int checkRedundancy(String str, int i) {
        if (!TextUtils.isEmpty(str) && i > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (!sRedundancyCheckerMap.containsKey(str)) {
                sRedundancyCheckerMap.put(str, new RedunancyChecker());
            }
            RedunancyChecker redunancyChecker = sRedundancyCheckerMap.get(str);
            if (redunancyChecker != null) {
                int i2 = redunancyChecker.redundantCount + 1;
                redunancyChecker.redundantCount = i2;
                if (jCurrentTimeMillis - redunancyChecker.lastPrintTime >= i) {
                    redunancyChecker.redundantCount = 0;
                    redunancyChecker.lastPrintTime = jCurrentTimeMillis;
                    return i2;
                }
            }
        }
        return -1;
    }

    public static void ioe(String str, String str2, Throwable th) {
        logToIODevice(6, str, str2, th);
    }

    public static void logKibanaAPI(String str, String str2, String str3) {
        ILogFilter iLogFilter = mLogKibanaDeviceFilter;
        if (iLogFilter instanceof ILogFilterInternal) {
            ((ILogFilterInternal) iLogFilter).print(str, str2, str3);
        }
        logToIODeviceEvent(5, str2, str, str3, null);
    }

    public static void logKibana(int i, String str, String str2, Throwable th) {
        ILogFilter iLogFilter = mLogKibanaDeviceFilter;
        if (iLogFilter != null && !mDisableKibanaLogs) {
            iLogFilter.print(i, str, str2, th);
        }
        logToIODevice(i, str, str2, th);
    }

    public static void logToConsole(int i, String str, String str2, Throwable th) {
        ILogFilter iLogFilter;
        if (i >= mLogLevel && (iLogFilter = mLogConsoleFilter) != null) {
            iLogFilter.print(i, str, str2, th);
        }
    }

    public static void logToIODevice(int i, String str, String str2, Throwable th) {
        String stackTraceString;
        if (!mDisableLogFile) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str2);
            if (th != null) {
                stackTraceString = Log.getStackTraceString(th);
            } else {
                stackTraceString = "";
            }
            sb.append(stackTraceString);
            Monitor.writeLog(str, i, StringBuilderCache.release(sb));
        }
        if (!mDisableLogIODevice) {
            ILogFilter iLogFilter = mLogIODeviceFilter;
            if (iLogFilter != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[");
                sb2.append(i);
                sb2.append("] ");
                sb2.append(str2);
                iLogFilter.print(5, str, StringBuilderCache.release(sb2), th);
                return;
            }
            logToConsole(i, str, str2, th);
        }
    }

    public static void logToConsoleEvent(int i, String str, String str2, String str3, Throwable th) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str2);
        sb.append(" ");
        sb.append(str3);
        logToConsole(i, str, StringBuilderCache.release(sb), th);
    }

    public static void logToIODeviceEvent(int i, String str, String str2, String str3, Throwable th) {
        String stackTraceString;
        if (!mDisableLogFile) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str3);
            if (th != null) {
                stackTraceString = Log.getStackTraceString(th);
            } else {
                stackTraceString = "";
            }
            sb.append(stackTraceString);
            Monitor.writeLog(str, i, StringBuilderCache.release(sb));
        }
        if (i >= mLogLevel && !mDisableLogIODevice) {
            ILogFilter iLogFilter = mLogIODeviceFilter;
            if (iLogFilter != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[");
                sb2.append(i);
                sb2.append("] ");
                sb2.append(str2);
                sb2.append(" ");
                sb2.append(str3);
                iLogFilter.print(5, str, StringBuilderCache.release(sb2), th);
                return;
            }
            logToConsole(i, str, str3, th);
        }
    }

    public static int logToIODevice2(int i, String str, String str2, Throwable th, int i2, int i3) {
        return AVLog2.logToIODevice2(i, str, str2, th, i2, i3);
    }

    public static void logKibanaEvent(int i, String str, String str2, boolean z, String str3, Throwable th) {
        ILogFilter iLogFilter = mLogKibanaDeviceFilter;
        if (iLogFilter != null && !mDisableKibanaLogs) {
            iLogFilter.print(i, str, str2, str3, th);
        }
        if (z) {
            logToIODeviceEvent(i, str, str2, str3, th);
        }
    }

    public static void logKibanaEventJson(int i, String str, String str2, boolean z, String str3, Throwable th) {
        ILogFilter iLogFilter = mLogKibanaDeviceFilter;
        if (iLogFilter != null && !mDisableKibanaLogs) {
            iLogFilter.printJson(i, str, str2, str3, th);
        }
        if (z) {
            logToIODeviceEvent(i, str, str2, str3, th);
        }
    }

    public static int logToIODevice2(int i, String str, String str2, Throwable th, String str3, int i2) {
        if (i < mLogLevel) {
            return -1;
        }
        int iCheckRedundancy = checkRedundancy(str3, i2);
        if (iCheckRedundancy > 0) {
            if (iCheckRedundancy > 1) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[repeat ");
                sb.append(iCheckRedundancy);
                sb.append(" times] ");
                sb.append(str2);
                str2 = StringBuilderCache.release(sb);
            }
            logToIODevice(i, str, str2, th);
        }
        return iCheckRedundancy;
    }
}
