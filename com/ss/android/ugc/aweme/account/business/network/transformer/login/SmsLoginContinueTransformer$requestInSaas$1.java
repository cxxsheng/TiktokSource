package com.ss.android.ugc.aweme.account.business.network.transformer.login;

import X.AbstractC793830UyI;
import X.C0V19;
import X.C778610UZk;
import X.C793820UyH;
import X.C794210Uyu;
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
import org.json.JSONObject;

@DebugMetadata(c = "com.ss.android.ugc.aweme.account.business.network.transformer.login.SmsLoginContinueTransformer$requestInSaas$1", f = "SmsLoginContinueTransformer.kt", i = {}, l = {70}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes13.dex */
public final class SmsLoginContinueTransformer$requestInSaas$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ AbstractC793830UyI $originalCallback;
    public int label;
    public final /* synthetic */ C793820UyH this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmsLoginContinueTransformer$requestInSaas$1(C793820UyH c793820UyH, AbstractC793830UyI abstractC793830UyI, Continuation<? super SmsLoginContinueTransformer$requestInSaas$1> continuation) {
        super(2, continuation);
        this.this$0 = c793820UyH;
        this.$originalCallback = abstractC793830UyI;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SmsLoginContinueTransformer$requestInSaas$1(this.this$0, this.$originalCallback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C0V19 c0v19;
        Object objLJIJI = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(objLJIJI);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(objLJIJI);
            IESAccountSaasKit iESAccountSaasKit = IESAccountSaasKit.LIZ;
            InterfaceC793810UyG interfaceC793810UyG = (InterfaceC793810UyG) IESAccountSaasKit.LIZ(InterfaceC793810UyG.class);
            if (interfaceC793810UyG != null) {
                C793820UyH c793820UyH = this.this$0;
                C778610UZk c778610UZk = new C778610UZk(c793820UyH.LIZLLL, "", c793820UyH.LJ, null, false, null, null, null, null, null, null, 8120);
                this.label = 1;
                objLJIJI = interfaceC793810UyG.LJIJI(c778610UZk, null, this);
                if (objLJIJI == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        CommonRequestResponse commonRequestResponse = (CommonRequestResponse) objLJIJI;
        if (commonRequestResponse != null) {
            C793820UyH c793820UyH2 = this.this$0;
            C794210Uyu c794210Uyu = new C794210Uyu(c793820UyH2.LIZLLL, c793820UyH2.LJ);
            JSONObject jSONObject = commonRequestResponse.result;
            c794210Uyu.LIZLLL = jSONObject;
            if (commonRequestResponse.success) {
                if (jSONObject != null && commonRequestResponse.data != null) {
                    c794210Uyu.LJFF = commonRequestResponse.LIZ;
                }
                c0v19 = new C0V19(true, 10055, c794210Uyu);
            } else {
                c0v19 = new C0V19(false, 10055, c794210Uyu);
            }
            c0v19.copyFromBase(commonRequestResponse);
            c0v19.mErrorCodeTask = commonRequestResponse.mErrorCodeTask;
            c0v19.rawErrorCodeList = commonRequestResponse.rawErrorCodeList;
            if (commonRequestResponse.success) {
                LJFF(c0v19);
            } else {
                LIZLLL(c0v19, c0v19.error);
            }
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }
}
