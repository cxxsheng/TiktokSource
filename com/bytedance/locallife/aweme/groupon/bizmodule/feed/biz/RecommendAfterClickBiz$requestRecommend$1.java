package com.bytedance.locallife.aweme.groupon.bizmodule.feed.biz;

import X.C978490bSe;
import X.C983290baO;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.locallife.aweme.groupon.bizmodule.feed.biz.RecommendAfterClickBiz$requestRecommend$1", f = "RecommendAfterClickBiz.kt", i = {}, l = {175, 187}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class RecommendAfterClickBiz$requestRecommend$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ NearbyC2CardData $belowData;
    public final /* synthetic */ Map<String, Object> $commonParams;
    public final /* synthetic */ NearbyC2CardData $curData;
    public final /* synthetic */ C978490bSe $itemAroundInfo;
    public final /* synthetic */ String $requestId;
    public int label;
    public final /* synthetic */ C983290baO this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendAfterClickBiz$requestRecommend$1(C983290baO c983290baO, C978490bSe c978490bSe, NearbyC2CardData nearbyC2CardData, NearbyC2CardData nearbyC2CardData2, Map<String, ? extends Object> map, String str, Continuation<? super RecommendAfterClickBiz$requestRecommend$1> continuation) {
        super(2, continuation);
        this.this$0 = c983290baO;
        this.$itemAroundInfo = c978490bSe;
        this.$curData = nearbyC2CardData;
        this.$belowData = nearbyC2CardData2;
        this.$commonParams = map;
        this.$requestId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecommendAfterClickBiz$requestRecommend$1(this.this$0, this.$itemAroundInfo, this.$curData, this.$belowData, this.$commonParams, this.$requestId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(24:0|2|(1:(1:(3:6|7|8)(2:49|50))(1:12))(2:9|(1:11))|13|(1:15)(1:23)|16|(1:18)|19|(1:21)|22|51|24|(1:26)|27|(1:29)(1:30)|31|(1:33)(1:35)|34|(1:37)|38|41|(2:43|(2:45|(1:47)))(1:48)|7|8) */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00c6, code lost:
    
        r8 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00c7, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r8, "c.s.a.u.aw.bi.com.tab16.tab23", "retabnotfocl", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        r1 = new X.C09IA(r8);
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 269
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.bizmodule.feed.biz.RecommendAfterClickBiz$requestRecommend$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
