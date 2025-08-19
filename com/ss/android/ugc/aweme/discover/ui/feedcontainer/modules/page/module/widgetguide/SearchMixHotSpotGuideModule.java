package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.widgetguide;

import X.C0YZM;
import X.C0Z4H;
import X.C0ZHL;
import X.C1331610keC;
import X.C20526815Dr;
import X.C884070YfS;
import X.C884090YfU;
import X.C884110YfW;
import X.C900590ZEo;
import X.InterfaceC884120YfX;
import X.InterfaceC891850Ys0;
import Y.AObjectS159S0100000_21;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.widgetguide.SearchMixHotSpotGuideModule;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes15.dex */
public final class SearchMixHotSpotGuideModule extends BaseModule {
    public boolean d;
    public boolean e;
    public final C0YZM f;
    public final Lazy g;
    public final Lazy h;

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onDestroy() {
        boolean zPush = SceneContextTracker.push(this, "onDestroy", "business");
        super.onDestroy();
        SceneContextTracker.pop(zPush);
        this.f.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onResume() {
        boolean zPush = SceneContextTracker.push(this, "onResume", "business");
        super.onResume();
        SceneContextTracker.pop(zPush);
        if (this.e) {
            this.f.LJ(false);
            this.e = false;
        }
    }

    public SearchMixHotSpotGuideModule() {
        IHotSpotFeedService.Companion.getClass();
        this.f = C1331610keC.LIZIZ.getHotspotGuideHelper();
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 724));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 725));
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void onDetach() {
        super.onDetach();
        EventCenter.unregisterJsEventSubscriber("hot_search_combine_lynx_show", (C884070YfS) this.g.getValue());
        EventCenter.unregisterJsEventSubscriber("hot_search_combine_lynx_stay", (C884090YfU) this.h.getValue());
        EventBusWrapper.unregister(this);
    }

    @Subscribe
    public final void onBackFromHotspotInner(C884110YfW event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.e = true;
    }

    @Subscribe
    public final void onPushGuideShowResult(C20526815Dr event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZIZ == 1) {
            this.f.LJ(true);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        Object obj;
        Object next;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof C0Z4H) {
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
        C0Z4H c0z4h = (C0Z4H) obj;
        if (c0z4h != null) {
            c0z4h.LJJJJJ(moduleContext.LIZIZ, new AObjectS159S0100000_21(this, 306));
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void u(C0ZHL moduleContext) {
        Object obj;
        Object next;
        InterfaceC884120YfX interfaceC884120YfXLJJLIIIJJIZ;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.u(moduleContext);
        EventCenter.registerJsEventSubscriber("hot_search_combine_lynx_show", (C884070YfS) this.g.getValue());
        EventCenter.registerJsEventSubscriber("hot_search_combine_lynx_stay", (C884090YfU) this.h.getValue());
        EventBusWrapper.register(this);
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            obj = null;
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
        if (interfaceC891850Ys0 != null && (interfaceC884120YfXLJJLIIIJJIZ = interfaceC891850Ys0.LJJLIIIJJIZ()) != null) {
            interfaceC884120YfXLJJLIIIJJIZ.LJIIIIZZ(new C900590ZEo() { // from class: X.0YfV
                @Override // X.C900590ZEo, X.C0ZFA
                public final void LIZIZ(int i, int i2) {
                    if (i2 == 0) {
                        return;
                    }
                    SearchMixHotSpotGuideModule searchMixHotSpotGuideModule = this.b;
                    if (!searchMixHotSpotGuideModule.d) {
                        searchMixHotSpotGuideModule.f.LJ(false);
                    }
                    this.b.d = true;
                }
            });
        }
    }
}
