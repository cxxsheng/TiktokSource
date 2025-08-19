package com.ss.android.ugc.aweme.enterprise.messagecard.view.customerservice.phoneauth.vm;

import androidx.core.view.MotionEventCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.enterprise.ui.EnterpriseRequestPhoneApi;
import com.ss.android.ugc.aweme.enterprise.ui.PhoneNumberResponse;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.enterprise.messagecard.view.customerservice.phoneauth.vm.EnterprisePhoneVerificationViewModel$requestPhoneNumber$2", f = "EnterprisePhoneVerificationViewModel.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_13}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class EnterprisePhoneVerificationViewModel$requestPhoneNumber$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    public int label;
    public final /* synthetic */ EnterprisePhoneVerificationViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnterprisePhoneVerificationViewModel$requestPhoneNumber$2(EnterprisePhoneVerificationViewModel enterprisePhoneVerificationViewModel, Continuation<? super EnterprisePhoneVerificationViewModel$requestPhoneNumber$2> continuation) {
        super(2, continuation);
        this.this$0 = enterprisePhoneVerificationViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EnterprisePhoneVerificationViewModel$requestPhoneNumber$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String mobile;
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
                Deferred<PhoneNumberResponse> userPhoneNumberAsync = ((EnterpriseRequestPhoneApi) this.this$0.b.getValue()).getUserPhoneNumberAsync();
                this.label = 1;
                obj = userPhoneNumberAsync.await(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            mobile = ((PhoneNumberResponse) obj).getMobile();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.en.mes2.v.cus4.pho26.vm.EnterprisePhoneVerificationViewModel$requestPhoneNumber$2", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (mobile == null) {
            return "";
        }
        return mobile;
    }
}
