package com.oplus.ocs.base.task;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes46.dex */
public final class i implements Runnable {
    public CallbackRunnable _d_p;
    public h a;
    public Task b;

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.a() != null) {
            this.a.a().onFailure(this.b.getException());
        }
    }

    public i(h hVar, Task task) {
        this.a = hVar;
        this.b = task;
    }
}
