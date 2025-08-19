package com.ss.android.ugc.effectmanager.common.logger;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class DefaultLogger implements ILogger {
    public static final DefaultLogger INSTANCE = new DefaultLogger();

    @Override // com.ss.android.ugc.effectmanager.common.logger.ILogger
    public void e(String str, Throwable th) {
    }

    @Override // com.ss.android.ugc.effectmanager.common.logger.ILogger
    public void d(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        EPLog.INSTANCE.getSEnableLog();
    }

    @Override // com.ss.android.ugc.effectmanager.common.logger.ILogger
    public void i(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        EPLog.INSTANCE.getSEnableLog();
    }

    @Override // com.ss.android.ugc.effectmanager.common.logger.ILogger
    public void w(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        EPLog.INSTANCE.getSEnableLog();
    }
}
