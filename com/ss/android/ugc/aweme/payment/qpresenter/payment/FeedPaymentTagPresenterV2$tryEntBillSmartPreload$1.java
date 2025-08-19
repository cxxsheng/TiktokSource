package com.ss.android.ugc.aweme.payment.qpresenter.payment;

import X.C776480URf;
import android.content.Context;
import com.ss.android.ugc.aweme.payment.feedrefresh.preload.EntBillPreloadViewModel;
import com.ss.android.ugc.aweme.smart.EntBillOpenPredictScene;
import com.ss.android.ugc.aweme.smart.EntBillOpenPredictServiceKt;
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
import org.json.JSONException;

@DebugMetadata(c = "com.ss.android.ugc.aweme.payment.qpresenter.payment.FeedPaymentTagPresenterV2$tryEntBillSmartPreload$1", f = "FeedPaymentTagPresenterV2.kt", i = {}, l = {689}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes13.dex */
public final class FeedPaymentTagPresenterV2$tryEntBillSmartPreload$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ FeedPaymentTagPresenterV2 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedPaymentTagPresenterV2$tryEntBillSmartPreload$1(FeedPaymentTagPresenterV2 feedPaymentTagPresenterV2, Continuation<? super FeedPaymentTagPresenterV2$tryEntBillSmartPreload$1> continuation) {
        super(2, continuation);
        this.this$0 = feedPaymentTagPresenterV2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FeedPaymentTagPresenterV2$tryEntBillSmartPreload$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws JSONException {
        EntBillPreloadViewModel entBillPreloadViewModel;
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
            C776480URf c776480URf = new C776480URf(EntBillOpenPredictScene.paymentTag);
            this.label = 1;
            obj = EntBillOpenPredictServiceKt.LIZ(c776480URf, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (((Boolean) obj).booleanValue() && (entBillPreloadViewModel = (EntBillPreloadViewModel) this.this$0.R.getValue()) != null) {
            Context context = this.this$0.getQContext().context();
            String str = this.this$0.i;
            Intrinsics.checkNotNullExpressionValue(str, "access$getMEventType$p$s634936274(...)");
            FeedPaymentTagPresenterV2 feedPaymentTagPresenterV2 = this.this$0;
            entBillPreloadViewModel.dl1(101, context, feedPaymentTagPresenterV2.h, feedPaymentTagPresenterV2.g, str, "buy_panel");
        }
        return Unit.INSTANCE;
    }
}
