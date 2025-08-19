package com.ss.android.ugc.aweme.enterprise.messagecard.view.customerservice.base;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.enterprise.messagecard.model.customerserivce.EnterpriseMessageCardRequest;
import com.ss.android.ugc.aweme.enterprise.messagecard.model.customerserivce.EnterpriseMessageCardResponse;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

@DebugMetadata(c = "com.ss.android.ugc.aweme.enterprise.messagecard.view.customerservice.base.EnterpriseCustomerServiceCardBaseView$sendCardAction$1$response$1", f = "EnterpriseCustomerServiceCardBaseView.kt", i = {}, l = {BalanceExecutionNormalHighType0.ID}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class EnterpriseCustomerServiceCardBaseView$sendCardAction$1$response$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super EnterpriseMessageCardResponse>, Object> {
    public final /* synthetic */ String $path;
    public final /* synthetic */ EnterpriseMessageCardRequest $requestBody;
    public int label;
    public final /* synthetic */ EnterpriseCustomerServiceCardBaseView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnterpriseCustomerServiceCardBaseView$sendCardAction$1$response$1(EnterpriseCustomerServiceCardBaseView enterpriseCustomerServiceCardBaseView, String str, EnterpriseMessageCardRequest enterpriseMessageCardRequest, Continuation<? super EnterpriseCustomerServiceCardBaseView$sendCardAction$1$response$1> continuation) {
        super(2, continuation);
        this.this$0 = enterpriseCustomerServiceCardBaseView;
        this.$path = str;
        this.$requestBody = enterpriseMessageCardRequest;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EnterpriseCustomerServiceCardBaseView$sendCardAction$1$response$1(this.this$0, this.$path, this.$requestBody, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super EnterpriseMessageCardResponse> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                Deferred<EnterpriseMessageCardResponse> deferredSendMessageCardActionAsync = this.this$0.getEnterpriseNetworkService().sendMessageCardActionAsync(this.$path, this.$requestBody);
                this.label = 1;
                obj = deferredSendMessageCardActionAsync.await(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return (EnterpriseMessageCardResponse) obj;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.en.mes2.v.cus4.ba.EnterpriseCustomerServiceCardBaseView$sendCardAction$1$response$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
