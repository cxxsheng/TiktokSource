package com.google.common.collect;

import X.AnonymousClass1869;
import X.C212725186m;
import com.google.common.base.Preconditions;
import java.util.NoSuchElementException;

/* loaded from: classes39.dex */
public abstract class AbstractIterator<T> extends AnonymousClass1869<T> {
    public State a = State.NOT_READY;
    public T b;

    public enum State {
        READY,
        NOT_READY,
        DONE,
        FAILED
    }

    public abstract T LIZ();

    @Override // java.util.Iterator
    public final T next() {
        if (hasNext()) {
            this.a = State.NOT_READY;
            T t2 = this.b;
            this.b = null;
            return t2;
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        boolean z;
        State state = this.a;
        State state2 = State.FAILED;
        if (state != state2) {
            z = true;
        } else {
            z = false;
        }
        Preconditions.checkState(z);
        int i = C212725186m.LIZ[this.a.ordinal()];
        if (i == 1) {
            return false;
        }
        if (i == 2) {
            return true;
        }
        this.a = state2;
        this.b = LIZ();
        if (this.a == State.DONE) {
            return false;
        }
        this.a = State.READY;
        return true;
    }
}
