package com.oplus.ocs.base.task;

/* loaded from: classes46.dex */
public class TaskCompletionSource<TResult> {
    public TaskImpl<TResult> a = new TaskImpl<>();

    public Task<TResult> getTask() {
        return this.a;
    }

    public void setResult(TResult tresult) {
        this.a.setResult(tresult);
    }

    public boolean trySetResult(TResult tresult) {
        return this.a.trySetResult(tresult);
    }

    public void setException(Exception exc) {
        com.oplus.ocs.base.utils.d.a(exc);
        this.a.setException(exc);
    }

    public boolean trySetException(Exception exc) {
        com.oplus.ocs.base.utils.d.a(exc);
        return this.a.trySetException(exc);
    }
}
