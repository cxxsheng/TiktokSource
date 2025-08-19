package com.bytedance.locallife.aweme.groupon.guesslike.biz.recommendafter;

import X.C978500bSf;
import X.C983300baP;
import X.C992170boi;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.locallife.aweme.groupon.guesslike.biz.recommendafter.RecommendAfterClickPlugin$requestRecommend$3", f = "RecommendAfterClickPlugin.kt", i = {}, l = {185, CameraPositionSearchWaitTime.DEFAULT}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class RecommendAfterClickPlugin$requestRecommend$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C992170boi $belowVM;
    public final /* synthetic */ Map<String, Object> $commonParams;
    public final /* synthetic */ C992170boi $curVM;
    public final /* synthetic */ C978500bSf $itemAroundInfo;
    public final /* synthetic */ String $requestId;
    public int label;
    public final /* synthetic */ C983300baP this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendAfterClickPlugin$requestRecommend$3(C983300baP c983300baP, C978500bSf c978500bSf, C992170boi c992170boi, C992170boi c992170boi2, Map<String, Object> map, String str, Continuation<? super RecommendAfterClickPlugin$requestRecommend$3> continuation) {
        super(2, continuation);
        this.this$0 = c983300baP;
        this.$itemAroundInfo = c978500bSf;
        this.$curVM = c992170boi;
        this.$belowVM = c992170boi2;
        this.$commonParams = map;
        this.$requestId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecommendAfterClickPlugin$requestRecommend$3(this.this$0, this.$itemAroundInfo, this.$curVM, this.$belowVM, this.$commonParams, this.$requestId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(22:0|2|(1:(1:(3:6|7|8)(2:46|47))(1:12))(2:9|(1:11))|13|(1:15)(1:28)|16|(1:18)|19|(1:21)|22|(1:26)|27|48|29|(1:31)|32|(1:34)|35|38|(2:40|(2:42|(1:44)))(1:45)|7|8) */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00aa, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00ab, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, "c.s.a.u.aw.bi.com.tab16.rec162", "rerec2affocl", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        r1 = new X.C09IA(r4);
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 245
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.guesslike.biz.recommendafter.RecommendAfterClickPlugin$requestRecommend$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
