package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.rank;

import X.AbstractC1213220hZF;
import X.AbstractC887860YlZ;
import X.C0Z4H;
import X.C0ZHL;
import X.C1176270gbe;
import X.C1211160hVv;
import X.C1212780hYX;
import X.C1212800hYZ;
import X.C1212840hYd;
import X.C1212920hYl;
import X.C1213000hYt;
import X.C1213140hZ7;
import X.C1213150hZ8;
import X.C1213160hZ9;
import X.C874120YAt;
import X.C887420Ykr;
import X.C894690Ywa;
import X.C897930Z4i;
import X.C898510Z6o;
import X.InterfaceC1211170hVw;
import X.InterfaceC1212950hYo;
import X.InterfaceC891850Ys0;
import X.InterfaceC897950Z4k;
import Y.AObjectS164S0100000_26;
import Y.AObjectS77S0200000_21;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.ss.android.ugc.aweme.discover.ui.MultiColumnViewModel;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.featurecenter.SearchBaseFeatureDepend;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.prerender.SearchGeneralPrerenderDepend;
import com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract;
import com.ss.android.ugc.aweme.flowfeed.utils.w;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.smart.common.api.ISearchSmartService;
import com.ss.android.ugc.aweme.search.smart.rerank.experiment.GeneralSearchCommonRerankClientExp;
import com.ss.android.ugc.aweme.search.smart.rerank.experiment.GeneralSearchPrerenderClientExp;
import com.ss.android.ugc.aweme.search.smart.rerank.experiment.SearchBaseFeatureClientExp;
import com.ss.android.ugc.aweme.search.smart.rerank.experiment.SearchCommonBaseFeatureModel;
import com.ss.android.ugc.aweme.search.smart.rerank.experiment.SearchSecondPagePreloadClientExp;
import com.ss.android.ugc.aweme.search.smart.rerank.experiment.SearchSecondPagePreloadModel;
import com.ss.android.ugc.aweme.search.smart.rerank.experiment.SearchSmartEnableFeedViewDrawEndTriggerExp;
import com.ss.android.ugc.aweme.search.smart.rerank.handler.DelayActionHandler;
import com.ss.android.ugc.aweme.search.smart.rerank.handler.PitayaRequestHandler;
import com.ss.android.ugc.aweme.search.smart.rerank.strategy.SearchSmartTrigger;
import com.ss.ugc.android.cachalot.common.async.controller.AsyncVhManager;
import com.ss.ugc.android.cachalot.common.async.pipeline.AsyncBindManager;
import com.ss.ugc.android.cachalot.core.async.IAsyncPrefetchStrategy;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchGeneralOutFeedClientAiModule extends BaseModule {
    public C0Z4H<C898510Z6o> g;
    public AbstractC887860YlZ<Object> h;
    public InterfaceC891850Ys0<Object> i;
    public long k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public List<? extends Object> f9528m;
    public MultiColumnViewModel n;
    public C1212920hYl o;
    public final C887420Ykr d = new C887420Ykr();
    public final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(256));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 186));
    public final C1211160hVv j = new w() { // from class: X.0hVv
        @Override // com.ss.android.ugc.aweme.flowfeed.utils.w
        public final void LIZ(int i) {
            InterfaceC1211170hVw interfaceC1211170hVwI0;
            if (i != 0) {
                if (i == 1 && (interfaceC1211170hVwI0 = this.LIZ.I0()) != null) {
                    interfaceC1211170hVwI0.LIZ(SearchSmartTrigger.SCROLL_START);
                    return;
                }
                return;
            }
            InterfaceC1211170hVw interfaceC1211170hVwI02 = this.LIZ.I0();
            if (interfaceC1211170hVwI02 == null) {
                return;
            }
            interfaceC1211170hVwI02.LIZ(SearchSmartTrigger.SCROLL_PAUSE);
        }
    };

    public final InterfaceC1211170hVw I0() {
        return (InterfaceC1211170hVw) this.f.getValue();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onDestroy() {
        InterfaceC1211170hVw interfaceC1211170hVwI0 = I0();
        if (interfaceC1211170hVwI0 != null) {
            interfaceC1211170hVwI0.LIZ(SearchSmartTrigger.ON_DESTROY);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onPause() {
        InterfaceC1211170hVw interfaceC1211170hVwI0 = I0();
        if (interfaceC1211170hVwI0 != null) {
            interfaceC1211170hVwI0.LIZ(SearchSmartTrigger.ON_PAUSE);
        }
    }

    public final String J0() {
        ActivityResultCaller activityResultCaller;
        InterfaceC897950Z4k interfaceC897950Z4k;
        SearchResultParam searchResultParamUT;
        ActivityResultCaller activityResultCaller2;
        InterfaceC897950Z4k interfaceC897950Z4k2;
        C0ZHL c0zhlB0 = B0();
        Integer numValueOf = null;
        if (c0zhlB0 != null) {
            activityResultCaller = c0zhlB0.LIZIZ;
        } else {
            activityResultCaller = null;
        }
        if ((activityResultCaller instanceof InterfaceC897950Z4k) && (interfaceC897950Z4k = (InterfaceC897950Z4k) activityResultCaller) != null && (searchResultParamUT = interfaceC897950Z4k.UT()) != null) {
            C0ZHL c0zhlB02 = B0();
            if (c0zhlB02 != null) {
                activityResultCaller2 = c0zhlB02.LIZIZ;
            } else {
                activityResultCaller2 = null;
            }
            if ((activityResultCaller2 instanceof InterfaceC897950Z4k) && (interfaceC897950Z4k2 = (InterfaceC897950Z4k) activityResultCaller2) != null) {
                numValueOf = Integer.valueOf(interfaceC897950Z4k2.getPageIndex());
            }
            if (C1176270gbe.LIZJ) {
                searchResultParamUT.isDirectJump();
            } else if (C1176270gbe.LJIIJ) {
                int i = C1176270gbe.LJIIL;
                if ((numValueOf == null || i != numValueOf.intValue()) && !searchResultParamUT.isDirectJump()) {
                    return "switch_tab";
                }
            }
            String enterMethod = searchResultParamUT.getEnterMethod();
            if (enterMethod != null && enterMethod.length() != 0) {
                String enterMethod2 = searchResultParamUT.getEnterMethod();
                if (enterMethod2 != null) {
                    return enterMethod2;
                }
            } else {
                String searchFrom = searchResultParamUT.getSearchFrom();
                if (searchFrom != null) {
                    return searchFrom;
                }
            }
        }
        return "";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void onDetach() {
        C874120YAt c874120YAt;
        Object next;
        RecyclerViewAbstract recyclerViewAbstractE;
        super.onDetach();
        C0ZHL c0zhlB0 = B0();
        Object obj = null;
        if (c0zhlB0 != null && (c874120YAt = c0zhlB0.LIZLLL) != null) {
            Iterator<T> it = c874120YAt.LIZIZ().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof InterfaceC891850Ys0) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (next instanceof InterfaceC891850Ys0) {
                obj = next;
            }
            InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) obj;
            if (interfaceC891850Ys0 != null && (recyclerViewAbstractE = interfaceC891850Ys0.e()) != null) {
                recyclerViewAbstractE.LJIIL(this.j);
            }
        }
        C1212920hYl c1212920hYl = this.o;
        if (c1212920hYl != null) {
            EventCenter.unregisterJsEventSubscriber("search_life_pitaya_preload", c1212920hYl.h);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        AbstractC887860YlZ<Object> abstractC887860YlZ;
        Object next;
        Object next2;
        Fragment fragment;
        InterfaceC891850Ys0<Object> interfaceC891850Ys0;
        Object next3;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        FragmentActivity fragmentActivity = moduleContext.LIZJ;
        if (fragmentActivity != null) {
            this.n = (MultiColumnViewModel) ViewModelProviders.of(fragmentActivity).get(MultiColumnViewModel.class);
        }
        C874120YAt c874120YAt = moduleContext.LIZLLL;
        Object obj = null;
        if (c874120YAt != null) {
            Iterator<T> it = c874120YAt.LIZIZ().iterator();
            while (true) {
                if (it.hasNext()) {
                    next3 = it.next();
                    if (next3 == null || (next3 instanceof AbstractC887860YlZ)) {
                        break;
                    }
                } else {
                    next3 = null;
                    break;
                }
            }
            if (!(next3 instanceof AbstractC887860YlZ)) {
                next3 = null;
            }
            abstractC887860YlZ = (AbstractC887860YlZ) next3;
        } else {
            abstractC887860YlZ = null;
        }
        this.h = abstractC887860YlZ;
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
        C0Z4H<C898510Z6o> c0z4h = (C0Z4H) next;
        this.g = c0z4h;
        if (c0z4h != null) {
            c0z4h.LJJIIZI(moduleContext.LIZIZ, new AObjectS164S0100000_26(this, 40));
        }
        C0Z4H<C898510Z6o> c0z4h2 = this.g;
        if (c0z4h2 != null) {
            c0z4h2.LJJJJJ(moduleContext.LIZIZ, new AObjectS164S0100000_26(this, 41));
        }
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
        if (next2 instanceof InterfaceC891850Ys0) {
            obj = next2;
        }
        this.i = (InterfaceC891850Ys0) obj;
        Lazy lazy = SearchSmartEnableFeedViewDrawEndTriggerExp.LIZ;
        if (((Boolean) SearchSmartEnableFeedViewDrawEndTriggerExp.LIZIZ.getValue()).booleanValue() && (fragment = moduleContext.LIZIZ) != null && (interfaceC891850Ys0 = this.i) != null) {
            interfaceC891850Ys0.LLII(fragment, new AObjectS77S0200000_21(fragment, this, 25));
        }
    }

    /* JADX WARN: Type inference failed for: r0v31, types: [X.0hYW] */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v7 */
    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void u(C0ZHL moduleContext) {
        Object next;
        RecyclerViewAbstract recyclerViewAbstractE;
        C0ZHL c0zhlB0;
        Fragment fragment;
        Lifecycle lifecycle;
        ISearchSmartService iSearchSmartService;
        C0ZHL c0zhlB02;
        Fragment fragment2;
        Lifecycle lifecycle2;
        C0ZHL c0zhlB03;
        ISearchSmartService iSearchSmartService2;
        C0ZHL c0zhlB04;
        Object next2;
        AsyncVhManager<FeedStructModel> asyncVhManagerLLZZZIL;
        IAsyncPrefetchStrategy iAsyncPrefetchStrategy;
        C0ZHL c0zhlB05;
        Fragment fragment3;
        Lifecycle lifecycle3;
        ?? r12;
        C0ZHL c0zhlB06;
        Fragment fragment4;
        Lifecycle lifecycle4;
        ISearchSmartService iSearchSmartService3;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.u(moduleContext);
        if (Intrinsics.areEqual(C897930Z4i.LJFF(moduleContext), "general_search")) {
            final String str = "";
            if (GeneralSearchCommonRerankClientExp.LIZ().getEnableGeneralSearchCommonRerank() != 0 && (c0zhlB06 = B0()) != null && (fragment4 = c0zhlB06.LIZIZ) != null && (lifecycle4 = fragment4.getLifecycle()) != null) {
                String businessName = GeneralSearchCommonRerankClientExp.LIZ().getBusinessName();
                if (businessName == null) {
                    businessName = "";
                }
                SearchGeneralOutFeedRerankDepend searchGeneralOutFeedRerankDepend = new SearchGeneralOutFeedRerankDepend(new C1212780hYX(this, businessName));
                SearchSmartTrigger searchSmartTrigger = SearchSmartTrigger.REFRESH;
                SearchSmartTrigger searchSmartTrigger2 = SearchSmartTrigger.PULL_REFRESH;
                List<? extends SearchSmartTrigger> runList = CollectionsKt__CollectionsKt.mutableListOf(searchSmartTrigger, searchSmartTrigger2);
                List<? extends SearchSmartTrigger> cancelList = CollectionsKt__CollectionsKt.mutableListOf(searchSmartTrigger, searchSmartTrigger2, SearchSmartTrigger.SCROLL_START, SearchSmartTrigger.ON_PAUSE, SearchSmartTrigger.ON_DESTROY);
                if (GeneralSearchCommonRerankClientExp.LIZ().getEnableLoadMoreRerank() > 0) {
                    SearchSmartTrigger searchSmartTrigger3 = SearchSmartTrigger.LOAD_MORE;
                    runList.add(searchSmartTrigger3);
                    cancelList.add(searchSmartTrigger3);
                }
                if (GeneralSearchCommonRerankClientExp.LIZ().getEnableSlideEndRerank() > 0) {
                    SearchSmartTrigger searchSmartTrigger4 = SearchSmartTrigger.SCROLL_PAUSE;
                    runList.add(searchSmartTrigger4);
                    cancelList.add(searchSmartTrigger4);
                }
                C1212800hYZ c1212800hYZ = new C1212800hYZ();
                c1212800hYZ.LIZ = businessName;
                c1212800hYZ.LIZIZ = lifecycle4;
                c1212800hYZ.LIZJ = searchGeneralOutFeedRerankDepend;
                List<? extends AbstractC1213220hZF<C1213000hYt>> handlerList = CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC1213220hZF[]{new C1213140hZ7(searchGeneralOutFeedRerankDepend), new C1213160hZ9(searchGeneralOutFeedRerankDepend), new PitayaRequestHandler(searchGeneralOutFeedRerankDepend), new C1213150hZ8(searchGeneralOutFeedRerankDepend)});
                Intrinsics.checkNotNullParameter(handlerList, "handlerList");
                c1212800hYZ.LIZLLL = handlerList;
                Intrinsics.checkNotNullParameter(runList, "runList");
                c1212800hYZ.LJ = runList;
                Intrinsics.checkNotNullParameter(cancelList, "cancelList");
                c1212800hYZ.LJFF = cancelList;
                C1212840hYd c1212840hYdLIZ = c1212800hYZ.LIZ();
                if (c1212840hYdLIZ != null && (iSearchSmartService3 = (ISearchSmartService) this.e.getValue()) != null) {
                    iSearchSmartService3.LIZIZ(c1212840hYdLIZ);
                }
            }
            if (GeneralSearchPrerenderClientExp.LIZ().getEnableGeneralSearchPrerender() != 0 && (c0zhlB04 = B0()) != null) {
                Iterator<T> it = c0zhlB04.LIZLLL.LIZIZ().iterator();
                while (true) {
                    if (it.hasNext()) {
                        next2 = it.next();
                        if (next2 instanceof InterfaceC891850Ys0) {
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
                InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) next2;
                if (interfaceC891850Ys0 != null && (asyncVhManagerLLZZZIL = interfaceC891850Ys0.LLZZZIL()) != null) {
                    AsyncBindManager<FeedStructModel> asyncBindManager = asyncVhManagerLLZZZIL.LJI;
                    if (asyncBindManager != null) {
                        iAsyncPrefetchStrategy = asyncBindManager.LJI;
                    } else {
                        iAsyncPrefetchStrategy = null;
                    }
                    if ((iAsyncPrefetchStrategy instanceof C894690Ywa) && (c0zhlB05 = B0()) != null && (fragment3 = c0zhlB05.LIZIZ) != null && (lifecycle3 = fragment3.getLifecycle()) != null) {
                        String businessName2 = GeneralSearchPrerenderClientExp.LIZ().getBusinessName();
                        if (businessName2 == null) {
                            businessName2 = "";
                        }
                        SearchGeneralPrerenderDepend searchGeneralPrerenderDepend = new SearchGeneralPrerenderDepend(c0zhlB04, asyncVhManagerLLZZZIL);
                        ArrayList arrayList = new ArrayList();
                        SearchSmartTrigger searchSmartTrigger5 = SearchSmartTrigger.REFRESH;
                        SearchSmartTrigger searchSmartTrigger6 = SearchSmartTrigger.PULL_REFRESH;
                        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(searchSmartTrigger5, searchSmartTrigger6, SearchSmartTrigger.SCROLL_START, SearchSmartTrigger.ON_PAUSE, SearchSmartTrigger.ON_DESTROY);
                        if (GeneralSearchPrerenderClientExp.LIZ().getEnableSlideEndPrerender() > 0) {
                            SearchSmartTrigger searchSmartTrigger7 = SearchSmartTrigger.SCROLL_PAUSE;
                            arrayList.add(searchSmartTrigger7);
                            listMutableListOf.add(searchSmartTrigger7);
                        }
                        if (GeneralSearchPrerenderClientExp.LIZ().getEnableRefreshPrerender() > 0) {
                            arrayList.add(searchSmartTrigger5);
                            arrayList.add(searchSmartTrigger6);
                            r12 = 1;
                            ((C894690Ywa) iAsyncPrefetchStrategy).LJI = true;
                        } else {
                            r12 = 1;
                        }
                        if (GeneralSearchPrerenderClientExp.LIZ().getEnableLoadMorePrerender() > 0) {
                            arrayList.add(SearchSmartTrigger.LOAD_MORE);
                            ((C894690Ywa) iAsyncPrefetchStrategy).LJII = r12;
                        }
                        AbstractC1213220hZF[] abstractC1213220hZFArr = new AbstractC1213220hZF[4];
                        abstractC1213220hZFArr[0] = new C1213140hZ7(searchGeneralPrerenderDepend);
                        abstractC1213220hZFArr[r12] = new C1213160hZ9(searchGeneralPrerenderDepend);
                        abstractC1213220hZFArr[2] = new PitayaRequestHandler(searchGeneralPrerenderDepend);
                        abstractC1213220hZFArr[3] = new C1213150hZ8(searchGeneralPrerenderDepend);
                        C1212840hYd c1212840hYd = new C1212840hYd(businessName2, lifecycle3, searchGeneralPrerenderDepend, CollectionsKt__CollectionsKt.listOf((Object[]) abstractC1213220hZFArr), arrayList, listMutableListOf);
                        ISearchSmartService iSearchSmartService4 = (ISearchSmartService) this.e.getValue();
                        if (iSearchSmartService4 != null) {
                            iSearchSmartService4.LIZIZ(c1212840hYd);
                        }
                    }
                }
            }
            Lazy lazy = SearchBaseFeatureClientExp.LIZIZ;
            if (((SearchCommonBaseFeatureModel) lazy.getValue()).getEnableSearchCommonBaseFeature() != 0 && (c0zhlB02 = B0()) != null && (fragment2 = c0zhlB02.LIZIZ) != null && (lifecycle2 = fragment2.getLifecycle()) != null && (c0zhlB03 = B0()) != null) {
                String businessName3 = ((SearchCommonBaseFeatureModel) lazy.getValue()).getBusinessName();
                if (businessName3 == null) {
                    businessName3 = "";
                }
                SearchBaseFeatureDepend searchBaseFeatureDepend = new SearchBaseFeatureDepend(c0zhlB03);
                SearchSmartTrigger searchSmartTrigger8 = SearchSmartTrigger.REFRESH_WAIT_FEATURE_CENTER;
                SearchSmartTrigger searchSmartTrigger9 = SearchSmartTrigger.PULL_REFRESH_WAIT_FEATURE_CENTER;
                List<? extends SearchSmartTrigger> runList2 = CollectionsKt__CollectionsKt.mutableListOf(searchSmartTrigger8, searchSmartTrigger9, SearchSmartTrigger.LOAD_MORE_WAIT_FEATURE_CENTER);
                List<? extends SearchSmartTrigger> cancelList2 = CollectionsKt__CollectionsKt.mutableListOf(searchSmartTrigger8, searchSmartTrigger9);
                C1212800hYZ c1212800hYZ2 = new C1212800hYZ();
                c1212800hYZ2.LIZ = businessName3;
                c1212800hYZ2.LIZIZ = lifecycle2;
                c1212800hYZ2.LIZJ = searchBaseFeatureDepend;
                List<? extends AbstractC1213220hZF<C1213000hYt>> handlerList2 = CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC1213220hZF[]{new C1213160hZ9(searchBaseFeatureDepend), new PitayaRequestHandler(searchBaseFeatureDepend), new C1213150hZ8(searchBaseFeatureDepend)});
                Intrinsics.checkNotNullParameter(handlerList2, "handlerList");
                c1212800hYZ2.LIZLLL = handlerList2;
                Intrinsics.checkNotNullParameter(runList2, "runList");
                c1212800hYZ2.LJ = runList2;
                Intrinsics.checkNotNullParameter(cancelList2, "cancelList");
                c1212800hYZ2.LJFF = cancelList2;
                C1212840hYd c1212840hYdLIZ2 = c1212800hYZ2.LIZ();
                if (c1212840hYdLIZ2 != null && (iSearchSmartService2 = (ISearchSmartService) this.e.getValue()) != null) {
                    iSearchSmartService2.LIZIZ(c1212840hYdLIZ2);
                }
            }
            Lazy lazy2 = SearchSecondPagePreloadClientExp.LIZIZ;
            if (((SearchSecondPagePreloadModel) lazy2.getValue()).getEnable() != 0 && (c0zhlB0 = B0()) != null && (fragment = c0zhlB0.LIZIZ) != null && (lifecycle = fragment.getLifecycle()) != null && B0() != null) {
                String businessName4 = ((SearchSecondPagePreloadModel) lazy2.getValue()).getBusinessName();
                if (businessName4 != null) {
                    str = businessName4;
                }
                C1212920hYl c1212920hYl = new C1212920hYl(new InterfaceC1212950hYo() { // from class: X.0hYW
                    @Override // X.InterfaceC1212950hYo
                    public final C887420Ykr LIZIZ() {
                        return this.LIZ.d;
                    }

                    @Override // X.InterfaceC1212950hYo
                    public final MultiColumnViewModel LIZLLL() {
                        return this.LIZ.n;
                    }

                    @Override // X.InterfaceC1212950hYo
                    public final List<Object> LJ() {
                        return this.LIZ.f9528m;
                    }

                    @Override // X.InterfaceC1212950hYo
                    public final long LJFF() {
                        return this.LIZ.k;
                    }

                    @Override // X.InterfaceC1212950hYo
                    public final C0ZHL getModuleContext() {
                        return this.LIZ.B0();
                    }

                    @Override // X.InterfaceC1212950hYo
                    public final C898510Z6o LIZ() {
                        AbstractC887860YlZ<Object> abstractC887860YlZ = this.LIZ.h;
                        if (abstractC887860YlZ != null) {
                            return abstractC887860YlZ.h();
                        }
                        return null;
                    }

                    @Override // X.InterfaceC1212950hYo
                    public final C1212880hYh LIZJ() {
                        String strLJFF;
                        String str2 = str;
                        String strJ0 = this.LIZ.J0();
                        C0ZHL c0zhlB07 = this.LIZ.B0();
                        String strLJIIIIZZ = null;
                        if (c0zhlB07 != null) {
                            strLJFF = C897930Z4i.LJFF(c0zhlB07);
                        } else {
                            strLJFF = null;
                        }
                        C0ZHL c0zhlB08 = this.LIZ.B0();
                        if (c0zhlB08 != null) {
                            strLJIIIIZZ = C897930Z4i.LJIIIIZZ(c0zhlB08);
                        }
                        return new C1212880hYh(str2, strJ0, strLJFF, strLJIIIIZZ);
                    }
                });
                this.o = c1212920hYl;
                SearchSmartTrigger searchSmartTrigger10 = SearchSmartTrigger.REFRESH_VIEW_DRAW_END;
                List<? extends SearchSmartTrigger> runList3 = CollectionsKt__CollectionsKt.mutableListOf(searchSmartTrigger10);
                List<? extends SearchSmartTrigger> cancelList3 = CollectionsKt__CollectionsKt.mutableListOf(searchSmartTrigger10);
                long delayRunTime = ((SearchSecondPagePreloadModel) lazy2.getValue()).getDelayRunTime();
                C1212800hYZ c1212800hYZ3 = new C1212800hYZ();
                c1212800hYZ3.LIZ = str;
                c1212800hYZ3.LIZIZ = lifecycle;
                c1212800hYZ3.LIZJ = c1212920hYl;
                List<? extends AbstractC1213220hZF<C1213000hYt>> handlerList3 = CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC1213220hZF[]{new C1213140hZ7(c1212920hYl), new DelayActionHandler(c1212920hYl, delayRunTime), new C1213160hZ9(c1212920hYl), new PitayaRequestHandler(c1212920hYl), new C1213150hZ8(c1212920hYl)});
                Intrinsics.checkNotNullParameter(handlerList3, "handlerList");
                c1212800hYZ3.LIZLLL = handlerList3;
                Intrinsics.checkNotNullParameter(runList3, "runList");
                c1212800hYZ3.LJ = runList3;
                Intrinsics.checkNotNullParameter(cancelList3, "cancelList");
                c1212800hYZ3.LJFF = cancelList3;
                C1212840hYd c1212840hYdLIZ3 = c1212800hYZ3.LIZ();
                if (c1212840hYdLIZ3 != null && (iSearchSmartService = (ISearchSmartService) this.e.getValue()) != null) {
                    iSearchSmartService.LIZIZ(c1212840hYdLIZ3);
                }
            }
        }
        Iterator<T> it2 = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it2.hasNext()) {
                next = it2.next();
                if (next instanceof InterfaceC891850Ys0) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof InterfaceC891850Ys0)) {
            next = null;
        }
        InterfaceC891850Ys0 interfaceC891850Ys02 = (InterfaceC891850Ys0) next;
        if (interfaceC891850Ys02 != null && (recyclerViewAbstractE = interfaceC891850Ys02.e()) != null) {
            recyclerViewAbstractE.LJIILLIIL(this.j);
        }
        C1212920hYl c1212920hYl2 = this.o;
        if (c1212920hYl2 != null) {
            EventCenter.registerJsEventSubscriber("search_life_pitaya_preload", c1212920hYl2.h);
        }
    }
}
