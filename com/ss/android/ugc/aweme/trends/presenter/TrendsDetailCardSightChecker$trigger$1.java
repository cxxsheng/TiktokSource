package com.ss.android.ugc.aweme.trends.presenter;

import X.C1044370dAu;
import X.C1BGL;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.trends.presenter.TrendsDetailCardSightChecker$trigger$1", f = "TrendsDetailCardSightChecker.kt", i = {0}, l = {32}, m = "invokeSuspend", n = {"$this$runUi"}, s = {"L$0"})
/* loaded from: classes18.dex */
public final class TrendsDetailCardSightChecker$trigger$1 extends SuspendLambda implements Function2<C1BGL, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;

    public TrendsDetailCardSightChecker$trigger$1(Continuation<? super TrendsDetailCardSightChecker$trigger$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TrendsDetailCardSightChecker$trigger$1 trendsDetailCardSightChecker$trigger$1 = new TrendsDetailCardSightChecker$trigger$1(continuation);
        trendsDetailCardSightChecker$trigger$1.L$0 = obj;
        return trendsDetailCardSightChecker$trigger$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C1BGL c1bgl, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c1bgl, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C1BGL c1bgl;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                c1bgl = (C1BGL) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            c1bgl = (C1BGL) this.L$0;
            this.L$0 = c1bgl;
            this.label = 1;
            if (DelayKt.delay(50L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        c1bgl.getClass();
        c1bgl.LJ("trigger", false, new C1044370dAu("bind"));
        return Unit.INSTANCE;
    }
}
