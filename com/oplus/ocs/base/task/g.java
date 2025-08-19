package com.oplus.ocs.base.task;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes46.dex */
public final class g implements Runnable {
    public CallbackRunnable _d_p;
    public f a;
    public Task b;

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.a.a) {
            if (this.a.a() != null) {
                this.a.a().onComplete(this.b);
            }
        }
    }

    public g(f fVar, Task task) {
        this.a = fVar;
        this.b = task;
    }
}
