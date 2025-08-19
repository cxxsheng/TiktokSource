package com.xiaomi.mipush.sdk;

import android.content.Context;
import com.xiaomi.channel.commonutils.logger.LoggerInterface;
import com.xiaomi.push.db;
import com.xiaomi.push.dc;
import java.io.File;

/* loaded from: classes3.dex */
public class Logger {
    public static boolean sDisablePushLog;
    public static LoggerInterface sUserLogger;

    public static File getLogFile(String str) {
        return null;
    }

    public static void uploadLogFile(Context context, boolean z) {
    }

    public static LoggerInterface getUserLogger() {
        return sUserLogger;
    }

    public static void disablePushFileLog(Context context) {
        sDisablePushLog = true;
        setPushLog(context);
    }

    public static void enablePushFileLog(Context context) {
        sDisablePushLog = false;
        setPushLog(context);
    }

    public static void setPushLog(Context context) {
        boolean z;
        LoggerInterface loggerInterface = sUserLogger;
        boolean z2 = false;
        if (loggerInterface != null) {
            z = true;
        } else {
            z = false;
        }
        boolean z3 = sDisablePushLog;
        if (!z3) {
            z2 = z;
        }
        boolean z4 = true ^ z3;
        dc dcVarA = null;
        if (!z2) {
            loggerInterface = null;
        }
        if (z4) {
            dcVarA = dc.a(context);
        }
        com.xiaomi.channel.commonutils.logger.b.a(new db(loggerInterface, dcVarA));
    }

    public static void setLogger(Context context, LoggerInterface loggerInterface) {
        sUserLogger = loggerInterface;
        setPushLog(context);
    }
}
