package kotlin.sequences;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* loaded from: classes6.dex */
public final class GeneratorSequence<T> implements Sequence<T> {
    public final Function0<T> getInitialValue;
    public final Function1<T, T> getNextValue;

    /* renamed from: kotlin.sequences.GeneratorSequence$iterator$1, reason: invalid class name */
    public static final class AnonymousClass1 implements Iterator<T>, KMappedMarker {
        public T nextItem;
        public int nextState = -2;
        public final /* synthetic */ GeneratorSequence<T> this$0;

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public final T getNextItem() {
            return this.nextItem;
        }

        public final int getNextState() {
            return this.nextState;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.nextState < 0) {
                calcNext();
            }
            if (this.nextState == 1) {
                return true;
            }
            return false;
        }

        @Override // java.util.Iterator
        public T next() {
            if (this.nextState < 0) {
                calcNext();
            }
            if (this.nextState != 0) {
                T t2 = this.nextItem;
                Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type T of kotlin.sequences.GeneratorSequence");
                this.nextState = -1;
                return t2;
            }
            throw new NoSuchElementException();
        }

        private final void calcNext() {
            T tInvoke;
            int i;
            if (this.nextState == -2) {
                tInvoke = this.this$0.getInitialValue.invoke();
            } else {
                Function1<T, T> function1 = this.this$0.getNextValue;
                T t2 = this.nextItem;
                Intrinsics.checkNotNull(t2);
                tInvoke = function1.invoke(t2);
            }
            this.nextItem = tInvoke;
            if (tInvoke == null) {
                i = 0;
            } else {
                i = 1;
            }
            this.nextState = i;
        }

        public final void setNextItem(T t2) {
            this.nextItem = t2;
        }

        public final void setNextState(int i) {
            this.nextState = i;
        }

        public AnonymousClass1(GeneratorSequence<T> generatorSequence) {
            this.this$0 = generatorSequence;
        }
    }

    @Override // kotlin.sequences.Sequence
    public Iterator<T> iterator() {
        return new AnonymousClass1(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GeneratorSequence(Function0<? extends T> getInitialValue, Function1<? super T, ? extends T> getNextValue) {
        Intrinsics.checkNotNullParameter(getInitialValue, "getInitialValue");
        Intrinsics.checkNotNullParameter(getNextValue, "getNextValue");
        this.getInitialValue = getInitialValue;
        this.getNextValue = getNextValue;
    }
}
