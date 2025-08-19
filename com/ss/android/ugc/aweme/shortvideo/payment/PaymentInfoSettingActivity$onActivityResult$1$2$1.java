package com.ss.android.ugc.aweme.shortvideo.payment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.payment.PaymentInfoSettingActivity$onActivityResult$1$2$1", f = "PaymentInfoSettingActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class PaymentInfoSettingActivity$onActivityResult$1$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $fileName;
    public int label;
    public final /* synthetic */ PaymentInfoSettingActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaymentInfoSettingActivity$onActivityResult$1$2$1(PaymentInfoSettingActivity paymentInfoSettingActivity, String str, Continuation<? super PaymentInfoSettingActivity$onActivityResult$1$2$1> continuation) {
        super(2, continuation);
        this.this$0 = paymentInfoSettingActivity;
        this.$fileName = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PaymentInfoSettingActivity$onActivityResult$1$2$1(this.this$0, this.$fileName, continuation);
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
            this.this$0.j4().d.postValue(this.$fileName);
            PaymentInfoSettingActivity paymentInfoSettingActivity = this.this$0;
            paymentInfoSettingActivity.h = ProfileManager.VERSION;
            CreativeMonitorExperiment.LJII("paidvideo_edit_sub_page_click", new ALambdaS886S0100000_2(paymentInfoSettingActivity, 362));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
