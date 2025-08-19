package com.ss.android.ugc.aweme.discover.commodity.kiwifruit.viewmodel;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.discover.commodity.kiwifruit.viewmodel.KiwiBehaviorStateHandlerImpl$closeKiwiMode$1", f = "KiwiBehaviorStateHandler.kt", i = {}, l = {52, 53}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class KiwiBehaviorStateHandlerImpl$closeKiwiMode$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ KiwiBehaviorStateHandlerImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KiwiBehaviorStateHandlerImpl$closeKiwiMode$1(KiwiBehaviorStateHandlerImpl kiwiBehaviorStateHandlerImpl, Continuation<? super KiwiBehaviorStateHandlerImpl$closeKiwiMode$1> continuation) {
        super(2, continuation);
        this.this$0 = kiwiBehaviorStateHandlerImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new KiwiBehaviorStateHandlerImpl$closeKiwiMode$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            MutableStateFlow<Integer> mutableStateFlow = this.this$0.LIZJ;
            Integer numBoxInt = Boxing.boxInt(0);
            this.label = 1;
            if (mutableStateFlow.emit(numBoxInt, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        MutableStateFlow<Integer> mutableStateFlow2 = this.this$0.LIZLLL;
        Integer numBoxInt2 = Boxing.boxInt(0);
        this.label = 2;
        if (mutableStateFlow2.emit(numBoxInt2, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
