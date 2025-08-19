package com.ss.android.ugc.aweme.payment.autounlock;

import X.C02EO;
import X.C099H;
import X.C099I;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.payment.autounlock.model.IAPAutoUnlockRequest;
import com.ss.android.ugc.aweme.payment.experiment.FeedEntBillPreloadPersonalStrategyEnable;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.ugc.aweme.EntertainmentProductStruct;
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
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import org.json.JSONException;

@DebugMetadata(c = "com.ss.android.ugc.aweme.payment.autounlock.IAPAutoUnlockViewModel$requestOrderBuyPanelInfo$1", f = "IAPAutoUnlockViewModel.kt", i = {0}, l = {126, 131}, m = "invokeSuspend", n = {"requestStartTime"}, s = {"J$0"})
/* loaded from: classes45.dex */
public final class IAPAutoUnlockViewModel$requestOrderBuyPanelInfo$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Aweme $aweme;
    public final /* synthetic */ VideoItemParams $videoItemParams;
    public long J$0;
    public int label;
    public final /* synthetic */ IAPAutoUnlockViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IAPAutoUnlockViewModel$requestOrderBuyPanelInfo$1(Aweme aweme, IAPAutoUnlockViewModel iAPAutoUnlockViewModel, VideoItemParams videoItemParams, Continuation<? super IAPAutoUnlockViewModel$requestOrderBuyPanelInfo$1> continuation) {
        super(2, continuation);
        this.$aweme = aweme;
        this.this$0 = iAPAutoUnlockViewModel;
        this.$videoItemParams = videoItemParams;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IAPAutoUnlockViewModel$requestOrderBuyPanelInfo$1(this.$aweme, this.this$0, this.$videoItemParams, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws JSONException {
        final long jCurrentTimeMillis;
        String str;
        boolean z;
        JsonElement jsonElement;
        Object objLIZIZ = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(objLIZIZ);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jCurrentTimeMillis = this.J$0;
            ResultKt.throwOnFailure(objLIZIZ);
        } else {
            ResultKt.throwOnFailure(objLIZIZ);
            jCurrentTimeMillis = System.currentTimeMillis();
            Aweme aweme = this.$aweme;
            EntertainmentProductStruct entertainmentProductStruct = aweme.entertainmentProductInfo;
            if (entertainmentProductStruct == null || (str = entertainmentProductStruct.productIdStr) == null) {
                str = "";
            }
            int seriesCurrentEpisode = (int) aweme.getSeriesCurrentEpisode();
            int iIntValue = -1;
            if (FeedEntBillPreloadPersonalStrategyEnable.LIZ()) {
                EntertainmentProductStruct entertainmentProductStruct2 = this.$aweme.entertainmentProductInfo;
                if (entertainmentProductStruct2 != null && entertainmentProductStruct2.isPersonalStrategyContent) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    try {
                        JsonObject jsonObjectLIZ = C02EO.LJ.LIZ();
                        if (jsonObjectLIZ != null) {
                            jsonElement = jsonObjectLIZ.get("personalized_price_panel");
                        } else {
                            jsonElement = null;
                        }
                        if (jsonElement != null) {
                            Object obj2 = FormatExtensionKtKt.toJSONObject(jsonElement).get("val");
                            Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
                            Integer numLIZ = C099H.LIZ(obj2);
                            if (numLIZ != null) {
                                iIntValue = numLIZ.intValue();
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("getBuyPanelInfo for ");
                            sb.append(C099I.LIZ(this.$aweme));
                            sb.append(", get personalStrategyResult = ");
                            sb.append(iIntValue);
                            ALog.i("AutoUnlockVM", StringBuilderCache.release(sb));
                        } else {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("getBuyPanelInfo for ");
                            sb2.append(C099I.LIZ(this.$aweme));
                            sb2.append(", get personalStrategyResult error, null jsonObject");
                            ALog.i("AutoUnlockVM", StringBuilderCache.release(sb2));
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.autounlock.IAPAutoUnlockViewModel$requestOrderBuyPanelInfo$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("getBuyPanelInfo for ");
                        sb3.append(C099I.LIZ(this.$aweme));
                        sb3.append(", get personalStrategyResult error:");
                        sb3.append(e);
                        ALog.e("AutoUnlockVM", StringBuilderCache.release(sb3));
                    }
                }
            }
            Lazy lazy = IAPAutoUnlockRequest.LIZ;
            this.J$0 = jCurrentTimeMillis;
            this.label = 1;
            objLIZIZ = IAPAutoUnlockRequest.LIZIZ(seriesCurrentEpisode, iIntValue, str);
            if (objLIZIZ == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        final Flow flow = (Flow) objLIZIZ;
        final IAPAutoUnlockViewModel iAPAutoUnlockViewModel = this.this$0;
        final Aweme aweme2 = this.$aweme;
        final VideoItemParams videoItemParams = this.$videoItemParams;
        FlowCollector flowCollector = new FlowCollector() { // from class: X.08wP
            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj3, Continuation<? super Unit> continuation) {
                Object objZk1 = iAPAutoUnlockViewModel.Zk1(aweme2, videoItemParams, ((Result) obj3).m1875unboximpl(), flow, 1, jCurrentTimeMillis, continuation);
                if (objZk1 == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return objZk1;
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
