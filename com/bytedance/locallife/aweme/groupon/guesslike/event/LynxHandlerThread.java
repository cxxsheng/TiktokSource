package com.bytedance.locallife.aweme.groupon.guesslike.event;

import android.os.Handler;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS842S0100000_11;

/* loaded from: classes4.dex */
public final class LynxHandlerThread {
    public volatile boolean LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 289));

    public final Handler LIZ() {
        return (Handler) this.LIZIZ.getValue();
    }
}
