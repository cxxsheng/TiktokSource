package io.github.alexzhirkevich.compottie;

import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "io.github.alexzhirkevich.compottie.MultiOwnerMutex", f = "MultiOwnerMutex.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3, 4, 4, 4, 4}, l = {MotionEventCompat.AXIS_GENERIC_8, 55, 24, 65, 65}, m = "withLock", n = {"this", "key", "action", "$this$withLock_u24default$iv", "this", "key", "action", "keyLock", "$this$withLock$iv", "this", "key", "keyLock", "$this$withLock$iv", "this", "key", "keyLock", "$this$withLock_u24default$iv", "this", "key", "keyLock", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$4", "L$0", "L$1", "L$2", "L$4"})
/* loaded from: classes6.dex */
public final class MultiOwnerMutex$withLock$1<T> extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ MultiOwnerMutex this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiOwnerMutex$withLock$1(MultiOwnerMutex multiOwnerMutex, Continuation<? super MultiOwnerMutex$withLock$1> continuation) {
        super(continuation);
        this.this$0 = multiOwnerMutex;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, null, this);
    }
}
