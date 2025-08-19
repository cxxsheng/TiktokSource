package com.ss.android.ugc.aweme.enterprise.messagecard.view.customerservice.base;

import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.enterprise.messagecard.model.customerserivce.EnterpriseMessageCardRequest;
import com.ss.android.ugc.aweme.enterprise.messagecard.model.customerserivce.EnterpriseMessageCardResponse;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.enterprise.messagecard.view.customerservice.base.EnterpriseCustomerServiceCardBaseView$sendCardAction$1", f = "EnterpriseCustomerServiceCardBaseView.kt", i = {}, l = {94}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class EnterpriseCustomerServiceCardBaseView$sendCardAction$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $path;
    public final /* synthetic */ EnterpriseMessageCardRequest $requestBody;
    public final /* synthetic */ Function1<EnterpriseMessageCardResponse, Unit> $responseCallback;
    public int label;
    public final /* synthetic */ EnterpriseCustomerServiceCardBaseView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public EnterpriseCustomerServiceCardBaseView$sendCardAction$1(Function1<? super EnterpriseMessageCardResponse, Unit> function1, EnterpriseCustomerServiceCardBaseView enterpriseCustomerServiceCardBaseView, String str, EnterpriseMessageCardRequest enterpriseMessageCardRequest, Continuation<? super EnterpriseCustomerServiceCardBaseView$sendCardAction$1> continuation) {
        super(2, continuation);
        this.$responseCallback = function1;
        this.this$0 = enterpriseCustomerServiceCardBaseView;
        this.$path = str;
        this.$requestBody = enterpriseMessageCardRequest;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EnterpriseCustomerServiceCardBaseView$sendCardAction$1(this.$responseCallback, this.this$0, this.$path, this.$requestBody, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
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
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
            EnterpriseCustomerServiceCardBaseView$sendCardAction$1$response$1 enterpriseCustomerServiceCardBaseView$sendCardAction$1$response$1 = new EnterpriseCustomerServiceCardBaseView$sendCardAction$1$response$1(this.this$0, this.$path, this.$requestBody, null);
            this.label = 1;
            obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, enterpriseCustomerServiceCardBaseView$sendCardAction$1$response$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Function1<EnterpriseMessageCardResponse, Unit> function1 = this.$responseCallback;
        if (function1 != 0) {
            function1.invoke(obj);
        }
        return Unit.INSTANCE;
    }
}
