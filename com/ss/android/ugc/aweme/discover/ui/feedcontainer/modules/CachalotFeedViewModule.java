package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules;

import X.AbstractC887460Ykv;
import X.C085R;
import X.C0YR8;
import X.C0Z12;
import X.C0Z4H;
import X.C0Z65;
import X.C0Z67;
import X.C0Z68;
import X.C0Z6A;
import X.C0Z6K;
import X.C0Z75;
import X.C0Z77;
import X.C0Z7B;
import X.C0Z7G;
import X.C0Z7H;
import X.C0Z8C;
import X.C0Z8G;
import X.C0Z8L;
import X.C0Z8N;
import X.C0Z8X;
import X.C0ZEB;
import X.C0ZET;
import X.C0ZF0;
import X.C0ZFY;
import X.C0ZHL;
import X.C0ZHR;
import X.C1182980gmT;
import X.C1183010gmW;
import X.C1184720gpH;
import X.C1196770h8i;
import X.C1EKV;
import X.C1HCZ;
import X.C2380391I0c;
import X.C874120YAt;
import X.C882100YcH;
import X.C886140Yin;
import X.C890840YqN;
import X.C897740Z3p;
import X.C897750Z3q;
import X.C897930Z4i;
import X.C898340Z5x;
import X.C898510Z6o;
import X.C900620ZEr;
import X.InterfaceC1334190kiM;
import X.InterfaceC2295451EmK;
import X.InterfaceC884120YfX;
import X.InterfaceC887880Ylb;
import X.InterfaceC891850Ys0;
import X.InterfaceC893430YuY;
import X.InterfaceC893530Yui;
import X.InterfaceC894640YwV;
import X.InterfaceC896970Z0q;
import X.InterfaceC898280Z5r;
import X.InterfaceC898320Z5v;
import Y.AObjectS125S0300000_21;
import Y.AObjectS159S0100000_21;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmPageInstance;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.absettings.CachalotCardMapFixSettings;
import com.ss.android.ugc.aweme.discover.absettings.Chunk2MsgRecordExperiment;
import com.ss.android.ugc.aweme.discover.absettings.OptimizeAutoExperiment;
import com.ss.android.ugc.aweme.discover.absettings.RVClearDataAnimationOpt;
import com.ss.android.ugc.aweme.discover.absettings.RVPrefetchOpt;
import com.ss.android.ugc.aweme.discover.commodity.view.NestedCoordinatorLayout;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.BusinessConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.assembly.config.BuildContainerConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.FeedViewConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.PageConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.FeedViewSignal;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.SearchRequestTrigger;
import com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract;
import com.ss.android.ugc.aweme.keyword.SearchKeywordViewModel;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchDrawChildForceFrameLayoutOpt;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchDrawChildOpt;
import com.ss.android.ugc.aweme.search.components.absettings.OpenMixPerformanceOptExperiment;
import com.ss.android.ugc.aweme.search.model.card.ISearchData;
import com.ss.android.ugc.aweme.search.monitor.SearchFluencyMonitor;
import com.ss.android.ugc.aweme.search.monitor.TraceType;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.cachalot.api.DetailPageStatus;
import com.ss.ugc.android.cachalot.api.ICachalotCard;
import com.ss.ugc.android.cachalot.common.async.controller.AsyncVhManager;
import com.ss.ugc.android.cachalot.common.async.pipeline.AsyncBindManager;
import com.ss.ugc.android.cachalot.common.container.core.GeneralFeedContainerCore;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.async.CachalotAsyncConfig;
import com.ss.ugc.android.cachalot.core.async.RvPrefetchTraceRecorder;
import com.ss.ugc.android.cachalot.core.container.ContainerCore;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS379S0000000_21;
import kotlin.jvm.internal.ALambdaS494S0200000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* loaded from: classes15.dex */
public class CachalotFeedViewModule extends BaseModule implements InterfaceC891850Ys0<C898510Z6o>, C0Z77 {
    public final FeedViewConfig d;
    public final String e;
    public C0Z65 f;
    public SearchKeywordViewModel g;
    public C0Z4H<C898510Z6o> h;
    public InterfaceC887880Ylb<?, C898510Z6o> i;
    public C0Z12 j;
    public C897750Z3q k;
    public C897740Z3p l;

    /* renamed from: m, reason: collision with root package name */
    public final C1196770h8i<FeedViewSignal> f9509m;
    public final Map<Integer, AbstractC887460Ykv<?>> n;
    public long o;
    public int p;
    public boolean q;
    public int r;
    public FeedModel s;

    /* renamed from: t, reason: collision with root package name */
    public FeedModel f9510t;

    public void I0() {
    }

    public String J0() {
        return "cachalot.container.standard";
    }

    public Integer M0() {
        return null;
    }

    public void Q0() {
    }

    public C0Z7B VS() {
        return null;
    }

    @Override // X.C0Z77
    public void WG(DmtStatusView dmtStatusView) {
    }

    public CachalotAsyncConfig<FeedStructModel> Xg() {
        return null;
    }

    @Override // X.InterfaceC891850Ys0
    public void Z() {
    }

    @Override // X.C0Z77
    public int tQ() {
        return 0;
    }

    public int vL() {
        return 1;
    }

    @Override // X.InterfaceC891850Ys0
    public final long LLLFZ() {
        return this.o;
    }

    @Override // X.InterfaceC891850Ys0
    public final int P() {
        return this.p;
    }

    @Override // X.InterfaceC891850Ys0
    public final InterfaceC896970Z0q a0() {
        return this.f;
    }

    public CachalotFeedViewModule() {
        this(null);
    }

    @Override // X.InterfaceC891850Ys0
    public String LJJJI() {
        return DetailPageStatus.UN_KNOWN.getValue();
    }

    @Override // X.InterfaceC891850Ys0
    public final C0YR8 LLJJIJIIJIL() {
        return new C882100YcH(this);
    }

    @Override // X.InterfaceC891850Ys0
    public final void LLZIL() {
        C0Z65 c0z65 = this.f;
        if (c0z65 != null) {
            c0z65.LLZIL();
        }
    }

    @Override // X.InterfaceC891850Ys0
    public final int LIZIZ() {
        C0Z65 c0z65 = this.f;
        if (c0z65 != null) {
            return c0z65.LIZIZ();
        }
        return -1;
    }

    @Override // X.InterfaceC891850Ys0
    public final int LIZLLL() {
        C0Z65 c0z65 = this.f;
        if (c0z65 != null) {
            return c0z65.LIZLLL();
        }
        return -1;
    }

    @Override // X.InterfaceC891850Ys0
    public final InterfaceC893430YuY LJFF() {
        C0Z65 c0z65 = this.f;
        if (c0z65 != null) {
            return c0z65.LJFF();
        }
        return null;
    }

    @Override // X.InterfaceC891850Ys0
    public final void LJJIL() {
        C0Z65 c0z65 = this.f;
        if (c0z65 != null) {
            c0z65.LJJJJJL(true);
        }
        C0Z65 c0z652 = this.f;
        if (c0z652 != null) {
            c0z652.LJJJJLI();
        }
    }

