package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.autoplay;

import X.C0Y11;
import X.C0YZV;
import X.C0YZX;
import X.C0Z2H;
import X.C0Z4H;
import X.C0ZHL;
import X.C1163990gHq;
import X.C1678910tgM;
import X.C21629419e5;
import X.C874120YAt;
import X.C876260YIz;
import X.InterfaceC872300Y3t;
import X.InterfaceC880530YZk;
import X.InterfaceC884120YfX;
import X.InterfaceC887430Yks;
import X.InterfaceC887870Yla;
import X.InterfaceC891850Ys0;
import X.ViewOnAttachStateChangeListenerC1220090hkK;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.PageConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.discover.viewmodel.SearchRecyclerViewModel;
import com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.framework.tabfeed.TabFeedManager;
import com.ss.android.ugc.aweme.search.components.dynamic.SearchMediaCenter;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes15.dex */
public final class LiveAutoPlayModule extends BaseModule implements InterfaceC887430Yks, InterfaceC880530YZk {
    public C0YZX d;

    @Override // X.InterfaceC887430Yks
    public final void LLIIIILZ() {
    }

    @Override // X.InterfaceC887430Yks
    public final void j0(boolean z) {
    }

    @Override // X.InterfaceC887430Yks
    public void onScrollVideoEvent(C21629419e5 event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    @Override // X.InterfaceC880530YZk
    public final void pauseMusic() {
    }

    @Override // X.InterfaceC887430Yks
    public final C0Y11 LJJJ() {
        C0YZX c0yzx = this.d;
        if (c0yzx == null) {
            return null;
        }
        return c0yzx;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void onDetach() {
        super.onDetach();
        EventBusWrapper.unregister(this);
    }

    @Override // X.InterfaceC880530YZk
    public final void resumeVideo() {
        C0YZX c0yzx = this.d;
        if (c0yzx != null) {
            c0yzx.LIZ();
        }
    }

    @Override // X.InterfaceC887430Yks
    public final InterfaceC872300Y3t LIZ() {
        C0YZX c0yzx = this.d;
        if (c0yzx != null) {
            return c0yzx.e;
        }
        return null;
    }

    @Override // X.InterfaceC887430Yks
    public final a0 getScrollStateManager() {
        C0YZX c0yzx = this.d;
        if (c0yzx != null) {
            return c0yzx.f;
        }
        return null;
    }

    @Override // X.InterfaceC880530YZk
    public final void pauseVideo() {
        if (this.d != null) {
            SearchMediaCenter.LIZ.LIZ();
        }
    }

    @Override // X.InterfaceC887430Yks
    public final void refresh() {
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0YRD
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                a0 scrollStateManager;
                Integer value;
                if (this.a.B0() == null) {
                    return;
                }
                SearchIntermediateViewModel.Companion companion = SearchIntermediateViewModel.Companion;
                C0ZHL c0zhlB0 = this.a.B0();
                Intrinsics.checkNotNull(c0zhlB0);
                FragmentActivity fragmentActivity = c0zhlB0.LIZJ;
                companion.getClass();
                SearchIntermediateViewModel searchIntermediateViewModelLIZIZ = SearchIntermediateViewModel.Companion.LIZIZ(fragmentActivity);
                if ((searchIntermediateViewModelLIZIZ == null || searchIntermediateViewModelLIZIZ.yl1() == null || ((value = searchIntermediateViewModelLIZIZ.yl1().getValue()) != null && value.intValue() == 0)) && (scrollStateManager = this.a.getScrollStateManager()) != null) {
                    scrollStateManager.LJIJ();
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onPause() {
        boolean zPush = SceneContextTracker.push(this, "onPause", "business");
        super.onPause();
        SceneContextTracker.pop(zPush);
        if (this.d != null) {
            SearchMediaCenter.LIZ.LIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onStop() {
        boolean zPush = SceneContextTracker.push(this, "onStop", "business");
        super.onStop();
        SceneContextTracker.pop(zPush);
        SearchMediaCenter.LIZ.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onResume() {
        Fragment fragment;
        C0YZX c0yzx;
        boolean zPush = SceneContextTracker.push(this, "onResume", "business");
        super.onResume();
        SceneContextTracker.pop(zPush);
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (fragment = c0zhlB0.LIZIZ) != null && fragment.getUserVisibleHint() && !C1678910tgM.LIZ() && (c0yzx = this.d) != null) {
            c0yzx.LIZ();
        }
    }

    @Subscribe
    public final void onVideoEvent(C21629419e5 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C0YZX c0yzx = this.d;
        if (c0yzx != null) {
            c0yzx.onVideoEvent(event);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void u(C0ZHL moduleContext) {
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.u(moduleContext);
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void setUserVisibleHint(boolean z) {
        boolean zPush = SceneContextTracker.push(this, "setUserVisibleHint", "business");
        super.setUserVisibleHint(z);
        SceneContextTracker.pop(zPush);
        if (z) {
            boolean zPush2 = SceneContextTracker.push(this, "onResume", "business");
            onResume();
            SceneContextTracker.pop(zPush2);
        } else {
            boolean zPush3 = SceneContextTracker.push(this, "onPause", "business");
            onPause();
            SceneContextTracker.pop(zPush3);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        View viewLJJIJL;
        Object next;
        Object next2;
        RecyclerViewAbstract recyclerViewAbstractE;
        InterfaceC884120YfX interfaceC884120YfXLJJLIIIJJIZ;
        InterfaceC887870Yla interfaceC887870Yla;
        View viewLJJIJL2;
        TabFeedModel tabFeedModelW40;
        FragmentActivity fragmentActivity;
        PageConfig pageConfig;
        String str;
        C0Z2H c0z2h;
        Object next3;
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
        InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) next;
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
        boolean z = next2 instanceof C0Z4H;
        if (interfaceC891850Ys0 != null) {
            recyclerViewAbstractE = interfaceC891850Ys0.e();
            interfaceC884120YfXLJJLIIIJJIZ = interfaceC891850Ys0.LJJLIIIJJIZ();
            interfaceC891850Ys0.LLJJIJIIJIL();
        } else {
            recyclerViewAbstractE = null;
            interfaceC884120YfXLJJLIIIJJIZ = null;
        }
        C874120YAt c874120YAt = moduleContext.LIZLLL;
        if (c874120YAt != null) {
            Iterator<T> it3 = c874120YAt.LIZIZ().iterator();
            while (true) {
                if (it3.hasNext()) {
                    next3 = it3.next();
                    if (next3 instanceof InterfaceC887870Yla) {
                        break;
                    }
                } else {
                    next3 = null;
                    break;
                }
            }
            if (!(next3 instanceof InterfaceC887870Yla)) {
                next3 = null;
            }
            interfaceC887870Yla = (InterfaceC887870Yla) next3;
        } else {
            interfaceC887870Yla = null;
        }
        C0Z2H c0z2h2 = (C0Z2H) moduleContext.LJ;
        Fragment fragment = moduleContext.LIZIZ;
        if (interfaceC891850Ys0 != null) {
            viewLJJIJL2 = interfaceC891850Ys0.LJJIJL();
        } else {
            viewLJJIJL2 = null;
        }
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (fragmentActivity = c0zhlB0.LIZJ) != null) {
            TabFeedManager tabFeedManagerLIZ = C1163990gHq.LIZ(fragmentActivity);
            C0ZHL c0zhlB02 = B0();
            if (c0zhlB02 != null) {
                pageConfig = c0zhlB02.LJ;
            } else {
                pageConfig = null;
            }
            if (!(pageConfig instanceof C0Z2H) || (c0z2h = (C0Z2H) pageConfig) == null || (str = c0z2h.LIZLLL) == null) {
                str = "";
            }
            tabFeedModelW40 = tabFeedManagerLIZ.w40(str);
        } else {
            tabFeedModelW40 = null;
        }
        this.d = new C0YZX(c0z2h2, fragment, viewLJJIJL2, interfaceC884120YfXLJJLIIIJJIZ, recyclerViewAbstractE, tabFeedModelW40, interfaceC887870Yla);
        a0 scrollStateManager = getScrollStateManager();
        InterfaceC872300Y3t interfaceC872300Y3tLIZ = LIZ();
        C0Y11 c0y11LJJJ = LJJJ();
        if (interfaceC891850Ys0 != null) {
            viewLJJIJL = interfaceC891850Ys0.LJJIJL();
        }
        if (scrollStateManager != null && interfaceC872300Y3tLIZ != null && viewLJJIJL != null && interfaceC884120YfXLJJLIIIJJIZ != null) {
            interfaceC884120YfXLJJLIIIJJIZ.LJFF(new ViewOnAttachStateChangeListenerC1220090hkK((ViewGroup) viewLJJIJL, interfaceC872300Y3tLIZ, c0y11LJJJ, scrollStateManager));
        }
        SearchRecyclerViewModel searchRecyclerViewModelLIZ = C0YZV.LIZ(moduleContext.LIZJ);
        if (searchRecyclerViewModelLIZ != null && (viewLJJIJL instanceof ViewGroup) && viewLJJIJL != null) {
            searchRecyclerViewModelLIZ.c = new WeakReference<>(viewLJJIJL);
        }
        SearchIntermediateViewModel.Companion companion = SearchIntermediateViewModel.Companion;
        FragmentActivity fragmentActivity2 = moduleContext.LIZJ;
        companion.getClass();
        SearchIntermediateViewModel searchIntermediateViewModelLIZIZ = SearchIntermediateViewModel.Companion.LIZIZ(fragmentActivity2);
        if (interfaceC872300Y3tLIZ != null && c0y11LJJJ != null && scrollStateManager != null) {
            C876260YIz c876260YIz = new C876260YIz(interfaceC872300Y3tLIZ, c0y11LJJJ, scrollStateManager, searchIntermediateViewModelLIZIZ);
            if (interfaceC891850Ys0 != null) {
                interfaceC891850Ys0.f(C876260YIz.class, new ALambdaS852S0100000_21(c876260YIz, 652));
            }
        }
    }
}
