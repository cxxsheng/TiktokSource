package kotlin.collections;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import java.util.Iterator;
import java.util.RandomAccess;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes30.dex */
public final class RingBuffer<T> extends AbstractList<T> implements RandomAccess {
    public final Object[] buffer;
    public final int capacity;
    public int size;
    public int startIndex;

    @Override // kotlin.collections.AbstractList, kotlin.collections.AbstractCollection
    public int getSize() {
        return this.size;
    }

    @Override // kotlin.collections.AbstractList, kotlin.collections.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<T> iterator() {
        return new AbstractIterator<T>(this) { // from class: kotlin.collections.RingBuffer.iterator.1
            public int count;
            public int index;
            public final /* synthetic */ RingBuffer<T> this$0;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.collections.AbstractIterator
            public void computeNext() {
                if (this.count == 0) {
                    done();
                    return;
                }
                setNext(this.this$0.buffer[this.index]);
                this.index = (this.index + 1) % this.this$0.capacity;
                this.count--;
            }

            {
                this.this$0 = this;
                this.count = this.size();
                this.index = this.startIndex;
            }
        };
    }

    public final boolean isFull() {
        if (size() == this.capacity) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.collections.AbstractCollection, java.util.Collection
    public Object[] toArray() {
        return toArray(new Object[size()]);
    }

    public RingBuffer(int i) {
        this(new Object[i], 0);
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public T get(int i) {
        AbstractList.Companion.checkElementIndex$kotlin_stdlib(i, size());
        return (T) this.buffer[(this.startIndex + i) % this.capacity];
    }

    @Override // java.util.Collection, java.util.List
    public final void add(T t2) {
        if (!isFull()) {
            this.buffer[(this.startIndex + size()) % this.capacity] = t2;
            this.size = size() + 1;
            return;
        }
        throw new IllegalStateException("ring buffer is full");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final RingBuffer<T> expanded(int i) {
        Object[] array;
        int i2 = this.capacity;
        int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(i2 + (i2 >> 1) + 1, i);
        if (this.startIndex == 0) {
            array = Arrays.copyOf(this.buffer, iCoerceAtMost);
            Intrinsics.checkNotNullExpressionValue(array, "copyOf(...)");
        } else {
            array = toArray(new Object[iCoerceAtMost]);
        }
        return new RingBuffer<>(array, size());
    }

    public final void removeFirst(int i) {
        if (i >= 0) {
            if (i <= size()) {
                if (i > 0) {
                    int i2 = this.startIndex;
                    int i3 = this.capacity;
                    int i4 = (i2 + i) % i3;
                    if (i2 > i4) {
                        ArraysKt___ArraysJvmKt.fill(this.buffer, (Object) null, i2, i3);
                        ArraysKt___ArraysJvmKt.fill(this.buffer, (Object) null, 0, i4);
                    } else {
                        ArraysKt___ArraysJvmKt.fill(this.buffer, (Object) null, i2, i4);
                    }
                    this.startIndex = i4;
                    this.size = size() - i;
                    return;
                }
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("n shouldn't be greater than the buffer size: n = ");
            sb.append(i);
            sb.append(", size = ");
            sb.append(size());
            String strRelease = StringBuilderCache.release(sb);
            strRelease.toString();
            throw new IllegalArgumentException(strRelease);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("n shouldn't be negative but it is ");
        sb2.append(i);
        String strRelease2 = StringBuilderCache.release(sb2);
        strRelease2.toString();
        throw new IllegalArgumentException(strRelease2);
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection
    public <T> T[] toArray(T[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        if (array.length < size()) {
            array = (T[]) Arrays.copyOf(array, size());
            Intrinsics.checkNotNullExpressionValue(array, "copyOf(...)");
        }
        int size = size();
        int i = 0;
        int i2 = 0;
        for (int i3 = this.startIndex; i2 < size && i3 < this.capacity; i3++) {
            array[i2] = this.buffer[i3];
            i2++;
        }
        while (i2 < size) {
            array[i2] = this.buffer[i];
            i2++;
            i++;
        }
        CollectionsKt.terminateCollectionToArray(size, array);
        return array;
    }

    private final int forward(int i, int i2) {
        return (i + i2) % this.capacity;
    }

    public RingBuffer(Object[] buffer, int i) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        this.buffer = buffer;
        if (i >= 0) {
            if (i <= buffer.length) {
                this.capacity = buffer.length;
                this.size = i;
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ring buffer filled size: ");
            sb.append(i);
            sb.append(" cannot be larger than the buffer size: ");
            sb.append(buffer.length);
            String strRelease = StringBuilderCache.release(sb);
            strRelease.toString();
            throw new IllegalArgumentException(strRelease);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("ring buffer filled size should not be negative but it is ");
        sb2.append(i);
        String strRelease2 = StringBuilderCache.release(sb2);
        strRelease2.toString();
        throw new IllegalArgumentException(strRelease2);
    }
}
