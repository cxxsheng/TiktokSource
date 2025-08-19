package com.ss.android.ugc.aweme.payment.repurchase;

import X.C094Z;
import X.C1694410u5M;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.payment.repurchase.model.ContentPayCouponApplyResponse;
import com.ss.android.ugc.aweme.payment.repurchase.model.RePurchaseRequest;
import com.ss.android.ugc.aweme.payment.request.ApplyCouponScene;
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
import kotlin.jvm.internal.ALambdaS279S0300000_4;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.payment.repurchase.RePurchaseVM$fetchPopupCouponData$1", f = "RePurchaseVM.kt", i = {0}, l = {172, 179}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
/* loaded from: classes45.dex */
public final class RePurchaseVM$fetchPopupCouponData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $aid;
    public final /* synthetic */ Aweme $aweme;
    public final /* synthetic */ int $currentEpisode;
    public final /* synthetic */ String $productId;
    public final /* synthetic */ ApplyCouponScene $scene;
    public final /* synthetic */ String $seriesId;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ RePurchaseVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RePurchaseVM$fetchPopupCouponData$1(String str, int i, String str2, String str3, ApplyCouponScene applyCouponScene, RePurchaseVM rePurchaseVM, Aweme aweme, Continuation<? super RePurchaseVM$fetchPopupCouponData$1> continuation) {
        super(2, continuation);
        this.$productId = str;
        this.$currentEpisode = i;
        this.$seriesId = str2;
        this.$aid = str3;
        this.$scene = applyCouponScene;
        this.this$0 = rePurchaseVM;
        this.$aweme = aweme;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RePurchaseVM$fetchPopupCouponData$1 rePurchaseVM$fetchPopupCouponData$1 = new RePurchaseVM$fetchPopupCouponData$1(this.$productId, this.$currentEpisode, this.$seriesId, this.$aid, this.$scene, this.this$0, this.$aweme, continuation);
        rePurchaseVM$fetchPopupCouponData$1.L$0 = obj;
        return rePurchaseVM$fetchPopupCouponData$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final CoroutineScope coroutineScope;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            coroutineScope = (CoroutineScope) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            coroutineScope = (CoroutineScope) this.L$0;
            Lazy lazy = RePurchaseRequest.LIZ;
            String str = this.$productId;
            int i2 = this.$currentEpisode;
            String str2 = this.$seriesId;
            String str3 = this.$aid;
            ApplyCouponScene applyCouponScene = this.$scene;
            this.L$0 = coroutineScope;
            this.label = 1;
            obj = RePurchaseRequest.LIZIZ(str, i2, str2, str3, applyCouponScene);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        final String str4 = this.$aid;
        final RePurchaseVM rePurchaseVM = this.this$0;
        final Aweme aweme = this.$aweme;
        FlowCollector flowCollector = new FlowCollector() { // from class: com.ss.android.ugc.aweme.payment.repurchase.RePurchaseVM$fetchPopupCouponData$1.1
            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj2, Continuation<? super Unit> continuation) {
                Result result = (Result) obj2;
                if (Result.m1873isSuccessimpl(result.m1875unboximpl())) {
                    Object objM1875unboximpl = result.m1875unboximpl();
                    C1694410u5M c1694410u5M = null;
                    if (Result.m1872isFailureimpl(objM1875unboximpl)) {
                        objM1875unboximpl = null;
                    }
                    ContentPayCouponApplyResponse contentPayCouponApplyResponse = (ContentPayCouponApplyResponse) objM1875unboximpl;
                    boolean z = false;
                    if (contentPayCouponApplyResponse != null && contentPayCouponApplyResponse.error_code == 0) {
                        z = true;
                    }
                    if (z) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Popup_ fetchPopupCouponData success for ");
                        sb.append(str4);
                        sb.append(" response:");
                        sb.append(contentPayCouponApplyResponse);
                        ALog.i("RePurchaseVM", StringBuilderCache.release(sb));
                        MapModeKtxKt.runOnUiThread(coroutineScope, 0L, new ALambdaS279S0300000_4(contentPayCouponApplyResponse, rePurchaseVM, aweme, 40));
                    } else {
                        NextLiveData<C1694410u5M> nextLiveData = rePurchaseVM.e;
                        if (contentPayCouponApplyResponse != null) {
                            c1694410u5M = contentPayCouponApplyResponse.e;
                        }
                        C094Z.LJFF(nextLiveData, c1694410u5M);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("Popup_ applyCoupon error for ");
                        sb2.append(str4);
                        ALog.e("RePurchaseVM", StringBuilderCache.release(sb2));
                    }
                }
                return Unit.INSTANCE;
            }
        };
        this.L$0 = null;
        this.label = 2;
        if (((Flow) obj).collect(flowCollector, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
