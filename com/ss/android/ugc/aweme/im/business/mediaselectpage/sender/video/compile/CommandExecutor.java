package com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.video.compile;

import X.C14U0;
import com.ss.android.ugc.aweme.im.thread.ImHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class CommandExecutor {
    public final Lazy LIZ;
    public final Lazy LIZIZ;

    public CommandExecutor() {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(357));
        this.LIZ = lazy;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 174));
        ThreadMethodProxy.start((Thread) lazy.getValue());
    }

    public final void LIZ(final C14U0 command) throws InterruptedException {
        Intrinsics.checkNotNullParameter(command, "command");
        if (ThreadMethodProxy.isAlive((Thread) this.LIZ.getValue())) {
            ((ImHandler) this.LIZIZ.getValue()).post(new Runnable() { // from class: X.14Tz
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    command.execute();
                }
            });
            return;
        }
        throw new InterruptedException("CommandExecutor has quit");
    }
}
