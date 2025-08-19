package com.ss.android.ugc.aweme.back_ground_play.datasource;

import X.AbstractC1231150i2A;
import X.C1231160i2B;
import androidx.lifecycle.ViewModelKt;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* loaded from: classes20.dex */
public final class BgPlayAwemeRecommendFlow extends AbstractC1231150i2A {
    public static final BgPlayAwemeRecommendFlow i = new BgPlayAwemeRecommendFlow();
    public static final String j = "BgPlayAwemeRecommendFlow";
    public static final int k = 6;
    public static final Lazy l = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(29));

    /* renamed from: m, reason: collision with root package name */
    public static final C1231160i2B f8613m = new C1231160i2B(CoroutineExceptionHandler.Key);

    public final void Yk1(HashMap<String, Object> map) {
        this.c = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), f8613m, null, new BgPlayAwemeRecommendFlow$doLoadMoreDownwards$1(null, null), 2, null);
    }

    public final void Zk1(HashMap<String, Object> map) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), f8613m, null, new BgPlayAwemeRecommendFlow$doRefresh$1(null, null), 2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object al1(java.lang.String r8, java.util.HashMap<java.lang.String, java.lang.Object> r9, kotlin.coroutines.Continuation<? super com.ss.android.ugc.aweme.feed.model.FeedItemList> r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof com.ss.android.ugc.aweme.back_ground_play.datasource.BgPlayAwemeRecommendFlow$request$1
            if (r0 == 0) goto L25
            r6 = r10
            com.ss.android.ugc.aweme.back_ground_play.datasource.BgPlayAwemeRecommendFlow$request$1 r6 = (com.ss.android.ugc.aweme.back_ground_play.datasource.BgPlayAwemeRecommendFlow$request$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L25
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r4 = r6.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r2 = 1
            r5 = 0
            if (r0 == 0) goto L33
            if (r0 != r2) goto L2b
            java.lang.Object r2 = r6.L$0
            X.0i2A r2 = (X.AbstractC1231150i2A) r2
            goto L4c
        L25:
            com.ss.android.ugc.aweme.back_ground_play.datasource.BgPlayAwemeRecommendFlow$request$1 r6 = new com.ss.android.ugc.aweme.back_ground_play.datasource.BgPlayAwemeRecommendFlow$request$1
            r6.<init>(r7, r10)
            goto L12
        L2b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L33:
            kotlin.ResultKt.throwOnFailure(r4)
            kotlinx.coroutines.CoroutineDispatcher r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()     // Catch: java.lang.Exception -> L63
            com.ss.android.ugc.aweme.back_ground_play.datasource.BgPlayAwemeRecommendFlow$request$response$1 r0 = new com.ss.android.ugc.aweme.back_ground_play.datasource.BgPlayAwemeRecommendFlow$request$response$1     // Catch: java.lang.Exception -> L63
            r0.<init>(r5)     // Catch: java.lang.Exception -> L63
            r6.L$0 = r7     // Catch: java.lang.Exception -> L63
            r6.label = r2     // Catch: java.lang.Exception -> L63
            java.lang.Object r4 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r6)     // Catch: java.lang.Exception -> L63
            if (r4 != r3) goto L4a
            return r3
        L4a:
            r2 = r7
            goto L4f
        L4c:
            kotlin.ResultKt.throwOnFailure(r4)     // Catch: java.lang.Exception -> L63
        L4f:
            com.ss.android.ugc.aweme.feed.model.FeedItemList r4 = (com.ss.android.ugc.aweme.feed.model.FeedItemList) r4     // Catch: java.lang.Exception -> L63
            int r0 = r4.status_code     // Catch: java.lang.Exception -> L63
            if (r0 != 0) goto L62
            long r0 = r4.getMaxCursor()     // Catch: java.lang.Exception -> L63
            r2.a = r0     // Catch: java.lang.Exception -> L63
            long r0 = r4.getMinCursor()     // Catch: java.lang.Exception -> L63
            r2.b = r0     // Catch: java.lang.Exception -> L63
            return r4
        L62:
            return r5
        L63:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.bac7.dat3.BgPlayAwemeRecommendFlow"
            java.lang.String r0 = "re"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.String r2 = com.ss.android.ugc.aweme.back_ground_play.datasource.BgPlayAwemeRecommendFlow.j
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "request exception: "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r2, r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.back_ground_play.datasource.BgPlayAwemeRecommendFlow.al1(java.lang.String, java.util.HashMap, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
