package com.bytedance.unisus.uniservice;

import java.lang.ref.PhantomReference;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.TypeCastException;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes21.dex */
public final class ObjectReclaimObserver {
    public static final ObjectReclaimObserver INSTANCE = new ObjectReclaimObserver();
    public static final ReferenceQueue<Object> referenceQueue = new ReferenceQueue<>();
    public static final ConcurrentHashMap<PhantomReference<Object>, Runnable> referenceHolder = new ConcurrentHashMap<>();

    public final void inspectReclaimedReferences() {
        for (Reference<? extends Object> referencePoll = referenceQueue.poll(); referencePoll != null; referencePoll = referenceQueue.poll()) {
            referencePoll.clear();
            ConcurrentHashMap<PhantomReference<Object>, Runnable> concurrentHashMap = referenceHolder;
            if (concurrentHashMap != null) {
                Runnable runnable = (Runnable) TypeIntrinsics.asMutableMap(concurrentHashMap).remove(referencePoll);
                if (runnable != null) {
                    runnable.run();
                }
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.MutableMap<K, V>");
            }
        }
    }

    public final void observerReclaim(Object obj, Runnable runnable) {
        referenceHolder.put(new PhantomReference<>(obj, referenceQueue), runnable);
        inspectReclaimedReferences();
    }
}
