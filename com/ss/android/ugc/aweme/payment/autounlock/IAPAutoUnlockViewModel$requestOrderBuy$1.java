package com.ss.android.ugc.aweme.payment.autounlock;

import X.AnonymousClass0999;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.payment.autounlock.model.IAPAutoUnlockRequest;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.payment.autounlock.IAPAutoUnlockViewModel$requestOrderBuy$1", f = "IAPAutoUnlockViewModel.kt", i = {0}, l = {219, 223}, m = "invokeSuspend", n = {"requestStartTime"}, s = {"J$0"})
/* loaded from: classes45.dex */
public final class IAPAutoUnlockViewModel$requestOrderBuy$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Aweme $aweme;
    public final /* synthetic */ String $containerId;
    public final /* synthetic */ String $extraParams;
    public final /* synthetic */ AnonymousClass0999 $orderBuyPanelInfo;
    public final /* synthetic */ VideoItemParams $videoItemParams;
    public long J$0;
    public int label;
    public final /* synthetic */ IAPAutoUnlockViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IAPAutoUnlockViewModel$requestOrderBuy$1(AnonymousClass0999 anonymousClass0999, String str, IAPAutoUnlockViewModel iAPAutoUnlockViewModel, Aweme aweme, VideoItemParams videoItemParams, String str2, Continuation<? super IAPAutoUnlockViewModel$requestOrderBuy$1> continuation) {
        super(2, continuation);
        this.$orderBuyPanelInfo = anonymousClass0999;
        this.$extraParams = str;
        this.this$0 = iAPAutoUnlockViewModel;
        this.$aweme = aweme;
        this.$videoItemParams = videoItemParams;
        this.$containerId = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IAPAutoUnlockViewModel$requestOrderBuy$1(this.$orderBuyPanelInfo, this.$extraParams, this.this$0, this.$aweme, this.$videoItemParams, this.$containerId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final long jCurrentTimeMillis;
        Object objLIZ = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(objLIZ);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jCurrentTimeMillis = this.J$0;
            ResultKt.throwOnFailure(objLIZ);
        } else {
            ResultKt.throwOnFailure(objLIZ);
            jCurrentTimeMillis = System.currentTimeMillis();
            Lazy lazy = IAPAutoUnlockRequest.LIZ;
            AnonymousClass0999 anonymousClass0999 = this.$orderBuyPanelInfo;
            String str = this.$extraParams;
            this.J$0 = jCurrentTimeMillis;
            this.label = 1;
            objLIZ = IAPAutoUnlockRequest.LIZ(anonymousClass0999, str);
            if (objLIZ == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        final Flow flow = (Flow) objLIZ;
        final IAPAutoUnlockViewModel iAPAutoUnlockViewModel = this.this$0;
        final Aweme aweme = this.$aweme;
        final VideoItemParams videoItemParams = this.$videoItemParams;
        final String str2 = this.$containerId;
        FlowCollector flowCollector = new FlowCollector() { // from class: X.098y
            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj2, Continuation<? super Unit> continuation) {
                Object objAl1 = iAPAutoUnlockViewModel.al1(aweme, videoItemParams, ((Result) obj2).m1875unboximpl(), flow, str2, 3, jCurrentTimeMillis, continuation);
                if (objAl1 == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return objAl1;
                }
                return Unit.INSTANCE;
            }
        };
        this.label = 2;
        if (flow.collect(flowCollector, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
