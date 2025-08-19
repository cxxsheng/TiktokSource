package javax.jmdns.logger;

import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes43.dex */
public class JmdnsLogger {
    public static int LOG_LEVEL = 4;
    public static String mBusinessId = "";
    public static ILogger mLogger;

    public static void setBusinessId(String str) {
        mBusinessId = str;
    }

    public static void setLogLevel(int i) {
        LOG_LEVEL = i;
    }

    public static void setLogger(ILogger iLogger) {
        mLogger = iLogger;
    }

    public static String prefix(String str) {
        StringBuilder sb = new StringBuilder("JMDNS-");
        if (!TextUtils.isEmpty(mBusinessId)) {
            sb.append(mBusinessId);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        }
        if (!TextUtils.isEmpty(str)) {
            sb.append(str);
        }
        return sb.toString();
    }

    public static void debug(String str, String str2) {
        if (LOG_LEVEL > 3) {
            return;
        }
        String strPrefix = prefix(str);
        ILogger iLogger = mLogger;
        if (iLogger != null) {
            iLogger.debug(strPrefix, str2);
        }
    }

    public static void error(String str, String str2) {
        if (LOG_LEVEL > 6) {
            return;
        }
        String strPrefix = prefix(str);
        ILogger iLogger = mLogger;
        if (iLogger != null) {
            iLogger.error(strPrefix, str2);
        }
    }

    public static void info(String str, String str2) {
        if (LOG_LEVEL > 4) {
            return;
        }
        String strPrefix = prefix(str);
        ILogger iLogger = mLogger;
        if (iLogger != null) {
            iLogger.info(strPrefix, str2);
        }
    }

    public static void verbose(String str, String str2) {
        if (LOG_LEVEL > 2) {
            return;
        }
        String strPrefix = prefix(str);
        ILogger iLogger = mLogger;
        if (iLogger != null) {
            iLogger.verbose(strPrefix, str2);
        }
    }

    public static void warn(String str, String str2) {
        if (LOG_LEVEL > 5) {
            return;
        }
        String strPrefix = prefix(str);
        ILogger iLogger = mLogger;
        if (iLogger != null) {
            iLogger.warn(strPrefix, str2);
        }
    }

    public static void error(String str, String str2, Throwable th) {
        if (LOG_LEVEL > 6) {
            return;
        }
        String strPrefix = prefix(str);
        ILogger iLogger = mLogger;
        if (iLogger != null) {
            iLogger.error(strPrefix, str2, th);
        }
    }

    public static void warn(String str, String str2, Throwable th) {
        if (LOG_LEVEL > 5) {
            return;
        }
        String strPrefix = prefix(str);
        ILogger iLogger = mLogger;
        if (iLogger != null) {
            iLogger.warn(strPrefix, str2, th);
        }
    }
}
