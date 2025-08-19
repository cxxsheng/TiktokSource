package com.ss.android.ugc.aweme.payment.request;

import X.C1695450u72;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.payment.adcharge.SendAwardResponse;
import com.ss.android.ugc.aweme.payment.request.CustomizedFreeStrategyRequest;
import com.ss.ugc.aweme.EntertainmentProductStruct;
import com.ss.ugc.aweme.GrantByStrategyConfig;
import java.util.HashSet;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.payment.request.CustomizedFreeStrategyRequest$requestSendAward$2", f = "CustomizedFreeStrategyRequest.kt", i = {}, l = {77, 75}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class CustomizedFreeStrategyRequest$requestSendAward$2 extends SuspendLambda implements Function2<FlowCollector<? super Result<? extends SendAwardResponse>>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Aweme $aweme;
    public final /* synthetic */ List<C1695450u72> $config;
    public final /* synthetic */ long $episode;
    public final /* synthetic */ String $fromEntry;
    public final /* synthetic */ GrantByStrategyConfig $grantStrategy;
    public final /* synthetic */ String $parentId;
    public final /* synthetic */ EntertainmentProductStruct $product;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomizedFreeStrategyRequest$requestSendAward$2(List<C1695450u72> list, Aweme aweme, long j, String str, EntertainmentProductStruct entertainmentProductStruct, String str2, GrantByStrategyConfig grantByStrategyConfig, Continuation<? super CustomizedFreeStrategyRequest$requestSendAward$2> continuation) {
        super(2, continuation);
        this.$config = list;
        this.$aweme = aweme;
        this.$episode = j;
        this.$parentId = str;
        this.$product = entertainmentProductStruct;
        this.$fromEntry = str2;
        this.$grantStrategy = grantByStrategyConfig;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CustomizedFreeStrategyRequest$requestSendAward$2 customizedFreeStrategyRequest$requestSendAward$2 = new CustomizedFreeStrategyRequest$requestSendAward$2(this.$config, this.$aweme, this.$episode, this.$parentId, this.$product, this.$fromEntry, this.$grantStrategy, continuation);
        customizedFreeStrategyRequest$requestSendAward$2.L$0 = obj;
        return customizedFreeStrategyRequest$requestSendAward$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super Result<? extends SendAwardResponse>> flowCollector, Continuation<? super Unit> continuation) {
        return invoke2((FlowCollector<? super Result<SendAwardResponse>>) flowCollector, continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(FlowCollector<? super Result<SendAwardResponse>> flowCollector, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector;
        Object objRequestSendAward = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(objRequestSendAward);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            flowCollector = (FlowCollector) this.L$0;
            ResultKt.throwOnFailure(objRequestSendAward);
        } else {
            ResultKt.throwOnFailure(objRequestSendAward);
            flowCollector = (FlowCollector) this.L$0;
            HashSet<String> hashSet = CustomizedFreeStrategyRequest.LIZ;
            Object value = CustomizedFreeStrategyRequest.LIZIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            CustomizedFreeStrategyRequest.Api api = (CustomizedFreeStrategyRequest.Api) value;
            String json = GsonProtectorUtils.toJson(new Gson(), this.$config);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            String aid = this.$aweme.getAid();
            if (aid == null) {
                aid = "";
            }
            int i2 = (int) this.$episode;
            String str = this.$parentId;
            Intrinsics.checkNotNull(str);
            int i3 = this.$product.biz;
            String str2 = this.$fromEntry;
            String str3 = this.$grantStrategy.grantStrategyType;
            this.L$0 = flowCollector;
            this.label = 1;
            objRequestSendAward = api.requestSendAward(json, "", aid, i2, str, i3, str2, 2, str3, this);
            if (objRequestSendAward == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Result.m1866constructorimpl(objRequestSendAward);
        Result resultM1865boximpl = Result.m1865boximpl(objRequestSendAward);
        this.L$0 = null;
        this.label = 2;
        if (flowCollector.emit(resultM1865boximpl, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
