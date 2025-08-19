package com.bytedance.creationkit.jni;

import X.C1876260yof;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes32.dex */
public enum LogLevel {
    Level_Debug(1),
    Level_Info(2),
    Level_Warning(3),
    Level_Error(4),
    Level_Fatal(5);

    public final int swigValue;

    public final int swigValue() {
        return this.swigValue;
    }

    public static LogLevel swigToEnum(int i) {
        LogLevel[] logLevelArr = (LogLevel[]) LogLevel.class.getEnumConstants();
        if (i < logLevelArr.length && i >= 0) {
            LogLevel logLevel = logLevelArr[i];
            if (logLevel.swigValue == i) {
                return logLevel;
            }
        }
        for (LogLevel logLevel2 : logLevelArr) {
            if (logLevel2.swigValue == i) {
                return logLevel2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(LogLevel.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    LogLevel() {
        int i = C1876260yof.LIZ;
        C1876260yof.LIZ = i + 1;
        this.swigValue = i;
    }

    LogLevel(int i) {
        this.swigValue = i;
        C1876260yof.LIZ = i + 1;
    }

    LogLevel(LogLevel logLevel) {
        int i = logLevel.swigValue;
        this.swigValue = i;
        C1876260yof.LIZ = i + 1;
    }
}
