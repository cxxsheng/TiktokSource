package com.ss.aweme.paas;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class CallScope<T> {
    public final CallResult<T> LIZ = new CallResult<>();
    public boolean LIZIZ;

    public final CallResult<T> getCallResult() {
        return this.LIZ;
    }

    public final boolean getHasMatched() {
        return this.LIZIZ;
    }

    public final void setHasMatched(boolean z) {
        this.LIZIZ = z;
    }

    public final CallResult<T> onDefault(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        if (!getHasMatched()) {
            runnable.run();
        }
        return getCallResult();
    }

    public final CallResult<T> onDefault(Function0<? extends T> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (!getHasMatched()) {
            getCallResult().value = block.invoke();
        }
        return getCallResult();
    }

    public final void on(int i, Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (i == 1) {
            runnable.run();
            setHasMatched(true);
        }
    }

    public final void on(int i, Function0<? extends T> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (i == 1) {
            getCallResult().value = block.invoke();
            setHasMatched(true);
        }
    }
}
