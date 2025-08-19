package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.feed;

import X.C0Z16;
import X.C0Z4H;
import X.C0Z65;
import X.C0Z6I;
import X.C0Z75;
import X.C0ZHL;
import X.C1168140gOX;
import X.C1184720gpH;
import X.C2295541EmT;
import X.C2295561EmV;
import X.C2401111IsM;
import X.C874120YAt;
import X.C877210YMq;
import X.C894700Ywb;
import X.C894710Ywc;
import X.C897930Z4i;
import X.C898510Z6o;
import X.InterfaceC1917900ztp;
import X.InterfaceC887880Ylb;
import X.InterfaceC893530Yui;
import Y.AObjectS159S0100000_21;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.locallife.aweme.groupon.api.NearbyHalfType;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.discover.lynx.abtest.SearchPoiLynxAsyncRender;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.BusinessConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.PreLoadmoreConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.FeedViewConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.experiment.UseSearchServerPreLoadmoreConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ResponseType;
import com.ss.android.ugc.aweme.helper.ambient.ScrollBackgroundManager;
import com.ss.android.ugc.aweme.life.service.SearchLifeService;
import com.ss.android.ugc.aweme.search.abtest.SearchPartShowResultClickOptEnable;
import com.ss.android.ugc.aweme.search.abtest.SearchPartShowResultRefreshMonitorEnable;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.helper.SearchPartShowCheckHelper;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.cachalot.api.DetailPageStatus;
import com.ss.ugc.android.cachalot.core.async.CachalotAsyncConfig;
import com.ss.ugc.android.cachalot.core.async.IAsyncPrefetchStrategy;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.AFLambdaS482S0000000_21;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes15.dex */
public final class PoiCachalotFeedViewModule extends C0Z6I {
    public C0Z4H<C898510Z6o> v;
    public boolean w;
    public String x;
    public final CopyOnWriteArrayList<InterfaceC893530Yui> y;

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule, X.InterfaceC891850Ys0
    public final String LJJJI() {
        return this.x;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onDestroy() {
        boolean zPush = SceneContextTracker.push(this, "onDestroy", "business");
        super.onDestroy();
        SceneContextTracker.pop(zPush);
        InterfaceC1917900ztp interfaceC1917900ztpLLJLL = C2401111IsM.LIZIZ.LLJLL();
        if (interfaceC1917900ztpLLJLL != null) {
            interfaceC1917900ztpLLJLL.j51(NearbyHalfType.SEARCH_HALF);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule, X.InterfaceC891850Ys0
    public final void LLLLLLL() {
        SearchEnterParam searchEnterParam;
        SearchResultParam searchResultParamLJIIIZ;
        super.LLLLLLL();
        if (!((Boolean) SearchPartShowResultRefreshMonitorEnable.LIZ.getValue()).booleanValue()) {
            SearchPartShowCheckHelper searchPartShowCheckHelper = SearchPartShowCheckHelper.INSTANCE;
            C0ZHL c0zhlB0 = B0();
            if (c0zhlB0 != null && (searchResultParamLJIIIZ = C897930Z4i.LJIIIZ(c0zhlB0)) != null) {
                searchEnterParam = searchResultParamLJIIIZ.getSearchEnterParam();
            } else {
                searchEnterParam = null;
            }
            if (searchPartShowCheckHelper.fromLife7Page(searchEnterParam)) {
                TimonTransmit.android_view_View_post(getFeedView(), new Runnable() { // from class: X.0Yxf
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        EventBusWrapper.post(new C895370Yxg());
                    }
                });
                InterfaceC1917900ztp interfaceC1917900ztpLLJLL = C2401111IsM.LIZIZ.LLJLL();
                if (interfaceC1917900ztpLLJLL != null) {
                    interfaceC1917900ztpLLJLL.I6();
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule, X.InterfaceC891850Ys0
    public final void clearData() {
        FragmentActivity fragmentActivity;
        ScrollBackgroundManager scrollBackgroundManagerLJJII;
        super.clearData();
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (fragmentActivity = c0zhlB0.LIZJ) != null) {
            ISearchBusinessService.LIZ.getClass();
            ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
            if (iSearchBusinessServiceLIZIZ != null && (scrollBackgroundManagerLJJII = iSearchBusinessServiceLIZIZ.LJJII(fragmentActivity)) != null) {
                scrollBackgroundManagerLJJII.yS0(true);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule, X.C0Z77
    public final CachalotAsyncConfig<FeedStructModel> Xg() {
        IAsyncPrefetchStrategy iAsyncPrefetchStrategy;
        if (!((SearchPoiLynxAsyncRender.Config) SearchPoiLynxAsyncRender.LIZIZ.getValue()).getEnable()) {
            return null;
        }
        AFLambdaS482S0000000_21 aFLambdaS482S0000000_21 = AFLambdaS482S0000000_21.get$arr$(7);
        if (((Boolean) PoiOptimizeAsyncBind.LIZ.getValue()).booleanValue()) {
            iAsyncPrefetchStrategy = new C894700Ywb() { // from class: X.0YvB
                @Override // X.C894700Ywb, com.ss.ugc.android.cachalot.core.async.IAsyncPrefetchStrategy
                public final long timeout() {
                    return 60L;
                }

                @Override // X.C894700Ywb
                public final int LJII() {
                    Integer maxPreloadCount = ((SearchPoiLynxAsyncRender.Config) SearchPoiLynxAsyncRender.LIZIZ.getValue()).getMaxPreloadCount();
                    if (maxPreloadCount != null) {
                        return maxPreloadCount.intValue();
                    }
                    return 2;
                }
            };
        } else {
            iAsyncPrefetchStrategy = new C894710Ywc() { // from class: X.0YvC
                @Override // X.C894710Ywc, com.ss.ugc.android.cachalot.core.async.IAsyncPrefetchStrategy
                public final long timeout() {
                    return 60L;
                }

                @Override // X.C894710Ywc
                public final int LJII() {
                    Integer maxPreloadCount = ((SearchPoiLynxAsyncRender.Config) SearchPoiLynxAsyncRender.LIZIZ.getValue()).getMaxPreloadCount();
                    if (maxPreloadCount != null) {
                        return maxPreloadCount.intValue();
                    }
                    return 2;
                }
            };
        }
        return new CachalotAsyncConfig<>(new C2295561EmV(aFLambdaS482S0000000_21, iAsyncPrefetchStrategy, new C2295541EmT("poi"), false, true, 18), false, null, false, 0.0f, 0.0f, false, false, false, false, 2045);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule, X.InterfaceC891850Ys0
    public final void LJJJJLI(InterfaceC893530Yui detailPageStatusListener) {
        Intrinsics.checkNotNullParameter(detailPageStatusListener, "detailPageStatusListener");
        this.y.remove(detailPageStatusListener);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule, X.InterfaceC891850Ys0
    public final void LJLLLLLL(InterfaceC893530Yui detailPageStatusListener) {
        Intrinsics.checkNotNullParameter(detailPageStatusListener, "detailPageStatusListener");
        this.y.add(detailPageStatusListener);
    }

    public PoiCachalotFeedViewModule(FeedViewConfig feedViewConfig) {
        super(feedViewConfig);
        this.x = DetailPageStatus.UN_KNOWN.getValue();
        this.y = new CopyOnWriteArrayList<>();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule
    public final void U0(C0ZHL moduleContext) {
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        if (C1168140gOX.LJIILIIL(moduleContext.LIZ)) {
            BtmSDK.INSTANCE.registerPageInstance(moduleContext.LIZIZ, "a1128.b0737", true);
        } else {
            BtmSDK.INSTANCE.registerPageInstance(moduleContext.LIZIZ, "a1128.b5330", true);
        }
    }

    @Override // X.C0Z6I, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        Object obj;
        Object next;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        if (((Boolean) UseSearchServerPreLoadmoreConfig.LIZ.getValue()).booleanValue() && Intrinsics.areEqual(C897930Z4i.LJFF(moduleContext), "poi")) {
            Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
            while (true) {
                obj = null;
                if (it.hasNext()) {
                    next = it.next();
                    if (next == null || (next instanceof C0Z4H)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (next instanceof C0Z4H) {
                obj = next;
            }
            C0Z4H<C898510Z6o> c0z4h = (C0Z4H) obj;
            this.v = c0z4h;
            if (c0z4h != null) {
                c0z4h.LJJIIZI(moduleContext.LIZIZ, new AObjectS159S0100000_21(this, 264));
            }
        }
    }

    public final void Z0(C0Z16 c0z16) {
        C898510Z6o c898510Z6oH;
        BusinessConfig businessConfig;
        PreLoadmoreConfig preLoadmoreConfig;
        Integer preLoadmoreRemainRank;
        int iIntValue;
        C0Z65 c0z65;
        C0Z75 c0z75J;
        C874120YAt c874120YAt;
        Object next;
        Object obj = null;
        if (c0z16.LIZJ == ResponseType.CHUNK_STREAM) {
            C0ZHL c0zhlB0 = B0();
            if (c0zhlB0 != null && (c874120YAt = c0zhlB0.LIZLLL) != null) {
                Iterator<T> it = c874120YAt.LIZIZ().iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (next instanceof InterfaceC887880Ylb) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                if (!(next instanceof InterfaceC887880Ylb)) {
                    next = null;
                }
                InterfaceC887880Ylb interfaceC887880Ylb = (InterfaceC887880Ylb) next;
                if (interfaceC887880Ylb != null) {
                    c898510Z6oH = interfaceC887880Ylb.h();
                } else {
                    return;
                }
            } else {
                return;
            }
        } else {
            C1184720gpH<?> c1184720gpH = c0z16.LJI;
            if (c1184720gpH != null) {
                obj = c1184720gpH.LIZIZ;
            }
            if (!(obj instanceof C898510Z6o)) {
                return;
            } else {
                c898510Z6oH = (C898510Z6o) obj;
            }
        }
        if (c898510Z6oH != null && (businessConfig = c898510Z6oH.c) != null && (preLoadmoreConfig = businessConfig.getPreLoadmoreConfig()) != null && (preLoadmoreRemainRank = preLoadmoreConfig.getPreLoadmoreRemainRank()) != null && (iIntValue = preLoadmoreRemainRank.intValue()) > 0 && (c0z65 = this.f) != null && (c0z75J = c0z65.j()) != null) {
            c0z75J.LJIIIZ = iIntValue;
            c0z75J.LIZLLL = c0z75J.LJII * iIntValue;
        }
    }

    @Override // X.C0Z6I, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onViewCreated(View view, Bundle bundle) {
        SearchEnterParam searchEnterParam;
        C0ZHL c0zhlB0;
        Fragment fragment;
        SearchResultParam searchResultParamLJIIIZ;
        Context context;
        SearchEnterParam searchEnterParam2;
        SearchResultParam searchResultParamLJIIIZ2;
        Intrinsics.checkNotNullParameter(view, "view");
        boolean zPush = SceneContextTracker.push(this, "onViewCreated", "business");
        super.onViewCreated(view, bundle);
        SceneContextTracker.pop(zPush);
        String targetTabName = null;
        if (((Boolean) SearchPartShowResultRefreshMonitorEnable.LIZ.getValue()).booleanValue() || SearchPartShowResultClickOptEnable.LIZ()) {
            SearchPartShowCheckHelper searchPartShowCheckHelper = SearchPartShowCheckHelper.INSTANCE;
            C0ZHL c0zhlB02 = B0();
            if (c0zhlB02 != null && (searchResultParamLJIIIZ = C897930Z4i.LJIIIZ(c0zhlB02)) != null) {
                searchEnterParam = searchResultParamLJIIIZ.getSearchEnterParam();
            } else {
                searchEnterParam = null;
            }
            if (searchPartShowCheckHelper.fromLife7Page(searchEnterParam) && (c0zhlB0 = B0()) != null && (fragment = c0zhlB0.LIZIZ) != null) {
                LLII(fragment, new AObjectS159S0100000_21(this, 265));
            }
        }
        C0ZHL c0zhlB03 = B0();
        if (c0zhlB03 != null && (context = c0zhlB03.LIZ) != null) {
            C0ZHL c0zhlB04 = B0();
            if (c0zhlB04 != null && (searchResultParamLJIIIZ2 = C897930Z4i.LJIIIZ(c0zhlB04)) != null) {
                searchEnterParam2 = searchResultParamLJIIIZ2.getSearchEnterParam();
                if (searchEnterParam2 != null) {
                    targetTabName = searchEnterParam2.getTargetTabName();
                }
            } else {
                searchEnterParam2 = null;
            }
            if (Intrinsics.areEqual(targetTabName, "poi")) {
                SearchLifeService.LJIIJ().LJ(context, searchEnterParam2, new ALambdaS905S0100000_21(this, 94));
            }
        }
    }
}
