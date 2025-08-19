package com.ss.android.ugc.aweme.listen.v2.datasource;

import X.AbstractC20195513tO;
import X.C1231010i1w;
import X.C20140813kZ;
import X.C554320Lhr;
import X.C554370Lhw;
import androidx.lifecycle.ViewModelKt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.AFLambdaS384S0000000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.Job;

/* loaded from: classes20.dex */
public final class ListenAwemeFavoriteFlow extends AbstractC20195513tO {
    public Job A;
    public final Lazy B;
    public final C1231010i1w C;
    public final Lazy x;
    public final Set<String> y;
    public long z;

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void ll1(HashMap<String, Object> map) {
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final C554370Lhw<C20140813kZ> ql1() {
        final AFLambdaS384S0000000_26 aFLambdaS384S0000000_26 = AFLambdaS384S0000000_26.get$arr$(56);
        return new C554370Lhw<C20140813kZ>(aFLambdaS384S0000000_26) { // from class: com.ss.android.ugc.aweme.listen.v2.datasource.ListenAwemeFavoriteFlow$initDataSet$1
            @Override // X.C554370Lhw
            public final void LIZ(C20140813kZ c20140813kZ) {
                C20140813kZ item = c20140813kZ;
                Intrinsics.checkNotNullParameter(item, "item");
                this.LIZLLL.Hl1(item);
            }

            @Override // X.C554370Lhw
            public final void LIZLLL(List<C20140813kZ> list) {
                Intrinsics.checkNotNullParameter(list, "list");
                CollectionsKt__MutableCollectionsKt.removeAll((List) list, (Function1) AFLambdaS384S0000000_26.get$arr$(55));
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void kl1(HashMap<String, Object> map) {
        this.A = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), this.C, null, new ListenAwemeFavoriteFlow$doLoadMoreDownwards$1(this, map, null), 2, null);
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void ml1(HashMap<String, Object> map) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), this.C, null, new ListenAwemeFavoriteFlow$doRefresh$1(this, map, null), 2, null);
    }

    public ListenAwemeFavoriteFlow(boolean z) {
        super(new C554320Lhr(z, false, false, false, 10));
        this.x = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(427));
        this.y = new LinkedHashSet();
        this.B = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(428));
        this.C = new C1231010i1w(CoroutineExceptionHandler.Key, this);
        Gl1(new ArrayList(), true, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object Il1(java.lang.String r8, java.util.HashMap<java.lang.String, java.lang.Object> r9, kotlin.coroutines.Continuation<? super com.ss.android.ugc.aweme.feed.model.FeedItemList> r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof com.ss.android.ugc.aweme.listen.v2.datasource.ListenAwemeFavoriteFlow$request$1
            if (r0 == 0) goto L25
            r6 = r10
            com.ss.android.ugc.aweme.listen.v2.datasource.ListenAwemeFavoriteFlow$request$1 r6 = (com.ss.android.ugc.aweme.listen.v2.datasource.ListenAwemeFavoriteFlow$request$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L25
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r3 = r6.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r2 = 1
            r5 = 0
            if (r0 == 0) goto L33
            if (r0 != r2) goto L2b
            java.lang.Object r2 = r6.L$0
            com.ss.android.ugc.aweme.listen.v2.datasource.ListenAwemeFavoriteFlow r2 = (com.ss.android.ugc.aweme.listen.v2.datasource.ListenAwemeFavoriteFlow) r2
            goto L4c
        L25:
            com.ss.android.ugc.aweme.listen.v2.datasource.ListenAwemeFavoriteFlow$request$1 r6 = new com.ss.android.ugc.aweme.listen.v2.datasource.ListenAwemeFavoriteFlow$request$1
            r6.<init>(r7, r10)
            goto L12
        L2b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L33:
            kotlin.ResultKt.throwOnFailure(r3)
            kotlinx.coroutines.CoroutineDispatcher r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()     // Catch: java.lang.Exception -> L8c
            com.ss.android.ugc.aweme.listen.v2.datasource.ListenAwemeFavoriteFlow$request$response$1 r0 = new com.ss.android.ugc.aweme.listen.v2.datasource.ListenAwemeFavoriteFlow$request$response$1     // Catch: java.lang.Exception -> L8c
            r0.<init>(r7, r8, r9, r5)     // Catch: java.lang.Exception -> L8c
            r6.L$0 = r7     // Catch: java.lang.Exception -> L8c
            r6.label = r2     // Catch: java.lang.Exception -> L8c
            java.lang.Object r3 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r6)     // Catch: java.lang.Exception -> L8c
            if (r3 != r4) goto L4a
            return r4
        L4a:
            r2 = r7
            goto L4f
        L4c:
            kotlin.ResultKt.throwOnFailure(r3)     // Catch: java.lang.Exception -> L8c
        L4f:
            com.ss.android.ugc.aweme.feed.model.FeedItemList r3 = (com.ss.android.ugc.aweme.feed.model.FeedItemList) r3     // Catch: java.lang.Exception -> L8c
            kotlin.Lazy r0 = r2.B     // Catch: java.lang.Exception -> L8c
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Exception -> L8c
            X.0i27 r0 = (X.C1231120i27) r0     // Catch: java.lang.Exception -> L8c
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)     // Catch: java.lang.Exception -> L8c
            r0.LIZ(r3)     // Catch: java.lang.Exception -> L8c
            int r0 = r3.status_code     // Catch: java.lang.Exception -> L8c
            if (r0 == 0) goto L85
            java.lang.String r2 = "ListenAwemeRecommendFlow"
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Exception -> L8c
            java.lang.String r0 = "ListenAwemeRecommendFlow api failed status:"
            r1.append(r0)     // Catch: java.lang.Exception -> L8c
            int r0 = r3.status_code     // Catch: java.lang.Exception -> L8c
            r1.append(r0)     // Catch: java.lang.Exception -> L8c
            java.lang.String r0 = ", msg: "
            r1.append(r0)     // Catch: java.lang.Exception -> L8c
            java.lang.String r0 = r3.status_msg     // Catch: java.lang.Exception -> L8c
            r1.append(r0)     // Catch: java.lang.Exception -> L8c
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Exception -> L8c
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r2, r0)     // Catch: java.lang.Exception -> L8c
            return r5
        L85:
            long r0 = r3.getCursor()     // Catch: java.lang.Exception -> L8c
            r2.z = r0     // Catch: java.lang.Exception -> L8c
            return r3
        L8c:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.lis1.v2.dat3.ListenAwemeFavoriteFlow"
            java.lang.String r2 = "re"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "request exception: "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "ListenAwemeFavoriteUnFinishFlow"
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r0, r1)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.listen.v2.datasource.ListenAwemeFavoriteFlow.Il1(java.lang.String, java.util.HashMap, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
