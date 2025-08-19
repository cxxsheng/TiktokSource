package com.ss.android.ugc.gamora.editor.next.task;

import X.ExecutorC703230RbS;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class NextStepSchedules {
    public static final ExecutorC703230RbS LIZ;
    public static final Lazy LIZIZ;
    public static final Lazy LIZJ;

    public static ExecutorService LIZ() {
        Object value = LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ExecutorService) value;
    }

    static {
        ExecutorC703230RbS INSTANCE = ExecutorC703230RbS.b;
        Intrinsics.checkNotNullExpressionValue(INSTANCE, "INSTANCE");
        LIZ = INSTANCE;
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(830));
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(831));
    }

    public static void LIZIZ(final Function0 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (ThreadMethodProxy.currentThread() == ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            block.invoke();
        } else {
            LIZ.execute(new Runnable(block) { // from class: X.0RbR
                public CallbackRunnable _d_p;
                public final /* synthetic */ Function0 a;

                {
                    Intrinsics.checkNotNullParameter(block, "function");
                    this.a = block;
                }

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.a.invoke();
                }
            });
        }
    }
}
