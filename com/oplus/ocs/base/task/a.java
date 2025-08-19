package com.oplus.ocs.base.task;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.Callable;

/* loaded from: classes46.dex */
public final class a implements Runnable {
    public CallbackRunnable _d_p;
    public Callable a;
    public TaskImpl b;

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.b.setResult(this.a.call());
        } catch (Exception e) {
            this.b.setException(e);
        }
    }

    public a(TaskImpl taskImpl, Callable callable) {
        this.b = taskImpl;
        this.a = callable;
    }
}
