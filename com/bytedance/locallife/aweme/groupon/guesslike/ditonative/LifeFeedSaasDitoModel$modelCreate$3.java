package com.bytedance.locallife.aweme.groupon.guesslike.ditonative;

import X.C03H1;
import X.C1906790zbu;
import X.C1915910zqc;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.locallife.aweme.groupon.guesslike.ditonative.LifeFeedSaasDitoModel$modelCreate$3", f = "LifeFeedSaas.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class LifeFeedSaasDitoModel$modelCreate$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ LifeFeedSaasDitoModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LifeFeedSaasDitoModel$modelCreate$3(LifeFeedSaasDitoModel lifeFeedSaasDitoModel, Continuation<? super LifeFeedSaasDitoModel$modelCreate$3> continuation) {
        super(2, continuation);
        this.this$0 = lifeFeedSaasDitoModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LifeFeedSaasDitoModel$modelCreate$3(this.this$0, continuation);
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
            C1915910zqc<C1906790zbu> c1915910zqcLJJLIIIJILLIZJL = this.this$0.LIZ.g.LJJLIIIJILLIZJL();
            LifeFeedSaasDitoModel lifeFeedSaasDitoModel = this.this$0;
            c1915910zqcLJJLIIIJILLIZJL.observe(lifeFeedSaasDitoModel.LIZ.a, new C03H1(new ALambdaS907S0100000_23(lifeFeedSaasDitoModel, 163)));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
