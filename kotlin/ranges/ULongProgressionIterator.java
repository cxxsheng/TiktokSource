package kotlin.ranges;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.ULong;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.markers.KMappedMarker;

/* loaded from: classes17.dex */
public final class ULongProgressionIterator implements Iterator<ULong>, KMappedMarker {
    public final long finalElement;
    public boolean hasNext;
    public long next;
    public final long step;

    public /* synthetic */ ULongProgressionIterator(long j, long j2, long j3, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, j2, j3);
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.hasNext;
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ ULong next() {
        return ULong.m2034boximpl(m3251nextsVKNKU());
    }

    /* renamed from: next-s-VKNKU, reason: not valid java name */
    public long m3251nextsVKNKU() {
        long j = this.next;
        if (j == this.finalElement) {
            if (this.hasNext) {
                this.hasNext = false;
                return j;
            }
            throw new NoSuchElementException();
        }
        long j2 = this.step + j;
        ULong.m2040constructorimpl(j2);
        this.next = j2;
        return j;
    }

    public ULongProgressionIterator(long j, long j2, long j3) {
        this.finalElement = j2;
        boolean z = true;
        long j4 = j ^ Long.MIN_VALUE;
        long j5 = Long.MIN_VALUE ^ j2;
        if (j3 <= 0 ? Long.compare(j4, j5) < 0 : Long.compare(j4, j5) > 0) {
            z = false;
        }
        this.hasNext = z;
        ULong.m2040constructorimpl(j3);
        this.step = j3;
        this.next = this.hasNext ? j : j2;
    }
}
