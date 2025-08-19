package com.ss.android.socialbase.downloader.logger;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes35.dex */
public class Logger {
    public static boolean mEnableGlobalReport;
    public static ILogReport mLogReport;
    public static ILogWritter sLogWritter;
    public static Object mAlogLock = new Object();
    public static boolean mEnableALogWritter = false;
    public static int mLevel = 6;
    public static Set mTaskReportSceneList = new CopyOnWriteArraySet();
    public static Set mAlogTaskSceneList = new CopyOnWriteArraySet();

    public static abstract class ILogReport {
        public void monitorEvent(String str, String str2) {
        }
    }

    public static abstract class ILogWritter {
        public void logD(String str, String str2) {
        }

        public void logE(String str, String str2) {
        }

        public void logE(String str, String str2, Throwable th) {
        }

        public void logI(String str, String str2) {
        }

        public void logI(String str, String str2, Throwable th) {
        }

        public void logK(String str, String str2) {
        }

        public void logV(String str, String str2) {
        }

        public void logW(String str, String str2) {
        }

        public void logW(String str, String str2, Throwable th) {
        }
    }

    public static boolean isLoggerParamsValid(String str, String str2, String str3) {
        return (str == null || str2 == null || str3 == null) ? false : true;
    }

    public static class AlogHandler extends ILogWritter {
        public AlogHandler() {
        }

        @Override // com.ss.android.socialbase.downloader.logger.Logger.ILogWritter
        public void logD(String str, String str2) {
            Logger.alogE(str, str2);
        }

        @Override // com.ss.android.socialbase.downloader.logger.Logger.ILogWritter
        public void logE(String str, String str2) {
            Logger.alogE(str, str2);
        }
    }

    public static int getLogLevel() {
        return mLevel;
    }

    public static boolean alog() {
        if (mLevel <= 4) {
            return true;
        }
        return false;
    }

    public static boolean debug() {
        if (mLevel <= 3) {
            return true;
        }
        return false;
    }

    /* loaded from: classes3.dex */
    public static class ALogHolder {
        public static Method mAlogMethod = getAlogMethod();

        public static Method getAlogMethod() {
            try {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.agilelogger.ALog").getMethod("e", String.class, String.class);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.log3.Logger$ALogHolder", "getAlogMethod", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                return null;
            }
        }
    }

    public static void d(String str) {
        d("DownloaderLogger", str);
    }

    public static void e(String str) {
        e("DownloaderLogger", str);
    }

    public static void i(String str) {
        i("DownloaderLogger", str);
    }

    public static void k(String str) {
        k("DownloaderLogger", str);
    }

    public static void registerLogReport(ILogReport iLogReport) {
        if (iLogReport == null) {
            return;
        }
        mLogReport = iLogReport;
    }

    public static void v(String str) {
        v("DownloaderLogger", str);
    }

    public static void w(String str) {
        w("DownloaderLogger", str);
    }

    public static void alertErrorInfo(String str) {
        if (!debug()) {
        } else {
            throw new IllegalStateException(str);
        }
    }

    public static boolean debugScene(DownloadInfo downloadInfo) {
        if (downloadInfo == null) {
            return false;
        }
        return debugScene(downloadInfo.getMonitorScene());
    }

    public static String getSimpleClassName(String str) {
        int iLastIndexOf = str.lastIndexOf(46);
        if (iLastIndexOf < 0) {
            return str;
        }
        return str.substring(iLastIndexOf + 1);
    }

    public static void registerLogHandler(ILogWritter iLogWritter) {
        synchronized (mAlogLock) {
            if (mEnableALogWritter) {
                return;
            }
            sLogWritter = iLogWritter;
        }
    }

    public static void setLogLevel(int i) {
        synchronized (mAlogLock) {
            if (mEnableALogWritter) {
                return;
            }
            mLevel = i;
        }
    }

    public static boolean debugScene(String str) {
        if (!mAlogTaskSceneList.isEmpty() && mAlogTaskSceneList.contains(str)) {
            if (mLevel <= 4) {
                return true;
            }
            return false;
        }
        if (mLevel <= 3) {
            return true;
        }
        return false;
    }

