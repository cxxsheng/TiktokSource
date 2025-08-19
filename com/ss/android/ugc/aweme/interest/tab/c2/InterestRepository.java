package com.ss.android.ugc.aweme.interest.tab.c2;

import X.C01XK;
import X.C09I5;
import X.C09I9;
import X.C09IB;
import X.C0ME1;
import X.C1231630i2w;
import X.C1294110jfi;
import X.C14HE;
import X.C19343610fH;
import X.C1972707hK;
import X.C1BH6;
import X.C1BH7;
import X.C555740Lk9;
import X.C569200MDz;
import X.C920003bv;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.ss.android.ugc.aweme.c2feed.api.C2RecommendApi;
import com.ss.android.ugc.aweme.c2feed.exp.C2RecFeedListFpsOpt;
import com.ss.android.ugc.aweme.c2feed.helper.DataUtils;
import com.ss.android.ugc.aweme.c2page.common.flow.RequestType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2VariableStore;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class InterestRepository extends C0ME1 {
    public final C1231630i2w LIZIZ;
    public final Function0<List<String>> LIZJ;
    public final Lazy LIZLLL;
    public long LJ;
    public long LJFF;
    public boolean LJI;

    public final C1BH6 LIZLLL() {
        String str = this.LIZIZ.LIZJ;
        C1BH6 c1bh6 = new C1BH6(0);
        c1bh6.d = Long.valueOf(this.LJ);
        c1bh6.e = Long.valueOf(this.LJFF);
        c1bh6.f = 12;
        Lazy lazy = DataUtils.LIZ;
        c1bh6.i = Double.valueOf(DataUtils.LIZ());
        if (C2RecFeedListFpsOpt.LIZIZ()) {
            c1bh6.n = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(315));
            c1bh6.o = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(366));
        } else {
            c1bh6.l = Integer.valueOf(C19343610fH.LIZIZ.LIZIZ().LIZIZ());
            c1bh6.f4600m = Integer.valueOf(C1294110jfi.LIZIZ());
        }
        int i = C14HE.LJIIL;
        C920003bv.LIZ.getClass();
        c1bh6.p = Integer.valueOf(C14HE.LJIILL());
        c1bh6.u = 1;
        C2VariableStore.INSTANCE.getClass();
        c1bh6.v = C2VariableStore.LJIILLIIL(str);
        c1bh6.z = C2VariableStore.LJIILL(str);
        c1bh6.F = 0;
        c1bh6.G = Boolean.valueOf(!this.LJI);
        HashMap<String, Object> map = new HashMap<>();
        map.put("interest_point", this.LIZIZ.LIZLLL);
        map.put("interest_place_items", C01XK.LIZ(this.LIZJ.invoke()));
        c1bh6.B = map;
        return c1bh6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public InterestRepository(C1231630i2w param, Function0<? extends List<String>> getInterestItem) {
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(getInterestItem, "getInterestItem");
        this.LIZIZ = param;
        this.LIZJ = getInterestItem;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(963));
    }

    @Override // X.C0ME1
    public final C09I5<C569200MDz> LIZIZ(RequestType requestType, Map<String, ? extends Object> extraParam) {
        String imprId;
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(extraParam, "extraParam");
        RequestType requestType2 = RequestType.REFRESH;
        if (requestType == requestType2) {
            this.LJ = 0L;
            this.LJFF = 0L;
        }
        try {
            C1BH6 c1bh6LIZLLL = LIZLLL();
            boolean z = true;
            if (requestType == requestType2) {
                c1bh6LIZLLL.k = 1;
                c1bh6LIZLLL.a = 1;
            } else {
                c1bh6LIZLLL.k = 2;
                c1bh6LIZLLL.a = 4;
            }
            SsResponse<FeedItemList> ssResponseExecute = C1BH7.LIZJ((C2RecommendApi) this.LIZLLL.getValue(), c1bh6LIZLLL, "homepage_square").execute();
            C555740Lk9.LIZ(c1bh6LIZLLL, ssResponseExecute);
            FeedItemList feedItemListBody = ssResponseExecute.body();
            if (ssResponseExecute.isSuccessful() && ssResponseExecute.body().status_code == 0) {
                this.LJ = ssResponseExecute.body().getMaxCursor();
                this.LJFF = ssResponseExecute.body().getMinCursor();
                if (requestType == requestType2) {
                    this.LJI = true;
                }
                LogPbBean logPb = ssResponseExecute.body().getLogPb();
                if (logPb != null) {
                    C1972707hK.LIZ.LJII(logPb, logPb.getImprId());
                }
                List<Aweme> items = feedItemListBody.getItems();
                if (items != null) {
                    for (Aweme aweme : items) {
                        LogPbBean logPb2 = ssResponseExecute.body().getLogPb();
                        if (logPb2 != null) {
                            imprId = logPb2.getImprId();
                        } else {
                            imprId = null;
                        }
                        aweme.setRequestId(imprId);
                        aweme.logPb = ssResponseExecute.body().getLogPb();
                    }
                }
                List<Aweme> items2 = feedItemListBody.getItems();
                if (items2 == null) {
                    items2 = CollectionsKt__CollectionsKt.emptyList();
                }
                if (feedItemListBody.getHasMore() == 0) {
                    z = false;
                }
                return new C09I9(new C569200MDz(items2, z));
            }
            return C09IB.LIZ(new Exception());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int27.tab.c2.InterestRepository", "ore", "java/lang/Exception", ProfileManager.VERSION);
            return C09IB.LIZ(e);
        }
    }
}
