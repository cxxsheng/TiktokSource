package com.ss.android.ecom.pigeon;

import X.C1100830edy;
import X.InterfaceC1100940ee9;
import X.InterfaceC376380EiX;
import com.ss.android.ecom.pigeon.base.api.PigeonError;
import com.ss.android.ecom.pigeon.base.init.impl.PigeonSessionInfo;
import com.ss.android.ecom.pigeon.conv.ConvDomainService;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ecom.pigeon.BasePigeonSDKClient$runLogin$2$taskGroup$2", f = "BasePigeonSDKClient.kt", i = {}, l = {448}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class BasePigeonSDKClient$runLogin$2$taskGroup$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super PigeonError>, Object> {
    public final /* synthetic */ PigeonSessionInfo $sessionInfo;
    public int label;
    public final /* synthetic */ BasePigeonSDKClient this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasePigeonSDKClient$runLogin$2$taskGroup$2(BasePigeonSDKClient basePigeonSDKClient, PigeonSessionInfo pigeonSessionInfo, Continuation<? super BasePigeonSDKClient$runLogin$2$taskGroup$2> continuation) {
        super(2, continuation);
        this.this$0 = basePigeonSDKClient;
        this.$sessionInfo = pigeonSessionInfo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BasePigeonSDKClient$runLogin$2$taskGroup$2(this.this$0, this.$sessionInfo, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super PigeonError> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        ConvDomainService convService = this.this$0.getConvService();
        PigeonSessionInfo pigeonSessionInfo = this.$sessionInfo;
        this.label = 1;
        convService.LJI(pigeonSessionInfo);
        ((InterfaceC1100940ee9) convService.LJFF.getValue()).onLogin();
        convService.LIZ.login();
        ((InterfaceC376380EiX) convService.LJII.getValue()).LIZ();
        C1100830edy.a.LIZ();
        if (coroutine_suspended == null) {
            return coroutine_suspended;
        }
        return null;
    }
}
