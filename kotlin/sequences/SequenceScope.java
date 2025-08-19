package kotlin.sequences;

import java.util.Collection;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;

/* loaded from: classes54.dex */
public abstract class SequenceScope<T> {
    public abstract Object yield(T t2, Continuation<? super Unit> continuation);

    public abstract Object yieldAll(Iterator<? extends T> it, Continuation<? super Unit> continuation);

    public final Object yieldAll(Sequence<? extends T> sequence, Continuation<? super Unit> continuation) {
        Object objYieldAll = yieldAll(sequence.iterator(), continuation);
        if (objYieldAll == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objYieldAll;
        }
        return Unit.INSTANCE;
    }

    public final Object yieldAll(Iterable<? extends T> iterable, Continuation<? super Unit> continuation) {
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            return Unit.INSTANCE;
        }
        Object objYieldAll = yieldAll(iterable.iterator(), continuation);
        if (objYieldAll == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objYieldAll;
        }
        return Unit.INSTANCE;
    }
}
