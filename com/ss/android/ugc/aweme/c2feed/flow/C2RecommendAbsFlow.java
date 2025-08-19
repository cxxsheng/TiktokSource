package com.ss.android.ugc.aweme.c2feed.flow;

import X.AbstractC555750LkA;
import X.C1294110jfi;
import X.C14HE;
import X.C19343610fH;
import X.C1972707hK;
import X.C1B9D;
import X.C1BH6;
import X.C1BH7;
import X.C407720Frz;
import X.C552300Leb;
import X.C554320Lhr;
import X.C554370Lhw;
import X.C555740Lk9;
import X.C555760LkB;
import X.C826310WMw;
import X.C882420Ycn;
import X.C920003bv;
import X.InterfaceC551120Lch;
import android.os.SystemClock;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.SsResponse;
import com.ss.android.ugc.aweme.c2feed.api.C2RecommendApi;
import com.ss.android.ugc.aweme.c2feed.exp.C2RecFeedListFpsOpt;
import com.ss.android.ugc.aweme.c2feed.helper.DataUtils;
import com.ss.android.ugc.aweme.c2page.impl.service.C2FeedMobServiceImpl;
import com.ss.android.ugc.aweme.commercialize.service.FeedAdServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.local_test.services.IFeedDebugService;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2VariableStore;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;

/* loaded from: classes42.dex */
public abstract class C2RecommendAbsFlow extends AbstractC555750LkA<C1BH6, C407720Frz> {
    public final Lazy K;
    public long L;
    public long M;
    public long N;

    /* renamed from: O, reason: collision with root package name */
    public Call<FeedItemList> f8788O;
    public int P;

    public abstract int dm1();

    public abstract void em1();

