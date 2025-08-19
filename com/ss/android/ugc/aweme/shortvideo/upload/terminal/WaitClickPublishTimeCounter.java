package com.ss.android.ugc.aweme.shortvideo.upload.terminal;

import X.C0GHI;
import X.C1G59;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.common.base.Stopwatch;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class WaitClickPublishTimeCounter {
    public boolean LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(457));

    public final Stopwatch LIZ() {
        Object value = this.LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Stopwatch) value;
    }

    public final synchronized void LIZIZ() {
        this.LIZ = true;
        if (LIZ().isRunning()) {
            LIZ().stop();
        }
    }

    public final synchronized void LIZJ() {
        if (!this.LIZ) {
            if (LIZ().isRunning()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("WaitClickPublishTimeCounter: ");
                sb.append("repeat start uploadDataFinish");
                C1G59.LJI(C0GHI.LIZIZ, StringBuilderCache.release(sb));
                return;
            }
            LIZ().start();
        }
    }
}