    @Override // X.InterfaceC891850Ys0
    public final InterfaceC884120YfX LJJLIIIJJIZ() {
        if (this.l == null) {
            this.l = new C897740Z3p(this);
        }
        return this.l;
    }

    @Override // X.InterfaceC891850Ys0
    public final AsyncVhManager<FeedStructModel> LLZZZIL() {
        C0Z65 c0z65 = this.f;
        if (c0z65 != null) {
            return c0z65.LLZZZIL();
        }
        return null;
    }

    @Override // X.InterfaceC891850Ys0
    public final List<CachalotCard<?>> LLZZZZ() {
        List<CachalotCard<?>> listLLZZZZ;
        C0Z65 c0z65 = this.f;
        if (c0z65 == null || (listLLZZZZ = c0z65.LLZZZZ()) == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return listLLZZZZ;
    }

    @Override // X.InterfaceC891850Ys0
    public final RecyclerViewAbstract e() {
        if (this.k == null) {
            this.k = new C897750Z3q(this);
        }
        return this.k;
    }

    @Override // X.InterfaceC891850Ys0
    public final int getFirstVisibleItemPosition() {
        C0Z65 c0z65 = this.f;
        if (c0z65 != null) {
            return c0z65.getFirstVisibleItemPosition();
        }
        return -1;
    }

    @Override // X.InterfaceC891850Ys0
    public final int getItemCount() {
        C0Z65 c0z65 = this.f;
        if (c0z65 != null) {
            return c0z65.getItemCount();
        }
        return 0;
    }

    @Override // X.InterfaceC891850Ys0
    public final Integer getPaddingBottom() {
        C0Z65 c0z65 = this.f;
        if (c0z65 != null) {
            return Integer.valueOf(c0z65.getPaddingBottom());
        }
        return null;
    }

    public final C898510Z6o K0() {
        FeedModel data;
        C0Z65 c0z65 = this.f;
        if (c0z65 != null) {
            data = c0z65.getData();
        } else {
            data = null;
        }
        if (!(data instanceof C898510Z6o)) {
            return null;
        }
        return (C898510Z6o) data;
    }

    @Override // X.InterfaceC891850Ys0
    public final C898340Z5x LLIIJI() {
        C0Z75 c0z75J;
        C0Z65 c0z65 = this.f;
        if (c0z65 != null && (c0z75J = c0z65.j()) != null) {
            return new C898340Z5x(c0z75J.LJI, c0z75J.LJFF);
        }
        return null;
    }

    public void S0() {
        Fragment fragment;
        SearchFluencyMonitor searchFluencyMonitorLIZ;
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (fragment = c0zhlB0.LIZIZ) != null && (searchFluencyMonitorLIZ = C890840YqN.LIZ(fragment)) != null) {
            searchFluencyMonitorLIZ.el1();
        }
    }

    @Override // X.InterfaceC891850Ys0
    public final View getFeedView() {
        View view;
        Context context;
        C0Z65 c0z65 = this.f;
        if (c0z65 == null || (view = c0z65.getView()) == null) {
            C0ZHL c0zhlB0 = B0();
            if (c0zhlB0 != null) {
                context = c0zhlB0.LIZ;
            } else {
                context = null;
            }
            view = new View(context);
        }
        return view;
    }

