package com.ss.android.ugc.aweme.payment.feedrefresh.base;

import X.C1693640u47;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsChargeFeedComponent$registerEvent$1", f = "AbsChargeFeedComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes28.dex */
public final class AbsChargeFeedComponent$registerEvent$1 extends SuspendLambda implements Function2<C1693640u47, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ AbsChargeFeedComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsChargeFeedComponent$registerEvent$1(AbsChargeFeedComponent absChargeFeedComponent, Continuation<? super AbsChargeFeedComponent$registerEvent$1> continuation) {
        super(2, continuation);
        this.this$0 = absChargeFeedComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AbsChargeFeedComponent$registerEvent$1 absChargeFeedComponent$registerEvent$1 = new AbsChargeFeedComponent$registerEvent$1(this.this$0, continuation);
        absChargeFeedComponent$registerEvent$1.L$0 = obj;
        return absChargeFeedComponent$registerEvent$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C1693640u47 c1693640u47, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c1693640u47, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C1693640u47 c1693640u47 = (C1693640u47) this.L$0;
            if (!Intrinsics.areEqual(c1693640u47.LJI, Boxing.boxBoolean(true))) {
                return Unit.INSTANCE;
            }
            if (this.this$0.LLILII()) {
                this.this$0.LJLLI();
                if (!this.this$0.LJLLJ(c1693640u47)) {
                    this.this$0.x.add(c1693640u47.LIZIZ);
                    this.this$0.LLI(c1693640u47);
                    this.this$0.getClass();
                    AbsChargeFeedComponent.LLIIIL(c1693640u47);
                }
            } else {
                this.this$0.LLI(c1693640u47);
                this.this$0.getClass();
                AbsChargeFeedComponent.LLIIIL(c1693640u47);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
