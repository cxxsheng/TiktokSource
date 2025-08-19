package com.ss.android.ugc.aweme.shortvideo.payment;

import X.InterfaceC683340QkT;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.payment.PaymentInfoSettingActivity$getPermission$1$1$response$1$1", f = "PaymentInfoSettingActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class PaymentInfoSettingActivity$getPermission$1$1$response$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super InterfaceC683340QkT>, Object> {
    public int label;
    public final /* synthetic */ PaymentInfoSettingActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaymentInfoSettingActivity$getPermission$1$1$response$1$1(PaymentInfoSettingActivity paymentInfoSettingActivity, Continuation<? super PaymentInfoSettingActivity$getPermission$1$1$response$1$1> continuation) {
        super(2, continuation);
        this.this$0 = paymentInfoSettingActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PaymentInfoSettingActivity$getPermission$1$1$response$1$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super InterfaceC683340QkT> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return CreativeStyleToastFactory.LIZLLL(this.this$0, "网络错误，请重试", CreativeStyleToastFactory.ToastScene.PUBLISH);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
