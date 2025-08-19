package com.oplus.ocs.base.task;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes46.dex */
public final class k implements Runnable {
    public CallbackRunnable _d_p;
    public j a;
    public Task b;

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.a() != null) {
            this.a.a().onSuccess(this.b.getResult());
        }
    }

    public k(j jVar, Task task) {
        this.a = jVar;
        this.b = task;
    }
}
