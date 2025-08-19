package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.featurecenter;

import X.AbstractC887860YlZ;
import X.C0Z4H;
import X.C0ZHL;
import X.C1211140hVt;
import X.C874120YAt;
import X.C887420Ykr;
import X.C898510Z6o;
import X.InterfaceC891850Ys0;
import Y.AObjectS164S0100000_26;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.discover.ui.MultiColumnViewModel;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.rank.SearchGeneralOutFeedClientAiModule;
import com.ss.android.ugc.aweme.search.smart.api.IFeatureCenter;
import com.ss.android.ugc.aweme.search.smart.api.IFeaturePool;
import com.ss.android.ugc.aweme.search.smart.common.SearchSmartServiceImpl;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.util.Iterator;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchGeneralCommonFeatureModule extends BaseModule {
    public final C887420Ykr d = new C887420Ykr();
    public C0Z4H<C898510Z6o> e;
    public AbstractC887860YlZ<Object> f;
    public SearchGeneralOutFeedClientAiModule g;
    public InterfaceC891850Ys0<?> h;
    public long i;
    public int j;
    public List<? extends Object> k;
    public MultiColumnViewModel l;

    /* renamed from: m, reason: collision with root package name */
    public JsonObject f9520m;
    public List<FeedStructModel> n;

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void onDetach() {
        FragmentActivity fragmentActivity;
        IFeatureCenter featureCenter;
        IFeaturePool commonFeaturePool;
        super.onDetach();
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (fragmentActivity = c0zhlB0.LIZJ) != null && (featureCenter = SearchSmartServiceImpl.LIZ().getSearchFeatureCenterManager(fragmentActivity).getFeatureCenter("general")) != null && (commonFeaturePool = featureCenter.getCommonFeaturePool()) != null) {
            commonFeaturePool.removeFeatureProvider(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"list_status", "search_id", "search_source", "lag_info", "slide_info", "query_info", "cur_page_list_status", "search_time"}));
        }
    }

    public final void K0(int i) {
        C887420Ykr c887420Ykr = this.d;
        if (i >= 0) {
            long[] jArr = c887420Ykr.LIZ;
            if (i < jArr.length) {
                int length = jArr.length - 1;
                while (i < length) {
                    long[] jArr2 = c887420Ykr.LIZ;
                    int i2 = i + 1;
                    jArr2[i] = jArr2[i2];
                    i = i2;
                }
                c887420Ykr.LIZ[r3.length - 1] = 0;
                return;
            }
            return;
        }
        c887420Ykr.getClass();
    }

    public final void I0(List<C1211140hVt> list) {
        Integer numValueOf;
        int i;
        long[] jArr = this.d.LIZ;
        int i2 = 0;
        for (C1211140hVt c1211140hVt : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C1211140hVt c1211140hVt2 = c1211140hVt;
            if (i2 < jArr.length) {
                long j = jArr[i2];
                if (j > 0) {
                    i = 1;
                } else if (j < 0) {
                    i = -1;
                } else {
                    numValueOf = 0;
                    c1211140hVt2.LJIILJJIL(numValueOf);
                    c1211140hVt2.LJIILL(Integer.valueOf(Math.abs((int) jArr[i2])));
                }
                numValueOf = Integer.valueOf(i);
                c1211140hVt2.LJIILJJIL(numValueOf);
                c1211140hVt2.LJIILL(Integer.valueOf(Math.abs((int) jArr[i2])));
            } else {
                c1211140hVt2.LJIILJJIL(0);
                c1211140hVt2.LJIILL(0);
            }
            i2 = i3;
        }
    }

    public final void J0(List<C1211140hVt> list) {
        int firstVisibleItemPosition;
        int iLIZLLL;
        InterfaceC891850Ys0<?> interfaceC891850Ys0 = this.h;
        if (interfaceC891850Ys0 != null) {
            firstVisibleItemPosition = interfaceC891850Ys0.getFirstVisibleItemPosition();
            iLIZLLL = interfaceC891850Ys0.LIZLLL();
        } else {
            firstVisibleItemPosition = 0;
            iLIZLLL = 0;
        }
        for (int i = 0; i < firstVisibleItemPosition; i++) {
            C1211140hVt c1211140hVt = (C1211140hVt) CollectionsKt___CollectionsKt.getOrNull(list, i);
            if (c1211140hVt != null) {
                c1211140hVt.LJIILLIIL = "up";
            }
        }
        if (firstVisibleItemPosition <= iLIZLLL) {
            while (true) {
                C1211140hVt c1211140hVt2 = (C1211140hVt) CollectionsKt___CollectionsKt.getOrNull(list, firstVisibleItemPosition);
                if (c1211140hVt2 != null) {
                    c1211140hVt2.LJIILLIIL = "visible";
                }
                if (firstVisibleItemPosition == iLIZLLL) {
                    break;
                } else {
                    firstVisibleItemPosition++;
                }
            }
        }
        int size = list.size();
        for (int i2 = iLIZLLL + 1; i2 < size; i2++) {
            C1211140hVt c1211140hVt3 = (C1211140hVt) CollectionsKt___CollectionsKt.getOrNull(list, i2);
            if (c1211140hVt3 != null) {
                c1211140hVt3.LJIILLIIL = "down";
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        AbstractC887860YlZ<Object> abstractC887860YlZ;
        Object next;
        Object next2;
        Object next3;
        Object next4;
        IFeaturePool commonFeaturePool;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        FragmentActivity fragmentActivity = moduleContext.LIZJ;
        if (fragmentActivity != null) {
            this.l = (MultiColumnViewModel) ViewModelProviders.of(fragmentActivity).get(MultiColumnViewModel.class);
            IFeatureCenter featureCenter = SearchSmartServiceImpl.LIZ().getSearchFeatureCenterManager(fragmentActivity).getFeatureCenter("general");
            if (featureCenter != null && (commonFeaturePool = featureCenter.getCommonFeaturePool()) != null) {
                commonFeaturePool.addFeatureProvider(MapsKt__MapsKt.mapOf(TuplesKt.to("list_status", new ALambdaS840S0100000_9(this, 49)), TuplesKt.to("search_id", new ALambdaS857S0100000_26(moduleContext, 177)), TuplesKt.to("pre_search_id_list", AFLambdaS324S0000000_26.get$arr$(247)), TuplesKt.to("search_source", new ALambdaS852S0100000_21(this, 661)), TuplesKt.to("lag_info", new ALambdaS857S0100000_26(moduleContext, 178)), TuplesKt.to("slide_info", new ALambdaS857S0100000_26(moduleContext, 179)), TuplesKt.to("cur_page_list_status", new ALambdaS840S0100000_9(this, 50)), TuplesKt.to("query_info", new ALambdaS857S0100000_26(this, 180)), TuplesKt.to("search_time", new ALambdaS857S0100000_26(this, 181))));
            }
        }
        C874120YAt c874120YAt = moduleContext.LIZLLL;
        Object obj = null;
        if (c874120YAt != null) {
            Iterator<T> it = c874120YAt.LIZIZ().iterator();
            while (true) {
                if (it.hasNext()) {
                    next4 = it.next();
                    if (next4 == null || (next4 instanceof AbstractC887860YlZ)) {
                        break;
                    }
                } else {
                    next4 = null;
                    break;
                }
            }
            if (!(next4 instanceof AbstractC887860YlZ)) {
                next4 = null;
            }
            abstractC887860YlZ = (AbstractC887860YlZ) next4;
        } else {
            abstractC887860YlZ = null;
        }
        this.f = abstractC887860YlZ;
        Iterator<T> it2 = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it2.hasNext()) {
                next = it2.next();
                if (next == null || (next instanceof C0Z4H)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof C0Z4H)) {
            next = null;
        }
        this.e = (C0Z4H) next;
        Iterator<T> it3 = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it3.hasNext()) {
                next2 = it3.next();
                if (next2 == null || (next2 instanceof InterfaceC891850Ys0)) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        if (!(next2 instanceof InterfaceC891850Ys0)) {
            next2 = null;
        }
        this.h = (InterfaceC891850Ys0) next2;
        Iterator<T> it4 = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it4.hasNext()) {
                next3 = it4.next();
                if (next3 == null || (next3 instanceof SearchGeneralOutFeedClientAiModule)) {
                    break;
                }
            } else {
                next3 = null;
                break;
            }
        }
        if (next3 instanceof SearchGeneralOutFeedClientAiModule) {
            obj = next3;
        }
        this.g = (SearchGeneralOutFeedClientAiModule) obj;
        C0Z4H<C898510Z6o> c0z4h = this.e;
        if (c0z4h != null) {
            c0z4h.LJJIIZI(moduleContext.LIZIZ, new AObjectS164S0100000_26(this, 32));
        }
        C0Z4H<C898510Z6o> c0z4h2 = this.e;
        if (c0z4h2 != null) {
            c0z4h2.LJJJJJ(moduleContext.LIZIZ, new AObjectS164S0100000_26(this, 33));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<X.C1211140hVt> L0(java.util.List<kotlin.Pair<java.lang.Integer, com.ss.ugc.android.cachalot.core.model.FeedStructModel>> r35) {
        /*
            Method dump skipped, instructions count: 821
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.featurecenter.SearchGeneralCommonFeatureModule.L0(java.util.List):java.util.List");
    }
}