    @Override // X.InterfaceC891850Ys0
    public final View LJJIJL() {
        View view;
        Context context;
        View view2;
        C0Z65 c0z65 = this.f;
        if (c0z65 == null || (view2 = c0z65.getView()) == null || (view = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.cj)) == null) {
            C0ZHL c0zhlB0 = B0();
            if (c0zhlB0 != null) {
                context = c0zhlB0.LIZ;
            } else {
                context = null;
            }
            view = new View(context);
        }
        return view;
    }

    @Override // X.InterfaceC891850Ys0
    public final void LJJJJL() {
        FeedViewConfig feedViewConfig = this.d;
        if (feedViewConfig != null && !feedViewConfig.getUseNativeLoadMoreEmpty()) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "CachalotFeedViewModule_showLoadMoreEmpty");
            transmitHandler.post(new Runnable() { // from class: X.0Z60
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C0Z65 c0z65 = this.a.f;
                    if (c0z65 != null) {
                        c0z65.LJJJJJL(false);
                    }
                }
            });
            return;
        }
        C0Z65 c0z65 = this.f;
        if (c0z65 != null) {
            c0z65.LJJJJJL(true);
        }
        C0Z65 c0z652 = this.f;
        if (c0z652 == null) {
            return;
        }
        c0z652.LJJJJL();
    }

    @Override // X.InterfaceC891850Ys0
    public void LLLLLLL() {
        Fragment fragment;
        View view;
        C0Z67 c0z67U;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C0Z65 c0z65 = this.f;
        if (c0z65 != null && (c0z67U = c0z65.u()) != null) {
            c0z67U.LJIILLIIL(jCurrentTimeMillis);
        }
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (fragment = c0zhlB0.LIZIZ) != null && (view = fragment.getView()) != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0Z5t
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C0Z67 c0z67U2;
                    FeedViewSignal feedViewSignal = FeedViewSignal.ON_REFRESH_VIEW_DRAW_END;
                    feedViewSignal.setWhat(Long.valueOf(jCurrentTimeMillis));
                    C1196770h8i<FeedViewSignal> c1196770h8i = this.f9509m;
                    if (c1196770h8i != null) {
                        c1196770h8i.LJIIIIZZ(feedViewSignal);
                    }
                    feedViewSignal.setWhat(null);
                    this.S0();
                    C0Z65 c0z652 = this.f;
                    if (c0z652 != null && (c0z67U2 = c0z652.u()) != null) {
                        c0z67U2.LJI(jCurrentTimeMillis);
                    }
                }
            });
        }
        if (Chunk2MsgRecordExperiment.LIZ()) {
            C1HCZ.LIZIZ();
        }
    }

    public final void V0() {
        RecyclerView recyclerView;
        RecyclerView.LayoutManager layoutManager;
        if (((Boolean) RVPrefetchOpt.LIZ.getValue()).booleanValue()) {
            View viewLJJIJL = LJJIJL();
            if ((viewLJJIJL instanceof RecyclerView) && (recyclerView = (RecyclerView) viewLJJIJL) != null && (layoutManager = recyclerView.getLayoutManager()) != null) {
                layoutManager.setItemPrefetchEnabled(true);
            }
        }
    }

    @Override // X.InterfaceC891850Ys0
    public void clearData() {
        SimpleItemAnimator simpleItemAnimator;
        RecyclerView recyclerView;
        if (((Boolean) RVClearDataAnimationOpt.LIZ.getValue()).booleanValue()) {
            View viewLJJIJL = LJJIJL();
            RecyclerView.ItemAnimator itemAnimator = null;
            if ((viewLJJIJL instanceof RecyclerView) && (recyclerView = (RecyclerView) viewLJJIJL) != null) {
                itemAnimator = recyclerView.getItemAnimator();
            }
            if ((itemAnimator instanceof SimpleItemAnimator) && (simpleItemAnimator = (SimpleItemAnimator) itemAnimator) != null) {
                simpleItemAnimator.setSupportsChangeAnimations(false);
            }
        }
        C0Z65 c0z65 = this.f;
        if (c0z65 != null) {
            c0z65.clearData();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public void onDetach() {
        List listU;
        super.onDetach();
        C0Z8L.d = null;
        C0Z65 c0z65 = this.f;
        if (c0z65 != null && (listU = c0z65.U(C0Z68.class)) != null) {
            Iterator it = listU.iterator();
            while (it.hasNext()) {
                ((C0Z68) it.next()).LJJIJIL();
            }
        }
        C0Z65 c0z652 = this.f;
        if (c0z652 != null) {
            c0z652.detach();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final FeedModel N0() {
        BusinessConfig businessConfig;
        Map<String, FeedStructModel> extraFreshStruct;
        FeedStructModel feedStructModel;
        T t2;
        FeedModel feedModelCopy;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        C898510Z6o c898510Z6oK0 = K0();
        if (c898510Z6oK0 != null && (businessConfig = c898510Z6oK0.c) != null && (extraFreshStruct = businessConfig.getExtraFreshStruct()) != null && (feedStructModel = extraFreshStruct.get("second_layout")) != null) {
            C0Z8C.LIZ("CachalotFeedViewModule_handleSecordLayout", "");
            C898510Z6o c898510Z6oK02 = K0();
            if (c898510Z6oK02 != null && (feedModelCopy = c898510Z6oK02.copy()) != null) {
                feedModelCopy.setStruct(feedStructModel);
                C0Z65 c0z65 = this.f;
                t2 = feedModelCopy;
                if (c0z65 != null) {
                    c0z65.V(feedModelCopy);
                    t2 = feedModelCopy;
                }
            } else {
                t2 = 0;
            }
            objectRef.element = t2;
        }
        return (FeedModel) objectRef.element;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public void onPause() {
        Fragment fragment;
        C0Z8N c0z8nE;
        List listU;
        boolean zPush = SceneContextTracker.push(this, "onPause", "business");
        super.onPause();
        SceneContextTracker.pop(zPush);
        C0Z65 c0z65 = this.f;
        if (c0z65 != null && (listU = c0z65.U(C0Z68.class)) != null) {
            Iterator it = listU.iterator();
            while (it.hasNext()) {
                ((C0Z68) it.next()).LJIL();
            }
        }
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null) {
            fragment = c0zhlB0.LIZIZ;
        } else {
            fragment = null;
        }
        EventBusWrapper.unregister(fragment);
        C0Z65 c0z652 = this.f;
        if (c0z652 != null && (c0z8nE = c0z652.e()) != null) {
            C0Z8G.LIZ.LJIILJJIL(c0z8nE);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public void onResume() {
        Fragment fragment;
        C0Z8N c0z8nE;
        List listU;
        boolean zPush = SceneContextTracker.push(this, "onResume", "business");
        super.onResume();
        SceneContextTracker.pop(zPush);
        C0Z65 c0z65 = this.f;
        if (c0z65 != null && (listU = c0z65.U(C0Z68.class)) != null) {
            Iterator it = listU.iterator();
            while (it.hasNext()) {
                ((C0Z68) it.next()).LJIJJLI();
            }
        }
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null) {
            fragment = c0zhlB0.LIZIZ;
        } else {
            fragment = null;
        }
        EventBusWrapper.register(fragment);
        C0Z65 c0z652 = this.f;
        if (c0z652 != null && (c0z8nE = c0z652.e()) != null) {
            C0Z8G.LIZ.LJIILIIL(c0z8nE);
        }
    }

    @Override // X.InterfaceC891850Ys0
    public final void LJJJJJL(boolean z) {
        C0Z65 c0z65 = this.f;
        if (c0z65 != null) {
            c0z65.LJJJJJL(z);
        }
    }

    @Override // X.InterfaceC891850Ys0
    public void LJJJJLI(InterfaceC893530Yui DetailPageStatusListener) {
        Intrinsics.checkNotNullParameter(DetailPageStatusListener, "DetailPageStatusListener");
    }

    @Override // X.InterfaceC891850Ys0
    public void LJLLLLLL(InterfaceC893530Yui DetailPageStatusListener) {
        Intrinsics.checkNotNullParameter(DetailPageStatusListener, "DetailPageStatusListener");
    }

    @Override // X.InterfaceC891850Ys0
    public final void LLZL(int i) {
        C0Z65 c0z65 = this.f;
        if (c0z65 != null) {
            c0z65.LLZL(i);
        }
    }

    @Override // X.InterfaceC891850Ys0
    public final void b(boolean z) {
        C0Z65 c0z65 = this.f;
        if (c0z65 != null) {
            c0z65.b(z);
        }
    }

    @Override // X.C0Z77
    public int eu(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return -1;
    }

    public Integer o(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    @Override // X.InterfaceC891850Ys0
    public final AbstractC887460Ykv<?> LIZJ(int i) {
        return (AbstractC887460Ykv) ((LinkedHashMap) this.n).get(Integer.valueOf(i));
    }

    @Override // X.InterfaceC891850Ys0
    public final ICachalotCard LJIIL(Function1<? super FeedStructModel, Boolean> condition) {
        Intrinsics.checkNotNullParameter(condition, "condition");
        C0Z65 c0z65 = this.f;
        if (c0z65 != null) {
            return c0z65.LJIIL(condition);
        }
        return null;
    }

    @Override // X.InterfaceC891850Ys0
    public final void LLZILL(InterfaceC1334190kiM loadMoreStatusViewCreator) {
        Intrinsics.checkNotNullParameter(loadMoreStatusViewCreator, "loadMoreStatusViewCreator");
        C0Z65 c0z65 = this.f;
        if (c0z65 != null) {
            c0z65.LLZILL(loadMoreStatusViewCreator);
        }
    }

    @Override // X.InterfaceC891850Ys0
    public final FeedStructModel LLZLL(int i) {
        C0Z65 c0z65 = this.f;
        if (c0z65 != null) {
            return c0z65.LLZLL(i);
        }
        return null;
    }

    @Override // X.InterfaceC891850Ys0
    public final ICachalotCard LLZLLIL(FeedStructModel node) {
        Intrinsics.checkNotNullParameter(node, "node");
        C0Z65 c0z65 = this.f;
        if (c0z65 != null) {
            return c0z65.LLZLLIL(node);
        }
        return null;
    }

    @Override // X.InterfaceC891850Ys0
    public final Integer LLZZJLIL(FeedStructModel structModel) {
        Intrinsics.checkNotNullParameter(structModel, "structModel");
        C0Z65 c0z65 = this.f;
        if (c0z65 != null) {
            return c0z65.LLZZJLIL(structModel);
        }
        return null;
    }

    @Override // X.InterfaceC891850Ys0
    public final void LLZZLLIL(CharSequence text) {
        Intrinsics.checkNotNullParameter(text, "text");
        C0Z65 c0z65 = this.f;
        if (c0z65 != null) {
            c0z65.LLZZLLIL(text);
        }
    }

    @Subscribe
    public void onEvent(C0Z6K event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.f == null) {
        } else {
            throw null;
        }
    }

    public CachalotFeedViewModule(FeedViewConfig feedViewConfig) {
        this.d = feedViewConfig;
        this.e = "CachalotFeedViewModule";
        this.f9509m = new C1196770h8i<>();
        this.n = new LinkedHashMap();
    }

    public final FeedStructModel L0(int i) {
        FeedModel data;
        List<FeedStructModel> flatList;
        C0Z65 c0z65 = this.f;
        if (c0z65 != null && (data = c0z65.getData()) != null && (flatList = data.getFlatList()) != null) {
            return (FeedStructModel) CollectionsKt___CollectionsKt.getOrNull(flatList, i);
        }
        return null;
    }

    @Override // X.InterfaceC891850Ys0
    public final String LJJ(FeedStructModel model) {
        C1EKV c1ekvB0;
        Intrinsics.checkNotNullParameter(model, "model");
        C0Z65 c0z65 = this.f;
        if (c0z65 != null && (c1ekvB0 = c0z65.b0()) != null) {
            return c1ekvB0.LJJ(model);
        }
        return null;
    }

    @Override // X.InterfaceC891850Ys0
    public final ICachalotCard LJJIII(FeedStructModel node) {
        Intrinsics.checkNotNullParameter(node, "node");
        C0Z65 c0z65 = this.f;
        if (c0z65 != null) {
            return c0z65.LJIIL(new ALambdaS896S0100000_12(node, 219));
        }
        return null;
    }

    @Override // X.InterfaceC891850Ys0
    public final void LJLI(C0ZFY observer) {
        CachalotContext cachalotContextLJIJJ;
        Intrinsics.checkNotNullParameter(observer, "observer");
        C0Z65 c0z65 = this.f;
        if (c0z65 != null && (cachalotContextLJIJJ = c0z65.LJIJJ()) != null) {
            C0ZEB.LIZ(cachalotContextLJIJJ, (C0ZF0) observer);
        }
    }

    @Override // X.InterfaceC891850Ys0
    public final void LLJLIL(C0ZFY observer) {
        CachalotContext cachalotContextLJIJJ;
        Intrinsics.checkNotNullParameter(observer, "observer");
        C0Z65 c0z65 = this.f;
        if (c0z65 != null && (cachalotContextLJIJJ = c0z65.LJIJJ()) != null) {
            C0ZEB.LIZJ(cachalotContextLJIJJ, observer);
        }
    }

    @Override // X.InterfaceC891850Ys0
    public final ISearchData LLLII(int i) {
        Object data;
        BusinessDataItem businessDataItem;
        FeedStructModel feedStructModelL0 = L0(i);
        if (feedStructModelL0 != null && (businessDataItem = feedStructModelL0.getBusinessDataItem()) != null) {
            data = businessDataItem.getData();
        } else {
            data = null;
        }
        if (!(data instanceof ISearchData)) {
            return null;
        }
        return (ISearchData) data;
    }

    @Override // X.InterfaceC891850Ys0
    public final C1183010gmW LLLLZLL(long j) {
        C0Z67 c0z67U;
        C0Z65 c0z65 = this.f;
        if (c0z65 != null && (c0z67U = c0z65.u()) != null) {
            return c0z67U.LJI(j);
        }
        return null;
    }

    @Override // X.InterfaceC891850Ys0
    public final <T> T LLZLI(Class<T> providerClass) {
        CachalotContext cachalotContextLJIILL;
        Intrinsics.checkNotNullParameter(providerClass, "providerClass");
        C0Z65 c0z65 = this.f;
        if (c0z65 != null && (cachalotContextLJIILL = c0z65.LJIILL()) != null) {
            return (T) cachalotContextLJIILL.LIZLLL(providerClass);
        }
        return null;
    }

    public void X0(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        C0Z65 c0z65 = this.f;
        if (c0z65 != null) {
            c0z65.LJJJJJL(true);
        }
        C0Z65 c0z652 = this.f;
        if (c0z652 != null) {
            c0z652.showLoadMoreError(e);
        }
    }

    @Override // X.InterfaceC891850Ys0
    public final Object getParam(String str) {
        CachalotContext cachalotContextLJIJJ;
        C0Z65 c0z65 = this.f;
        if (c0z65 != null && (cachalotContextLJIJJ = c0z65.LJIJJ()) != null) {
            return cachalotContextLJIJJ.LJFF("StreamStateProviderWithParentSearch");
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public void u(C0ZHL moduleContext) {
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.u(moduleContext);
        CachalotALog.LJ(this.e, "onAttach");
        O0(moduleContext);
        W0(moduleContext, this.f);
        U0(moduleContext);
    }

    @Override // X.InterfaceC891850Ys0
    /* renamed from: P0, reason: merged with bridge method [inline-methods] */
    public void LJJIIJ(C898510Z6o data) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(data, "data");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadMoreData: ");
        CopyOnWriteArrayList<BusinessDataItem> businessData = data.getBusinessData();
        if (businessData != null) {
            numValueOf = Integer.valueOf(businessData.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        StringBuilderCache.release(sb);
        C0Z65 c0z65 = this.f;
        if (c0z65 != null) {
            c0z65.K(data);
        }
    }

    public void U0(C0ZHL moduleContext) {
        String btmId;
        BuildContainerConfig buildContainerConfigLIZJ;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        C0ZHR c0zhrLIZJ = C897930Z4i.LIZJ(moduleContext);
        if (c0zhrLIZJ != null && (buildContainerConfigLIZJ = c0zhrLIZJ.LIZJ()) != null) {
            btmId = buildContainerConfigLIZJ.getBtmId();
        } else {
            btmId = null;
        }
        Fragment fragment = moduleContext.LIZIZ;
        if (fragment != null && StringExtKt.isNotNullOrEmpty(btmId)) {
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            WeakReference weakReference = new WeakReference(fragment);
            Intrinsics.checkNotNull(btmId);
            btmSDK.registerPageInstance(new BtmPageInstance(weakReference, btmId, true, false, false, null));
        }
    }

    @Override // X.InterfaceC891850Ys0
    public void LLLLZLLLI(boolean z) {
        this.q = z;
        ALambdaS905S0100000_21 aLambdaS905S0100000_21 = new ALambdaS905S0100000_21(this, 82);
        if (z) {
            C0Z65 c0z65 = this.f;
            if (c0z65 != null) {
                c0z65.LJIIIIZZ(new ALambdaS494S0200000_21(this, (CachalotFeedViewModule) aLambdaS905S0100000_21, (Function1<? super FeedModel, Unit>) 28));
            }
            C0Z65 c0z652 = this.f;
            if (c0z652 != null) {
                c0z652.LJIJI(new ALambdaS494S0200000_21((Function1) aLambdaS905S0100000_21, (Function1<? super FeedModel, Unit>) this, (CachalotFeedViewModule) 29));
                return;
            }
            return;
        }
        C0Z65 c0z653 = this.f;
        if (c0z653 != null) {
            c0z653.LJIIIIZZ(new ALambdaS494S0200000_21(this, (CachalotFeedViewModule) aLambdaS905S0100000_21, (Function1<? super FeedModel, Unit>) 30));
        }
        C0Z65 c0z654 = this.f;
        if (c0z654 == null) {
            return;
        }
        c0z654.LJIJI(new ALambdaS494S0200000_21((Function1) aLambdaS905S0100000_21, (Function1<? super FeedModel, Unit>) this, (CachalotFeedViewModule) 31));
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public void LLLLLLLZIL(C0ZHL moduleContext) {
        C0Z4H<C898510Z6o> c0z4h;
        Object next;
        Object next2;
        Object next3;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        this.g = (SearchKeywordViewModel) ViewModelProviders.of(moduleContext.LIZJ).get(SearchKeywordViewModel.class);
        IModule iModuleLIZ = moduleContext.LIZLLL.LIZ("network");
        Object obj = null;
        if (iModuleLIZ instanceof C0Z4H) {
            c0z4h = (C0Z4H) iModuleLIZ;
        } else {
            c0z4h = null;
        }
        this.h = c0z4h;
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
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
        this.i = (InterfaceC887880Ylb) next;
        Iterator<T> it2 = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it2.hasNext()) {
                next2 = it2.next();
                if (next2 instanceof C0Z12) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        if (!(next2 instanceof C0Z12)) {
            next2 = null;
        }
        this.j = (C0Z12) next2;
        Iterator<T> it3 = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it3.hasNext()) {
                next3 = it3.next();
                if (next3 instanceof InterfaceC898320Z5v) {
                    break;
                }
            } else {
                next3 = null;
                break;
            }
        }
        if (next3 instanceof InterfaceC898320Z5v) {
            obj = next3;
        }
        final InterfaceC898320Z5v interfaceC898320Z5v = (InterfaceC898320Z5v) obj;
        if (interfaceC898320Z5v != null) {
            interfaceC898320Z5v.LJJJJLL(C897930Z4i.LJIIIZ(moduleContext));
        }
        C0Z4H<C898510Z6o> c0z4h2 = this.h;
        if (c0z4h2 != null) {
            c0z4h2.LJJIIZI(moduleContext.LIZIZ, new AObjectS159S0100000_21(this, ReportExperiment.MASK_REPORT));
        }
        FeedViewConfig feedViewConfig = this.d;
        if (feedViewConfig != null && Intrinsics.areEqual(feedViewConfig.getUseExternalNetwork(), Boolean.TRUE)) {
            return;
        }
        C0Z4H<C898510Z6o> c0z4h3 = this.h;
        if (c0z4h3 != null) {
            c0z4h3.LJJJJJ(moduleContext.LIZIZ, new C085R<C1184720gpH<C898510Z6o>>() { // from class: X.0Z5u
                /* JADX WARN: Multi-variable type inference failed */
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj2) {
                    C898510Z6o c898510Z6o;
                    InterfaceC898320Z5v interfaceC898320Z5v2;
                    C1184720gpH it4 = (C1184720gpH) obj2;
                    Intrinsics.checkNotNullParameter(it4, "it");
                    if ((it4 instanceof C1184710gpG) && (c898510Z6o = (C898510Z6o) it4.LIZIZ) != null && (interfaceC898320Z5v2 = interfaceC898320Z5v) != null) {
                        interfaceC898320Z5v2.LLJILLL(it4.LIZ, it4.LIZLLL, c898510Z6o);
                    }
                }
            });
        }
        C0Z4H<C898510Z6o> c0z4h4 = this.h;
        if (c0z4h4 != null) {
            c0z4h4.LJJJJJ(moduleContext.LIZIZ, new AObjectS125S0300000_21(this, moduleContext, interfaceC898320Z5v, 0));
        }
        C0Z4H<C898510Z6o> c0z4h5 = this.h;
        if (c0z4h5 != null) {
            c0z4h5.LJJIIZI(moduleContext.LIZIZ, new AObjectS125S0300000_21(this, moduleContext, interfaceC898320Z5v, 1));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0096  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void R0(X.C898510Z6o r6) {
        /*
            r5 = this;
            com.ss.android.ugc.aweme.discover.mob.SearchPageConfigSettings r0 = com.ss.android.ugc.aweme.discover.mob.SearchPageConfigSettings.INSTANCE
            boolean r0 = r0.getIS_OPEN()
            r1 = 0
            java.lang.String r3 = ""
            if (r0 == 0) goto L9f
            X.0gfN r2 = X.C1178580gfN.LIZ
            X.0ZHL r0 = r5.B0()
            if (r0 == 0) goto L9c
            androidx.fragment.app.FragmentActivity r0 = r0.LIZJ
            if (r0 == 0) goto L9c
            int r0 = r0.hashCode()
        L1b:
            com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider r4 = r2.LIZIZ(r0)
            if (r4 == 0) goto L96
            X.0ZHL r0 = r5.B0()
            if (r0 == 0) goto L94
            com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.PageConfig r2 = r0.LJ
        L29:
            boolean r0 = r2 instanceof X.C0Z2H
            if (r0 == 0) goto L35
            X.0Z2H r2 = (X.C0Z2H) r2
            if (r2 == 0) goto L35
            java.lang.String r0 = r2.LIZLLL
            if (r0 != 0) goto L36
        L35:
            r0 = r3
        L36:
            com.ss.android.ugc.aweme.search.mob.SearchCommonMobParam r4 = r4.getMobParamByTabType(r0)
            if (r4 == 0) goto L96
        L3c:
            if (r6 == 0) goto L4a
            com.ss.android.ugc.aweme.feed.model.LogPbBean r0 = r6.getLogPb()
            if (r0 == 0) goto L4a
            java.lang.String r0 = r0.getImprId()
            if (r0 != 0) goto L4b
        L4a:
            r0 = r3
        L4b:
            r4.LIZ = r0
            if (r6 == 0) goto L59
            com.ss.android.ugc.aweme.discover.model.globaldoodle.GlobalDoodleConfig r0 = X.C898070Z4w.LJIIIIZZ(r6)
            if (r0 == 0) goto L59
            java.lang.String r0 = r0.requestKeyword
            if (r0 != 0) goto L5a
        L59:
            r0 = r3
        L5a:
            r4.LIZIZ = r0
            if (r6 == 0) goto L92
            com.google.gson.JsonObject r0 = r6.getLog()
        L62:
            r4.LIZJ = r0
            X.0ZHL r0 = r5.B0()
            if (r0 == 0) goto L6c
            com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.PageConfig r1 = r0.LJ
        L6c:
            boolean r0 = r1 instanceof X.C0Z2H
            if (r0 == 0) goto L79
            X.0Z2H r1 = (X.C0Z2H) r1
            if (r1 == 0) goto L79
            java.lang.String r0 = r1.LIZLLL
            if (r0 == 0) goto L79
            r3 = r0
        L79:
            r4.LIZLLL = r3
            X.0Z65 r0 = r5.f
            if (r0 == 0) goto L91
            com.ss.ugc.android.cachalot.core.CachalotContext r3 = r0.LJIJJ()
            if (r3 == 0) goto L91
            java.lang.Class<com.ss.android.ugc.aweme.search.mob.SearchCommonMobParam> r2 = com.ss.android.ugc.aweme.search.mob.SearchCommonMobParam.class
            kotlin.jvm.internal.ALambdaS852S0100000_21 r1 = new kotlin.jvm.internal.ALambdaS852S0100000_21
            r0 = 621(0x26d, float:8.7E-43)
            r1.<init>(r4, r0)
            r3.LIZIZ(r2, r1)
        L91:
            return
        L92:
            r0 = r1
            goto L62
        L94:
            r2 = r1
            goto L29
        L96:
            com.ss.android.ugc.aweme.search.mob.SearchCommonMobParam r4 = new com.ss.android.ugc.aweme.search.mob.SearchCommonMobParam
            r4.<init>()
            goto L3c
        L9c:
            r0 = 0
            goto L1b
        L9f:
            com.ss.android.ugc.aweme.search.mob.SearchCommonMobParam r4 = new com.ss.android.ugc.aweme.search.mob.SearchCommonMobParam
            r4.<init>()
            goto L3c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule.R0(X.0Z6o):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v22, types: [X.0Z6M] */
    /* JADX WARN: Type inference failed for: r0v35, types: [X.0Z5s] */
    public void O0(final C0ZHL moduleContext) {
        String str;
        C0Z65 c0z65;
        C1EKV c1ekvB0;
        CachalotContext cachalotContextLJIJJ;
        CachalotContext cachalotContextLJIJJ2;
        CachalotContext cachalotContextLJIJJ3;
        CachalotContext cachalotContextLJIJJ4;
        CachalotContext cachalotContextLJIJJ5;
        CachalotContext cachalotContextLJIJJ6;
        C0Z65 c0z652;
        CachalotContext cachalotContextLJIJJ7;
        CachalotContext cachalotContextLJIJJ8;
        GeneralFeedContainerCore generalFeedContainerCore;
        RecyclerView recyclerView;
        PageConfig pageConfig;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        C0ZET c0zet = C900620ZEr.LIZ;
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 == null || (pageConfig = c0zhlB0.LJ) == null || (str = pageConfig.LIZ) == null) {
            str = "";
        }
        CachalotContext cachalotContextLIZJ = c0zet.LIZJ(moduleContext.LIZ, str);
        cachalotContextLIZJ.LJIIJ = this;
        String containerType = J0();
        Integer numM0 = M0();
        Intrinsics.checkNotNullParameter(containerType, "containerType");
        ContainerCore containerCoreLIZ = c0zet.LIZ(cachalotContextLIZJ, numM0, containerType);
        Intrinsics.checkNotNull(containerCoreLIZ, "null cannot be cast to non-null type com.ss.ugc.android.cachalot.common.container.IFeedContainer");
        C0Z65 c0z653 = (C0Z65) containerCoreLIZ;
        FeedViewConfig feedViewConfig = this.d;
        if (feedViewConfig != null && Boolean.valueOf(feedViewConfig.getUseNativeLoadMoreEmpty()) != null) {
            c0z653.LJIILIIL(this.d.getUseNativeLoadMoreEmpty());
        }
        FeedViewConfig feedViewConfig2 = this.d;
        if (feedViewConfig2 != null) {
            c0z653.R(feedViewConfig2.getUpdatePaddingWhenLayoutInfoEmpty());
        }
        FeedViewConfig feedViewConfig3 = this.d;
        if (feedViewConfig3 != null && feedViewConfig3.getSetClipToPadding() && (recyclerView = c0z653.getRecyclerView()) != null) {
            recyclerView.setClipToPadding(false);
        }
        this.f = c0z653;
        if ((c0z653 instanceof GeneralFeedContainerCore) && (generalFeedContainerCore = (GeneralFeedContainerCore) c0z653) != null) {
            boolean zBooleanValue = ((Boolean) SearchDrawChildOpt.LIZ.getValue()).booleanValue();
            boolean zBooleanValue2 = ((Boolean) SearchDrawChildForceFrameLayoutOpt.LIZ.getValue()).booleanValue();
            NestedCoordinatorLayout nestedCoordinatorLayoutLJJIII = generalFeedContainerCore.LJJIII();
            nestedCoordinatorLayoutLJJIII.setEnableDrawChildOpt(zBooleanValue);
            nestedCoordinatorLayoutLJJIII.setForceOptFrameLayout(zBooleanValue2);
        }
        C0Z65 c0z654 = this.f;
        if (c0z654 != null && (cachalotContextLJIJJ8 = c0z654.LJIJJ()) != null) {
            cachalotContextLJIJJ8.LJFF = new C0Z7H() { // from class: X.0YqC
                @Override // X.C0Z7H
                public final boolean isViewValid() {
                    return this.a.C0();
                }
            };
        }
        if (OpenMixPerformanceOptExperiment.LIZIZ && (c0z652 = this.f) != null && (cachalotContextLJIJJ7 = c0z652.LJIJJ()) != null) {
            AFLambdaS379S0000000_21 aFLambdaS379S0000000_21 = AFLambdaS379S0000000_21.get$arr$(38);
            Intrinsics.checkNotNullParameter(aFLambdaS379S0000000_21, "<set-?>");
            cachalotContextLJIJJ7.LJIIIIZZ = aFLambdaS379S0000000_21;
        }
        C0Z65 c0z655 = this.f;
        if (c0z655 != null) {
            c0z655.N(new C0Z6A() { // from class: X.0Z69
                @Override // X.C0Z6A, X.C0Z51
                public final void showLoadEmpty() {
                    this.a.LJJJJL();
                }
            });
        }
        C0Z65 c0z656 = this.f;
        if (c0z656 != 0) {
            c0z656.L(new C0Z7G() { // from class: X.0Z5s
                @Override // X.C0Z7G
                public final boolean d0() {
                    FeedViewConfig feedViewConfig4 = this.a.d;
                    boolean z = false;
                    if (feedViewConfig4 == null || !feedViewConfig4.getNeedLoadMoreCheck()) {
                        return true;
                    }
                    C0Z4H<C898510Z6o> c0z4h = this.a.h;
                    if (c0z4h != null && c0z4h.isRefreshing()) {
                        z = true;
                    }
                    return !z;
                }

                @Override // X.C0Z7G
                public final void loadMore() {
                    C898510Z6o c898510Z6oH;
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    InterfaceC887880Ylb<?, C898510Z6o> interfaceC887880Ylb = this.a.i;
                    if (interfaceC887880Ylb != null && (c898510Z6oH = interfaceC887880Ylb.h()) != null && c898510Z6oH.hasMore()) {
                        this.a.getClass();
                        C1172020gUn c1172020gUnLIZIZ = new C1172030gUo(SearchRequestTrigger.LOAD_MORE).LIZIZ();
                        CachalotFeedViewModule cachalotFeedViewModule = this.a;
                        C0Z12 c0z12 = cachalotFeedViewModule.j;
                        if (c0z12 != null) {
                            c0z12.LJLJLLL(new HashMap<>(), c1172020gUnLIZIZ);
                        } else {
                            C0Z4H<C898510Z6o> c0z4h = cachalotFeedViewModule.h;
                            if (c0z4h != null) {
                                c0z4h.LLLLZLLIL(c1172020gUnLIZIZ, new HashMap());
                            }
                        }
                    } else {
                        this.a.LJJJJL();
                    }
                    ((C2380391I0c) ViewModelProviders.of(moduleContext.LIZIZ).get(C2380391I0c.class)).Yk1(new C2380511I0o(new C2380421I0f(SystemClock.uptimeMillis() - jUptimeMillis, jUptimeMillis), TraceType.LOAD_MORE));
                }
            });
        }
        C0Z65 c0z657 = this.f;
        if (c0z657 != null && (cachalotContextLJIJJ6 = c0z657.LJIJJ()) != null) {
            cachalotContextLJIJJ6.LIZ(String.class, "search_keyword", new ALambdaS852S0100000_21(this, 616));
        }
        C0Z65 c0z658 = this.f;
        if (c0z658 != null && (cachalotContextLJIJJ5 = c0z658.LJIJJ()) != null) {
            cachalotContextLJIJJ5.LIZIZ(Fragment.class, new ALambdaS852S0100000_21(moduleContext, 617));
        }
        C0Z65 c0z659 = this.f;
        if (c0z659 != null && (cachalotContextLJIJJ4 = c0z659.LJIJJ()) != null) {
            cachalotContextLJIJJ4.LIZIZ(RecyclerView.class, new ALambdaS852S0100000_21(this, 618));
        }
        C0Z65 c0z6510 = this.f;
        if (c0z6510 != null && (cachalotContextLJIJJ3 = c0z6510.LJIJJ()) != null) {
            cachalotContextLJIJJ3.LIZIZ(C0ZHL.class, new ALambdaS852S0100000_21(moduleContext, 619));
        }
        C0Z65 c0z6511 = this.f;
        if (c0z6511 != null && (cachalotContextLJIJJ2 = c0z6511.LJIJJ()) != null) {
            cachalotContextLJIJJ2.LIZIZ(C874120YAt.class, new ALambdaS852S0100000_21(moduleContext, 614));
        }
        C0Z65 c0z6512 = this.f;
        if (c0z6512 != null) {
            c0z6512.LJIIZILJ(new ALambdaS494S0200000_21(this, moduleContext, 32));
        }
        C0Z65 c0z6513 = this.f;
        if (c0z6513 != null && (cachalotContextLJIJJ = c0z6513.LJIJJ()) != null) {
            cachalotContextLJIJJ.LIZIZ(InterfaceC898280Z5r.class, new ALambdaS852S0100000_21(this, 615));
        }
        FeedViewConfig feedViewConfig4 = this.d;
        if (feedViewConfig4 != null && Intrinsics.areEqual(feedViewConfig4.getDisableFooter(), Boolean.TRUE) && (c0z65 = this.f) != null && (c1ekvB0 = c0z65.b0()) != null) {
            c1ekvB0.LJJJLIIL(true);
        }
        if (C886140Yin.LIZ) {
            C0Z65 c0z6514 = this.f;
            if (c0z6514 != 0) {
                c0z6514.I(new RvPrefetchTraceRecorder() { // from class: X.0Z6M
                    @Override // com.ss.ugc.android.cachalot.core.async.RvPrefetchTraceRecorder
                    public final void recordPrefetchTrace(long j, long j2) {
                        ((C2380391I0c) ViewModelProviders.of(moduleContext.LIZIZ).get(C2380391I0c.class)).Yk1(new C2380531I0q(new C2380421I0f(j2, j), true));
                    }
                });
            }
            AsyncVhManager<FeedStructModel> asyncVhManagerLLZZZIL = LLZZZIL();
            if (asyncVhManagerLLZZZIL != null) {
                InterfaceC2295451EmK interfaceC2295451EmK = new InterfaceC2295451EmK() { // from class: X.0Z6L
                    @Override // X.InterfaceC2295451EmK
                    public final void LIZIZ(long j, long j2) {
                        ((C2380391I0c) ViewModelProviders.of(moduleContext.LIZIZ).get(C2380391I0c.class)).Yk1(new C2380531I0q(new C2380421I0f(j2, j), false));
                    }

                    @Override // X.InterfaceC2295451EmK
                    public final void LIZJ(long j, long j2) {
                        ((C2380391I0c) ViewModelProviders.of(moduleContext.LIZIZ).get(C2380391I0c.class)).Yk1(new C2380531I0q(new C2380421I0f(j2, j), false));
                    }

                    @Override // X.InterfaceC2295451EmK
                    public final void LIZ(long j, long j2, String cardType) {
                        Intrinsics.checkNotNullParameter(cardType, "cardType");
                        ((C2380391I0c) ViewModelProviders.of(moduleContext.LIZIZ).get(C2380391I0c.class)).Yk1(new C899340Z9t(new C2380421I0f(j2, j), cardType));
                    }
                };
                AsyncBindManager<FeedStructModel> asyncBindManager = asyncVhManagerLLZZZIL.LJI;
                if (asyncBindManager != null) {
                    asyncBindManager.LJIIL = interfaceC2295451EmK;
                    asyncBindManager.LJIIIIZZ.LJII = interfaceC2295451EmK;
                }
            }
        }
    }

    public /* bridge */ /* synthetic */ void LLLF(Object obj, C1184720gpH c1184720gpH) {
        T0((C898510Z6o) obj, null);
    }

    @Override // X.InterfaceC891850Ys0
    public void I(AbstractC887460Ykv<?> card, int i) {
        Intrinsics.checkNotNullParameter(card, "card");
        this.n.put(Integer.valueOf(i), card);
    }

    @Override // X.InterfaceC891850Ys0
    public final void LLII(LifecycleOwner lifecycleOwner, Observer<FeedViewSignal> observer) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.f9509m.LIZ(lifecycleOwner, observer);
    }

    @Override // X.InterfaceC891850Ys0
    public final FeedStructModel LLZLLLL(Function2<Object, ? super Long, Boolean> condition, long j) {
        Intrinsics.checkNotNullParameter(condition, "condition");
        C0Z65 c0z65 = this.f;
        if (c0z65 != null) {
            return c0z65.LLZLLLL(condition, j);
        }
        return null;
    }

    @Override // X.InterfaceC891850Ys0
    public final void A(String paramKey, Object obj) {
        CachalotContext cachalotContextLJIJJ;
        Intrinsics.checkNotNullParameter(paramKey, "paramKey");
        C0Z65 c0z65 = this.f;
        if (c0z65 != null && (cachalotContextLJIJJ = c0z65.LJIJJ()) != null) {
            cachalotContextLJIJJ.LIZJ(paramKey, obj);
        }
    }

    @Override // X.InterfaceC891850Ys0
    public final <T> void f(Class<T> clazz, Function0<? extends T> provider) {
        CachalotContext cachalotContextLJIJJ;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(provider, "provider");
        C0Z65 c0z65 = this.f;
        if (c0z65 != null && (cachalotContextLJIJJ = c0z65.LJIJJ()) != null) {
            cachalotContextLJIJJ.LIZIZ(clazz, provider);
        }
    }

    @Override // X.InterfaceC891850Ys0
    public void LLIZLLLIL(int i, Function1<? super FeedModel, Unit> handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        if (i == this.r) {
            return;
        }
        FeedModel feedModel = this.f9510t;
        this.f9510t = this.s;
        this.s = feedModel;
        this.r = i;
        if (feedModel != null) {
            handler.invoke(feedModel);
        }
        C0Z65 c0z65 = this.f;
        if (c0z65 != null) {
            c0z65.D(this.s);
        }
    }

    @Override // X.InterfaceC891850Ys0
    public final void LLILL(AbstractC887460Ykv<?> card, int i) {
        Intrinsics.checkNotNullParameter(card, "card");
        if (((Boolean) CachalotCardMapFixSettings.LIZ.getValue()).booleanValue()) {
            Iterator it = ((LinkedHashMap) this.n).entrySet().iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((Map.Entry) it.next()).getValue(), card)) {
                    it.remove();
                }
            }
            return;
        }
        this.n.remove(Integer.valueOf(i));
    }

    public void W0(C0ZHL moduleContext, C0Z65 c0z65) {
        ContainerBackgroundColor containerBackgroundColor;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        if (c0z65 == null) {
            return;
        }
        c0z65.X(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(moduleContext.LIZJ.getResources(), R.color.__res_0x7f060198));
        c0z65.x(2);
        c0z65.M();
        c0z65.C();
        c0z65.A();
        FeedViewConfig feedViewConfig = this.d;
        if (feedViewConfig != null && (containerBackgroundColor = feedViewConfig.getContainerBackgroundColor()) != null) {
            try {
                if (C0Z8X.LIZ(moduleContext.LIZJ)) {
                    iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(containerBackgroundColor.getDarkColor());
                } else {
                    iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(containerBackgroundColor.getLightColor());
                }
                RecyclerView recyclerView = c0z65.getRecyclerView();
                if (recyclerView != null) {
                    recyclerView.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.mod1.cac13", "secac5ui", "java/lang/Exception", ProfileManager.VERSION);
                if (SearchTool.LJIIJJI()) {
                    throw e;
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public void onViewCreated(View view, Bundle bundle) {
        Fragment fragment;
        SearchFluencyMonitor searchFluencyMonitorLIZ;
        Window window;
        String str;
        PageConfig pageConfig;
        Intrinsics.checkNotNullParameter(view, "view");
        boolean zPush = SceneContextTracker.push(this, "onViewCreated", "business");
        super.onViewCreated(view, bundle);
        SceneContextTracker.pop(zPush);
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (searchFluencyMonitorLIZ = C890840YqN.LIZ((fragment = c0zhlB0.LIZIZ))) != null) {
            FragmentActivity activity = fragment.getActivity();
            if (activity != null) {
                window = activity.getWindow();
            } else {
                window = null;
            }
            C0ZHL c0zhlB02 = B0();
            if (c0zhlB02 == null || (pageConfig = c0zhlB02.LJ) == null || (str = pageConfig.LIZ) == null) {
                str = "";
            }
            searchFluencyMonitorLIZ.j = str;
            if (C886140Yin.LIZ) {
                searchFluencyMonitorLIZ.k = window;
                searchFluencyMonitorLIZ.l = (C2380391I0c) ViewModelProviders.of(fragment).get(C2380391I0c.class);
            }
            C0Z65 c0z65 = this.f;
            if (c0z65 != null) {
                searchFluencyMonitorLIZ.bl1(c0z65);
            }
        }
    }

    public void T0(C898510Z6o data, C1184720gpH<C898510Z6o> c1184720gpH) {
        Integer numValueOf;
        int iIntValue;
        C874120YAt c874120YAt;
        Object next;
        C898510Z6o c898510Z6o;
        C0Z65 c0z65;
        View view;
        Integer cardCount;
        Intrinsics.checkNotNullParameter(data, "data");
        String str = this.e;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refreshData, feedModel: ");
        sb.append(System.identityHashCode(data));
        CachalotALog.LJ(str, StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("refreshData: ");
        CopyOnWriteArrayList<BusinessDataItem> businessData = data.getBusinessData();
        Object obj = null;
        if (businessData != null) {
            numValueOf = Integer.valueOf(businessData.size());
        } else {
            numValueOf = null;
        }
        sb2.append(numValueOf);
        StringBuilderCache.release(sb2);
        C1182980gmT c1182980gmT = C1182980gmT.LIZ;
        C0Z8L.d = C1182980gmT.LJIIIZ(D0());
        System.currentTimeMillis();
        BusinessConfig businessConfig = data.c;
        int multiMod = 0;
        if (businessConfig != null && (cardCount = businessConfig.getCardCount()) != null) {
            iIntValue = cardCount.intValue();
        } else {
            iIntValue = 0;
        }
        this.p = iIntValue;
        C0Z65 c0z652 = this.f;
        if (c0z652 != null) {
            c0z652.t(data);
        }
        C0Z65 c0z653 = this.f;
        if (c0z653 != null) {
            c0z653.scrollToTop();
        }
        if (!data.LJIIJJI()) {
            LLLLLLL();
        }
        if (!OptimizeAutoExperiment.LIZ() && (c0z65 = this.f) != null && (view = c0z65.getView()) != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0YT4
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C874120YAt c874120YAt2;
                    Object obj2;
                    Object next2;
                    C0ZHL c0zhlB0 = this.a.B0();
                    if (c0zhlB0 != null && (c874120YAt2 = c0zhlB0.LIZLLL) != null) {
                        Iterator<T> it = c874120YAt2.LIZIZ().iterator();
                        while (true) {
                            obj2 = null;
                            if (it.hasNext()) {
                                next2 = it.next();
                                if (next2 instanceof InterfaceC887430Yks) {
                                    break;
                                }
                            } else {
                                next2 = null;
                                break;
                            }
                        }
                        if (next2 instanceof InterfaceC887430Yks) {
                            obj2 = next2;
                        }
                        InterfaceC887430Yks interfaceC887430Yks = (InterfaceC887430Yks) obj2;
                        if (interfaceC887430Yks != null) {
                            interfaceC887430Yks.onResume();
                        }
                    }
                }
            });
        }
        if (this.q) {
            BusinessConfig businessConfig2 = data.c;
            if (businessConfig2 != null) {
                multiMod = businessConfig2.getMultiMod();
            }
            this.r = multiMod;
            this.s = data;
            FeedModel feedModelN0 = N0();
            this.f9510t = feedModelN0;
            if ((feedModelN0 instanceof C898510Z6o) && (c898510Z6o = (C898510Z6o) feedModelN0) != null) {
                c898510Z6o.a = data.a;
            }
            C0ZHL c0zhlB0 = B0();
            if (c0zhlB0 != null && (c874120YAt = c0zhlB0.LIZLLL) != null) {
                Iterator<T> it = c874120YAt.LIZIZ().iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (next instanceof InterfaceC894640YwV) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                if (next instanceof InterfaceC894640YwV) {
                    obj = next;
                }
                InterfaceC894640YwV interfaceC894640YwV = (InterfaceC894640YwV) obj;
                if (interfaceC894640YwV != null) {
                    interfaceC894640YwV.Y(this.f9510t);
                }
            }
        }
        Lazy lazy = CachalotALog.LIZ;
    }
}
