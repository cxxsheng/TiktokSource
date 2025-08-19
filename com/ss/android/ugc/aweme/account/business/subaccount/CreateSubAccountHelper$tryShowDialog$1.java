package com.ss.android.ugc.aweme.account.business.subaccount;

import X.C01H8;
import X.C0VKA;
import X.InterfaceC793810UyG;
import com.bytedance.sdk.account.api.response.CommonRequestResponse;
import com.ss.android.ugc.aweme.account.saas.IESAccountSaasKit;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.account.business.subaccount.CreateSubAccountHelper$tryShowDialog$1", f = "CreateSubAccountHelper.kt", i = {}, l = {88}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes13.dex */
public final class CreateSubAccountHelper$tryShowDialog$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C0VKA $originCallback;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreateSubAccountHelper$tryShowDialog$1(C0VKA c0vka, Continuation<? super CreateSubAccountHelper$tryShowDialog$1> continuation) {
        super(2, continuation);
        this.$originCallback = c0vka;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CreateSubAccountHelper$tryShowDialog$1(this.$originCallback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CommonRequestResponse commonRequestResponse;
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
            IESAccountSaasKit iESAccountSaasKit = IESAccountSaasKit.LIZ;
            InterfaceC793810UyG interfaceC793810UyG = (InterfaceC793810UyG) IESAccountSaasKit.LIZ(InterfaceC793810UyG.class);
            commonRequestResponse = null;
            if (interfaceC793810UyG != null) {
                C01H8 c01h8 = new C01H8(0);
                this.label = 1;
                obj = interfaceC793810UyG.LJFF(c01h8, null, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            this.$originCallback.onResponse(commonRequestResponse);
            return Unit.INSTANCE;
        }
        commonRequestResponse = (CommonRequestResponse) obj;
        this.$originCallback.onResponse(commonRequestResponse);
        return Unit.INSTANCE;
    }
}