    public static String downloaderTag(String str) {
        if (!TextUtils.isEmpty(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("MNetDownloader-");
            sb.append(str);
            return StringBuilderCache.release(sb);
        }
        return "DownloaderLogger";
    }

    public static void throwException(Throwable th) {
        if (th == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        if (!debug()) {
        } else {
            throw new RuntimeException("Error! Now in debug, we alert to you to correct it !", th);
        }
    }

    public static void d(String str, String str2) {
        ILogWritter iLogWritter;
        if (str2 != null && (iLogWritter = sLogWritter) != null) {
            iLogWritter.logD(downloaderTag(str), str2);
        }
    }

    public static void e(String str, String str2) {
        ILogWritter iLogWritter;
        if (str2 != null && (iLogWritter = sLogWritter) != null) {
            iLogWritter.logE(downloaderTag(str), str2);
        }
    }

    public static void i(String str, String str2) {
        ILogWritter iLogWritter;
        if (str2 != null && (iLogWritter = sLogWritter) != null) {
            iLogWritter.logI(downloaderTag(str), str2);
        }
    }

    public static void k(String str, String str2) {
        ILogWritter iLogWritter = sLogWritter;
        if (iLogWritter != null) {
            iLogWritter.logK(downloaderTag(str), str2);
        }
    }

    public static void v(String str, String str2) {
        ILogWritter iLogWritter;
        if (str2 != null && (iLogWritter = sLogWritter) != null) {
            iLogWritter.logV(downloaderTag(str), str2);
        }
    }

    public static void w(String str, String str2) {
        ILogWritter iLogWritter;
        if (str2 != null && (iLogWritter = sLogWritter) != null) {
            iLogWritter.logW(downloaderTag(str), str2);
        }
    }

    public static void alogE(String str, String str2) {
        try {
            Method method = ALogHolder.mAlogMethod;
            if (method != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, null, new Object[]{str, str2});
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.log3.Logger", "alogE", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public static void st(String str, int i) throws Exception {
        try {
            throw new Exception();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.log3.Logger", "st", "java/lang/Exception", ProfileManager.VERSION);
            StackTraceElement[] stackTrace = e.getStackTrace();
            StringBuilder sb = new StringBuilder();
            for (int i2 = 1; i2 < Math.min(i, stackTrace.length); i2++) {
                if (i2 > 1) {
                    sb.append("\n");
                }
                sb.append(getSimpleClassName(stackTrace[i2].getClassName()));
                sb.append(".");
                sb.append(stackTrace[i2].getMethodName());
            }
            v(downloaderTag(str), sb.toString());
        }
    }

    public static void d(String str, String str2, Throwable th) {
        ILogWritter iLogWritter;
        if ((str2 != null || th != null) && (iLogWritter = sLogWritter) != null) {
            String strDownloaderTag = downloaderTag(str);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str2);
            sb.append(th);
            iLogWritter.logD(strDownloaderTag, StringBuilderCache.release(sb));
        }
    }

    public static void e(String str, String str2, Throwable th) {
        ILogWritter iLogWritter;
        if ((str2 != null || th != null) && (iLogWritter = sLogWritter) != null) {
            iLogWritter.logE(downloaderTag(str), str2, th);
        }
    }

    public static void i(String str, String str2, Throwable th) {
        ILogWritter iLogWritter;
        if ((str2 != null || th != null) && (iLogWritter = sLogWritter) != null) {
            iLogWritter.logI(downloaderTag(str), str2, th);
        }
    }

    public static void v(String str, String str2, Throwable th) {
        ILogWritter iLogWritter;
        if ((str2 != null || th != null) && (iLogWritter = sLogWritter) != null) {
            String strDownloaderTag = downloaderTag(str);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str2);
            sb.append(th);
            iLogWritter.logV(strDownloaderTag, StringBuilderCache.release(sb));
        }
    }

    public static void w(String str, String str2, Throwable th) {
        ILogWritter iLogWritter;
        if ((str2 != null || th != null) && (iLogWritter = sLogWritter) != null) {
            iLogWritter.logW(downloaderTag(str), str2, th);
        }
    }

    public static void globalAlog(String str, String str2, String str3) {
        if (isLoggerParamsValid(str, str2, str3) && mLevel <= 4) {
            String str4 = String.format("[MNetDownloader|Global|%s]", str);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str2);
            sb.append("|");
            sb.append(str3);
            String strRelease = StringBuilderCache.release(sb);
            ILogWritter iLogWritter = sLogWritter;
            if (iLogWritter != null) {
                iLogWritter.logE(str4, strRelease);
            }
        }
    }

    public static void globalDebug(String str, String str2, String str3) {
        if (!isLoggerParamsValid(str, str2, str3)) {
            return;
        }
        if (alog()) {
            globalAlog(str, str2, str3);
            return;
        }
        if (mLevel > 3) {
            return;
        }
        String str4 = String.format("[MNetDownloader|Global|%s]", str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str2);
        sb.append("|");
        sb.append(str3);
        String strRelease = StringBuilderCache.release(sb);
        ILogWritter iLogWritter = sLogWritter;
        if (iLogWritter != null) {
            iLogWritter.logD(str4, strRelease);
        }
    }

