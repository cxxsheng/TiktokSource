package kotlinx.coroutines.internal;

import java.lang.Comparable;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.internal.ThreadSafeHeapNode;

/* loaded from: classes6.dex */
public class ThreadSafeHeap<T extends ThreadSafeHeapNode & Comparable<? super T>> {
    public static final /* synthetic */ AtomicIntegerFieldUpdater _size$volatile$FU = AtomicIntegerFieldUpdater.newUpdater(ThreadSafeHeap.class, "_size$volatile");
    public volatile /* synthetic */ int _size$volatile;
    public T[] a;

    public final T firstImpl() {
        T[] tArr = this.a;
        if (tArr != null) {
            return tArr[0];
        }
        return null;
    }

    public final int getSize() {
        return _size$volatile$FU.get(this);
    }

    public final boolean isEmpty() {
        if (getSize() == 0) {
            return true;
        }
        return false;
    }

    public final T peek() {
        T t2;
        synchronized (this) {
            t2 = (T) firstImpl();
        }
        return t2;
    }

    public final T removeFirstOrNull() {
        T t2;
        synchronized (this) {
            if (getSize() > 0) {
                t2 = (T) removeAtImpl(0);
            } else {
                t2 = null;
            }
        }
        return t2;
    }

    private final T[] realloc() {
        T[] tArr = this.a;
        if (tArr == null) {
            T[] tArr2 = (T[]) new ThreadSafeHeapNode[4];
            this.a = tArr2;
            return tArr2;
        }
        if (getSize() < tArr.length) {
            return tArr;
        }
        Object[] objArrCopyOf = Arrays.copyOf(tArr, getSize() * 2);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
        T[] tArr3 = (T[]) ((ThreadSafeHeapNode[]) objArrCopyOf);
        this.a = tArr3;
        return tArr3;
    }

    private final void setSize(int i) {
        _size$volatile$FU.set(this, i);
    }

    public final void addImpl(T t2) {
        t2.setHeap(this);
        ThreadSafeHeapNode[] threadSafeHeapNodeArrRealloc = realloc();
        int size = getSize();
        setSize(size + 1);
        threadSafeHeapNodeArrRealloc[size] = t2;
        t2.setIndex(size);
        siftUpFrom(size);
    }

    public final boolean remove(T t2) {
        boolean z;
        synchronized (this) {
            if (t2.getHeap() == null) {
                z = false;
            } else {
                removeAtImpl(t2.getIndex());
                z = true;
            }
        }
        return z;
    }

    private final void siftUpFrom(int i) {
        while (i > 0) {
            T[] tArr = this.a;
            Intrinsics.checkNotNull(tArr);
            int i2 = (i - 1) / 2;
            T t2 = tArr[i2];
            Intrinsics.checkNotNull(t2);
            T t3 = tArr[i];
            Intrinsics.checkNotNull(t3);
            if (((Comparable) t2).compareTo(t3) <= 0) {
                return;
            }
            swap(i, i2);
            i = i2;
        }
    }

    private final void siftDownFrom(int i) {
        while (true) {
            int i2 = (i * 2) + 1;
            if (i2 >= getSize()) {
                return;
            }
            T[] tArr = this.a;
            Intrinsics.checkNotNull(tArr);
            int i3 = i2 + 1;
            if (i3 < getSize()) {
                T t2 = tArr[i3];
                Intrinsics.checkNotNull(t2);
                T t3 = tArr[i2];
                Intrinsics.checkNotNull(t3);
                if (((Comparable) t2).compareTo(t3) < 0) {
                    i2 = i3;
                }
            }
            T t4 = tArr[i];
            Intrinsics.checkNotNull(t4);
            T t5 = tArr[i2];
            Intrinsics.checkNotNull(t5);
            if (((Comparable) t4).compareTo(t5) <= 0) {
                return;
            }
            swap(i, i2);
            i = i2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final T removeAtImpl(int r6) {
        /*
            r5 = this;
            T extends kotlinx.coroutines.internal.ThreadSafeHeapNode & java.lang.Comparable<? super T>[] r4 = r5.a
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            int r0 = r5.getSize()
            r3 = -1
            int r0 = r0 + (-1)
            r5.setSize(r0)
            int r0 = r5.getSize()
            if (r6 >= r0) goto L3a
            int r0 = r5.getSize()
            r5.swap(r6, r0)
            int r0 = r6 + (-1)
            int r2 = r0 / 2
            if (r6 <= 0) goto L51
            r1 = r4[r6]
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            java.lang.Comparable r1 = (java.lang.Comparable) r1
            r0 = r4[r2]
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r0 = r1.compareTo(r0)
            if (r0 >= 0) goto L51
            r5.swap(r6, r2)
            r5.siftUpFrom(r2)
        L3a:
            int r0 = r5.getSize()
            r2 = r4[r0]
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            r1 = 0
            r2.setHeap(r1)
            r2.setIndex(r3)
            int r0 = r5.getSize()
            r4[r0] = r1
            return r2
        L51:
            r5.siftDownFrom(r6)
            goto L3a
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.internal.ThreadSafeHeap.removeAtImpl(int):kotlinx.coroutines.internal.ThreadSafeHeapNode");
    }

    private final void swap(int i, int i2) {
        T[] tArr = this.a;
        Intrinsics.checkNotNull(tArr);
        T t2 = tArr[i2];
        Intrinsics.checkNotNull(t2);
        T t3 = tArr[i];
        Intrinsics.checkNotNull(t3);
        tArr[i] = t2;
        tArr[i2] = t3;
        t2.setIndex(i);
        t3.setIndex(i2);
    }
}
