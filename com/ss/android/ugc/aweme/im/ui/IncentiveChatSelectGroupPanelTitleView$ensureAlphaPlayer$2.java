package com.ss.android.ugc.aweme.im.ui;

import X.C0FXG;
import android.content.Context;
import com.ss.android.ugc.aweme.o.common.alphavideo.AlphaVideoView;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.ui.IncentiveChatSelectGroupPanelTitleView$ensureAlphaPlayer$2", f = "IncentiveChatSelectGroupPanelTitleView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class IncentiveChatSelectGroupPanelTitleView$ensureAlphaPlayer$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ IncentiveChatSelectGroupPanelTitleView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IncentiveChatSelectGroupPanelTitleView$ensureAlphaPlayer$2(IncentiveChatSelectGroupPanelTitleView incentiveChatSelectGroupPanelTitleView, Continuation<? super IncentiveChatSelectGroupPanelTitleView$ensureAlphaPlayer$2> continuation) {
        super(2, continuation);
        this.this$0 = incentiveChatSelectGroupPanelTitleView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IncentiveChatSelectGroupPanelTitleView$ensureAlphaPlayer$2(this.this$0, continuation);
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
            if (this.this$0.f) {
                return Unit.INSTANCE;
            }
            this.this$0.f = true;
            IncentiveChatSelectGroupPanelTitleView incentiveChatSelectGroupPanelTitleView = this.this$0;
            AlphaVideoView alphaVideoView = incentiveChatSelectGroupPanelTitleView.d;
            if (alphaVideoView != null) {
                Context context = incentiveChatSelectGroupPanelTitleView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                Context context2 = this.this$0.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                alphaVideoView.LIZIZ(context, C0FXG.LIZJ(context2));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
