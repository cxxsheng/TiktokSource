package com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend;

import X.C2383509Fm;
import X.C2384309Fu;
import X.C2384909Ga;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lvideo.ab.TheaterTabAutoPlayBugFixExperiment;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.RecommendVideoPresenterV2$observeVM$2", f = "RecommendVideoPresenterV2.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class RecommendVideoPresenterV2$observeVM$2 extends SuspendLambda implements Function2<C2384309Fu, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C2383509Fm $model;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ RecommendVideoPresenterV2 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendVideoPresenterV2$observeVM$2(C2383509Fm c2383509Fm, RecommendVideoPresenterV2 recommendVideoPresenterV2, Continuation<? super RecommendVideoPresenterV2$observeVM$2> continuation) {
        super(2, continuation);
        this.$model = c2383509Fm;
        this.this$0 = recommendVideoPresenterV2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RecommendVideoPresenterV2$observeVM$2 recommendVideoPresenterV2$observeVM$2 = new RecommendVideoPresenterV2$observeVM$2(this.$model, this.this$0, continuation);
        recommendVideoPresenterV2$observeVM$2.L$0 = obj;
        return recommendVideoPresenterV2$observeVM$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C2384309Fu c2384309Fu, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c2384309Fu, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            final C2384309Fu c2384309Fu = (C2384309Fu) this.L$0;
            final Aweme aweme = this.$model.b;
            if (aweme == null) {
                return Unit.INSTANCE;
            }
            C2384909Ga c2384909Ga = (C2384909Ga) TheaterTabAutoPlayBugFixExperiment.LIZIZ.getValue();
            if (c2384909Ga != null && c2384909Ga.LIZIZ) {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "RecommendVideoPresenterV2$observeVM$2_invokeSuspend");
                final RecommendVideoPresenterV2 recommendVideoPresenterV2 = this.this$0;
                Boxing.boxBoolean(transmitHandler.post(new Runnable() { // from class: X.09Gb
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        recommendVideoPresenterV2.m0(c2384309Fu, aweme);
                    }
                }));
            } else {
                this.this$0.m0(c2384309Fu, aweme);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
