package com.dragon.reader.lib.util;

import android.text.TextUtils;
import com.dragon.reader.lib.interfaces.ILogDependency;
import com.dragon.reader.lib.util.log.ReaderLogX;

/* loaded from: classes43.dex */
public class ReaderLog {
    public static ILogDependency LIZ;

    public static void setLogDependency(ILogDependency iLogDependency) {
        LIZ = iLogDependency;
        ReaderLogX.INSTANCE.getClass();
        ReaderLogX.LIZ = iLogDependency;
    }

    public static void LIZIZ(String str, Object... objArr) {
        info("ReaderLog-阅读器响应时长", str, objArr);
    }

    public static void d(String str, Object... objArr) {
        LIZ(3, "ReaderLog", str, objArr);
    }

    public static void e(String str, Object... objArr) {
        error("ReaderLog", str, objArr);
    }

    public static void i(String str, Object... objArr) {
        info("ReaderLog", str, objArr);
    }

    public static void op(String str, Object... objArr) {
        info("ReaderLog-阅读器操作", str, objArr);
    }

    public static void w(String str, Object... objArr) {
        LIZ(5, "ReaderLog", str, objArr);
    }

    public static void error(String str, String str2, Object... objArr) {
        LIZ(6, str, str2, objArr);
    }

    public static void info(String str, String str2, Object... objArr) {
        LIZ(4, str, str2, objArr);
    }

    public static void LIZ(int i, String str, String str2, Object... objArr) {
        ILogDependency iLogDependency = LIZ;
        if (iLogDependency != null && i >= iLogDependency.getLogLevel()) {
            if (TextUtils.isEmpty(str2)) {
                if (objArr != null && objArr.length != 0) {
                    StringBuilder sb = new StringBuilder();
                    for (Object obj : objArr) {
                        sb.append(obj);
                    }
                    str2 = sb.toString();
                } else {
                    str2 = "";
                }
            } else if (objArr != null && objArr.length != 0) {
                try {
                    str2 = String.format(str2, objArr);
                } catch (Exception unused) {
                }
            }
            if (i != 3) {
                if (i != 4) {
                    if (i != 5) {
                        if (i != 6) {
                            return;
                        }
                        LIZ.error(str, str2);
                        return;
                    }
                    LIZ.warn(str, str2);
                    return;
                }
                LIZ.info(str, str2);
                return;
            }
            LIZ.debug(str, str2);
        }
    }
}
