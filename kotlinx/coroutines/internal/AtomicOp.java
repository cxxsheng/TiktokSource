package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes6.dex */
public abstract class AtomicOp<T> extends OpDescriptor {
    public static final /* synthetic */ AtomicReferenceFieldUpdater _consensus$volatile$FU = AtomicReferenceFieldUpdater.newUpdater(AtomicOp.class, Object.class, "_consensus$volatile");
    public volatile /* synthetic */ Object _consensus$volatile = AtomicKt.NO_DECISION;

    public abstract void complete(T t2, Object obj);

    public abstract Object prepare(T t2);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.coroutines.internal.OpDescriptor
    public final Object perform(Object obj) {
        Object objDecide = _consensus$volatile$FU.get(this);
        if (objDecide == AtomicKt.NO_DECISION) {
            objDecide = decide(prepare(obj));
        }
        complete(obj, objDecide);
        return objDecide;
    }

    private final Object decide(Object obj) {
        Object obj2 = _consensus$volatile$FU.get(this);
        Object obj3 = AtomicKt.NO_DECISION;
        if (obj2 != obj3) {
            return obj2;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = _consensus$volatile$FU;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj3, obj)) {
            if (atomicReferenceFieldUpdater.get(this) != obj3) {
                return _consensus$volatile$FU.get(this);
            }
        }
        return obj;
    }
}
