package com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.center;

import X.C1693080u3D;
import X.C2383509Fm;
import X.C2384309Fu;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.center.CenterPaymentMaskPresenter$onBindInner$4", f = "CenterPaymentMaskModule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class CenterPaymentMaskPresenter$onBindInner$4 extends SuspendLambda implements Function2<C2384309Fu, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ CenterPaymentMaskPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CenterPaymentMaskPresenter$onBindInner$4(CenterPaymentMaskPresenter centerPaymentMaskPresenter, Continuation<? super CenterPaymentMaskPresenter$onBindInner$4> continuation) {
        super(2, continuation);
        this.this$0 = centerPaymentMaskPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CenterPaymentMaskPresenter$onBindInner$4 centerPaymentMaskPresenter$onBindInner$4 = new CenterPaymentMaskPresenter$onBindInner$4(this.this$0, continuation);
        centerPaymentMaskPresenter$onBindInner$4.L$0 = obj;
        return centerPaymentMaskPresenter$onBindInner$4;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C2384309Fu c2384309Fu, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c2384309Fu, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CardContextState.TriggerReason triggerReason;
        C2383509Fm c2383509Fm;
        Aweme aweme;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C2384309Fu c2384309Fu = (C2384309Fu) this.L$0;
            if (!c2384309Fu.LIZ) {
                CardContextState cardContextState = c2384309Fu.LIZIZ;
                if (cardContextState != null) {
                    triggerReason = cardContextState.LIZIZ;
                } else {
                    triggerReason = null;
                }
                if (triggerReason != CardContextState.TriggerReason.LIFECYCLE && ((c2383509Fm = this.this$0.b) == null || (aweme = c2383509Fm.b) == null || !C1693080u3D.LJIIJ(aweme))) {
                    this.this$0.e0();
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