    public static void globalReport(String str, String str2, String str3) {
        ILogReport iLogReport;
        if (mEnableGlobalReport && isLoggerParamsValid(str, str2, str3) && (iLogReport = mLogReport) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("|");
            sb.append(str2);
            sb.append("|");
            sb.append(str3);
            iLogReport.monitorEvent("GlobalReport", StringBuilderCache.release(sb));
        }
    }

    public static void globalError(String str, String str2, String str3) {
        if (!isLoggerParamsValid(str, str2, str3)) {
            return;
        }
        globalReport(str, str2, str3);
        if (alog()) {
            globalAlog(str, str2, str3);
            return;
        }
        if (mLevel > 6) {
            return;
        }
        String str4 = String.format("[MNetDownloader|Global|%s]", str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str2);
        sb.append("|");
        sb.append(str3);
        String strRelease = StringBuilderCache.release(sb);
        ILogWritter iLogWritter = sLogWritter;
        if (iLogWritter != null) {
            iLogWritter.logE(str4, strRelease);
        }
    }

    public static void taskDebug(String str, int i, String str2, String str3) {
        taskDebug(str, i, null, str2, str3, false);
    }

    public static void taskAlog(String str, int i, String str2, String str3) {
        if (!isLoggerParamsValid(str, str2, str3)) {
            return;
        }
        String str4 = String.format("[MNetDownloader|%d|%s]", Integer.valueOf(i), str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str2);
        sb.append("|");
        sb.append(str3);
        String strRelease = StringBuilderCache.release(sb);
        ILogWritter iLogWritter = sLogWritter;
        if (iLogWritter != null) {
            iLogWritter.logE(str4, strRelease);
        }
    }

    public static void taskDebug(String str, DownloadInfo downloadInfo, String str2, String str3) {
        taskDebug(str, downloadInfo.getId(), downloadInfo.getMonitorScene(), str2, str3, false);
    }

    public static void setLogReportParams(int i, boolean z, List<String> list, List<String> list2) {
        synchronized (mAlogLock) {
            if (mEnableALogWritter) {
                return;
            }
            mEnableALogWritter = true;
            mLevel = i;
            sLogWritter = new AlogHandler();
            mEnableGlobalReport = z;
            if (list != null && !list.isEmpty()) {
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    mTaskReportSceneList.add(it.next());
                }
            }
            if (list2 != null && !list2.isEmpty()) {
                Iterator<String> it2 = list2.iterator();
                while (it2.hasNext()) {
                    mAlogTaskSceneList.add(it2.next());
                }
            }
        }
    }

    public static void taskError(String str, int i, String str2, String str3) {
        if (!isLoggerParamsValid(str, str2, str3)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append("|");
        sb.append(str3);
        globalReport(str, str2, StringBuilderCache.release(sb));
        if (alog()) {
            taskAlog(str, i, str2, str3);
            return;
        }
        if (mLevel > 6) {
            return;
        }
        String str4 = String.format("[MNetDownloader|%d|%s]", Integer.valueOf(i), str);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str2);
        sb2.append("|");
        sb2.append(str3);
        String strRelease = StringBuilderCache.release(sb2);
        ILogWritter iLogWritter = sLogWritter;
        if (iLogWritter != null) {
            iLogWritter.logE(str4, strRelease);
        }
    }

    public static void taskDebug(String str, DownloadInfo downloadInfo, String str2, String str3, boolean z) {
        taskDebug(str, downloadInfo.getId(), downloadInfo.getMonitorScene(), str2, str3, z);
    }

    public static void taskReport(String str, int i, String str2, String str3, String str4) {
        ILogReport iLogReport;
        if (!TextUtils.isEmpty(str2) && !mTaskReportSceneList.isEmpty() && mTaskReportSceneList.contains(str2) && isLoggerParamsValid(str, str3, str4) && (iLogReport = mLogReport) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("|");
            sb.append(i);
            sb.append("|");
            sb.append(str2);
            sb.append("|");
            sb.append(str3);
            sb.append("|");
            sb.append(str4);
            iLogReport.monitorEvent("TaskReport", StringBuilderCache.release(sb));
        }
    }

    public static void taskDebug(String str, int i, String str2, String str3, String str4, boolean z) {
        if (!isLoggerParamsValid(str, str3, str4)) {
            return;
        }
        if (z) {
            taskReport(str, i, str2, str3, str4);
        }
        if (alog() && !TextUtils.isEmpty(str2)) {
            taskAlog(str, i, str3, str4);
            return;
        }
        if (mLevel > 3) {
            return;
        }
        String str5 = String.format("[MNetDownloader|%d|%s]", Integer.valueOf(i), str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str3);
        sb.append("|");
        sb.append(str4);
        String strRelease = StringBuilderCache.release(sb);
        ILogWritter iLogWritter = sLogWritter;
        if (iLogWritter != null) {
            iLogWritter.logD(str5, strRelease);
        }
    }
}
