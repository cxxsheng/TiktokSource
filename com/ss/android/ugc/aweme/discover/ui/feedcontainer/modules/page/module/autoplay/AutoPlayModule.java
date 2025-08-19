package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.autoplay;

import X.C0Y11;
import X.C0YJ2;
import X.C0YR8;
import X.C0YZV;
import X.C0Z2H;
import X.C0Z4H;
import X.C0ZCN;
import X.C0ZHL;
import X.C1163990gHq;
import X.C1678910tgM;
import X.C21629419e5;
import X.C873320Y7r;
import X.C874120YAt;
import X.C880740Ya5;
import X.C880910YaM;
import X.C880930YaO;
import X.C883320YeF;
import X.InterfaceC872300Y3t;
import X.InterfaceC880530YZk;
import X.InterfaceC884120YfX;
import X.InterfaceC887430Yks;
import X.InterfaceC887870Yla;
import X.InterfaceC891850Ys0;
import X.ViewOnAttachStateChangeListenerC1220090hkK;
import Y.AObjectS159S0100000_21;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.ug.Log;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.discover.absettings.GeneralSearchVideoPreloadAB;
import com.ss.android.ugc.aweme.discover.absettings.OptimizeAutoExperiment;
import com.ss.android.ugc.aweme.discover.absettings.SearchHotSpotThreeTabAB;
import com.ss.android.ugc.aweme.discover.absettings.SearchMixAutoPlayMobFixExperiment;
import com.ss.android.ugc.aweme.discover.helper.MusicPlayHelper;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.PageConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.discover.viewmodel.SearchRecyclerViewModel;
import com.ss.android.ugc.aweme.feed.param.SearchDragSwipeParam;
import com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.flowfeed.utils.e;
import com.ss.android.ugc.aweme.flowfeed.utils.f;
import com.ss.android.ugc.aweme.flowfeed.vh.IPatchSupportedViewHolder;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.framework.tabfeed.TabFeedManager;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchBackGestureOptimize;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchBackGestureOptimizeConfig;
import com.ss.android.ugc.aweme.search.components.dynamic.SearchMediaCenter;
import com.ss.android.ugc.aweme.swipe.ISwipeBackListener;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes15.dex */
public class AutoPlayModule extends BaseModule implements InterfaceC887430Yks, InterfaceC880530YZk {
    public C880740Ya5 d;
    public final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(316));

    public void K0() {
    }

    @Override // X.InterfaceC887430Yks
    public final void refresh() {
    }

    @Override // X.InterfaceC887430Yks
    public final C0Y11 LJJJ() {
        C880740Ya5 c880740Ya5 = this.d;
        if (c880740Ya5 == null) {
            return null;
        }
        return c880740Ya5;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void onDetach() {
        super.onDetach();
        EventBusWrapper.unregister(this);
    }

    @Override // X.InterfaceC880530YZk
    public final void pauseVideo() {
        C880740Ya5 c880740Ya5 = this.d;
        if (c880740Ya5 != null) {
            c880740Ya5.LJIIJJI();
        }
    }

    @Override // X.InterfaceC880530YZk
    public final void resumeVideo() {
        C880740Ya5 c880740Ya5 = this.d;
        if (c880740Ya5 != null) {
            c880740Ya5.LJIIL();
        }
    }

    @Override // X.InterfaceC887430Yks
    public final InterfaceC872300Y3t LIZ() {
        C880740Ya5 c880740Ya5 = this.d;
        if (c880740Ya5 != null) {
            return c880740Ya5.d;
        }
        return null;
    }

    @Override // X.InterfaceC887430Yks
    public final a0 getScrollStateManager() {
        C880740Ya5 c880740Ya5 = this.d;
        if (c880740Ya5 != null) {
            return c880740Ya5.e;
        }
        return null;
    }

    @Override // X.InterfaceC880530YZk
    public final void pauseMusic() {
        MusicPlayHelper musicPlayHelper;
        C880740Ya5 c880740Ya5 = this.d;
        if (c880740Ya5 != null && (musicPlayHelper = c880740Ya5.q) != null) {
            musicPlayHelper.sl1();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public void onPause() {
        boolean zPush = SceneContextTracker.push(this, "onPause", "business");
        super.onPause();
        SceneContextTracker.pop(zPush);
        C880740Ya5 c880740Ya5 = this.d;
        if (c880740Ya5 != null) {
            c880740Ya5.LJIIJJI();
        }
        C880740Ya5 c880740Ya52 = this.d;
        if (c880740Ya52 != null) {
            c880740Ya52.LJIILIIL(false);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onStop() {
        boolean zPush = SceneContextTracker.push(this, "onStop", "business");
        super.onStop();
        SceneContextTracker.pop(zPush);
        SearchMediaCenter.LIZ.LIZJ();
    }

    public final TabFeedModel I0() {
        FragmentActivity fragmentActivity;
        String str;
        C0Z2H c0z2h;
        C0ZHL c0zhlB0 = B0();
        PageConfig pageConfig = null;
        if (c0zhlB0 == null || (fragmentActivity = c0zhlB0.LIZJ) == null) {
            return null;
        }
        TabFeedManager tabFeedManagerLIZ = C1163990gHq.LIZ(fragmentActivity);
        C0ZHL c0zhlB02 = B0();
        if (c0zhlB02 != null) {
            pageConfig = c0zhlB02.LJ;
        }
        if (!(pageConfig instanceof C0Z2H) || (c0z2h = (C0Z2H) pageConfig) == null || (str = c0z2h.LIZLLL) == null) {
            str = "";
        }
        return tabFeedManagerLIZ.w40(str);
    }

    @Override // X.InterfaceC887430Yks
    public final void LLIIIILZ() {
        C880740Ya5 c880740Ya5 = this.d;
        if (c880740Ya5 != null) {
            List<Object> listLIZIZ = c880740Ya5.f2608m.LIZIZ();
            if (!CollectionUtils.isEmpty(listLIZIZ)) {
                for (Object obj : listLIZIZ) {
                    if (obj instanceof IPatchSupportedViewHolder) {
                        ((IPatchSupportedViewHolder) obj).resumePlayAfterPatch();
                    }
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onDestroy() {
        C880740Ya5 c880740Ya5;
        boolean zPush = SceneContextTracker.push(this, "onDestroy", "business");
        super.onDestroy();
        SceneContextTracker.pop(zPush);
        if (OptimizeAutoExperiment.LIZ() && (c880740Ya5 = this.d) != null) {
            List<Object> listLIZIZ = c880740Ya5.f2608m.LIZIZ();
            if (!CollectionUtils.isEmpty(listLIZIZ)) {
                for (Object obj : listLIZIZ) {
                    if (obj instanceof C0YJ2) {
                        ((C0YJ2) obj).onPause();
                    }
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public void onResume() {
        Fragment fragment;
        boolean zPush = SceneContextTracker.push(this, "onResume", "business");
        super.onResume();
        SceneContextTracker.pop(zPush);
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (fragment = c0zhlB0.LIZIZ) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onResume2222 ， ");
            sb.append(fragment.getUserVisibleHint());
            sb.append(" ,    ");
            sb.append(!C1678910tgM.LIZ());
            Log.d("gongcong111", StringBuilderCache.release(sb));
            if (fragment.getUserVisibleHint()) {
                Log.d("gongcong111", "onResume");
                C880740Ya5 c880740Ya5 = this.d;
                if (c880740Ya5 != null) {
                    c880740Ya5.LJIIL();
                }
            }
            C880740Ya5 c880740Ya52 = this.d;
            if (c880740Ya52 != null) {
                c880740Ya52.LJIILIIL(true);
            }
        }
    }

    @Override // X.InterfaceC887430Yks
    public final void j0(boolean z) {
        C880740Ya5 c880740Ya5 = this.d;
        if (c880740Ya5 != null) {
            c880740Ya5.LJIILL(true);
        }
    }

    @Subscribe
    public void onPauseSearchResultPageEvent(C880930YaO c880930YaO) {
        boolean zPush = SceneContextTracker.push(this, "onPause", "business");
        onPause();
        SceneContextTracker.pop(zPush);
    }

    @Override // X.InterfaceC887430Yks
    public void onScrollVideoEvent(C21629419e5 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C880740Ya5 c880740Ya5 = this.d;
        if (c880740Ya5 != null) {
            c880740Ya5.onScrollVideoEvent(event);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void u(C0ZHL moduleContext) {
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.u(moduleContext);
        EventBusWrapper.register(this);
    }

    @Subscribe
    public final void onStaggerVideoAutoPlay(C873320Y7r event) {
        MusicPlayHelper musicPlayHelper;
        Intrinsics.checkNotNullParameter(event, "event");
        C880740Ya5 c880740Ya5 = this.d;
        if (c880740Ya5 != null && (musicPlayHelper = c880740Ya5.q) != null) {
            musicPlayHelper.sl1();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void setUserVisibleHint(boolean z) {
        MusicPlayHelper musicPlayHelper;
        boolean zPush = SceneContextTracker.push(this, "setUserVisibleHint", "business");
        super.setUserVisibleHint(z);
        SceneContextTracker.pop(zPush);
        if (z) {
            boolean zPush2 = SceneContextTracker.push(this, "onResume", "business");
            onResume();
            SceneContextTracker.pop(zPush2);
            return;
        }
        boolean zPush3 = SceneContextTracker.push(this, "onPause", "business");
        onPause();
        SceneContextTracker.pop(zPush3);
        C880740Ya5 c880740Ya5 = this.d;
        if (c880740Ya5 == null || (musicPlayHelper = c880740Ya5.q) == null || !musicPlayHelper.jl1()) {
            return;
        }
        c880740Ya5.q.sl1();
    }

    @Subscribe
    public final void onVideoEvent(C21629419e5 event) {
        C880740Ya5 c880740Ya5;
        C0ZHL c0zhlB0;
        C874120YAt c874120YAt;
        Object obj;
        Object next;
        Intrinsics.checkNotNullParameter(event, "event");
        if (SearchHotSpotThreeTabAB.LIZ() && event.LIZ == 21 && (c0zhlB0 = B0()) != null && (c874120YAt = c0zhlB0.LIZLLL) != null) {
            Iterator<T> it = c874120YAt.LIZIZ().iterator();
            while (true) {
                obj = null;
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof C0ZCN) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (next instanceof C0ZCN) {
                obj = next;
            }
            C0ZCN c0zcn = (C0ZCN) obj;
            if (c0zcn != null && c0zcn.n == 1) {
                return;
            }
        }
        C880740Ya5 c880740Ya52 = this.d;
        if (c880740Ya52 != null) {
            c880740Ya52.onVideoEvent(event);
        }
        if (!SearchMixAutoPlayMobFixExperiment.LIZ() && (c880740Ya5 = this.d) != null) {
            c880740Ya5.onScrollVideoEvent(event);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public void LLLLLLLZIL(C0ZHL moduleContext) {
        View viewLJJIJL;
        Object next;
        Object next2;
        InterfaceC884120YfX interfaceC884120YfXLJJLIIIJJIZ;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            viewLJJIJL = null;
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
        if (!(next instanceof InterfaceC891850Ys0)) {
            next = null;
        }
        InterfaceC891850Ys0<?> interfaceC891850Ys0 = (InterfaceC891850Ys0) next;
        Iterator<T> it2 = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it2.hasNext()) {
                next2 = it2.next();
                if (next2 instanceof C0Z4H) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        if (!(next2 instanceof C0Z4H)) {
            next2 = null;
        }
        C0Z4H c0z4h = (C0Z4H) next2;
        if (interfaceC891850Ys0 != null) {
            interfaceC884120YfXLJJLIIIJJIZ = interfaceC891850Ys0.LJJLIIIJJIZ();
        } else {
            interfaceC884120YfXLJJLIIIJJIZ = null;
        }
        this.d = J0(moduleContext, interfaceC891850Ys0);
        K0();
        a0 scrollStateManager = getScrollStateManager();
        InterfaceC872300Y3t interfaceC872300Y3tLIZ = LIZ();
        C0Y11 c0y11LJJJ = LJJJ();
        if (interfaceC891850Ys0 != null) {
            viewLJJIJL = interfaceC891850Ys0.LJJIJL();
        }
        if (((Boolean) GeneralSearchVideoPreloadAB.LIZLLL.getValue()).booleanValue()) {
            if (scrollStateManager != null) {
                final ALambdaS905S0100000_21 aLambdaS905S0100000_21 = new ALambdaS905S0100000_21(moduleContext, 88);
                scrollStateManager.LJIIIIZZ = new f(aLambdaS905S0100000_21) { // from class: X.0YaL
                    public final Function1<Integer, Unit> LIZ;

                    @Override // com.ss.android.ugc.aweme.flowfeed.utils.f
                    public final void LIZ(e call) {
                        Intrinsics.checkNotNullParameter(call, "call");
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        Intrinsics.checkNotNullParameter(aLambdaS905S0100000_21, "block");
                        this.LIZ = aLambdaS905S0100000_21;
                    }

                    @Override // com.ss.android.ugc.aweme.flowfeed.utils.f
                    public final void LIZIZ(e call) {
                        Intrinsics.checkNotNullParameter(call, "call");
                        if (Intrinsics.areEqual(call.LIZ, "onRollToPlayRegion")) {
                            this.LIZ.invoke(Integer.valueOf(call.LIZIZ));
                        }
                    }
                };
                if (interfaceC872300Y3tLIZ != null && viewLJJIJL != null && interfaceC884120YfXLJJLIIIJJIZ != null) {
                    interfaceC884120YfXLJJLIIIJJIZ.LJFF(new ViewOnAttachStateChangeListenerC1220090hkK((ViewGroup) viewLJJIJL, interfaceC872300Y3tLIZ, c0y11LJJJ, scrollStateManager));
                }
            }
        } else if (scrollStateManager != null) {
            if (interfaceC872300Y3tLIZ != null) {
                interfaceC884120YfXLJJLIIIJJIZ.LJFF(new ViewOnAttachStateChangeListenerC1220090hkK((ViewGroup) viewLJJIJL, interfaceC872300Y3tLIZ, c0y11LJJJ, scrollStateManager));
            }
        }
        SearchRecyclerViewModel searchRecyclerViewModelLIZ = C0YZV.LIZ(moduleContext.LIZJ);
        if (searchRecyclerViewModelLIZ != null && (viewLJJIJL instanceof ViewGroup) && viewLJJIJL != null) {
            searchRecyclerViewModelLIZ.c = new WeakReference<>(viewLJJIJL);
        }
        if (c0z4h != null) {
            c0z4h.LJJIIZI(moduleContext.LIZIZ, new AObjectS159S0100000_21(this, 249));
        }
    }

    @Subscribe(sticky = true, threadMode = ThreadMode.MAIN)
    public final void onDetailSwipeBackEvent(C880910YaM event) {
        FragmentActivity fragmentActivity;
        SearchDragSwipeParam searchDragSwipeParam;
        C0ZHL c0zhlB0;
        Object next;
        int enterPosition;
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDetailSwipeBackEvent type=");
        sb.append(event.LIZ);
        sb.append(" enterFrom=");
        sb.append(event.LJ);
        sb.append(" aid=");
        sb.append(event.LIZJ);
        Log.d("AutoPlayModule", StringBuilderCache.release(sb));
        SearchBackGestureOptimizeConfig searchBackGestureOptimizeConfig = SearchBackGestureOptimize.LIZ;
        C0ZHL c0zhlB02 = B0();
        InterfaceC884120YfX interfaceC884120YfXLJJLIIIJJIZ = null;
        if (c0zhlB02 != null) {
            fragmentActivity = c0zhlB02.LIZJ;
        } else {
            fragmentActivity = null;
        }
        if (SearchBackGestureOptimize.LIZJ().getDetailBackAnchorEnable() && SearchBackGestureOptimize.LIZ(fragmentActivity) && event.LIZ == ISwipeBackListener.SwipeState.START.ordinal() && (searchDragSwipeParam = event.LJFF) != null && searchDragSwipeParam.getPreScroll()) {
            SearchDragSwipeParam searchDragSwipeParam2 = event.LJFF;
            if ((searchDragSwipeParam2 != null && searchDragSwipeParam2.getPreScrolled()) || (c0zhlB0 = B0()) == null) {
                return;
            }
            Iterator<T> it = c0zhlB0.LIZLLL.LIZIZ().iterator();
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
            if (!(next instanceof InterfaceC891850Ys0)) {
                next = null;
            }
            InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) next;
            if (interfaceC891850Ys0 != null) {
                interfaceC884120YfXLJJLIIIJJIZ = interfaceC891850Ys0.LJJLIIIJJIZ();
            }
            SearchDragSwipeParam searchDragSwipeParam3 = event.LJFF;
            if (searchDragSwipeParam3 != null) {
                enterPosition = searchDragSwipeParam3.getEnterPosition();
            } else {
                enterPosition = -1;
            }
            if (interfaceC884120YfXLJJLIIIJJIZ == null || enterPosition < 0) {
                return;
            }
            EventBusWrapper.post(new C883320YeF(1, "tryScroll", 0));
            SearchMediaCenter searchMediaCenter = SearchMediaCenter.LIZ;
            interfaceC884120YfXLJJLIIIJJIZ.scrollToPositionWithOffset(enterPosition, SearchMediaCenter.LJFF(enterPosition));
            EventBusWrapper.post(new C883320YeF(3, "tryScroll", enterPosition));
            SearchDragSwipeParam searchDragSwipeParam4 = event.LJFF;
            if (searchDragSwipeParam4 == null) {
                return;
            }
            searchDragSwipeParam4.setPreScrolled(true);
        }
    }

    public C880740Ya5 J0(C0ZHL moduleContext, InterfaceC891850Ys0<?> interfaceC891850Ys0) {
        View viewLJJIJL;
        RecyclerViewAbstract recyclerViewAbstractE;
        InterfaceC884120YfX interfaceC884120YfXLJJLIIIJJIZ;
        Object next;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        C0Z2H c0z2h = (C0Z2H) moduleContext.LJ;
        Fragment fragment = moduleContext.LIZIZ;
        C0YR8 c0yr8LLJJIJIIJIL = null;
        if (interfaceC891850Ys0 != null) {
            viewLJJIJL = interfaceC891850Ys0.LJJIJL();
            recyclerViewAbstractE = interfaceC891850Ys0.e();
            interfaceC884120YfXLJJLIIIJJIZ = interfaceC891850Ys0.LJJLIIIJJIZ();
        } else {
            viewLJJIJL = null;
            recyclerViewAbstractE = null;
            interfaceC884120YfXLJJLIIIJJIZ = null;
        }
        TabFeedModel tabFeedModelI0 = I0();
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof InterfaceC887870Yla) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof InterfaceC887870Yla)) {
            next = null;
        }
        InterfaceC887870Yla interfaceC887870Yla = (InterfaceC887870Yla) next;
        if (interfaceC891850Ys0 != null) {
            c0yr8LLJJIJIIJIL = interfaceC891850Ys0.LLJJIJIIJIL();
        }
        return new TwoColumnPlayManager(c0z2h, fragment, viewLJJIJL, recyclerViewAbstractE, interfaceC884120YfXLJJLIIIJJIZ, tabFeedModelI0, interfaceC887870Yla, c0yr8LLJJIJIIJIL);
    }
}
