package com.oplus.ocs.base.task;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.Executor;

/* loaded from: classes46.dex */
public final class n implements Runnable {
    public CallbackRunnable _d_p;
    public m a;
    public Task b;

    @Override // java.lang.Runnable
    public final void run() {
        try {
            Task taskThen = this.a.a.then(this.b.getResult());
            if (taskThen == null) {
                this.a.onFailure(new NullPointerException("Continuation returned null"));
                return;
            }
            Executor executor = TaskExecutors.CURRENT_THREAD;
            taskThen.addOnSuccessListener(executor, this.a);
            taskThen.addOnFailureListener(executor, this.a);
            taskThen.addOnCanceledListener(executor, this.a);
        } catch (RuntimeException e) {
            if (e.getCause() instanceof Exception) {
                this.a.onFailure((Exception) e.getCause());
            } else {
                this.a.onFailure(e);
            }
        } catch (Exception e2) {
            this.a.onFailure(e2);
        }
    }

    public n(m mVar, Task task) {
        this.a = mVar;
        this.b = task;
    }
}
