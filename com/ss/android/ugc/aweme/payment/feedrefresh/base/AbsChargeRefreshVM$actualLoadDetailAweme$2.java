package com.ss.android.ugc.aweme.payment.feedrefresh.base;

import X.C1681050tjo;
import X.C1681230tk6;
import X.C1693090u3E;
import X.C1693640u47;
import X.C1695620u7J;
import X.C1972707hK;
import X.C882420Ycn;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.payment.experiment.FeedPaymentLoadDataAvailableExperiment;
import java.util.Map;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsChargeRefreshVM$actualLoadDetailAweme$2", f = "AbsChargeRefreshVM.kt", i = {}, l = {142}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes28.dex */
public final class AbsChargeRefreshVM$actualLoadDetailAweme$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C1681050tjo>, Object> {
    public final /* synthetic */ String $aid;
    public final /* synthetic */ Aweme $aweme;
    public final /* synthetic */ Map<String, String> $extra;
    public final /* synthetic */ FeedParam $feedParam;
    public final /* synthetic */ C1693640u47 $payResult;
    public int label;
    public final /* synthetic */ C1681230tk6 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsChargeRefreshVM$actualLoadDetailAweme$2(C1681230tk6 c1681230tk6, String str, Aweme aweme, Map<String, String> map, FeedParam feedParam, C1693640u47 c1693640u47, Continuation<? super AbsChargeRefreshVM$actualLoadDetailAweme$2> continuation) {
        super(2, continuation);
        this.this$0 = c1681230tk6;
        this.$aid = str;
        this.$aweme = aweme;
        this.$extra = map;
        this.$feedParam = feedParam;
        this.$payResult = c1693640u47;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AbsChargeRefreshVM$actualLoadDetailAweme$2(this.this$0, this.$aid, this.$aweme, this.$extra, this.$feedParam, this.$payResult, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C1681050tjo> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String requestId;
        String requestId2;
        Object objCl1 = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objCl1);
            } else {
                ResultKt.throwOnFailure(objCl1);
                C1681230tk6 c1681230tk6 = this.this$0;
                String str = this.$aid;
                Aweme aweme = this.$aweme;
                this.label = 1;
                objCl1 = c1681230tk6.cl1(aweme, str, this);
                if (objCl1 == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            Aweme aweme2 = (Aweme) objCl1;
            C882420Ycn c882420Ycn = C1972707hK.LIZ;
            if (aweme2 != null) {
                requestId = aweme2.getRequestId();
            } else {
                requestId = null;
            }
            LogPbBean logPbBean = new LogPbBean();
            if (aweme2 == null) {
                requestId2 = null;
            } else {
                requestId2 = aweme2.getRequestId();
            }
            logPbBean.setImprId(requestId2);
            c882420Ycn.LJII(logPbBean, requestId);
            if (!((Boolean) FeedPaymentLoadDataAvailableExperiment.LIZ.getValue()).booleanValue() && C1693090u3E.LJIIJ(aweme2)) {
                AwemeService.LJIJI().LLIIIZ(aweme2);
            }
            int iBl1 = this.this$0.bl1(this.$aid, this.$aweme, aweme2, this.$extra, this.$feedParam, this.$payResult, false);
            if (iBl1 == 1) {
                C1681230tk6 c1681230tk62 = this.this$0;
                RuntimeException runtimeException = new RuntimeException("queryAweme is not available for replacement conditions");
                FeedParam feedParam = this.$feedParam;
                c1681230tk62.getClass();
                return C1681230tk6.Yk1(false, aweme2, runtimeException, feedParam);
            }
            if (iBl1 == 2) {
                C1681230tk6 c1681230tk63 = this.this$0;
                ApiServerException apiServerException = new ApiServerException(4);
                apiServerException.setErrorMsg("queryAweme is null");
                FeedParam feedParam2 = this.$feedParam;
                c1681230tk63.getClass();
                return C1681230tk6.Yk1(false, null, apiServerException, feedParam2);
            }
            C1681230tk6 c1681230tk64 = this.this$0;
            FeedParam feedParam3 = this.$feedParam;
            c1681230tk64.getClass();
            return C1681230tk6.Yk1(true, aweme2, null, feedParam3);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.feedrefresh.ba.AbsChargeRefreshVM$actualLoadDetailAweme$2", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            String str2 = this.this$0.k;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("queryAweme exception msg: ");
            sb.append(e.getMessage());
            ALog.e(str2, StringBuilderCache.release(sb));
            C1681230tk6 c1681230tk65 = this.this$0;
            C1693640u47 c1693640u47 = this.$payResult;
            FeedParam feedParam4 = this.$feedParam;
            c1681230tk65.getClass();
            if (C1681230tk6.al1(c1693640u47, feedParam4)) {
                Pair[] pairArr = new Pair[2];
                String message = e.getMessage();
                if (message == null) {
                    message = "";
                }
                pairArr[0] = TuplesKt.to("error_msg", message);
                pairArr[1] = TuplesKt.to("request_simple_data", "0");
                Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
                Map<String, String> map = this.$extra;
                if (map != null) {
                    mapMutableMapOf.putAll(map);
                }
                C1695620u7J.LIZIZ.LJIIIIZZ(this.$aweme, mapMutableMapOf);
            }
            C1681230tk6 c1681230tk66 = this.this$0;
            FeedParam feedParam5 = this.$feedParam;
            c1681230tk66.getClass();
            return C1681230tk6.Yk1(false, null, e, feedParam5);
        }
    }
}
