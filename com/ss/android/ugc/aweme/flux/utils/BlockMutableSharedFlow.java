package com.ss.android.ugc.aweme.flux.utils;

import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* loaded from: classes2.dex */
public final class BlockMutableSharedFlow<T> {
    public final List<Function3<T, T, Continuation<? super Unit>, Object>> LIZ = new ArrayList();
    public final Mutex LIZIZ = MutexKt.Mutex$default(false, 1, null);
    public volatile T LIZJ;

    public final Object LIZIZ(Continuation<? super T> continuation) {
        return TimeoutKt.withTimeout(1000L, new BlockMutableSharedFlow$getState$2(this, null), continuation);
    }

    public BlockMutableSharedFlow(T t2) {
        this.LIZJ = t2;
    }

    public final Object LIZ(Function2<? super T, ? super Continuation<? super T>, ? extends Object> function2, Continuation<? super Unit> continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new BlockMutableSharedFlow$emit$2(this, function2, null), continuation);
        if (objCoroutineScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objCoroutineScope;
        }
        return Unit.INSTANCE;
    }
}
