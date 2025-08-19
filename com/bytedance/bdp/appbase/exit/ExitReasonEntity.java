package com.bytedance.bdp.appbase.exit;

import android.os.SystemClock;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class ExitReasonEntity {
    public final ExitReason LIZ;
    public final String LIZIZ;
    public final long LIZJ;

    public final ExitReason getExitReason() {
        return this.LIZ;
    }

    public final String getSubExitReason() {
        return this.LIZIZ;
    }

    public ExitReasonEntity(ExitReason exitReason, String str) {
        Intrinsics.checkNotNullParameter(exitReason, "exitReason");
        this.LIZ = exitReason;
        this.LIZIZ = str;
        this.LIZJ = SystemClock.elapsedRealtime();
    }
}
