package com.ss.android.ugc.aweme.listen.v2.datasource;

import X.AbstractC20195513tO;
import X.C1231080i23;
import X.C1231120i27;
import X.C20140813kZ;
import X.C554320Lhr;
import X.C554370Lhw;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelKt;
import com.ss.android.ugc.aweme.listen.v2.viewmodel.ListenAwemeFragmentVM;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.AFLambdaS384S0000000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.Job;

/* loaded from: classes20.dex */
public final class ListenAwemeRecommendFlow extends AbstractC20195513tO {
    public long A;
    public boolean B;
    public long C;
    public long D;
    public Job E;
    public final C1231120i27 F;
    public final C1231080i23 G;
    public final Fragment x;
    public final Lazy y;
    public final Lazy z;

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void ll1(HashMap<String, Object> map) {
    }

    public final ListenAwemeFragmentVM Il1() {
        return (ListenAwemeFragmentVM) this.z.getValue();
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final C554370Lhw<C20140813kZ> ql1() {
        final AFLambdaS384S0000000_26 aFLambdaS384S0000000_26 = AFLambdaS384S0000000_26.get$arr$(66);
        return new C554370Lhw<C20140813kZ>(aFLambdaS384S0000000_26) { // from class: com.ss.android.ugc.aweme.listen.v2.datasource.ListenAwemeRecommendFlow$initDataSet$1
            @Override // X.C554370Lhw
            public final void LIZ(C20140813kZ c20140813kZ) {
                C20140813kZ item = c20140813kZ;
                Intrinsics.checkNotNullParameter(item, "item");
                this.LIZLLL.Hl1(item);
            }

            @Override // X.C554370Lhw
            public final void LIZLLL(List<C20140813kZ> list) {
                Intrinsics.checkNotNullParameter(list, "list");
                CollectionsKt__MutableCollectionsKt.removeAll((List) list, (Function1) AFLambdaS384S0000000_26.get$arr$(65));
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void kl1(HashMap<String, Object> map) {
        this.E = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), this.G, null, new ListenAwemeRecommendFlow$doLoadMoreDownwards$1(this, map, null), 2, null);
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void ml1(HashMap<String, Object> map) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), this.G, null, new ListenAwemeRecommendFlow$doRefresh$1(this, map, null), 2, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ListenAwemeRecommendFlow(Fragment fragment, C20140813kZ c20140813kZ) {
        super(new C554320Lhr(true, false, false, false, 26));
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.x = fragment;
        this.y = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(433));
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 358));
        this.A = -1L;
        this.F = new C1231120i27("/aweme/v1/listen/feed/");
        this.G = new C1231080i23(CoroutineExceptionHandler.Key, this);
        ArrayList arrayList = new ArrayList();
        if (c20140813kZ != null) {
            arrayList.add(c20140813kZ);
        }
        Gl1(arrayList, true, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object Jl1(java.lang.String r16, java.util.HashMap<java.lang.String, java.lang.Object> r17, kotlin.coroutines.Continuation<? super com.ss.android.ugc.aweme.feed.model.FeedItemList> r18) {
        /*
            r15 = this;
            r4 = r18
            r12 = r16
            boolean r0 = r4 instanceof com.ss.android.ugc.aweme.listen.v2.datasource.ListenAwemeRecommendFlow$request$1
            if (r0 == 0) goto L2f
            r3 = r4
            com.ss.android.ugc.aweme.listen.v2.datasource.ListenAwemeRecommendFlow$request$1 r3 = (com.ss.android.ugc.aweme.listen.v2.datasource.ListenAwemeRecommendFlow$request$1) r3
            int r2 = r3.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L2f
            int r2 = r2 - r1
            r3.label = r2
        L16:
            java.lang.Object r7 = r3.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r3.label
            java.lang.String r5 = "ListenAwemeRecommendFlow"
            r11 = 1
            r4 = 0
            if (r0 == 0) goto L3d
            if (r0 != r11) goto L35
            java.lang.Object r12 = r3.L$1
            java.lang.String r12 = (java.lang.String) r12
            java.lang.Object r6 = r3.L$0
            com.ss.android.ugc.aweme.listen.v2.datasource.ListenAwemeRecommendFlow r6 = (com.ss.android.ugc.aweme.listen.v2.datasource.ListenAwemeRecommendFlow) r6
            goto L5a
        L2f:
            com.ss.android.ugc.aweme.listen.v2.datasource.ListenAwemeRecommendFlow$request$1 r3 = new com.ss.android.ugc.aweme.listen.v2.datasource.ListenAwemeRecommendFlow$request$1
            r3.<init>(r15, r4)
            goto L16
        L35:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L3d:
            kotlin.ResultKt.throwOnFailure(r7)
            kotlinx.coroutines.CoroutineDispatcher r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()     // Catch: java.lang.Exception -> Lbe
            com.ss.android.ugc.aweme.listen.v2.datasource.ListenAwemeRecommendFlow$request$response$1 r0 = new com.ss.android.ugc.aweme.listen.v2.datasource.ListenAwemeRecommendFlow$request$response$1     // Catch: java.lang.Exception -> Lbe
            r6 = r17
            r0.<init>(r15, r12, r6, r4)     // Catch: java.lang.Exception -> Lbe
            r3.L$0 = r15     // Catch: java.lang.Exception -> Lbe
            r3.L$1 = r12     // Catch: java.lang.Exception -> Lbe
            r3.label = r11     // Catch: java.lang.Exception -> Lbe
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r3)     // Catch: java.lang.Exception -> Lbe
            if (r7 != r2) goto L58
            return r2
        L58:
            r6 = r15
            goto L5d
        L5a:
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Exception -> Lbe
        L5d:
            com.ss.android.ugc.aweme.feed.model.FeedItemList r7 = (com.ss.android.ugc.aweme.feed.model.FeedItemList) r7     // Catch: java.lang.Exception -> Lbe
            long r9 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> Lbe
            long r2 = r6.A     // Catch: java.lang.Exception -> Lbe
            r0 = -1
            r6.A = r0     // Catch: java.lang.Exception -> Lbe
            long r9 = r9 - r2
            java.util.List r0 = r7.getItems()     // Catch: java.lang.Exception -> Lbe
            if (r0 != 0) goto L71
            r11 = 0
        L71:
            int r8 = r7.status_code     // Catch: java.lang.Exception -> Lbe
            java.lang.String r13 = r7.status_msg     // Catch: java.lang.Exception -> Lbe
            com.ss.android.ugc.aweme.feed.model.LogPbBean r0 = r7.getLogPb()     // Catch: java.lang.Exception -> Lbe
            if (r0 == 0) goto Lae
            java.lang.String r14 = r0.getImprId()     // Catch: java.lang.Exception -> Lbe
        L7f:
            X.C20139813kP.LJIILIIL(r8, r9, r11, r12, r13, r14)     // Catch: java.lang.Exception -> Lbe
            X.0i27 r0 = r6.F     // Catch: java.lang.Exception -> Lbe
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7)     // Catch: java.lang.Exception -> Lbe
            r0.LIZ(r7)     // Catch: java.lang.Exception -> Lbe
            int r0 = r7.status_code     // Catch: java.lang.Exception -> Lbe
            if (r0 == 0) goto Lb1
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Exception -> Lbe
            java.lang.String r0 = "ListenAwemeRecommendFlow api failed status:"
            r1.append(r0)     // Catch: java.lang.Exception -> Lbe
            int r0 = r7.status_code     // Catch: java.lang.Exception -> Lbe
            r1.append(r0)     // Catch: java.lang.Exception -> Lbe
            java.lang.String r0 = ", msg: "
            r1.append(r0)     // Catch: java.lang.Exception -> Lbe
            java.lang.String r0 = r7.status_msg     // Catch: java.lang.Exception -> Lbe
            r1.append(r0)     // Catch: java.lang.Exception -> Lbe
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Exception -> Lbe
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r5, r0)     // Catch: java.lang.Exception -> Lbe
            goto Lb0
        Lae:
            r14 = r4
            goto L7f
        Lb0:
            return r4
        Lb1:
            long r0 = r7.getMaxCursor()     // Catch: java.lang.Exception -> Lbe
            r6.C = r0     // Catch: java.lang.Exception -> Lbe
            long r0 = r7.getMinCursor()     // Catch: java.lang.Exception -> Lbe
            r6.D = r0     // Catch: java.lang.Exception -> Lbe
            return r7
        Lbe:
            r6 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.lis1.v2.dat3.ListenAwemeRecommendFlow"
            java.lang.String r0 = "re"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r6, r1, r0, r3, r2)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "request exception: "
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r5, r0)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.listen.v2.datasource.ListenAwemeRecommendFlow.Jl1(java.lang.String, java.util.HashMap, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
