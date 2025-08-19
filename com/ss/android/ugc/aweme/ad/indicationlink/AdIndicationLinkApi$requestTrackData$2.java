package com.ss.android.ugc.aweme.ad.indicationlink;

import X.C2038807rz;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.SsResponse;
import com.ss.android.ugc.aweme.ad.indicationlink.AdIndicationLinkApi;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ad.indicationlink.AdIndicationLinkApi$requestTrackData$2", f = "AdIndicationLinkApi.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class AdIndicationLinkApi$requestTrackData$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super SsResponse<C2038807rz>>, Object> {
    public final /* synthetic */ AdIndicationLinkApi.RealApi $api;
    public final /* synthetic */ String $url;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdIndicationLinkApi$requestTrackData$2(AdIndicationLinkApi.RealApi realApi, String str, Continuation<? super AdIndicationLinkApi$requestTrackData$2> continuation) {
        super(2, continuation);
        this.$api = realApi;
        this.$url = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AdIndicationLinkApi$requestTrackData$2(this.$api, this.$url, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super SsResponse<C2038807rz>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Call<C2038807rz> callRequestTrackData;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            AdIndicationLinkApi.RealApi realApi = this.$api;
            if (realApi != null && (callRequestTrackData = realApi.requestTrackData(this.$url)) != null) {
                return callRequestTrackData.execute();
            }
            return null;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
