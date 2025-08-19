package com.ss.android.ugc.bytex.pthread.base.convergence.core;

import java.util.Collection;

/* loaded from: classes21.dex */
public class FixLightLinkedBlockingQueue<E> extends LightLinkedBlockingQueue<E> {
    public FixLightLinkedBlockingQueue(int i, boolean z) {
        super(i, z);
    }

    public FixLightLinkedBlockingQueue(Collection<? extends E> collection) {
        super(collection);
    }

    public FixLightLinkedBlockingQueue(boolean z) {
        super(z);
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.core.LightLinkedBlockingQueue
    public boolean isNeedSignal() {
        return this.isSignalNotEmpty.compareAndSet(true, false);
    }
}
