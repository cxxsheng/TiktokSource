package com.ss.android.ecom.pigeon;

import X.C1100830edy;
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
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ecom.pigeon.BasePigeonSDKClient$runActivation$2$taskGroup$1", f = "BasePigeonSDKClient.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class BasePigeonSDKClient$runActivation$2$taskGroup$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ PigeonSessionInfo $session;
    public int label;
    public final /* synthetic */ BasePigeonSDKClient this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasePigeonSDKClient$runActivation$2$taskGroup$1(BasePigeonSDKClient basePigeonSDKClient, PigeonSessionInfo pigeonSessionInfo, Continuation<? super BasePigeonSDKClient$runActivation$2$taskGroup$1> continuation) {
        super(2, continuation);
        this.this$0 = basePigeonSDKClient;
        this.$session = pigeonSessionInfo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BasePigeonSDKClient$runActivation$2$taskGroup$1(this.this$0, this.$session, continuation);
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
            ConvDomainService convService = this.this$0.getConvService();
            PigeonSessionInfo sessionInfo = this.$session;
            convService.getClass();
            Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
            convService.LIZ.activate();
            convService.LJI(sessionInfo);
            C1100830edy.a.LIZ();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
