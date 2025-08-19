package com.ss.android.ugc.aweme.payment.qpresenter.payment;

import X.C1573880qwx;
import com.ss.android.ugc.aweme.payment.experiment.PlayletInnerUseAnniexCardExperment;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.payment.qpresenter.payment.PlayletAnnieXCardPresenter$onBind$1$1", f = "PlayletAnnieXCardPresenter.kt", i = {}, l = {138}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes13.dex */
public final class PlayletAnnieXCardPresenter$onBind$1$1 extends SuspendLambda implements Function2<C1573880qwx, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ PlayletAnnieXCardPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayletAnnieXCardPresenter$onBind$1$1(PlayletAnnieXCardPresenter playletAnnieXCardPresenter, Continuation<? super PlayletAnnieXCardPresenter$onBind$1$1> continuation) {
        super(2, continuation);
        this.this$0 = playletAnnieXCardPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PlayletAnnieXCardPresenter$onBind$1$1 playletAnnieXCardPresenter$onBind$1$1 = new PlayletAnnieXCardPresenter$onBind$1$1(this.this$0, continuation);
        playletAnnieXCardPresenter$onBind$1$1.L$0 = obj;
        return playletAnnieXCardPresenter$onBind$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C1573880qwx c1573880qwx, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c1573880qwx, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            C1573880qwx c1573880qwx = (C1573880qwx) this.L$0;
            if (!PlayletInnerUseAnniexCardExperment.LIZ()) {
                return Unit.INSTANCE;
            }
            PlayletAnnieXCardPresenter playletAnnieXCardPresenter = this.this$0;
            playletAnnieXCardPresenter.g = c1573880qwx.LJFF;
            this.label = 1;
            if (playletAnnieXCardPresenter.V(c1573880qwx, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
