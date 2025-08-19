package com.edu.onetex.utils;

import com.edu.onetex.latex.LaTeXEngine;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class LaTeXLogger implements ILogger {
    public static final LaTeXLogger INSTANCE = new LaTeXLogger();
    public static ILogger customLogger;

    public final ILogger getCustomLogger() {
        return customLogger;
    }

    public final void setCustomLogger(ILogger iLogger) {
        customLogger = iLogger;
    }

    @Override // com.edu.onetex.utils.ILogger
    public void d(String tag, String msg) {
        ILogger iLogger;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (LaTeXEngine.INSTANCE.getDebugMode() && (iLogger = customLogger) != null) {
            iLogger.d(tag, msg);
        }
    }

    @Override // com.edu.onetex.utils.ILogger
    public void e(String tag, String msg) {
        ILogger iLogger;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (LaTeXEngine.INSTANCE.getDebugMode() && (iLogger = customLogger) != null) {
            iLogger.e(tag, msg);
        }
    }

    @Override // com.edu.onetex.utils.ILogger
    public void i(String tag, String msg) {
        ILogger iLogger;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (LaTeXEngine.INSTANCE.getDebugMode() && (iLogger = customLogger) != null) {
            iLogger.i(tag, msg);
        }
    }

    @Override // com.edu.onetex.utils.ILogger
    public void w(String tag, String msg) {
        ILogger iLogger;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (LaTeXEngine.INSTANCE.getDebugMode() && (iLogger = customLogger) != null) {
            iLogger.w(tag, msg);
        }
    }
}
