package com.ss.android.ugc.aweme.pizza_impl;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.pizza_impl.PizzaServiceImpl$clearDbExpiredData$1", f = "PizzaServiceImpl.kt", i = {0}, l = {181}, m = "invokeSuspend", n = {"$this$forEach$iv"}, s = {"L$0"})
/* loaded from: classes30.dex */
public final class PizzaServiceImpl$clearDbExpiredData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int I$0;
    public int I$1;
    public Object L$0;
    public int label;

    public PizzaServiceImpl$clearDbExpiredData$1(Continuation<? super PizzaServiceImpl$clearDbExpiredData$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PizzaServiceImpl$clearDbExpiredData$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00db A[Catch: all -> 0x00f7, TryCatch #0 {all -> 0x00f7, blocks: (B:6:0x0017, B:38:0x00d7, B:19:0x004e, B:40:0x00db, B:10:0x0027, B:13:0x0035, B:14:0x0039, B:16:0x0043, B:18:0x004b, B:20:0x0055, B:24:0x006e, B:28:0x007f, B:32:0x008f, B:34:0x00c5, B:36:0x00cd, B:37:0x00d0), top: B:50:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0110  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00f4 -> B:38:0x00d7). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instructions count: 301
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pizza_impl.PizzaServiceImpl$clearDbExpiredData$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
