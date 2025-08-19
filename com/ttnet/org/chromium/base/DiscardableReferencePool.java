package com.ttnet.org.chromium.base;

import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

/* loaded from: classes6.dex */
public class DiscardableReferencePool {
    public static final /* synthetic */ boolean $assertionsDisabled = false;
    public final Set<DiscardableReference<?>> mPool = Collections.newSetFromMap(new WeakHashMap());

    public static class DiscardableReference<T> {
        public static final /* synthetic */ boolean $assertionsDisabled = false;
        public T mPayload;

        public void discard() {
            this.mPayload = null;
        }

        public T get() {
            return this.mPayload;
        }

        public DiscardableReference(T t2) {
            this.mPayload = t2;
        }
    }

    public void drain() {
        Iterator<DiscardableReference<?>> it = this.mPool.iterator();
        while (it.hasNext()) {
            it.next().discard();
        }
        this.mPool.clear();
    }

    public <T> DiscardableReference<T> put(T t2) {
        DiscardableReference<T> discardableReference = new DiscardableReference<>(t2);
        this.mPool.add(discardableReference);
        return discardableReference;
    }

    public void remove(DiscardableReference<?> discardableReference) {
        if (!this.mPool.contains(discardableReference)) {
            return;
        }
        discardableReference.discard();
        this.mPool.remove(discardableReference);
    }
}
