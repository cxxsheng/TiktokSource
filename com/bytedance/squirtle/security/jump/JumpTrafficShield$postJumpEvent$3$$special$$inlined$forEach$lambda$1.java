package com.bytedance.squirtle.security.jump;

import X.C1236350iAY;
import X.C1236380iAb;
import X.InterfaceC1236470iAk;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.CountDownLatch;
import kotlin.jvm.internal.ALambdaS552S0200000_27;
import kotlin.jvm.internal.ALambdaS858S0100000_27;

/* loaded from: classes21.dex */
public final class JumpTrafficShield$postJumpEvent$3$$special$$inlined$forEach$lambda$1 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ InterfaceC1236470iAk a;
    public final /* synthetic */ ALambdaS552S0200000_27 b;
    public final /* synthetic */ CountDownLatch c;

    public JumpTrafficShield$postJumpEvent$3$$special$$inlined$forEach$lambda$1(InterfaceC1236470iAk interfaceC1236470iAk, ALambdaS552S0200000_27 aLambdaS552S0200000_27, CountDownLatch countDownLatch) {
        this.a = interfaceC1236470iAk;
        this.b = aLambdaS552S0200000_27;
        this.c = countDownLatch;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("engine_");
        sb.append(this.a.getType());
        sb.append("_valid_check");
        C1236350iAY.LIZIZ(StringBuilderCache.release(sb), (C1236380iAb) this.b.l0, new ALambdaS858S0100000_27(this, 54));
        this.c.countDown();
    }
}
