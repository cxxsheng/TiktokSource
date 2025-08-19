package io.reactivex.internal.queue;

import X.InterfaceC1632270sT8;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* loaded from: classes27.dex */
public final class SpscArrayQueue<E> extends AtomicReferenceArray<E> implements InterfaceC1632270sT8<E> {
    public static final Integer MAX_LOOK_AHEAD_STEP = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096);
    public static final long serialVersionUID = -1296597691183856449L;
    public final AtomicLong consumerIndex;
    public final int lookAheadStep;
    public final int mask;
    public final AtomicLong producerIndex;
    public long producerLookAhead;

    public int calcElementOffset(long j, int i) {
        return ((int) j) & i;
    }

    @Override // X.InterfaceC1630070sPa
    public void clear() {
        while (true) {
            if (poll() == null && isEmpty()) {
                return;
            }
        }
    }

    @Override // X.InterfaceC1630070sPa
    public boolean isEmpty() {
        if (this.producerIndex.get() == this.consumerIndex.get()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1632270sT8, X.InterfaceC1630070sPa
    public E poll() {
        long j = this.consumerIndex.get();
        int iCalcElementOffset = calcElementOffset(j);
        E eLvElement = lvElement(iCalcElementOffset);
        if (eLvElement == null) {
            return null;
        }
        soConsumerIndex(j + 1);
        soElement(iCalcElementOffset, null);
        return eLvElement;
    }

    public int calcElementOffset(long j) {
        return ((int) j) & this.mask;
    }

    public E lvElement(int i) {
        return get(i);
    }

    public void soConsumerIndex(long j) {
        this.consumerIndex.lazySet(j);
    }

    public void soProducerIndex(long j) {
        this.producerIndex.lazySet(j);
    }

    public SpscArrayQueue(int i) {
        super(1 << (32 - Integer.numberOfLeadingZeros(i - 1)));
        this.mask = length() - 1;
        this.producerIndex = new AtomicLong();
        this.consumerIndex = new AtomicLong();
        this.lookAheadStep = Math.min(i / 4, MAX_LOOK_AHEAD_STEP.intValue());
    }

    @Override // X.InterfaceC1630070sPa
    public boolean offer(E e) {
        if (e != null) {
            int i = this.mask;
            long j = this.producerIndex.get();
            int iCalcElementOffset = calcElementOffset(j, i);
            if (j >= this.producerLookAhead) {
                long j2 = this.lookAheadStep + j;
                if (lvElement(calcElementOffset(j2, i)) == null) {
                    this.producerLookAhead = j2;
                } else if (lvElement(iCalcElementOffset) != null) {
                    return false;
                }
            }
            soElement(iCalcElementOffset, e);
            soProducerIndex(j + 1);
            return true;
        }
        throw new NullPointerException("Null is not a valid element");
    }

    public void soElement(int i, E e) {
        lazySet(i, e);
    }

    public boolean offer(E e, E e2) {
        if (offer(e) && offer(e2)) {
            return true;
        }
        return false;
    }
}
