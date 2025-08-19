package io.reactivex.internal.queue;

import X.InterfaceC1632270sT8;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes27.dex */
public final class MpscLinkedQueue<T> implements InterfaceC1632270sT8<T> {
    public final AtomicReference<LinkedQueueNode<T>> a;
    public final AtomicReference<LinkedQueueNode<T>> b;

    public static final class LinkedQueueNode<E> extends AtomicReference<LinkedQueueNode<E>> {
        public static final long serialVersionUID = 2404266111789071508L;
        public E value;

        public LinkedQueueNode() {
        }

        public E lpValue() {
            return this.value;
        }

        public LinkedQueueNode<E> lvNext() {
            return get();
        }

        public E getAndNullValue() {
            E eLpValue = lpValue();
            spValue(null);
            return eLpValue;
        }

        public void soNext(LinkedQueueNode<E> linkedQueueNode) {
            lazySet(linkedQueueNode);
        }

        public void spValue(E e) {
            this.value = e;
        }

        public LinkedQueueNode(E e) {
            spValue(e);
        }
    }

    @Override // X.InterfaceC1630070sPa
    public final void clear() {
        while (poll() != null && !isEmpty()) {
        }
    }

    public MpscLinkedQueue() {
        AtomicReference<LinkedQueueNode<T>> atomicReference = new AtomicReference<>();
        this.a = atomicReference;
        AtomicReference<LinkedQueueNode<T>> atomicReference2 = new AtomicReference<>();
        this.b = atomicReference2;
        LinkedQueueNode<T> linkedQueueNode = new LinkedQueueNode<>();
        atomicReference2.lazySet(linkedQueueNode);
        atomicReference.getAndSet(linkedQueueNode);
    }

    @Override // X.InterfaceC1630070sPa
    public final boolean isEmpty() {
        if (this.b.get() == this.a.get()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1632270sT8, X.InterfaceC1630070sPa
    public final T poll() {
        LinkedQueueNode<T> linkedQueueNodeLvNext;
        LinkedQueueNode<T> linkedQueueNode = this.b.get();
        LinkedQueueNode<T> linkedQueueNodeLvNext2 = linkedQueueNode.lvNext();
        if (linkedQueueNodeLvNext2 != null) {
            T andNullValue = linkedQueueNodeLvNext2.getAndNullValue();
            this.b.lazySet(linkedQueueNodeLvNext2);
            return andNullValue;
        }
        if (linkedQueueNode == this.a.get()) {
            return null;
        }
        do {
            linkedQueueNodeLvNext = linkedQueueNode.lvNext();
        } while (linkedQueueNodeLvNext == null);
        T andNullValue2 = linkedQueueNodeLvNext.getAndNullValue();
        this.b.lazySet(linkedQueueNodeLvNext);
        return andNullValue2;
    }

    @Override // X.InterfaceC1630070sPa
    public final boolean offer(T t2) {
        if (t2 != null) {
            LinkedQueueNode<T> linkedQueueNode = new LinkedQueueNode<>(t2);
            this.a.getAndSet(linkedQueueNode).soNext(linkedQueueNode);
            return true;
        }
        throw new NullPointerException("Null is not a valid element");
    }
}
