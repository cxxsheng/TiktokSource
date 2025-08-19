package com.ss.android.ugc.aweme.shortvideo.upload;

import X.C0GHI;
import X.C1G59;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.common.base.Stopwatch;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class UploadWaitTimeCounter {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(456));

    public final Stopwatch LIZ() {
        Object value = this.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Stopwatch) value;
    }

    public final void LIZIZ() {
        if (LIZ().isRunning()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("UploadWaitTimeCounter upload sdk call error: ");
            sb.append("repeat start");
            C1G59.LJI(C0GHI.LIZIZ, StringBuilderCache.release(sb));
            return;
        }
        LIZ().start();
    }

    public final void LIZJ() {
        if (!LIZ().isRunning()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("UploadWaitTimeCounter upload sdk call error: ");
            sb.append("repeat stop");
            C1G59.LJI(C0GHI.LIZIZ, StringBuilderCache.release(sb));
            return;
        }
        LIZ().stop();
    }
}
