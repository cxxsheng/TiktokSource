package kotlin.sequences;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* loaded from: classes6.dex */
public final class SubSequence<T> implements Sequence<T>, DropTakeSequence<T> {
    public final int endIndex;
    public final Sequence<T> sequence;
    public final int startIndex;

    /* renamed from: kotlin.sequences.SubSequence$iterator$1, reason: invalid class name */
    public static final class AnonymousClass1 implements Iterator<T>, KMappedMarker {
        public final Iterator<T> iterator;
        public int position;
        public final /* synthetic */ SubSequence<T> this$0;

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public final Iterator<T> getIterator() {
            return this.iterator;
        }

        public final int getPosition() {
            return this.position;
        }

        private final void drop() {
            while (this.position < this.this$0.startIndex && this.iterator.hasNext()) {
                this.iterator.next();
                this.position++;
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            drop();
            if (this.position < this.this$0.endIndex && this.iterator.hasNext()) {
                return true;
            }
            return false;
        }

        @Override // java.util.Iterator
        public T next() {
            drop();
            int i = this.position;
            if (i < this.this$0.endIndex) {
                this.position = i + 1;
                return this.iterator.next();
            }
            throw new NoSuchElementException();
        }

        public final void setPosition(int i) {
            this.position = i;
        }

        public AnonymousClass1(SubSequence<T> subSequence) {
            this.this$0 = subSequence;
            this.iterator = subSequence.sequence.iterator();
        }
    }

    private final int getCount() {
        return this.endIndex - this.startIndex;
    }

    @Override // kotlin.sequences.Sequence
    public Iterator<T> iterator() {
        return new AnonymousClass1(this);
    }

    @Override // kotlin.sequences.DropTakeSequence
    public Sequence<T> drop(int i) {
        if (i >= getCount()) {
            return SequencesKt__SequencesKt.emptySequence();
        }
        return new SubSequence(this.sequence, this.startIndex + i, this.endIndex);
    }

    @Override // kotlin.sequences.DropTakeSequence
    public Sequence<T> take(int i) {
        if (i >= getCount()) {
            return this;
        }
        Sequence<T> sequence = this.sequence;
        int i2 = this.startIndex;
        return new SubSequence(sequence, i2, i + i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SubSequence(Sequence<? extends T> sequence, int i, int i2) {
        Intrinsics.checkNotNullParameter(sequence, "sequence");
        this.sequence = sequence;
        this.startIndex = i;
        this.endIndex = i2;
        if (i >= 0) {
            if (i2 >= 0) {
                if (i2 >= i) {
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("endIndex should be not less than startIndex, but was ");
                sb.append(i2);
                sb.append(" < ");
                sb.append(i);
                String strRelease = StringBuilderCache.release(sb);
                strRelease.toString();
                throw new IllegalArgumentException(strRelease);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("endIndex should be non-negative, but is ");
            sb2.append(i2);
            String strRelease2 = StringBuilderCache.release(sb2);
            strRelease2.toString();
            throw new IllegalArgumentException(strRelease2);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("startIndex should be non-negative, but is ");
        sb3.append(i);
        String strRelease3 = StringBuilderCache.release(sb3);
        strRelease3.toString();
        throw new IllegalArgumentException(strRelease3);
    }
}
