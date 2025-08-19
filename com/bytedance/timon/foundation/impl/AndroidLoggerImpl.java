package com.bytedance.timon.foundation.impl;

import X.C1248120iTX;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.timon.foundation.interfaces.ILogger;

/* loaded from: classes21.dex */
public final class AndroidLoggerImpl implements ILogger {
    @Override // com.bytedance.timon.foundation.interfaces.ILogger
    public final void LIZ() {
    }

    @Override // com.bytedance.timon.foundation.interfaces.ILogger
    public final boolean LIZIZ() {
        return true;
    }

    @Override // com.bytedance.timon.foundation.interfaces.ILogger
    public final void d(String str, String str2) {
    }

    @Override // com.bytedance.timon.foundation.interfaces.ILogger
    public final void e(String str, String str2, Throwable th) {
    }

    @Override // com.bytedance.timon.foundation.interfaces.ILogger
    public final void i(String str, String str2) {
    }

    @Override // com.bytedance.timon.foundation.interfaces.ILogger
    public final void v(String str, String str2) {
    }

    @Override // com.bytedance.timon.foundation.interfaces.ILogger
    public final void w(String str, String str2, Throwable th) {
    }

    @Override // com.bytedance.timon.foundation.interfaces.ILogger
    public final void LIZJ(long j, long j2, C1248120iTX c1248120iTX) {
        c1248120iTX.LIZ(GeckoXAdapter.INVALID_BUCKET_ID, "default log not support upload", false);
    }
}