    @Override // com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow
    public String getEventType() {
        return "homepage_square";
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final C554370Lhw ql1() {
        return new C407720Frz();
    }

    public C2RecommendAbsFlow() {
        this(null, new C554320Lhr(true, true, false, false, 16), new C555760LkB(null, null, null, false, false, 31));
    }

    public void Zl1() {
        Call<FeedItemList> call;
        Call<FeedItemList> call2 = this.f8788O;
        if (call2 != null && !call2.isCanceled() && (call = this.f8788O) != null) {
            call.cancel();
        }
        this.f8788O = null;
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow, com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void fl1() {
        super.fl1();
        Job job = this.E;
        if (job != null && job.isActive()) {
            Job job2 = this.E;
            if (job2 != null) {
                Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
            }
            this.E = null;
        }
        Zl1();
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow, com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void jl1() {
        super.jl1();
        Job job = this.F;
        if (job != null && job.isActive()) {
            Job job2 = this.F;
            if (job2 != null) {
                Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
            }
            this.F = null;
        }
        Zl1();
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow
    public void Ll1(HashMap<String, Object> map) {
        this.M = 0L;
        this.N = 0L;
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow, X.AbstractC552260LeX
    public void Fl1(List newData) {
        Intrinsics.checkNotNullParameter(newData, "newData");
        super.Fl1(newData);
        C2VariableStore c2VariableStore = C2VariableStore.INSTANCE;
        String eventType = getEventType();
        c2VariableStore.getClass();
        C2VariableStore.LIZIZ(eventType);
        C2VariableStore.LIZLLL(newData.size(), getEventType());
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow
    public final void Ml1(InterfaceC551120Lch requestParams) {
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        super.Ml1(requestParams);
        this.L = SystemClock.elapsedRealtime();
        this.P++;
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow
    public final InterfaceC551120Lch Nl1(HashMap map) {
        C1BH6 c1bh6Am1 = am1(map);
        c1bh6Am1.a = 4;
        c1bh6Am1.f = 12;
        c1bh6Am1.k = 2;
        return c1bh6Am1;
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow
    public final InterfaceC551120Lch Ol1(HashMap map) {
        C1BH6 c1bh6Am1 = am1(map);
        c1bh6Am1.a = 1;
        c1bh6Am1.f = 12;
        c1bh6Am1.k = 1;
        return c1bh6Am1;
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow
    /* renamed from: bm1, reason: merged with bridge method [inline-methods] */
    public FeedItemList Pl1(C1BH6 requestParams) {
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        SsResponse<FeedItemList> ssResponseCm1 = cm1(requestParams);
        if (ssResponseCm1 != null) {
            return ssResponseCm1.body();
        }
        return null;
    }

    public SsResponse<FeedItemList> cm1(C1BH6 requestParams) {
        SsResponse<FeedItemList> ssResponseExecute;
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        Call<FeedItemList> callLIZJ = C1BH7.LIZJ((C2RecommendApi) this.K.getValue(), requestParams, getEventType());
        this.f8788O = callLIZJ;
        if (callLIZJ != null) {
            ssResponseExecute = callLIZJ.execute();
        } else {
            ssResponseExecute = null;
        }
        C555740Lk9.LIZ(requestParams, ssResponseExecute);
        this.f8788O = null;
        return ssResponseExecute;
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow, com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public void ml1(HashMap<String, Object> map) {
        C2VariableStore c2VariableStore = C2VariableStore.INSTANCE;
        String eventType = getEventType();
        c2VariableStore.getClass();
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        C2VariableStore.LJIIIZ(eventType).LJJI = 0;
        String eventType2 = getEventType();
        Intrinsics.checkNotNullParameter(eventType2, "eventType");
        C2VariableStore.LJIIIZ(eventType2).LJJ = 0;
        super.ml1(map);
    }

    public C1BH6 am1(HashMap<String, Object> map) {
        String strLIZ;
        String feedDebugMockInfo;
        C1BH6 c1bh6 = new C1BH6(0);
        c1bh6.d = Long.valueOf(this.M);
        c1bh6.e = Long.valueOf(this.N);
        Lazy lazy = DataUtils.LIZ;
        c1bh6.i = Double.valueOf(DataUtils.LIZ());
        if (C2RecFeedListFpsOpt.LIZIZ()) {
            c1bh6.n = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(141));
            c1bh6.o = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(93));
        } else {
            c1bh6.l = Integer.valueOf(C19343610fH.LIZIZ.LIZIZ().LIZIZ());
            c1bh6.f4600m = Integer.valueOf(C1294110jfi.LIZIZ());
        }
        c1bh6.q = "[]";
        int i = C14HE.LJIIL;
        C920003bv.LIZ.getClass();
        c1bh6.p = Integer.valueOf(C14HE.LJIILL());
        if (((Boolean) DataUtils.LIZIZ.getValue()).booleanValue()) {
            strLIZ = C826310WMw.LIZ();
            Intrinsics.checkNotNullExpressionValue(strLIZ, "get(...)");
        } else {
            strLIZ = "";
        }
        c1bh6.r = strLIZ;
        IFeedDebugService iFeedDebugServiceFeedDebug = LocalTest.get().feedDebug();
        Object obj = null;
        if (iFeedDebugServiceFeedDebug != null) {
            feedDebugMockInfo = iFeedDebugServiceFeedDebug.getFeedDebugMockInfo();
        } else {
            feedDebugMockInfo = null;
        }
        c1bh6.s = feedDebugMockInfo;
        c1bh6.u = dm1();
        C2VariableStore c2VariableStore = C2VariableStore.INSTANCE;
        String eventType = getEventType();
        c2VariableStore.getClass();
        c1bh6.v = C2VariableStore.LJIILLIIL(eventType);
        String eventType2 = getEventType();
        Intrinsics.checkNotNullParameter(eventType2, "eventType");
        c1bh6.w = C2VariableStore.LJIIIZ(eventType2).LIZIZ;
        c1bh6.y = C2VariableStore.LJIILIIL(getEventType());
        String eventType3 = getEventType();
        Intrinsics.checkNotNullParameter(eventType3, "eventType");
        c1bh6.x = Boolean.valueOf(C2VariableStore.LJIIIZ(eventType3).LJIIIZ);
        c1bh6.z = C2VariableStore.LJIILL(getEventType());
        c1bh6.C = DataUtils.LJ();
        em1();
        c1bh6.F = 0;
        if (map != null) {
            obj = map.get("search_id_list");
        }
        c1bh6.f4598J = (String) obj;
        c1bh6.LIZIZ(map);
        return c1bh6;
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow
    /* renamed from: Yl1, reason: merged with bridge method [inline-methods] */
    public void Jl1(C1BH6 requestParams, FeedItemList feedItemList) {
        String requestId;
        int size;
        String str;
        List<Aweme> items;
        List<Aweme> items2;
        LogPbBean logPb;
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        super.Jl1(requestParams, feedItemList);
        LogPbBean logPb2 = null;
        if (feedItemList == null || ((requestId = feedItemList.getRequestId()) == null && ((logPb = feedItemList.getLogPb()) == null || (requestId = logPb.getImprId()) == null))) {
            requestId = "";
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i = requestParams.u;
        if (feedItemList != null) {
            size = feedItemList.size();
        } else {
            size = 10;
        }
        int i2 = requestParams.a;
        boolean zAreEqual = Intrinsics.areEqual(requestParams.L, Boolean.TRUE);
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.L;
        if (i == 0) {
            str = "inner";
        } else {
            str = "outer";
        }
        C2FeedMobServiceImpl.LIZLLL().LIZ(str, size, i2, zAreEqual, jElapsedRealtime, this.P, "");
        if (feedItemList != null && (items2 = feedItemList.getItems()) != null) {
            for (Aweme aweme : items2) {
                aweme.setRequestId(requestId);
                Intrinsics.checkNotNull(aweme);
                C552300Leb.LJFF(jCurrentTimeMillis, aweme);
            }
        }
        C882420Ycn c882420Ycn = C1972707hK.LIZ;
        if (feedItemList != null) {
            logPb2 = feedItemList.getLogPb();
        }
        c882420Ycn.LJII(logPb2, requestId);
        if (feedItemList != null && (items = feedItemList.getItems()) != null) {
            FeedAdServiceImpl.LIZLLL().LIZJ(-1, items);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2RecommendAbsFlow(C1B9D c1b9d, C554320Lhr config, C555760LkB c2Config) {
        Aweme aweme;
        super(c1b9d, config, c2Config);
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(c2Config, "c2Config");
        this.K = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(471));
        this.L = -1L;
        if (c1b9d != null && (aweme = c1b9d.b) != null) {
            pl1(CollectionsKt__CollectionsKt.mutableListOf(aweme), true, false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0044  */
    @Override // com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow
    /* renamed from: fm1, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void Ul1(X.C1BH6 r5, com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow r6, com.ss.android.ugc.aweme.feed.model.FeedItemList r7) {
        /*
            r4 = this;
            java.lang.String r0 = "response"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "flow"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "requestParams"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            super.Ul1(r5, r6, r7)
            java.util.List r0 = r7.getItems()
            if (r0 == 0) goto L44
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r2 = r0.iterator()
        L21:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L3b
            java.lang.Object r1 = r2.next()
            r0 = r1
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = X.C1BCM.LIZ(r0)
            if (r0 == 0) goto L21
            r3.add(r1)
            goto L21
        L3b:
            boolean r0 = r3.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto L44
            goto L4c
        L44:
            java.util.List r0 = r4.nl1()
            java.util.List r3 = kotlin.collections.CollectionsKt.toMutableList(r0)
        L4c:
            r7.setItems(r3)
            java.lang.Integer r0 = r5.k
            if (r0 == 0) goto L70
            int r1 = r0.intValue()
            r0 = 2
            if (r1 != r0) goto L70
            java.util.List r0 = r7.getItems()
            if (r0 == 0) goto L71
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L71
            long r0 = r7.getMaxCursor()
        L6a:
            r4.M = r0
            r0 = -1
            r4.N = r0
        L70:
            return
        L71:
            r0 = 0
            goto L6a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.c2feed.flow.C2RecommendAbsFlow.Ul1(X.1BH6, com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow, com.ss.android.ugc.aweme.feed.model.FeedItemList):void");
    }
}
