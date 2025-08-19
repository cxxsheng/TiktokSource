package com.ss.android.ugc.bytex.pthread.base.convergence.hook;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class DirectThreadWrapper extends ThreadProxyWrapper {
    public final int priorityAffinity;
    public final IThreadProxy threadProxy;

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.hook.IThreadProxyProvider
    public IThreadProxy getProxy() {
        if (isEnable()) {
            return this.threadProxy;
        }
        return null;
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadProxyWrapper, com.ss.android.ugc.bytex.pthread.base.convergence.scheduler.PriorityProvider
    public int priorityAffinity() {
        return this.priorityAffinity;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public DirectThreadWrapper(Thread thread, int i, int i2) {
        String name = thread.getName();
        Intrinsics.checkExpressionValueIsNotNull(name, "delegate.name");
        super(null, thread, name);
        this.priorityAffinity = i2;
        setEnable(1);
        if (getPriority() != thread.getPriority()) {
            setPriority(thread.getPriority());
        }
        this.threadProxy = new ThreadProxy(this, false, i);
    }
}
