package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes6.dex */
public final class Concurrent_commonKt {
    public static final <T> T getValue(AtomicReference<T> atomicReference) {
        return atomicReference.get();
    }

    public static final <T> void setValue(AtomicReference<T> atomicReference, T t2) {
        atomicReference.set(t2);
    }
}
