package com.ss.android.ugc.aweme.enterprise.messagecard.view.customerservice.connection;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.enterprise.messagecard.model.customerserivce.EnterpriseConnectionCancellationRequest;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.enterprise.messagecard.view.customerservice.connection.EnterpriseConnectionView$sendCancelConnectionAction$1$response$1", f = "EnterpriseConnectionView.kt", i = {}, l = {156}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class EnterpriseConnectionView$sendCancelConnectionAction$1$response$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super BaseResponse>, Object> {
    public int label;
    public final /* synthetic */ EnterpriseConnectionView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnterpriseConnectionView$sendCancelConnectionAction$1$response$1(EnterpriseConnectionView enterpriseConnectionView, Continuation<? super EnterpriseConnectionView$sendCancelConnectionAction$1$response$1> continuation) {
        super(2, continuation);
        this.this$0 = enterpriseConnectionView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EnterpriseConnectionView$sendCancelConnectionAction$1$response$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super BaseResponse> continuation) {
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
                Deferred<BaseResponse> deferredSendCancelConnectionActionAsync = this.this$0.getEnterpriseNetworkService().sendCancelConnectionActionAsync(new EnterpriseConnectionCancellationRequest(this.this$0.f));
                this.label = 1;
                obj = deferredSendCancelConnectionActionAsync.await(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return (BaseResponse) obj;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.en.mes2.v.cus4.con86.EnterpriseConnectionView$sendCancelConnectionAction$1$response$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
