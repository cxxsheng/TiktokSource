package com.oplus.ocs.base.task;

import java.util.concurrent.Executor;

/* loaded from: classes46.dex */
public final class d<TResult> implements b<TResult> {
    public Executor a;
    public final Object b = new Object();
    public volatile OnCanceledListener c;

    public final OnCanceledListener a() {
        OnCanceledListener onCanceledListener;
        synchronized (this.b) {
            onCanceledListener = this.c;
        }
        return onCanceledListener;
    }

    @Override // com.oplus.ocs.base.task.b
    public final void a(Task task) {
        com.oplus.ocs.base.utils.d.a(task, "Task is not null");
        if (task.isCanceled()) {
            synchronized (this.b) {
                if (this.c == null) {
                    return;
                }
                this.a.execute(new e(this));
            }
        }
    }

    public d(Executor executor, OnCanceledListener onCanceledListener) {
        com.oplus.ocs.base.utils.d.a(executor, "Executor is not null");
        com.oplus.ocs.base.utils.d.a(onCanceledListener, "OnCanceledListener is not null");
        this.a = executor;
        this.c = onCanceledListener;
    }
}
