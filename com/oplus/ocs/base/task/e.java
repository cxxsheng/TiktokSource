package com.oplus.ocs.base.task;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes46.dex */
public final class e implements Runnable {
    public CallbackRunnable _d_p;
    public d a;

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.a() != null) {
            this.a.a().onCanceled();
        }
    }

    public e(d dVar) {
        this.a = dVar;
    }
}
