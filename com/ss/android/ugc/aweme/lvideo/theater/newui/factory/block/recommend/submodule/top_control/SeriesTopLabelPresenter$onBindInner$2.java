package com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.top_control;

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

@DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.top_control.SeriesTopLabelPresenter$onBindInner$2", f = "TopLabelModule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class SeriesTopLabelPresenter$onBindInner$2 extends SuspendLambda implements Function2<C2384309Fu, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ SeriesTopLabelPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SeriesTopLabelPresenter$onBindInner$2(SeriesTopLabelPresenter seriesTopLabelPresenter, Continuation<? super SeriesTopLabelPresenter$onBindInner$2> continuation) {
        super(2, continuation);
        this.this$0 = seriesTopLabelPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SeriesTopLabelPresenter$onBindInner$2 seriesTopLabelPresenter$onBindInner$2 = new SeriesTopLabelPresenter$onBindInner$2(this.this$0, continuation);
        seriesTopLabelPresenter$onBindInner$2.L$0 = obj;
        return seriesTopLabelPresenter$onBindInner$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C2384309Fu c2384309Fu, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c2384309Fu, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CardContextState.TriggerReason triggerReason;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C2384309Fu c2384309Fu = (C2384309Fu) this.L$0;
            if (!c2384309Fu.LIZ) {
                CardContextState cardContextState = c2384309Fu.LIZIZ;
                Aweme aweme = null;
                if (cardContextState != null) {
                    triggerReason = cardContextState.LIZIZ;
                } else {
                    triggerReason = null;
                }
                if (triggerReason != CardContextState.TriggerReason.LIFECYCLE) {
                    SeriesTopLabelPresenter seriesTopLabelPresenter = this.this$0;
                    C2383509Fm c2383509Fm = seriesTopLabelPresenter.b;
                    if (c2383509Fm != null) {
                        aweme = c2383509Fm.b;
                    }
                    SeriesTopLabelPresenter.b0(seriesTopLabelPresenter.c0(), aweme);
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
