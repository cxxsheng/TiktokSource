package com.ss.android.ugc.aweme.utils;

import X.InterfaceC1115180f17;
import com.ss.android.ugc.aweme.experiment.StoryOptimizeSwitch;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class AVEditOptUtil$Companion$avEditOptimizer$2$1 implements InterfaceC1115180f17 {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(727));

    @Override // X.InterfaceC1115180f17
    public final void LIZ(List callbacks) {
        Intrinsics.checkNotNullParameter(callbacks, "callbacks");
        StoryOptimizeSwitch.LIZIZ();
    }

    @Override // X.InterfaceC1115180f17
    public final void LIZIZ(List callbacks) {
        Intrinsics.checkNotNullParameter(callbacks, "callbacks");
        StoryOptimizeSwitch.LIZIZ();
    }

    @Override // X.InterfaceC1115180f17
    public final void LIZJ(List callbacks) {
        Intrinsics.checkNotNullParameter(callbacks, "callbacks");
        StoryOptimizeSwitch.LIZIZ();
    }

    public final void LIZLLL(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        ((ExecutorService) this.LIZ.getValue()).submit(runnable);
    }

    public final void LJ(final Function0<Unit> function) {
        Intrinsics.checkNotNullParameter(function, "function");
        if (((Boolean) StoryOptimizeSwitch.LIZJ.getValue()).booleanValue()) {
            ((ExecutorService) this.LIZ.getValue()).submit(new Runnable() { // from class: X.0JbY
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    function.invoke();
                }
            });
        } else {
            function.invoke();
        }
    }
}
