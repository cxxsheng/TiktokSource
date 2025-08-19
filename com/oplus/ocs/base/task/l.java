package com.oplus.ocs.base.task;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes46.dex */
public final class l implements Runnable {
    public CallbackRunnable _d_p;
    public Task a;
    public c b;

    @Override // java.lang.Runnable
    public final void run() {
        Object objThen;
        if (this.a.isCanceled()) {
            this.b.b.tryCancel();
            return;
        }
        try {
            objThen = this.b.a.then(this.a);
        } catch (RuntimeException e) {
            if (e.getCause() instanceof Exception) {
                this.b.b.setException((Exception) e.getCause());
            } else {
                this.b.b.setException(e);
            }
            objThen = null;
            this.b.b.setResult(objThen);
        } catch (Exception e2) {
            this.b.b.setException(e2);
            objThen = null;
            this.b.b.setResult(objThen);
        }
        this.b.b.setResult(objThen);
    }

    public l(c cVar, Task task) {
        this.b = cVar;
        this.a = task;
    }
}
