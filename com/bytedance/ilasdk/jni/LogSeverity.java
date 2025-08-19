package com.bytedance.ilasdk.jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes30.dex */
public enum LogSeverity {
    kLogDebug(0),
    kLogInfo(1),
    kLogWarn(2),
    kLogError(3),
    kLogFata(4);

    public final int swigValue;

    public static class SwigNext {
        public static int next;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static LogSeverity swigToEnum(int i) {
        LogSeverity[] logSeverityArr = (LogSeverity[]) LogSeverity.class.getEnumConstants();
        if (i < logSeverityArr.length && i >= 0) {
            LogSeverity logSeverity = logSeverityArr[i];
            if (logSeverity.swigValue == i) {
                return logSeverity;
            }
        }
        for (LogSeverity logSeverity2 : logSeverityArr) {
            if (logSeverity2.swigValue == i) {
                return logSeverity2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(LogSeverity.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    LogSeverity() {
        int i = SwigNext.next;
        SwigNext.next = i + 1;
        this.swigValue = i;
    }

    LogSeverity(LogSeverity logSeverity) {
        int i = logSeverity.swigValue;
        this.swigValue = i;
        SwigNext.next = i + 1;
    }

    LogSeverity(int i) {
        this.swigValue = i;
        SwigNext.next = i + 1;
    }
}
