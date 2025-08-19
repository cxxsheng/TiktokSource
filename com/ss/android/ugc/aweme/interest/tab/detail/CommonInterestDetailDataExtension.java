package com.ss.android.ugc.aweme.interest.tab.detail;

import X.C01XK;
import X.C0M0H;
import X.C1231580i2r;
import X.C1231950i3S;
import X.C1294110jfi;
import X.C14HE;
import X.C19343610fH;
import X.C1BH6;
import X.C1BHI;
import X.C2002107m4;
import X.C920003bv;
import X.InterfaceC1659530tB6;
import X.InterfaceC2137908Ja;
import com.ss.android.ugc.aweme.c2feed.api.C2RecommendApi;
import com.ss.android.ugc.aweme.c2feed.exp.C2RecFeedListFpsOpt;
import com.ss.android.ugc.aweme.c2feed.helper.DataUtils;
import com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2VariableStore;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.ALambdaS857S0100000_26;

/* loaded from: classes42.dex */
public final class CommonInterestDetailDataExtension extends CommonDataExtension<FeedParam, C1231950i3S> {
    public static final C1BHI Companion = new Object() { // from class: X.1BHI
    };
    public String interestLabel;
    public long maxCursor;
    public long minCursor;
    public int requestTimes;
    public boolean haseMore = true;
    public C1231580i2r<String> interestItemsForRequest = new C1231580i2r<>(20);
    public final Lazy awemeChangeListener$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS857S0100000_26(this, 352));
    public final Lazy api$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(964));

    @DebugMetadata(c = "com.ss.android.ugc.aweme.interest.tab.detail.CommonInterestDetailDataExtension", f = "CommonInterestDetailDataExtension.kt", i = {}, l = {81}, m = "doRequest", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.interest.tab.detail.CommonInterestDetailDataExtension$doRequest$1, reason: invalid class name */
    /* loaded from: classes20.dex */
    public static final class AnonymousClass1 extends ContinuationImpl {
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CommonInterestDetailDataExtension.this.doRequest(false, this);
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasLatest() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasMore() {
        return this.haseMore;
    }

    private final InterfaceC2137908Ja getAwemeChangeListener() {
        return (InterfaceC2137908Ja) this.awemeChangeListener$delegate.getValue();
    }

    public final C2RecommendApi getApi() {
        return (C2RecommendApi) this.api$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public C0M0H getDetailDataConfig() {
        C0M0H c0m0h = new C0M0H();
        c0m0h.LIZJ = true;
        return c0m0h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public List<Aweme> initData() {
        String str;
        List<String> list;
        this.haseMore = true;
        C1231950i3S injectData = getInjectData();
        if (injectData != null) {
            str = injectData.LIZ;
        } else {
            str = null;
        }
        this.interestLabel = str;
        C2002107m4.Yk1(getDetailFeedContext().getActivity(), getDetailFeedContext().getActivity(), getAwemeChangeListener());
        C1231950i3S injectData2 = getInjectData();
        if (injectData2 != null && (list = injectData2.LJFF) != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                this.interestItemsForRequest.LIZ(it.next());
            }
        }
        C1231950i3S injectData3 = getInjectData();
        if (injectData3 == null) {
            return null;
        }
        return injectData3.LIZJ;
    }

    public final C1BH6 createRequestParams() {
        String str;
        int itemCount;
        IFeedDataContext iFeedDataContextFeedDataContext;
        Aweme aweme;
        C1231950i3S injectData = getInjectData();
        String aid = null;
        if (injectData == null || (str = injectData.LIZLLL) == null) {
            str = "";
        }
        C1BH6 c1bh6 = new C1BH6(0);
        c1bh6.d = Long.valueOf(this.maxCursor);
        c1bh6.e = Long.valueOf(this.minCursor);
        c1bh6.f = 12;
        Lazy lazy = DataUtils.LIZ;
        c1bh6.i = Double.valueOf(DataUtils.LIZ());
        if (C2RecFeedListFpsOpt.LIZIZ()) {
            c1bh6.n = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(316));
            c1bh6.o = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(367));
        } else {
            c1bh6.l = Integer.valueOf(C19343610fH.LIZIZ.LIZIZ().LIZIZ());
            c1bh6.f4600m = Integer.valueOf(C1294110jfi.LIZIZ());
        }
        int i = C14HE.LJIIL;
        C920003bv.LIZ.getClass();
        c1bh6.p = Integer.valueOf(C14HE.LJIILL());
        c1bh6.u = 0;
        C2VariableStore.INSTANCE.getClass();
        c1bh6.v = C2VariableStore.LJIILLIIL(str);
        C1231950i3S injectData2 = getInjectData();
        if (injectData2 != null && (aweme = injectData2.LIZIZ) != null) {
            aid = aweme.getAid();
        }
        c1bh6.w = aid;
        c1bh6.x = Boolean.valueOf(C2VariableStore.LJIIIZ(str).LJIIIZ);
        c1bh6.y = C2VariableStore.LJIILIIL(str);
        c1bh6.z = C2VariableStore.LJIILL(str);
        c1bh6.D = Integer.valueOf(this.requestTimes);
        InterfaceC1659530tB6 feedContextNullable = getDetailFeedContext().getFeedContextNullable();
        if (feedContextNullable != null && (iFeedDataContextFeedDataContext = feedContextNullable.feedDataContext()) != null) {
            itemCount = iFeedDataContextFeedDataContext.getItemCount();
        } else {
            itemCount = 1;
        }
        c1bh6.E = Integer.valueOf(itemCount - 1);
        c1bh6.F = 0;
        c1bh6.G = Boolean.FALSE;
        HashMap<String, Object> map = new HashMap<>();
        String str2 = this.interestLabel;
        if (str2 != null) {
            map.put("interest_point", str2);
        }
        map.put("interest_place_items", C01XK.LIZ(this.interestItemsForRequest.LIZ));
        c1bh6.B = map;
        return c1bh6;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension
    public Object doLoadMore(Continuation<? super List<? extends Aweme>> continuation) {
        return doRequest(false, continuation);
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension
    public Object doRefresh(Continuation<? super List<? extends Aweme>> continuation) {
        this.maxCursor = 0L;
        this.minCursor = 0L;
        return doRequest(true, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object doRequest(boolean r8, kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme>> r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.ss.android.ugc.aweme.interest.tab.detail.CommonInterestDetailDataExtension.AnonymousClass1
            if (r0 == 0) goto L20
            r6 = r9
            com.ss.android.ugc.aweme.interest.tab.detail.CommonInterestDetailDataExtension$doRequest$1 r6 = (com.ss.android.ugc.aweme.interest.tab.detail.CommonInterestDetailDataExtension.AnonymousClass1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L20
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r1 = r6.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r4 = 1
            if (r0 == 0) goto L2e
            if (r0 != r4) goto L26
            goto L4f
        L20:
            com.ss.android.ugc.aweme.interest.tab.detail.CommonInterestDetailDataExtension$doRequest$1 r6 = new com.ss.android.ugc.aweme.interest.tab.detail.CommonInterestDetailDataExtension$doRequest$1
            r6.<init>(r9)
            goto L12
        L26:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L2e:
            kotlin.ResultKt.throwOnFailure(r1)
            int r0 = r7.requestTimes
            int r0 = r0 + 1
            r7.requestTimes = r0
            kotlinx.coroutines.CoroutineDispatcher r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()     // Catch: java.lang.Exception -> L55
            com.ss.android.ugc.aweme.interest.tab.detail.CommonInterestDetailDataExtension$doRequest$response$1 r2 = new com.ss.android.ugc.aweme.interest.tab.detail.CommonInterestDetailDataExtension$doRequest$response$1     // Catch: java.lang.Exception -> L55
            if (r8 == 0) goto L41
            r1 = 1
            goto L42
        L41:
            r1 = 0
        L42:
            r0 = 0
            r2.<init>(r7, r1, r0)     // Catch: java.lang.Exception -> L55
            r6.label = r4     // Catch: java.lang.Exception -> L55
            java.lang.Object r1 = kotlinx.coroutines.BuildersKt.withContext(r3, r2, r6)     // Catch: java.lang.Exception -> L55
            if (r1 != r5) goto L52
            return r5
        L4f:
            kotlin.ResultKt.throwOnFailure(r1)     // Catch: java.lang.Exception -> L55
        L52:
            java.util.List r1 = (java.util.List) r1     // Catch: java.lang.Exception -> L55
            return r1
        L55:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.int27.tab.de.CommonInterestDetailDataExtension"
            java.lang.String r0 = "dore"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.interest.tab.detail.CommonInterestDetailDataExtension.doRequest(boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
