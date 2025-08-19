package com.ss.android.ugc.aweme.detail.pocket;

import X.AbstractC1696680u91;
import X.AbstractC1697830uAs;
import X.AbstractC1697860uAv;
import X.AbstractC554310Lhq;
import X.C0NQ6;
import X.C1229490hzU;
import X.C1697820uAr;
import X.C1699990uEM;
import X.C508670JqQ;
import X.C781820Uev;
import X.InterfaceC1362450lRw;
import X.InterfaceC1512505pI;
import X.InterfaceC1696780u9B;
import X.InterfaceC1696870u9K;
import X.InterfaceC1698120uBL;
import X.InterfaceC1698630uCA;
import X.InterfaceC1700010uEO;
import Y.ACListenerS50S0100000_13;
import Y.AObjectS151S0100000_13;
import Y.AObjectS170S0100000_33;
import Y.ASListenerS22S0100000_33;
import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshListener;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.detail.pocket.AbsPocketComponent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel;
import com.ss.android.ugc.aweme.feed.viewmodel.FlowAwemeSet;
import com.ss.android.ugc.aweme.views.FpsRecyclerView;
import com.ss.android.ugc.aweme.views.PocketRefreshLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public abstract class AbsPocketComponent<K extends FlowAwemeSet, VM extends AbstractC1696680u91<K>, VH extends AbstractC1697830uAs<K, VM>> implements InterfaceC1696780u9B<Aweme, K, VM>, InterfaceC1700010uEO, InterfaceC1512505pI, ByteXGenericLifecycleObserver {
    public final InterfaceC1696870u9K<Aweme, K, VM> a;
    public final C781820Uev b;
    public PocketRefreshLayout c;
    public RecyclerView d;
    public DmtStatusView e;
    public final ArrayList<InterfaceC1362450lRw> f;
    public final ArrayList<InterfaceC1698120uBL> g;
    public final ArrayList<InterfaceC1698630uCA> h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public int f9316m;
    public String n;
    public boolean o;
    public final Lazy p;
    public final AObjectS170S0100000_33 q;
    public final AObjectS151S0100000_13 r;
    public final AObjectS170S0100000_33 s;

    /* renamed from: t, reason: collision with root package name */
    public final AObjectS151S0100000_13 f9317t;
    public final AObjectS151S0100000_13 u;
    public final AObjectS151S0100000_13 v;
    public final AObjectS170S0100000_33 w;

    public abstract C1697820uAr LIZLLL();

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public final void onCreate() {
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onResume() {
    }

    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_CREATE) {
            onCreate();
            return;
        }
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    public Observer<Boolean> LJ() {
        return this.w;
    }

    @Override // X.InterfaceC1696780u9B
    public final void TN0() {
        LJFF();
    }

    @Override // X.InterfaceC1696780u9B
    public final AbstractC1697860uAv C10() {
        return LIZIZ();
    }

    public final AbstractC1697860uAv<K, VM, VH> LIZIZ() {
        return (AbstractC1697860uAv) this.k.getValue();
    }

    public final AbstractC554310Lhq<K> LIZJ() {
        return (AbstractC554310Lhq) this.j.getValue();
    }

    public boolean hasMore() {
        return BaseDataFlowViewModel.this.q;
    }

    @Override // X.InterfaceC1512505pI
    public final void loadMore() {
        LIZJ().rl1(null);
    }

    @Override // X.InterfaceC1017920cUF
    public final void preload() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preload start ");
        sb.append(this.o);
        ALog.d("AbsPocketComponent", StringBuilderCache.release(sb));
        if (this.o) {
            loadMore();
        }
    }

    public final void LJFF() {
        if (!BaseDataFlowViewModel.this.r) {
            PocketRefreshLayout pocketRefreshLayout = this.c;
            if (pocketRefreshLayout != null) {
                pocketRefreshLayout.setEnabled(false);
            }
        } else {
            PocketRefreshLayout pocketRefreshLayout2 = this.c;
            if (pocketRefreshLayout2 != null) {
                pocketRefreshLayout2.setEnabled(true);
            }
        }
        if (hasMore()) {
            handleHasMore(true);
        } else {
            handleHasMore(false);
        }
    }

    @Override // X.InterfaceC1696780u9B
    public void scrollToTop() {
        RecyclerView.LayoutManager layoutManager;
        ((RecyclerView.SmoothScroller) this.p.getValue()).setTargetPosition(0);
        RecyclerView recyclerView = this.d;
        if (recyclerView != null && (layoutManager = recyclerView.getLayoutManager()) != null) {
            layoutManager.startSmoothScroll((RecyclerView.SmoothScroller) this.p.getValue());
        }
    }

    @Override // X.InterfaceC1696780u9B
    public void bx(InterfaceC1362450lRw listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f.remove(listener);
    }

    @Override // X.InterfaceC1696780u9B
    public void dF(InterfaceC1698630uCA listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.h.remove(listener);
    }

    @Override // X.InterfaceC1696780u9B
    public final void ts(InterfaceC1698120uBL listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.g.remove(listener);
    }

    @Override // X.InterfaceC1700010uEO
    public final void LLZL(int i) {
        if (i == 1) {
            if (BaseDataFlowViewModel.this.r) {
                LIZJ().sl1(null);
            }
        } else {
            if (i != 2) {
                return;
            }
            preload();
        }
    }

    @Override // X.InterfaceC1696780u9B
    public void W21(InterfaceC1698630uCA listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!this.h.contains(listener)) {
            this.h.add(listener);
        }
    }

    @Override // X.InterfaceC1696780u9B
    public void qd1(InterfaceC1362450lRw listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!this.f.contains(listener)) {
            this.f.add(listener);
        }
    }

    @Override // X.InterfaceC1696780u9B
    public final void sx0(InterfaceC1698120uBL listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!this.g.contains(listener)) {
            this.g.add(listener);
        }
    }

    public final DmtTextView LIZ(int i) {
        int i2;
        Resources resources;
        DmtTextView dmtTextView = new DmtTextView(this.a.getPocketContext());
        if (!(this.a.getPocketFragment() instanceof PocketDetailFragment)) {
            i2 = R.color.__res_0x7f060095;
        } else {
            i2 = R.color.TextPrimary;
        }
        Context pocketContext = this.a.getPocketContext();
        if (pocketContext != null && (resources = pocketContext.getResources()) != null) {
            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, i2));
        }
        dmtTextView.setTextSize(15.0f);
        dmtTextView.setText(i);
        dmtTextView.setGravity(17);
        return dmtTextView;
    }

    @Override // X.InterfaceC1017920cUF
    public final void handleHasMore(boolean z) {
        if (!z) {
            this.o = false;
            LIZIZ().o = null;
            RecyclerView recyclerView = this.d;
            if (recyclerView != null) {
                TimonTransmit.android_view_View_postDelayed(recyclerView, new Runnable(this) { // from class: X.0uC6
                    public CallbackRunnable _d_p;
                    public final /* synthetic */ AbsPocketComponent<K, VM, VH> a;

                    {
                        this.a = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LIZIZ().LLLLLLLLLL();
                    }
                }, 500L);
                return;
            }
            return;
        }
        this.o = true;
        LIZIZ().o = this;
        LIZIZ().resetLoadMoreState();
    }

    @Override // X.InterfaceC1696780u9B
    public void initStatusView(DmtStatusView view) {
        Resources resources;
        int i;
        Intrinsics.checkNotNullParameter(view, "view");
        this.e = view;
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(this.a.getPocketActivity());
        Intrinsics.checkNotNullExpressionValue(builderCreateDefaultBuilder, "createDefaultBuilder(...)");
        this.a.getPocketActivity();
        builderCreateDefaultBuilder.setEmptyView(LIZ(R.string.__res_0x7f112420));
        DmtTextView dmtTextViewLIZ = LIZ(R.string.__res_0x7f115413);
        builderCreateDefaultBuilder.setErrorView(dmtTextViewLIZ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextViewLIZ, new ACListenerS50S0100000_13(this, 81));
        DmtStatusView dmtStatusView = this.e;
        if (dmtStatusView != null) {
            dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        }
        Context pocketContext = this.a.getPocketContext();
        if (pocketContext != null && (resources = pocketContext.getResources()) != null) {
            AbstractC1697860uAv<K, VM, VH> abstractC1697860uAvLIZIZ = LIZIZ();
            if (!(this.a.getPocketFragment() instanceof PocketDetailFragment)) {
                i = R.color.__res_0x7f060097;
            } else {
                i = R.color.TextSecondary;
            }
            abstractC1697860uAvLIZIZ.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, i);
            LIZIZ().LLLLLIL(resources.getString(R.string.__res_0x7f112421));
        }
    }

    @Override // X.InterfaceC1696780u9B
    public void hF0(String str, boolean z) {
        Collection collection;
        RecyclerView.LayoutManager layoutManager;
        int i;
        if (TextUtils.isEmpty(str) || !this.a.getPocketFragment().isAdded() || (collection = LIZIZ().mItems) == null) {
            return;
        }
        Iterator it = collection.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            int i3 = i2 + 1;
            if (Intrinsics.areEqual(((Aweme) it.next()).getAid(), str)) {
                if (i2 >= 0) {
                    boolean z2 = true;
                    if (LIZIZ().y == null) {
                        z2 = false;
                    }
                    if (!z && !z2 && i2 - 1 >= 0) {
                        i2 = i;
                    }
                    RecyclerView recyclerView = this.d;
                    if (recyclerView != null) {
                        layoutManager = recyclerView.getLayoutManager();
                    } else {
                        layoutManager = null;
                    }
                    if (layoutManager instanceof LinearLayoutManager) {
                        ((LinearLayoutManager) layoutManager).scrollToPositionWithOffset(i2, 0);
                        return;
                    }
                    return;
                }
                return;
            }
            i2 = i3;
        }
    }

    public AbsPocketComponent(InterfaceC1696870u9K<Aweme, K, VM> pocketContext, C781820Uev config) {
        Intrinsics.checkNotNullParameter(pocketContext, "pocketContext");
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = pocketContext;
        this.b = config;
        this.f = new ArrayList<>();
        this.g = new ArrayList<>();
        this.h = new ArrayList<>();
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 236));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 237));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 235));
        this.l = "";
        this.n = "";
        this.o = true;
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 238));
        this.q = new AObjectS170S0100000_33(this, 131);
        this.r = new AObjectS151S0100000_13(this, 22);
        this.s = new AObjectS170S0100000_33(this, 133);
        this.f9317t = new AObjectS151S0100000_13(this, 20);
        this.u = new AObjectS151S0100000_13(this, 23);
        this.v = new AObjectS151S0100000_13(this, 21);
        this.w = new AObjectS170S0100000_33(this, 132);
    }

    @Override // X.InterfaceC1696780u9B
    public void mb(PocketRefreshLayout refreshLayout, FpsRecyclerView recyclerView, String label) {
        Intrinsics.checkNotNullParameter(refreshLayout, "refreshLayout");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(label, "label");
        this.c = refreshLayout;
        this.d = recyclerView;
        this.n = label;
        recyclerView.setItemAnimator(null);
        Context context = recyclerView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        recyclerView.setLayoutManager(new SeriesWraplinearLayoutManager(context));
        recyclerView.setAdapter(LIZIZ());
        recyclerView.setNestedScrollingEnabled(true);
        recyclerView.setLabel(this.n);
        Context context2 = recyclerView.getContext();
        Intrinsics.checkNotNull(context2);
        recyclerView.addItemDecoration(new C0NQ6((int) UIUtils.dip2Px(context2, 0.0f)));
        RecyclerView recyclerView2 = this.d;
        if (recyclerView2 != null) {
            recyclerView2.addOnScrollListener(new ASListenerS22S0100000_33(this, 4));
        }
        RecyclerView recyclerView3 = this.d;
        if (recyclerView3 != null) {
            C1699990uEM.LIZ(recyclerView3, this);
        }
        PocketRefreshLayout pocketRefreshLayout = this.c;
        if (pocketRefreshLayout != null) {
            pocketRefreshLayout.setEnabled(true);
            pocketRefreshLayout.setNestedScrollingEnabled(false);
            pocketRefreshLayout.setEnableRefresh(this.b.LIZ);
            pocketRefreshLayout.setRecyclerView(this.d);
            Context pocketContext = this.a.getPocketContext();
            Intrinsics.checkNotNull(pocketContext);
            pocketRefreshLayout.LIZ(new C1229490hzU(pocketContext));
            pocketRefreshLayout.H0 = new OnRefreshListener(this) { // from class: X.0uC5
                public final /* synthetic */ AbsPocketComponent<FlowAwemeSet, AbstractC1696680u91<Object>, AbstractC1697830uAs<Object, Object>> a;

                {
                    this.a = this;
                }

                @Override // com.scwang.smartrefresh.layout.listener.OnRefreshListener
                public final void onRefresh(RefreshLayout it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    if (!NetworkUtils.isNetworkAvailable(this.a.a.getPocketContext())) {
                        DmtToast.makeNegativeToast(this.a.a.getPocketContext(), R.string.network_unavailable).show();
                        PocketRefreshLayout pocketRefreshLayout2 = this.a.c;
                        if (pocketRefreshLayout2 != null) {
                            pocketRefreshLayout2.setRefreshing(false);
                            return;
                        }
                        return;
                    }
                    this.a.LIZJ().sl1(null);
                }
            };
        }
        DmtStatusView dmtStatusView = this.e;
        if (dmtStatusView != null) {
            dmtStatusView.showLoading();
        }
        AbstractC554310Lhq<K> flow = LIZJ();
        Intrinsics.checkNotNullParameter(flow, "flow");
        flow.ol1().observe(this.a.getPocketActivity(), this.q);
        BaseDataFlowViewModel<T, K>.a aVar = flow.f10126t;
        BaseDataFlowViewModel.this.c.observe(this.a.getPocketActivity(), this.r);
        BaseDataFlowViewModel.this.j.observe(this.a.getPocketActivity(), this.s);
        BaseDataFlowViewModel.this.g.observe(this.a.getPocketActivity(), this.f9317t);
        BaseDataFlowViewModel.this.i.observe(this.a.getPocketActivity(), this.u);
        BaseDataFlowViewModel.this.f.observe(this.a.getPocketActivity(), this.v);
        BaseDataFlowViewModel.this.e.observe(this.a.getPocketActivity(), LJ());
        ((AbstractC1696680u91) this.i.getValue()).u.observe(this.a.getPocketActivity(), new C508670JqQ(new ALambdaS917S0100000_33(this, (AbsPocketComponent<FlowAwemeSet, AbstractC1696680u91<Object>, AbstractC1697830uAs<Object, Object>>) 198)));
    }
}
