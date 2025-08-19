package com.ss.android.ugc.aweme.enterprise.messagecard.view.customerservice.connection;

import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.enterprise.messagecard.view.customerservice.connection.EnterpriseConnectionView$sendCancelConnectionAction$1", f = "EnterpriseConnectionView.kt", i = {}, l = {153}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class EnterpriseConnectionView$sendCancelConnectionAction$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ EnterpriseConnectionView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnterpriseConnectionView$sendCancelConnectionAction$1(EnterpriseConnectionView enterpriseConnectionView, Continuation<? super EnterpriseConnectionView$sendCancelConnectionAction$1> continuation) {
        super(2, continuation);
        this.this$0 = enterpriseConnectionView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EnterpriseConnectionView$sendCancelConnectionAction$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
            EnterpriseConnectionView$sendCancelConnectionAction$1$response$1 enterpriseConnectionView$sendCancelConnectionAction$1$response$1 = new EnterpriseConnectionView$sendCancelConnectionAction$1$response$1(this.this$0, null);
            this.label = 1;
            obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, enterpriseConnectionView$sendCancelConnectionAction$1$response$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        BaseResponse baseResponse = (BaseResponse) obj;
        if (baseResponse == null || baseResponse.status_code != 0) {
            DmtToast.makeNeutralToast(this.this$0.getContext(), R.string.__res_0x7f112b8a).show();
        }
        return Unit.INSTANCE;
    }
}
