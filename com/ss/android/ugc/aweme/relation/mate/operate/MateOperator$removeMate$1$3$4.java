package com.ss.android.ugc.aweme.relation.mate.operate;

import X.InterfaceC19311910aA;
import com.ss.android.ugc.aweme.socialrelation.relation.mate.operate.RemoveMateResponse;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.relation.mate.operate.MateOperator$removeMate$1$3$4", f = "MateOperator.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class MateOperator$removeMate$1$3$4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC19311910aA<RemoveMateResponse> $callback;
    public final /* synthetic */ RemoveMateResponse $it;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MateOperator$removeMate$1$3$4(InterfaceC19311910aA<RemoveMateResponse> interfaceC19311910aA, RemoveMateResponse removeMateResponse, Continuation<? super MateOperator$removeMate$1$3$4> continuation) {
        super(2, continuation);
        this.$callback = interfaceC19311910aA;
        this.$it = removeMateResponse;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MateOperator$removeMate$1$3$4(this.$callback, this.$it, continuation);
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
            InterfaceC19311910aA<RemoveMateResponse> interfaceC19311910aA = this.$callback;
            if (interfaceC19311910aA != null) {
                interfaceC19311910aA.LIZ(this.$it);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
