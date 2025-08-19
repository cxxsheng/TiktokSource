package com.bytedance.caijing.sdk.infra.base.impl.container.annie_container.extension;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class OneTimeRunnable implements Runnable {
    public CallbackRunnable _d_p;
    public final Runnable a;
    public final AtomicBoolean b;

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this) {
            if (!this.b.getAndSet(true)) {
                this.a.run();
            }
        }
    }

    public OneTimeRunnable(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        this.a = runnable;
        this.b = new AtomicBoolean(false);
    }
}
