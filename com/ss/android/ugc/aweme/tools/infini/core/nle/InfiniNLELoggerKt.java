package com.ss.android.ugc.aweme.tools.infini.core.nle;

import X.C019J;
import com.bytedance.ies.nle.editor_jni.LogLevel;
import com.ss.android.ugc.aweme.property.ToolsALogEnableLevel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;

/* loaded from: classes19.dex */
public final class InfiniNLELoggerKt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(520));

    public static final LogLevel LIZ() {
        LogLevel logLevel;
        if (C019J.LIZ()) {
            return LogLevel.LEVEL_DEBUG;
        }
        Lazy lazy = ToolsALogEnableLevel.LIZ;
        int iLIZ = ToolsALogEnableLevel.LIZ();
        if (iLIZ != 2) {
            if (iLIZ != 3) {
                if (iLIZ != 4) {
                    if (iLIZ != 5) {
                        logLevel = LogLevel.LEVEL_ERROR;
                    } else {
                        logLevel = LogLevel.LEVEL_WARNING;
                    }
                } else {
                    logLevel = LogLevel.LEVEL_INFO;
                }
            } else {
                logLevel = LogLevel.LEVEL_DEBUG;
            }
        } else {
            logLevel = LogLevel.LEVEL_VERBOSE;
        }
        LogLevel logLevel2 = LogLevel.LEVEL_INFO;
        if (logLevel.compareTo(logLevel2) >= 0) {
            return logLevel;
        }
        return logLevel2;
    }
}
