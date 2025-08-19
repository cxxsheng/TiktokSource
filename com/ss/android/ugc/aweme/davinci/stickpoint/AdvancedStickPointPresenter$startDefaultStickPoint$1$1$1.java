package com.ss.android.ugc.aweme.davinci.stickpoint;

import kotlin.Result;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.davinci.stickpoint.AdvancedStickPointPresenter$startDefaultStickPoint$1$1$1", f = "AdvancedStickPointPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class AdvancedStickPointPresenter$startDefaultStickPoint$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Continuation<Integer> $it;
    public int label;
    public final /* synthetic */ AdvancedStickPointPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AdvancedStickPointPresenter$startDefaultStickPoint$1$1$1(Continuation<? super Integer> continuation, AdvancedStickPointPresenter advancedStickPointPresenter, Continuation<? super AdvancedStickPointPresenter$startDefaultStickPoint$1$1$1> continuation2) {
        super(2, continuation2);
        this.$it = continuation;
        this.this$0 = advancedStickPointPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AdvancedStickPointPresenter$startDefaultStickPoint$1$1$1(this.$it, this.this$0, continuation);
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
            Continuation<Integer> continuation = this.$it;
            Integer numBoxInt = Boxing.boxInt(this.this$0.LIZ().getNleSession().LJIIJJI().LIZLLL());
            Result.m1866constructorimpl(numBoxInt);
            continuation.resumeWith(numBoxInt);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
