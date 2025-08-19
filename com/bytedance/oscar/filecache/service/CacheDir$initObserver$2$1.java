package com.bytedance.oscar.filecache.service;

import com.bytedance.oscar.filecache.strategy.TriggerType;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS945S0100000_8;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.oscar.filecache.service.CacheDir$initObserver$2$1", f = "CacheDir.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class CacheDir$initObserver$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public CoroutineScope p$;
    public final /* synthetic */ ALambdaS945S0100000_8 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CacheDir$initObserver$2$1(ALambdaS945S0100000_8 aLambdaS945S0100000_8, Continuation continuation) {
        super(2, continuation);
        this.this$0 = aLambdaS945S0100000_8;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CacheDir$initObserver$2$1 cacheDir$initObserver$2$1 = new CacheDir$initObserver$2$1(this.this$0, continuation);
        cacheDir$initObserver$2$1.p$ = (CoroutineScope) obj;
        return cacheDir$initObserver$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            ((CacheDir) this.this$0.l0).LIZ(TriggerType.OBSERVE);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
