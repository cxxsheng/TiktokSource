package com.ss.android.ugc.aweme.o.c2feed.core;

import X.AbstractC20207713vM;
import X.C09JX;
import X.C14CV;
import X.C1B6B;
import X.C1B7O;
import X.C1B7U;
import X.C1B7V;
import X.C1B8B;
import X.C1B8C;
import X.C1B9W;
import X.C20207613vL;
import X.C2203901B7h;
import X.C2203911B7i;
import X.C2203921B7j;
import X.C618650O8e;
import X.C618680O8h;
import X.InterfaceC1002100c4j;
import X.InterfaceC2202461B1t;
import X.InterfaceC2287851Ea4;
import X.InterfaceC564930Lyy;
import X.ViewOnAttachStateChangeListenerC2203981B7p;
import Y.ACListenerS42S0100000_4;
import Y.ASListenerS6S0100000_13;
import android.content.Context;
import android.os.Looper;
import android.util.TypedValue;
import android.view.Choreographer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LifecycleRegistry;
import androidx.recyclerview.widget.AdapterListUpdateCallback;
import androidx.recyclerview.widget.AsyncDifferConfig;
import androidx.recyclerview.widget.AsyncListDiffer;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.dux.vacant.DuxVacantView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.scwang.smartrefresh.layout.listener.OnLoadMoreListener;
import com.scwang.smartrefresh.layout.listener.OnRefreshListener;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import com.ss.android.ugc.aweme.o.c2feed.core.data.ILoadListener;
import com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard;
import com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.SkeletonFullSpanCard;
import com.ss.android.ugc.aweme.o.c2feed.core.exp.C2LoadMoreBounceBackOptimizeExp;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.o.c2feed.core.nita.NitaHelper;
import com.ss.android.ugc.aweme.o.c2feed.core.presenter.C2FeedState;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2FeedConfig;
import com.ss.android.ugc.aweme.o.c2feed.view.C2PaddingDecoration;
import com.ss.android.ugc.aweme.o.focusplay.OScrollStateHelper;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.android.ugc.aweme.o.oseekbar.util.ExtKt;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.FpsMonitor;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes42.dex */
public final class C2Feed implements LifecycleOwner {
    public static final Companion Companion = new Companion();
    public final Lazy A;
    public final ViewOnAttachStateChangeListenerC2203981B7p B;
    public final AsyncListDiffer<C2Model> C;
    public final ACListenerS42S0100000_4 D;
    public C2PaddingDecoration E;
    public final ViewGroup a;
    public final C2FeedConfig b;
    public final View c;
    public final RecyclerView e;
    public final SmartRefreshLayout f;
    public DmtStatusView g;
    public View h;
    public View i;
    public final View j;
    public ILoadListener k;

    /* renamed from: m, reason: collision with root package name */
    public final C2203901B7h f11457m;
    public final C2Adapter n;
    public OScrollStateHelper o;
    public C2FeedState p;
    public final C1B7V q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f11458t;
    public boolean u;
    public final C2FeedStatus v;
    public final Lazy w;
    public final TransmitHandler x;
    public final List<RecyclerView.OnScrollListener> y;
    public final List<InterfaceC1002100c4j> z;
    public List<C2Model> d = new ArrayList();
    public final List<InterfaceC2202461B1t> l = new ArrayList();

    public final void feed(List<? extends C2Model> list, boolean z) {
        feed$default(this, list, z, false, false, 0, 28, null);
    }

    public final List<C2Model> getMDataList() {
        return this.d;
    }

    public final RecyclerView getRecyclerView() {
        return this.e;
    }

    public final C2FeedStatus getStatus() {
        return this.v;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes6.dex */
    public static final class LoadMoreOrRefresh {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LoadMoreOrRefresh[] $VALUES;
        public static final LoadMoreOrRefresh LoadMore;
        public static final LoadMoreOrRefresh Refresh;

        public static EnumEntries<LoadMoreOrRefresh> getEntries() {
            return $ENTRIES;
        }

        public static LoadMoreOrRefresh[] values() {
            return (LoadMoreOrRefresh[]) $VALUES.clone();
        }

        static {
            LoadMoreOrRefresh loadMoreOrRefresh = new LoadMoreOrRefresh("LoadMore", 0);
            LoadMore = loadMoreOrRefresh;
            LoadMoreOrRefresh loadMoreOrRefresh2 = new LoadMoreOrRefresh("Refresh", 1);
            Refresh = loadMoreOrRefresh2;
            LoadMoreOrRefresh[] loadMoreOrRefreshArr = {loadMoreOrRefresh, loadMoreOrRefresh2};
            $VALUES = loadMoreOrRefreshArr;
            $ENTRIES = EnumEntriesKt.enumEntries(loadMoreOrRefreshArr);
        }

        public static LoadMoreOrRefresh valueOf(String str) {
            return (LoadMoreOrRefresh) Enum.valueOf(LoadMoreOrRefresh.class, str);
        }

        public LoadMoreOrRefresh(String str, int i) {
        }
    }

    public final void LIZLLL() {
        AbstractC20207713vM abstractC20207713vMLJIIJ = LJIIJ();
        if (abstractC20207713vMLJIIJ != null) {
            abstractC20207713vMLJIIJ.LIZ(LifecycleOwnerKt.getLifecycleScope(this));
        }
    }

    public final void LJIIIZ() {
        this.r = false;
        SmartRefreshLayout smartRefreshLayout = this.f;
        if (smartRefreshLayout != null) {
            smartRefreshLayout.finishLoadMore();
        }
    }

    public final AbstractC20207713vM LJIIJ() {
        return (AbstractC20207713vM) this.A.getValue();
    }

    public final void LJIJ() {
        RecyclerView recyclerView = this.e;
        if (recyclerView != null) {
            LJIILLIIL(recyclerView, false);
        }
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        Lifecycle lifecycle;
        LifecycleOwner lifecycleOwner = this.b.LJJJI;
        if (lifecycleOwner == null || (lifecycle = lifecycleOwner.getLifecycle()) == null) {
            LifecycleRegistry lifecycleRegistry = new LifecycleRegistry(this);
            lifecycleRegistry.setCurrentState(Lifecycle.State.RESUMED);
            return lifecycleRegistry;
        }
        return lifecycle;
    }

    public final DmtStatusView LJIIJJI() {
        DmtStatusView dmtStatusView = this.g;
        if (dmtStatusView == null) {
            C2FeedConfig c2FeedConfig = this.b;
            if (!c2FeedConfig.LJJI && !c2FeedConfig.LJJIFFI) {
                return null;
            }
            this.g = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id.czt);
            DuxVacantView duxVacantViewLJIILL = LJIILL(false);
            DuxVacantView duxVacantViewLJIILL2 = LJIILL(true);
            DmtStatusView dmtStatusViewLJIIJJI = LJIIJJI();
            if (dmtStatusViewLJIIJJI != null) {
                DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(this.c.getContext());
                builderCreateDefaultBuilder.setEmptyView(duxVacantViewLJIILL2);
                builderCreateDefaultBuilder.setErrorView(duxVacantViewLJIILL);
                dmtStatusViewLJIIJJI.setBuilder(builderCreateDefaultBuilder);
            }
            DmtStatusView dmtStatusViewLJIIJJI2 = LJIIJJI();
            if (dmtStatusViewLJIIJJI2 != null) {
                dmtStatusViewLJIIJJI2.setTranslationY(this.b.LJJII);
            }
            return LJIIJJI();
        }
        return dmtStatusView;
    }

    public final View LJIIL() {
        TextView textView;
        View view = this.h;
        if (view == null) {
            ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id.cwc);
            if (viewGroup == null) {
                return null;
            }
            Function1<? super C2Feed, ? extends View> function1 = this.b.LJJIIZ;
            if (function1 != null) {
                this.h = function1.invoke(this);
                viewGroup.addView(LJIIL());
                return LJIIL();
            }
            LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.__res_0x7f0d05fa, viewGroup);
            if (this.b.LIZ() && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.cwg)) != null) {
                textView.setText(this.b.LJJIIJ);
            }
            this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.cwd);
            return LJIIL();
        }
        return view;
    }

    public final View LJIILIIL() {
        TextView textView;
        View view = this.i;
        if (view == null) {
            ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id.cwk);
            if (viewGroup == null) {
                return null;
            }
            Function1<? super C2Feed, ? extends View> function1 = this.b.LJJIIZI;
            if (function1 != null) {
                this.i = function1.invoke(this);
                viewGroup.addView(LJIILIIL());
                return LJIILIIL();
            }
            LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.__res_0x7f0d05fb, viewGroup);
            if (this.b.LIZ() && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.cwo)) != null) {
                textView.setText(this.b.LJJIIJZLJL);
            }
            this.i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.cwl);
            return LJIILIIL();
        }
        return view;
    }

    public final void LJIJI() {
        DmtStatusView dmtStatusViewLJIIJJI;
        View viewLJIILIIL;
        View viewLJIIL;
        if (this.b.LJIL && (viewLJIIL = LJIIL()) != null) {
            viewLJIIL.setVisibility(8);
        }
        if (this.b.LJJ && (viewLJIILIIL = LJIILIIL()) != null) {
            viewLJIILIIL.setVisibility(8);
        }
        C2FeedConfig c2FeedConfig = this.b;
        if ((c2FeedConfig.LJJIFFI || c2FeedConfig.LJJI) && (dmtStatusViewLJIIJJI = LJIIJJI()) != null) {
            dmtStatusViewLJIIJJI.setVisibility(8);
        }
        if (this.b.LJIJJLI) {
            View view = this.j;
            if (view != null) {
                view.setVisibility(0);
            }
            SmartRefreshLayout smartRefreshLayout = this.f;
            if (smartRefreshLayout != null) {
                smartRefreshLayout.setVisibility(8);
                return;
            }
            return;
        }
        SmartRefreshLayout smartRefreshLayout2 = this.f;
        if (smartRefreshLayout2 == null) {
            return;
        }
        smartRefreshLayout2.setVisibility(0);
    }

    public final void LJIILJJIL() {
        RecyclerView recyclerView;
        RecyclerView.LayoutManager layoutManagerInvoke;
        RecyclerView recyclerView2 = this.e;
        if (recyclerView2 != null) {
            C2FeedConfig c2FeedConfig = this.b;
            int i = c2FeedConfig.LJJIJL;
            if (i != 0) {
                if (i != 1) {
                    if (i != 3) {
                        layoutManagerInvoke = new LinearLayoutManager(this.a.getContext());
                    } else {
                        Function1<? super Context, ? extends RecyclerView.LayoutManager> function1 = c2FeedConfig.LJJIZ;
                        Context context = this.a.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        layoutManagerInvoke = function1.invoke(context);
                        if (layoutManagerInvoke == null && (layoutManagerInvoke = this.b.LJJIL) == null) {
                            final Context context2 = this.a.getContext();
                            final int i2 = this.b.LJJIJLIJ;
                            layoutManagerInvoke = new GridLayoutManager(context2, i2) { // from class: com.ss.android.ugc.aweme.o.c2feed.core.C2Feed$iniRecyclerViewLayoutManager$4
                                @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                                public final boolean canScrollVertically() {
                                    if (this.a.f11458t && super.canScrollVertically()) {
                                        return true;
                                    }
                                    return false;
                                }
                            };
                        }
                    }
                } else {
                    final Context context3 = this.a.getContext();
                    final int i3 = this.b.LJJIJLIJ;
                    layoutManagerInvoke = new GridLayoutManager(context3, i3) { // from class: com.ss.android.ugc.aweme.o.c2feed.core.C2Feed$iniRecyclerViewLayoutManager$3
                        @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                        public final boolean canScrollVertically() {
                            if (this.a.f11458t && super.canScrollVertically()) {
                                return true;
                            }
                            return false;
                        }
                    };
                }
            } else {
                final int i4 = c2FeedConfig.LJJIJLIJ;
                layoutManagerInvoke = new WrapStaggeredGridLayoutManager(i4) { // from class: com.ss.android.ugc.aweme.o.c2feed.core.C2Feed$iniRecyclerViewLayoutManager$1
                    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                    public final boolean canScrollVertically() {
                        if (this.b.f11458t && super.canScrollVertically()) {
                            return true;
                        }
                        return false;
                    }
                };
                this.b.getClass();
            }
            recyclerView2.setLayoutManager(layoutManagerInvoke);
        }
        C2PaddingDecoration c2PaddingDecoration = this.E;
        if (c2PaddingDecoration != null && (recyclerView = this.e) != null) {
            recyclerView.removeItemDecoration(c2PaddingDecoration);
        }
        this.b.getClass();
        int iLIZLLL = ExtKt.LIZLLL(this.b.LJJIJIIJI / 2.0f);
        C2FeedConfig c2FeedConfig2 = this.b;
        C2PaddingDecoration c2PaddingDecoration2 = new C2PaddingDecoration(iLIZLLL, c2FeedConfig2.LJJIJIIJIL, c2FeedConfig2.LJJIJIL, c2FeedConfig2.LJJIJLIJ);
        this.E = c2PaddingDecoration2;
        if (this.b.LJJIJ) {
            RecyclerView recyclerView3 = this.e;
            if (recyclerView3 != null) {
                recyclerView3.addItemDecoration(c2PaddingDecoration2);
            }
            if (this.b.LJJIJIL) {
                RecyclerView recyclerView4 = this.e;
                if (recyclerView4 != null) {
                    recyclerView4.setPadding(ExtKt.LIZLLL(r1.LJJIJIIJI / 2.0f), 0, ExtKt.LIZLLL(this.b.LJJIJIIJI / 2.0f), 0);
                    return;
                }
                return;
            }
            RecyclerView recyclerView5 = this.e;
            if (recyclerView5 == null) {
                return;
            }
            recyclerView5.setPadding(0, 0, 0, 0);
        }
    }

    public final void LJJII(InterfaceC2287851Ea4 footer) {
        Intrinsics.checkNotNullParameter(footer, "footer");
        SmartRefreshLayout smartRefreshLayout = this.f;
        if (smartRefreshLayout != null) {
            smartRefreshLayout.LJJIII(footer, -2);
        }
    }

    public final void LIZ(InterfaceC1002100c4j listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        OScrollStateHelper oScrollStateHelper = this.o;
        if (oScrollStateHelper != null) {
            oScrollStateHelper.LIZ(listener);
        } else {
            ((ArrayList) this.z).add(listener);
        }
    }

    public final void LIZIZ(RecyclerView.OnScrollListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        OScrollStateHelper oScrollStateHelper = this.o;
        if (oScrollStateHelper != null) {
            oScrollStateHelper.LIZIZ(listener);
        } else {
            ((ArrayList) this.y).add(listener);
        }
    }

    public final void LJIJJLI(InterfaceC1002100c4j listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        OScrollStateHelper oScrollStateHelper = this.o;
        if (oScrollStateHelper != null) {
            ((CopyOnWriteArrayList) oScrollStateHelper.u).remove(listener);
        } else {
            ((ArrayList) this.z).remove(listener);
        }
    }

    public final void LJJ(RecyclerView.OnScrollListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        OScrollStateHelper oScrollStateHelper = this.o;
        if (oScrollStateHelper != null) {
            ((ArrayList) oScrollStateHelper.f11462t).remove(listener);
        } else {
            ((ArrayList) this.y).remove(listener);
        }
    }

    public final void doLoadError(boolean z) {
        LJ(true);
        this.q.LIZ();
        if (z) {
            DuxToast.showText(this.a.getContext(), R.string.__res_0x7f116154);
        }
    }

    public final void LJIIZILJ(C2Model card) {
        Intrinsics.checkNotNullParameter(card, "card");
        RecyclerView recyclerView = this.e;
        if (recyclerView != null) {
            RecyclerView.ViewHolder viewHolderCreateViewHolder = this.n.createViewHolder(recyclerView, this.n.b.LIZJ(card));
            Intrinsics.checkNotNullExpressionValue(viewHolderCreateViewHolder, "createViewHolder(...)");
            viewHolderCreateViewHolder.itemView.setTag(Boolean.TRUE);
            recyclerView.getRecycledViewPool().putRecycledView(viewHolderCreateViewHolder);
        }
    }

    public final void addCard(AbsCard card) {
        Intrinsics.checkNotNullParameter(card, "card");
        card.setC2Feed(this);
        C2203901B7h c2203901B7h = this.f11457m;
        c2203901B7h.getClass();
        C1B7U.LIZ.getClass();
        c2203901B7h.LIZLLL.put(Integer.valueOf(C1B7U.LIZ(card)), card);
        card.onCardAdded();
    }

    public final void LJIJJ(RecyclerView recyclerView) {
        if (recyclerView != null) {
            OScrollStateHelper oScrollStateHelper = new OScrollStateHelper(null, this.b.LJJJJ, this, 1);
            C2FeedConfig c2FeedConfig = this.b;
            oScrollStateHelper.f11461m = c2FeedConfig.LJJJJI;
            oScrollStateHelper.l = c2FeedConfig.LJJJJIZL;
            Iterator<RecyclerView.OnScrollListener> it = this.y.iterator();
            while (it.hasNext()) {
                oScrollStateHelper.LIZIZ(it.next());
            }
            ((ArrayList) this.y).clear();
            Iterator<InterfaceC1002100c4j> it2 = this.z.iterator();
            while (it2.hasNext()) {
                oScrollStateHelper.LIZ(it2.next());
            }
            ((ArrayList) this.z).clear();
            oScrollStateHelper.LIZJ(recyclerView);
            C2FeedConfig c2FeedConfig2 = this.b;
            oScrollStateHelper.o = c2FeedConfig2.LJJJJZI;
            oScrollStateHelper.p = c2FeedConfig2.LJJJJLI;
            oScrollStateHelper.q = c2FeedConfig2.LJJJJLL;
            oScrollStateHelper.j = c2FeedConfig2.LJJJJJL;
            oScrollStateHelper.i = c2FeedConfig2.LJJJJJ;
            oScrollStateHelper.k = c2FeedConfig2.LJJJJL;
            this.o = oScrollStateHelper;
        }
    }

    public final void LJ(final boolean z) {
        int i;
        SmartRefreshLayout smartRefreshLayout;
        RefreshState state;
        this.s = z;
        this.r = false;
        SmartRefreshLayout smartRefreshLayout2 = this.f;
        if (smartRefreshLayout2 != null && (state = smartRefreshLayout2.getState()) != null) {
            i = C1B6B.LIZIZ[state.ordinal()];
        } else {
            i = -1;
        }
        if (i != 1) {
            if (i != 2) {
                if (!z) {
                    SmartRefreshLayout smartRefreshLayout3 = this.f;
                    if (smartRefreshLayout3 != null) {
                        smartRefreshLayout3.LJJI(true);
                        return;
                    }
                    return;
                }
                if (!this.b.getExtraConfig().LIZIZ || (smartRefreshLayout = this.f) == null) {
                    return;
                }
                smartRefreshLayout.LJJI(false);
                return;
            }
            if (!((Boolean) C2LoadMoreBounceBackOptimizeExp.LIZ.getValue()).booleanValue()) {
                this.b.getExtraConfig().getClass();
                if (z) {
                    SmartRefreshLayout smartRefreshLayout4 = this.f;
                    if (smartRefreshLayout4 == null) {
                        return;
                    }
                    smartRefreshLayout4.finishLoadMore();
                    return;
                }
                SmartRefreshLayout smartRefreshLayout5 = this.f;
                if (smartRefreshLayout5 == null) {
                    return;
                }
                smartRefreshLayout5.finishLoadMoreWithNoMoreData();
                return;
            }
            Choreographer.getInstance().postFrameCallback(new Choreographer.FrameCallback() { // from class: X.1B7t
                @Override // android.view.Choreographer.FrameCallback
                public final void doFrame(long j) {
                    if (z) {
                        SmartRefreshLayout smartRefreshLayout6 = this.f;
                        if (smartRefreshLayout6 != null) {
                            smartRefreshLayout6.finishLoadMore();
                            return;
                        }
                        return;
                    }
                    SmartRefreshLayout smartRefreshLayout7 = this.f;
                    if (smartRefreshLayout7 == null) {
                        return;
                    }
                    smartRefreshLayout7.finishLoadMoreWithNoMoreData();
                }
            });
            return;
        }
        if (z) {
            SmartRefreshLayout smartRefreshLayout6 = this.f;
            if (smartRefreshLayout6 == null) {
                return;
            }
            smartRefreshLayout6.finishRefresh();
            return;
        }
        SmartRefreshLayout smartRefreshLayout7 = this.f;
        if (smartRefreshLayout7 == null) {
            return;
        }
        smartRefreshLayout7.finishLoadMoreWithNoMoreData();
    }

    public final DuxVacantView LJIILL(boolean z) {
        String string;
        String string2;
        int i;
        if (z) {
            string = this.c.getContext().getString(R.string.__res_0x7f110f22);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            string2 = this.c.getContext().getString(R.string.__res_0x7f110f1e);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            i = R.drawable.__res_0x7f083473;
        } else {
            string = this.c.getContext().getString(R.string.__res_0x7f110f23);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            string2 = this.c.getContext().getString(R.string.__res_0x7f110f24);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            i = R.drawable.__res_0x7f083489;
        }
        String string3 = this.c.getContext().getString(R.string.__res_0x7f110f40);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        Context context = this.c.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        DuxVacantView duxVacantView = new DuxVacantView(context, null, null, 14);
        TextView titleView = duxVacantView.getTitleView();
        titleView.setText(string);
        titleView.setPadding(0, 0, 0, 0);
        titleView.setTextSize(1, 17.0f);
        ViewGroup.LayoutParams layoutParams = titleView.getLayoutParams();
        if (layoutParams != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(titleView, marginLayoutParams);
            TextView descView = duxVacantView.getDescView();
            descView.setText(string2);
            descView.setPadding(0, 0, 0, 0);
            descView.setTextSize(1, 14.0f);
            ViewGroup.LayoutParams layoutParams2 = descView.getLayoutParams();
            if (layoutParams2 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                marginLayoutParams2.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(descView, marginLayoutParams2);
                DuxButton btnView = duxVacantView.getBtnView();
                btnView.setText(string3);
                ViewGroup.LayoutParams layoutParams3 = btnView.getLayoutParams();
                if (layoutParams3 != null) {
                    ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3;
                    marginLayoutParams3.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 40, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    marginLayoutParams3.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 165, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(btnView, marginLayoutParams3);
                    ViewExtensionsKt.makeGone(duxVacantView.getSolutionEntranceView());
                    duxVacantView.disableAutoFitImageSize();
                    duxVacantView.setStatusImageSize(DuxVacantView.StatusImageSize.STANDARD);
                    duxVacantView.setStatusImage(ContextCompat.getDrawable(duxVacantView.getRootView().getContext(), i));
                    duxVacantView.setAlignment(DuxVacantView.Alignment.CENTER);
                    duxVacantView.setOnGuideBtnClickListener(new ACListenerS42S0100000_4(this, 448));
                    return duxVacantView;
                }
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
    }

    public final void LJJIII(C2FeedState value) {
        DmtStatusView dmtStatusViewLJIIJJI;
        View view;
        View viewLJIILIIL;
        View viewLJIILIIL2;
        SmartRefreshLayout smartRefreshLayout;
        SmartRefreshLayout smartRefreshLayout2;
        Intrinsics.checkNotNullParameter(value, "value");
        C2FeedState c2FeedState = this.p;
        List<InterfaceC2202461B1t> list = this.l;
        if (list != null) {
            Iterator<InterfaceC2202461B1t> it = list.iterator();
            while (it.hasNext()) {
                it.next().LIZ(c2FeedState, value);
            }
        }
        if (c2FeedState == C2FeedState.INITIAL) {
            int i = C1B6B.LIZJ[value.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        if (this.b.LJJ) {
                            View viewLJIILIIL3 = LJIILIIL();
                            if (viewLJIILIIL3 != null) {
                                viewLJIILIIL3.setVisibility(0);
                            }
                            View view2 = this.j;
                            if (view2 != null) {
                                view2.setVisibility(8);
                            }
                            SmartRefreshLayout smartRefreshLayout3 = this.f;
                            if (smartRefreshLayout3 != null) {
                                smartRefreshLayout3.setVisibility(8);
                            }
                        }
                        if (this.b.LJIIL && (smartRefreshLayout2 = this.f) != null) {
                            smartRefreshLayout2.setVisibility(8);
                        }
                        if (this.b.LJJIFFI) {
                            DmtStatusView dmtStatusViewLJIIJJI2 = LJIIJJI();
                            if (dmtStatusViewLJIIJJI2 != null) {
                                dmtStatusViewLJIIJJI2.setVisibility(0);
                            }
                            DmtStatusView dmtStatusViewLJIIJJI3 = LJIIJJI();
                            if (dmtStatusViewLJIIJJI3 != null) {
                                dmtStatusViewLJIIJJI3.showError();
                            }
                            View view3 = this.j;
                            if (view3 != null) {
                                view3.setVisibility(8);
                            }
                            SmartRefreshLayout smartRefreshLayout4 = this.f;
                            if (smartRefreshLayout4 != null) {
                                smartRefreshLayout4.setVisibility(8);
                            }
                        }
                    }
                } else {
                    if (this.b.LJIL) {
                        View viewLJIIL = LJIIL();
                        if (viewLJIIL != null) {
                            viewLJIIL.setVisibility(0);
                        }
                        View view4 = this.j;
                        if (view4 != null) {
                            view4.setVisibility(8);
                        }
                    }
                    if (this.b.LJJI) {
                        DmtStatusView dmtStatusViewLJIIJJI4 = LJIIJJI();
                        if (dmtStatusViewLJIIJJI4 != null) {
                            dmtStatusViewLJIIJJI4.setVisibility(0);
                        }
                        DmtStatusView dmtStatusViewLJIIJJI5 = LJIIJJI();
                        if (dmtStatusViewLJIIJJI5 != null) {
                            dmtStatusViewLJIIJJI5.showEmpty();
                        }
                        View view5 = this.j;
                        if (view5 != null) {
                            view5.setVisibility(8);
                        }
                    }
                    if (this.b.LJIIL && (smartRefreshLayout = this.f) != null) {
                        smartRefreshLayout.setVisibility(8);
                    }
                }
            } else {
                if (this.b.LJIJJLI) {
                    SmartRefreshLayout smartRefreshLayout5 = this.f;
                    if (smartRefreshLayout5 != null) {
                        smartRefreshLayout5.setVisibility(0);
                    }
                    View view6 = this.j;
                    if (view6 != null) {
                        view6.setVisibility(8);
                    }
                }
                OScrollStateHelper oScrollStateHelper = this.o;
                if (oScrollStateHelper != null) {
                    oScrollStateHelper.LIZLLL(CardContextState.TriggerReason.INIT);
                }
            }
        } else if (c2FeedState == C2FeedState.EMPTY) {
            if (C1B6B.LIZJ[value.ordinal()] == 4 && this.b.getExtraConfig().LIZ) {
                LJIJI();
            }
        } else if (c2FeedState == C2FeedState.ERROR) {
            int i2 = C1B6B.LIZJ[value.ordinal()];
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 4) {
                        LJIJI();
                    }
                } else {
                    if (this.b.LJJ && (viewLJIILIIL2 = LJIILIIL()) != null) {
                        viewLJIILIIL2.setVisibility(8);
                    }
                    if (this.b.LJIL) {
                        View viewLJIIL2 = LJIIL();
                        if (viewLJIIL2 != null) {
                            viewLJIIL2.setVisibility(0);
                        }
                        View view7 = this.j;
                        if (view7 != null) {
                            view7.setVisibility(8);
                        }
                    }
                }
            } else {
                if (this.b.LJJ && (viewLJIILIIL = LJIILIIL()) != null) {
                    viewLJIILIIL.setVisibility(8);
                }
                if (this.b.LJIJJLI && (view = this.j) != null) {
                    view.setVisibility(8);
                }
                if (this.b.LJJIFFI && (dmtStatusViewLJIIJJI = LJIIJJI()) != null) {
                    dmtStatusViewLJIIJJI.setVisibility(8);
                }
                SmartRefreshLayout smartRefreshLayout6 = this.f;
                if (smartRefreshLayout6 != null) {
                    smartRefreshLayout6.setVisibility(0);
                }
                OScrollStateHelper oScrollStateHelper2 = this.o;
                if (oScrollStateHelper2 != null) {
                    oScrollStateHelper2.LIZLLL(CardContextState.TriggerReason.INIT);
                }
            }
        }
        this.p = value;
    }

    public static final class Companion {
        public final C2Feed withConfig(ViewGroup parentView, Function1<? super C2FeedConfig, Unit> block) {
            Intrinsics.checkNotNullParameter(parentView, "parentView");
            Intrinsics.checkNotNullParameter(block, "block");
            C2FeedConfig c2FeedConfig = new C2FeedConfig();
            block.invoke(c2FeedConfig);
            if ((!c2FeedConfig.LJIIL || !c2FeedConfig.LJIJJLI) && ((!c2FeedConfig.LJJ || !c2FeedConfig.LJJIFFI) && (!c2FeedConfig.LJIL || !c2FeedConfig.LJJI))) {
                return new C2Feed(parentView, c2FeedConfig);
            }
            throw new RuntimeException("配置发生冲突，某些配置不能同时开启，请打开C2FeedConfig检查合法性规则");
        }
    }

    public final void LJFF(final List<? extends C2Model> list, final boolean z) {
        RecyclerView recyclerView;
        Boolean boolValueOf;
        if (this.b.LJJJJZ) {
            RecyclerView recyclerView2 = this.e;
            if ((recyclerView2 != null && recyclerView2.isComputingLayout()) || (recyclerView = this.e) == null || recyclerView.getScrollState() != 0) {
                StringBuilder sb = StringBuilderCache.get();
                RecyclerView recyclerView3 = this.e;
                Integer numValueOf = null;
                if (recyclerView3 != null) {
                    boolValueOf = Boolean.valueOf(recyclerView3.isComputingLayout());
                } else {
                    boolValueOf = null;
                }
                sb.append(boolValueOf);
                sb.append(' ');
                RecyclerView recyclerView4 = this.e;
                if (recyclerView4 != null) {
                    numValueOf = Integer.valueOf(recyclerView4.getScrollState());
                }
                sb.append(numValueOf);
                StringBuilderCache.release(sb);
                this.x.post(new Runnable() { // from class: X.1B7q
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LJI(list, false, z);
                    }
                });
                return;
            }
            if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                LJI(list, false, z);
                return;
            } else {
                this.x.post(new Runnable() { // from class: X.1B7r
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LJI(list, false, z);
                    }
                });
                return;
            }
        }
        feed$default(this, list, z, false, false, 0, 28, null);
    }

    public final void LJIILLIIL(RecyclerView recyclerView, boolean z) {
        int iFindLastVisibleItemPosition;
        LinearLayoutManager linearLayoutManager;
        LinearLayoutManager linearLayoutManager2;
        C20207613vL c20207613vL = this.b.LJJJLIIL;
        int iFindLastVisibleItemPosition2 = 0;
        if (c20207613vL != null && c20207613vL.LIZLLL()) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            List list = null;
            if (layoutManager instanceof StaggeredGridLayoutManager) {
                StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
                int[] iArrFindFirstVisibleItemPositions = staggeredGridLayoutManager.findFirstVisibleItemPositions(null);
                Intrinsics.checkNotNullExpressionValue(iArrFindFirstVisibleItemPositions, "findFirstVisibleItemPositions(...)");
                Integer numMinOrNull = ArraysKt___ArraysKt.minOrNull(iArrFindFirstVisibleItemPositions);
                if (numMinOrNull != null) {
                    iFindLastVisibleItemPosition = numMinOrNull.intValue();
                } else {
                    iFindLastVisibleItemPosition = 0;
                }
                int[] iArrFindLastVisibleItemPositions = staggeredGridLayoutManager.findLastVisibleItemPositions(null);
                Intrinsics.checkNotNullExpressionValue(iArrFindLastVisibleItemPositions, "findLastVisibleItemPositions(...)");
                Integer numMaxOrNull = ArraysKt___ArraysKt.maxOrNull(iArrFindLastVisibleItemPositions);
                if (numMaxOrNull != null) {
                    iFindLastVisibleItemPosition2 = numMaxOrNull.intValue();
                }
            } else if (layoutManager instanceof GridLayoutManager) {
                LinearLayoutManager linearLayoutManager3 = (LinearLayoutManager) layoutManager;
                iFindLastVisibleItemPosition = linearLayoutManager3.findFirstVisibleItemPosition();
                iFindLastVisibleItemPosition2 = linearLayoutManager3.findLastVisibleItemPosition();
            } else {
                boolean z2 = layoutManager instanceof LinearLayoutManager;
                if (z2 && (linearLayoutManager2 = (LinearLayoutManager) layoutManager) != null) {
                    iFindLastVisibleItemPosition = linearLayoutManager2.findLastVisibleItemPosition();
                } else {
                    iFindLastVisibleItemPosition = 0;
                }
                if (z2 && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                    iFindLastVisibleItemPosition2 = linearLayoutManager.findLastVisibleItemPosition();
                }
            }
            if (!z) {
                AbstractC20207713vM abstractC20207713vMLJIIJ = LJIIJ();
                LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(this);
                List<C2Model> list2 = this.d;
                if (list2 != null) {
                    list = CollectionsKt___CollectionsKt.toList(list2);
                }
                abstractC20207713vMLJIIJ.LIZLLL(lifecycleScope, iFindLastVisibleItemPosition, iFindLastVisibleItemPosition2, list);
                return;
            }
            AbstractC20207713vM abstractC20207713vMLJIIJ2 = LJIIJ();
            LifecycleCoroutineScope lifecycleScope2 = LifecycleOwnerKt.getLifecycleScope(this);
            List<C2Model> list3 = this.d;
            if (list3 != null) {
                list = CollectionsKt___CollectionsKt.toList(list3);
            }
            abstractC20207713vMLJIIJ2.LIZJ(lifecycleScope2, iFindLastVisibleItemPosition2, list);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0, types: [X.1B7p, android.view.View$OnAttachStateChangeListener] */
    public C2Feed(ViewGroup viewGroup, C2FeedConfig c2FeedConfig) throws Throwable {
        int i;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        Lifecycle lifecycle;
        this.a = viewGroup;
        this.b = c2FeedConfig;
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C2203901B7h c2203901B7h = new C2203901B7h(context, this);
        this.f11457m = c2203901B7h;
        C2Adapter c2AdapterInvoke = c2FeedConfig.LJJLIIIJLJLI.invoke(c2FeedConfig, c2203901B7h);
        this.n = c2AdapterInvoke;
        C2FeedState c2FeedState = C2FeedState.INITIAL;
        this.p = c2FeedState;
        this.q = new C1B7V(this);
        this.s = true;
        this.f11458t = true;
        this.u = true;
        this.v = new C2FeedStatus();
        this.w = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(781));
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "C2Feed_<init>_mainHandler");
        this.x = transmitHandler;
        this.y = new ArrayList();
        this.z = new ArrayList();
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 937));
        ?? r9 = new View.OnAttachStateChangeListener() { // from class: X.1B7p
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View p0) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                C2Feed c2Feed = this.a;
                c2Feed.LJIJJ(c2Feed.getRecyclerView());
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View p0) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                C2Feed c2Feed = this.a;
                OScrollStateHelper oScrollStateHelper = c2Feed.o;
                if (oScrollStateHelper != null) {
                    oScrollStateHelper.LJIILIIL();
                }
                c2Feed.o = null;
            }
        };
        this.B = r9;
        AsyncDifferConfig.Builder builder = new AsyncDifferConfig.Builder(new DiffUtil.ItemCallback<C2Model>() { // from class: X.1B7w
            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areContentsTheSame(C2Model c2Model, C2Model c2Model2) {
                C2Model oldItem = c2Model;
                C2Model newItem = c2Model2;
                Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                Intrinsics.checkNotNullParameter(newItem, "newItem");
                if (oldItem.areContentsTheSame(oldItem, newItem) && newItem.areItemsTheSame(oldItem, newItem)) {
                    return true;
                }
                return false;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areItemsTheSame(C2Model c2Model, C2Model c2Model2) {
                C2Model oldItem = c2Model;
                C2Model newItem = c2Model2;
                Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                Intrinsics.checkNotNullParameter(newItem, "newItem");
                if (oldItem.areItemsTheSame(oldItem, newItem) && newItem.areItemsTheSame(oldItem, newItem)) {
                    return true;
                }
                return false;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final Object getChangePayload(C2Model c2Model, C2Model c2Model2) {
                C2Model oldItem = c2Model;
                C2Model newItem = c2Model2;
                Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                Intrinsics.checkNotNullParameter(newItem, "newItem");
                return oldItem.changePayload(newItem);
            }
        });
        builder.setBackgroundThreadExecutor(ThreadPoolHelper.getIOExecutor());
        AsyncDifferConfig asyncDifferConfigBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(asyncDifferConfigBuild, "build(...)");
        AsyncListDiffer<C2Model> asyncListDiffer = new AsyncListDiffer<>(new AdapterListUpdateCallback(c2AdapterInvoke), (AsyncDifferConfig<C2Model>) asyncDifferConfigBuild);
        ((CopyOnWriteArrayList) asyncListDiffer.LIZLLL).add(new C09JX() { // from class: X.13TM
            @Override // X.C09JX
            public final void LIZ(List<C2Model> list, List<C2Model> currentList) {
                Intrinsics.checkNotNullParameter(list, "<unused var>");
                Intrinsics.checkNotNullParameter(currentList, "currentList");
                this.LIZ.d = currentList;
            }
        });
        this.C = asyncListDiffer;
        C2203911B7i c2203911B7i = new C2203911B7i(this);
        long jCurrentTimeMillis = System.currentTimeMillis();
        LifecycleOwner lifecycleOwner = c2FeedConfig.LJJJI;
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.addObserver(c2203911B7i);
        }
        if (c2FeedConfig.LIZ()) {
            i = R.layout.__res_0x7f0d05fc;
        } else {
            i = R.layout.__res_0x7f0d05f9;
        }
        if (c2FeedConfig.LJJLIIIJJI) {
            Lazy lazy = NitaHelper.LIZ;
            Context context2 = viewGroup.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = NitaHelper.LIZ(context2, i, viewGroup);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), i, viewGroup, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        final RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.cyz);
        this.e = recyclerView;
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.cy0);
        this.f = smartRefreshLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.cxs);
        this.j = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        viewGroup.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        LJIILJJIL();
        if (recyclerView != 0) {
            recyclerView.setAdapter(c2AdapterInvoke);
        }
        if (c2FeedConfig.LJ) {
            C1B8C c1b8c = new C1B8C() { // from class: X.1B7k
                @Override // X.C1B8C
                public final int E10() {
                    return -1;
                }

                @Override // X.C1B8C
                public final void HG() {
                }

                @Override // X.C1B8C
                public final void Uk1() {
                }

                @Override // X.C1B8C
                public final boolean Z60() {
                    return false;
                }

                @Override // X.C1B8C
                public final boolean z01() {
                    return false;
                }

                @Override // X.C1B8C
                public final int HP0() {
                    return this.a.b.LJI;
                }

                @Override // X.C1B8C
                public final boolean Sp() {
                    return this.a.s;
                }

                @Override // X.C1B8C
                public final boolean Jh1() {
                    C2Feed c2Feed = this.a;
                    if (!c2Feed.r && c2Feed.p != C2FeedState.INITIAL) {
                        return false;
                    }
                    return true;
                }

                @Override // X.C1B8C
                public final void Wq0() {
                    C2Feed c2Feed = this.a;
                    if (!c2Feed.r && c2Feed.u) {
                        c2Feed.r = true;
                        ILoadListener iLoadListener = c2Feed.k;
                        if (iLoadListener != null) {
                            iLoadListener.onLoadMore();
                        }
                    }
                }
            };
            if (c2FeedConfig.LJFF) {
                if (recyclerView != 0) {
                    RecyclerView.Adapter adapter = recyclerView.getAdapter();
                    if (adapter instanceof C14CV) {
                        ((C14CV) adapter).a = new C1B8B(recyclerView, c1b8c);
                    } else {
                        throw new RuntimeException("RecyclerView's adapter must extends PreloadAdapter ");
                    }
                }
            } else if (recyclerView != 0) {
                C2203921B7j.LIZ(recyclerView, c1b8c);
            }
        }
        if (recyclerView != 0) {
            if (c2FeedConfig.LJJIJL != 3) {
                if (ViewCompat.isAttachedToWindow(recyclerView)) {
                    LJIJJ(recyclerView);
                } else {
                    recyclerView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.1B7x
                        @Override // android.view.View.OnAttachStateChangeListener
                        public final void onViewDetachedFromWindow(View view) {
                        }

                        @Override // android.view.View.OnAttachStateChangeListener
                        public final void onViewAttachedToWindow(View view) {
                            recyclerView.removeOnAttachStateChangeListener(this);
                            this.LJIJJ(recyclerView);
                        }
                    });
                }
                if (!ViewCompat.isAttachedToWindow(recyclerView)) {
                    OScrollStateHelper oScrollStateHelper = this.o;
                    if (oScrollStateHelper != null) {
                        oScrollStateHelper.LJIILIIL();
                    }
                    this.o = null;
                } else {
                    recyclerView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0cI2
                        @Override // android.view.View.OnAttachStateChangeListener
                        public final void onViewAttachedToWindow(View view) {
                        }

                        @Override // android.view.View.OnAttachStateChangeListener
                        public final void onViewDetachedFromWindow(View view) {
                            recyclerView.removeOnAttachStateChangeListener(this);
                            C2Feed c2Feed = this;
                            OScrollStateHelper oScrollStateHelper2 = c2Feed.o;
                            if (oScrollStateHelper2 != null) {
                                oScrollStateHelper2.LJIILIIL();
                            }
                            c2Feed.o = null;
                        }
                    });
                }
            } else {
                if (ViewCompat.isAttachedToWindow(recyclerView)) {
                    LJIJJ(recyclerView);
                } else {
                    OScrollStateHelper oScrollStateHelper2 = this.o;
                    if (oScrollStateHelper2 != null) {
                        oScrollStateHelper2.LJIILIIL();
                    }
                    this.o = null;
                }
                recyclerView.addOnAttachStateChangeListener(r9);
            }
            recyclerView.addOnScrollListener(new ASListenerS6S0100000_13(this, 7));
        }
        if (c2FeedConfig.LJJJ.length() > 0) {
            FpsMonitor fpsMonitorCreate = FpsMonitorFactory.Companion.create(c2FeedConfig.LJJJ);
            fpsMonitorCreate.putExtra("video_scene", "c2feed");
            fpsMonitorCreate.startRecyclerView(recyclerView);
        }
        if (recyclerView != 0) {
            recyclerView.setHasFixedSize(c2FeedConfig.LJJLIIIIJ);
        }
        int i2 = c2FeedConfig.LJJLIIIJ;
        if (i2 != 2 && recyclerView != 0) {
            recyclerView.setItemViewCacheSize(i2);
        }
        if (smartRefreshLayout != null) {
            if (c2FeedConfig.LIZLLL) {
                smartRefreshLayout.LIZIZ(true);
                smartRefreshLayout.LJJIFFI(new OnLoadMoreListener() { // from class: X.1B7s
                    @Override // com.scwang.smartrefresh.layout.listener.OnLoadMoreListener
                    public final void onLoadMore(RefreshLayout it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        ILoadListener iLoadListener = this.a.k;
                        if (iLoadListener != null) {
                            iLoadListener.onLoadMoreFooterShow();
                        }
                        C2Feed c2Feed = this.a;
                        if (!c2Feed.r) {
                            ILoadListener iLoadListener2 = c2Feed.k;
                            if (iLoadListener2 != null) {
                                iLoadListener2.onLoadMore();
                            }
                            this.a.r = true;
                        }
                    }
                });
                Context context3 = smartRefreshLayout.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                smartRefreshLayout.LJJIII(new C618680O8h(context3, c2FeedConfig), -2);
            } else {
                smartRefreshLayout.LIZIZ(false);
            }
            if (c2FeedConfig.LIZ) {
                smartRefreshLayout.setEnableRefresh(true);
                smartRefreshLayout.H0 = new OnRefreshListener() { // from class: X.1B7u
                    @Override // com.scwang.smartrefresh.layout.listener.OnRefreshListener
                    public final void onRefresh(RefreshLayout it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        ILoadListener iLoadListener = this.a.k;
                        if (iLoadListener != null) {
                            iLoadListener.onRefresh();
                        }
                    }
                };
                Function2<? super Context, ? super C2FeedConfig, ? extends InterfaceC564930Lyy> function2 = c2FeedConfig.LJJJLZIJ;
                Context context4 = smartRefreshLayout.getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                InterfaceC564930Lyy interfaceC564930LyyInvoke = function2.invoke(context4, c2FeedConfig);
                if (interfaceC564930LyyInvoke == null) {
                    Context context5 = smartRefreshLayout.getContext();
                    Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                    interfaceC564930LyyInvoke = new C618650O8e(context5, c2FeedConfig);
                }
                smartRefreshLayout.LIZ(interfaceC564930LyyInvoke);
                smartRefreshLayout.LJJ(c2FeedConfig.LIZIZ);
            } else {
                smartRefreshLayout.setEnableRefresh(false);
                smartRefreshLayout.H0 = new OnRefreshListener() { // from class: X.1B7v
                    @Override // com.scwang.smartrefresh.layout.listener.OnRefreshListener
                    public final void onRefresh(RefreshLayout it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        ILoadListener iLoadListener = this.a.k;
                        if (iLoadListener != null) {
                            iLoadListener.onRefresh();
                        }
                    }
                };
                if (c2FeedConfig.LJJJLL) {
                    Context context6 = smartRefreshLayout.getContext();
                    Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
                    smartRefreshLayout.LIZ(new C618650O8e(context6, c2FeedConfig));
                    smartRefreshLayout.LJJ(c2FeedConfig.LIZIZ);
                }
            }
            if (c2FeedConfig.LJIIJ) {
                smartRefreshLayout.f8325J = true;
                smartRefreshLayout.I = true;
            }
            Float f = c2FeedConfig.LIZJ;
            if (f != null && f.floatValue() > 0.0f) {
                smartRefreshLayout.l = f.floatValue();
            }
        }
        if (c2FeedConfig.LJJJIL) {
            c2203901B7h.LIZ(new C1B9W(viewGroup.getContext(), c2FeedConfig.LJIIJJI));
        }
        if (c2FeedConfig.LJIIL && this.p == c2FeedState) {
            if (!c2FeedConfig.LJIILIIL.invoke().booleanValue()) {
                Context context7 = viewGroup.getContext();
                Intrinsics.checkNotNullExpressionValue(context7, "getContext(...)");
                c2203901B7h.LIZ(new C1B7O(context7, this));
                Context context8 = viewGroup.getContext();
                Intrinsics.checkNotNullExpressionValue(context8, "getContext(...)");
                c2203901B7h.LIZ(new SkeletonFullSpanCard(context8, this));
                Iterator<T> it = c2FeedConfig.LJJLIIIJILLIZJL.iterator();
                while (it.hasNext()) {
                    this.f11457m.LIZ((AbsCard) it.next());
                }
                List<? extends C2Model> listLIZJ = this.b.LJIILL;
                if (listLIZJ.isEmpty()) {
                    C1B7U c1b7u = C1B7U.LIZ;
                    C2FeedConfig c2FeedConfig2 = this.b;
                    int i3 = (c2FeedConfig2.LJIILJJIL * c2FeedConfig2.LJJIJLIJ) / 2;
                    Function1 function1 = (Function1) c2FeedConfig2.LJIILLIIL;
                    c1b7u.getClass();
                    listLIZJ = C1B7U.LIZJ(i3, function1);
                }
                LJI(listLIZJ, true, true);
            }
        } else if (c2FeedConfig.LJIJJLI && this.p == c2FeedState) {
            if (smartRefreshLayout != null) {
                smartRefreshLayout.setVisibility(8);
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            }
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("total_init_time", jCurrentTimeMillis2);
        eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, this.b.LJJJ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("c2_feed_init_monitor", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.o.c2feed.core.C2Feed", "com.ss.android.ugc.aweme.o.c2feed.core.C2Feed", "logInitTime", "(J)V", "0");
        this.D = new ACListenerS42S0100000_4(this, 447);
    }

    public final void LJII(List<? extends C2Model> list, boolean z, final boolean z2) {
        ArrayList arrayList;
        boolean z3 = false;
        if (list != null) {
            arrayList = new ArrayList();
            for (Object obj : list) {
                if (this.f11457m.LIZJ((C2Model) obj) != -1) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = null;
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        if (arrayList == null || arrayList.isEmpty()) {
            z3 = true;
        }
        boolean z4 = !z3;
        if (!z) {
            if (this.p == C2FeedState.INITIAL && z4) {
                this.q.LIZIZ(arrayList, z2);
                booleanRef.element = true;
            }
            if (this.p == C2FeedState.ERROR && z4) {
                this.q.LIZIZ(arrayList, z2);
            }
        }
        try {
            this.C.submitList(arrayList, new Runnable() { // from class: X.1B7o
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    RecyclerView recyclerView;
                    if (booleanRef.element && (recyclerView = this.getRecyclerView()) != null) {
                        recyclerView.scrollToPosition(0);
                    }
                    this.LJ(z2);
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.c2.co.c2f1", "feinnas", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x005f A[Catch: all -> 0x009d, TryCatch #0 {all -> 0x009d, blocks: (B:27:0x004e, B:29:0x0052, B:31:0x0058, B:32:0x005b, B:34:0x005f, B:36:0x0064, B:38:0x0068, B:39:0x0071, B:41:0x0077, B:43:0x0087, B:44:0x008b), top: B:53:0x004e }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0077 A[Catch: all -> 0x009d, TryCatch #0 {all -> 0x009d, blocks: (B:27:0x004e, B:29:0x0052, B:31:0x0058, B:32:0x005b, B:34:0x005f, B:36:0x0064, B:38:0x0068, B:39:0x0071, B:41:0x0077, B:43:0x0087, B:44:0x008b), top: B:53:0x004e }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(final java.util.List<? extends com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model> r8, boolean r9, boolean r10) {
        /*
            r7 = this;
            com.ss.android.ugc.aweme.o.c2feed.core.utils.C2FeedConfig r0 = r7.b
            boolean r0 = r0.LJJJJZ
            if (r0 == 0) goto La
            r7.LJII(r8, r9, r10)
            return
        La:
            X.0cHE r1 = new X.0cHE
            java.util.List<com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model> r0 = r7.d
            r1.<init>(r0, r8)
            r0 = 1
            androidx.recyclerview.widget.DiffUtil$DiffResult r3 = androidx.recyclerview.widget.DiffUtil.calculateDiff(r1, r0)
            java.lang.String r0 = "calculateDiff(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            if (r8 == 0) goto L4c
            boolean r0 = r8.isEmpty()
            if (r0 != 0) goto L4c
            r0 = 0
        L24:
            r2 = r0 ^ 1
            if (r9 != 0) goto L48
            com.ss.android.ugc.aweme.o.c2feed.core.presenter.C2FeedState r1 = r7.p
            com.ss.android.ugc.aweme.o.c2feed.core.presenter.C2FeedState r0 = com.ss.android.ugc.aweme.o.c2feed.core.presenter.C2FeedState.INITIAL
            if (r1 != r0) goto L48
            if (r2 != 0) goto L32
            if (r10 != 0) goto L48
        L32:
            X.1B7V r0 = r7.q
            r0.LIZIZ(r8, r10)
            r6 = 1
        L38:
            com.ss.android.ugc.aweme.o.c2feed.core.presenter.C2FeedState r1 = r7.p
            com.ss.android.ugc.aweme.o.c2feed.core.presenter.C2FeedState r0 = com.ss.android.ugc.aweme.o.c2feed.core.presenter.C2FeedState.ERROR
            if (r1 != r0) goto L4e
            if (r2 != 0) goto L42
            if (r10 != 0) goto L4e
        L42:
            X.1B7V r0 = r7.q
            r0.LIZIZ(r8, r10)
            goto L4e
        L48:
            r6 = 0
            if (r9 != 0) goto L4e
            goto L38
        L4c:
            r0 = 1
            goto L24
        L4e:
            androidx.recyclerview.widget.RecyclerView r0 = r7.e     // Catch: java.lang.Throwable -> L9d
            if (r0 == 0) goto L5b
            androidx.recyclerview.widget.RecyclerView$Adapter r0 = r0.getAdapter()     // Catch: java.lang.Throwable -> L9d
            if (r0 == 0) goto L5b
            r3.dispatchUpdatesTo(r0)     // Catch: java.lang.Throwable -> L9d
        L5b:
            java.util.List<com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model> r0 = r7.d     // Catch: java.lang.Throwable -> L9d
            if (r0 == 0) goto L62
            r0.clear()     // Catch: java.lang.Throwable -> L9d
        L62:
            if (r8 == 0) goto L8e
            java.util.List<com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model> r5 = r7.d     // Catch: java.lang.Throwable -> L9d
            if (r5 == 0) goto L8e
            java.util.ArrayList r4 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L9d
            r4.<init>()     // Catch: java.lang.Throwable -> L9d
            java.util.Iterator r3 = r8.iterator()     // Catch: java.lang.Throwable -> L9d
        L71:
            boolean r0 = r3.hasNext()     // Catch: java.lang.Throwable -> L9d
            if (r0 == 0) goto L8b
            java.lang.Object r2 = r3.next()     // Catch: java.lang.Throwable -> L9d
            r1 = r2
            com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model r1 = (com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model) r1     // Catch: java.lang.Throwable -> L9d
            X.1B7h r0 = r7.f11457m     // Catch: java.lang.Throwable -> L9d
            int r1 = r0.LIZJ(r1)     // Catch: java.lang.Throwable -> L9d
            r0 = -1
            if (r1 == r0) goto L71
            r4.add(r2)     // Catch: java.lang.Throwable -> L9d
            goto L71
        L8b:
            r5.addAll(r4)     // Catch: java.lang.Throwable -> L9d
        L8e:
            if (r6 == 0) goto L9c
            androidx.recyclerview.widget.RecyclerView r1 = r7.e
            if (r1 == 0) goto L9c
            X.105A r0 = new X.105A
            r0.<init>()
            t.TimonTransmit.android_view_View_post(r1, r0)
        L9c:
            return
        L9d:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.o.c2.co.c2f1"
            java.lang.String r2 = "feinn"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.o.c2feed.core.C2Feed.LJI(java.util.List, boolean, boolean):void");
    }

    public final void LJJI(ILoadListener listener, LoadMoreOrRefresh loadMoreOrRefresh, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(loadMoreOrRefresh, "loadMoreOrRefresh");
        this.k = listener;
        if (this.p == C2FeedState.INITIAL) {
            Boolean bool = this.b.LJJLIIIJL;
            if ((bool == null || Intrinsics.areEqual(bool, Boolean.FALSE)) && !z2 && !NetworkUtils.isNetworkAvailable(this.c.getContext())) {
                this.q.LIZ();
            }
            if (z) {
                int i = C1B6B.LIZ[loadMoreOrRefresh.ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        ILoadListener iLoadListener = this.k;
                        if (iLoadListener != null) {
                            iLoadListener.onRefresh();
                            return;
                        }
                        return;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                ILoadListener iLoadListener2 = this.k;
                if (iLoadListener2 == null) {
                    return;
                }
                iLoadListener2.onLoadMore();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0042 A[Catch: all -> 0x0099, TryCatch #0 {all -> 0x0099, blocks: (B:27:0x003e, B:29:0x0042, B:31:0x0047, B:33:0x004b, B:34:0x0054, B:36:0x005a, B:38:0x006a, B:39:0x006e, B:40:0x0071, B:42:0x0075, B:45:0x007d, B:46:0x0081), top: B:55:0x003e }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005a A[Catch: all -> 0x0099, TryCatch #0 {all -> 0x0099, blocks: (B:27:0x003e, B:29:0x0042, B:31:0x0047, B:33:0x004b, B:34:0x0054, B:36:0x005a, B:38:0x006a, B:39:0x006e, B:40:0x0071, B:42:0x0075, B:45:0x007d, B:46:0x0081), top: B:55:0x003e }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007d A[Catch: all -> 0x0099, TryCatch #0 {all -> 0x0099, blocks: (B:27:0x003e, B:29:0x0042, B:31:0x0047, B:33:0x004b, B:34:0x0054, B:36:0x005a, B:38:0x006a, B:39:0x006e, B:40:0x0071, B:42:0x0075, B:45:0x007d, B:46:0x0081), top: B:55:0x003e }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(int r9, java.util.List r10, boolean r11, boolean r12) {
        /*
            r8 = this;
            com.ss.android.ugc.aweme.o.c2feed.core.utils.C2FeedConfig r0 = r8.b
            boolean r0 = r0.LJJJJZ
            if (r0 == 0) goto La
            r8.LJII(r10, r11, r12)
            return
        La:
            r4 = 0
            if (r10 == 0) goto L3c
            boolean r0 = r10.isEmpty()
            if (r0 != 0) goto L3c
            r0 = 0
        L14:
            r2 = r0 ^ 1
            if (r11 != 0) goto L38
            com.ss.android.ugc.aweme.o.c2feed.core.presenter.C2FeedState r1 = r8.p
            com.ss.android.ugc.aweme.o.c2feed.core.presenter.C2FeedState r0 = com.ss.android.ugc.aweme.o.c2feed.core.presenter.C2FeedState.INITIAL
            if (r1 != r0) goto L38
            if (r2 != 0) goto L22
            if (r12 != 0) goto L38
        L22:
            X.1B7V r0 = r8.q
            r0.LIZIZ(r10, r12)
            r7 = 1
        L28:
            com.ss.android.ugc.aweme.o.c2feed.core.presenter.C2FeedState r1 = r8.p
            com.ss.android.ugc.aweme.o.c2feed.core.presenter.C2FeedState r0 = com.ss.android.ugc.aweme.o.c2feed.core.presenter.C2FeedState.ERROR
            if (r1 != r0) goto L3e
            if (r2 != 0) goto L32
            if (r12 != 0) goto L3e
        L32:
            X.1B7V r0 = r8.q
            r0.LIZIZ(r10, r12)
            goto L3e
        L38:
            r7 = 0
            if (r11 != 0) goto L3e
            goto L28
        L3c:
            r0 = 1
            goto L14
        L3e:
            java.util.List<com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model> r0 = r8.d     // Catch: java.lang.Throwable -> L99
            if (r0 == 0) goto L45
            r0.clear()     // Catch: java.lang.Throwable -> L99
        L45:
            if (r10 == 0) goto L71
            java.util.List<com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model> r6 = r8.d     // Catch: java.lang.Throwable -> L99
            if (r6 == 0) goto L71
            java.util.ArrayList r5 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L99
            r5.<init>()     // Catch: java.lang.Throwable -> L99
            java.util.Iterator r3 = r10.iterator()     // Catch: java.lang.Throwable -> L99
        L54:
            boolean r0 = r3.hasNext()     // Catch: java.lang.Throwable -> L99
            if (r0 == 0) goto L6e
            java.lang.Object r2 = r3.next()     // Catch: java.lang.Throwable -> L99
            r1 = r2
            com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model r1 = (com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model) r1     // Catch: java.lang.Throwable -> L99
            X.1B7h r0 = r8.f11457m     // Catch: java.lang.Throwable -> L99
            int r1 = r0.LIZJ(r1)     // Catch: java.lang.Throwable -> L99
            r0 = -1
            if (r1 == r0) goto L54
            r5.add(r2)     // Catch: java.lang.Throwable -> L99
            goto L54
        L6e:
            r6.addAll(r5)     // Catch: java.lang.Throwable -> L99
        L71:
            androidx.recyclerview.widget.RecyclerView r0 = r8.e     // Catch: java.lang.Throwable -> L99
            if (r0 == 0) goto L8a
            androidx.recyclerview.widget.RecyclerView$Adapter r1 = r0.getAdapter()     // Catch: java.lang.Throwable -> L99
            if (r1 == 0) goto L8a
            if (r10 == 0) goto L81
            int r4 = r10.size()     // Catch: java.lang.Throwable -> L99
        L81:
            int r4 = r4 - r9
            X.0bop r0 = new X.0bop     // Catch: java.lang.Throwable -> L99
            r0.<init>()     // Catch: java.lang.Throwable -> L99
            r1.notifyItemRangeChanged(r9, r4, r0)     // Catch: java.lang.Throwable -> L99
        L8a:
            if (r7 == 0) goto L98
            androidx.recyclerview.widget.RecyclerView r1 = r8.e
            if (r1 == 0) goto L98
            X.105B r0 = new X.105B
            r0.<init>()
            t.TimonTransmit.android_view_View_post(r1, r0)
        L98:
            return
        L99:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.o.c2.co.c2f1"
            java.lang.String r2 = "feinnwfuref"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.o.c2feed.core.C2Feed.LJIIIIZZ(int, java.util.List, boolean, boolean):void");
    }

    public static void feed$default(final C2Feed c2Feed, final List list, boolean z, boolean z2, boolean z3, int i, int i2, Object obj) {
        RecyclerView recyclerView;
        Boolean boolValueOf;
        final int i3 = i;
        final boolean z4 = z3;
        final boolean z5 = z2;
        final boolean z6 = z;
        if ((i2 & 2) != 0) {
            z6 = true;
        }
        if ((i2 & 4) != 0) {
            z5 = false;
        }
        if ((i2 & 8) != 0) {
            z4 = false;
        }
        if ((i2 & 16) != 0) {
            i3 = 0;
        }
        RecyclerView recyclerView2 = c2Feed.e;
        if ((recyclerView2 != null && recyclerView2.isComputingLayout()) || (recyclerView = c2Feed.e) == null || recyclerView.getScrollState() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            RecyclerView recyclerView3 = c2Feed.e;
            Integer numValueOf = null;
            if (recyclerView3 != null) {
                boolValueOf = Boolean.valueOf(recyclerView3.isComputingLayout());
            } else {
                boolValueOf = null;
            }
            sb.append(boolValueOf);
            sb.append(' ');
            RecyclerView recyclerView4 = c2Feed.e;
            if (recyclerView4 != null) {
                numValueOf = Integer.valueOf(recyclerView4.getScrollState());
            }
            sb.append(numValueOf);
            StringBuilderCache.release(sb);
            c2Feed.x.post(new Runnable() { // from class: X.1B7m
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (z4) {
                        c2Feed.LJIIIIZZ(i3, list, z5, z6);
                    } else {
                        c2Feed.LJI(list, z5, z6);
                    }
                    c2Feed.LJ(z6);
                }
            });
            return;
        }
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            if (z4) {
                c2Feed.LJIIIIZZ(i3, list, z5, z6);
            } else {
                c2Feed.LJI(list, z5, z6);
            }
            c2Feed.LJ(z6);
            return;
        }
        c2Feed.x.post(new Runnable() { // from class: X.1B7n
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (z4) {
                    c2Feed.LJIIIIZZ(i3, list, z5, z6);
                } else {
                    c2Feed.LJI(list, z5, z6);
                }
                c2Feed.LJ(z6);
            }
        });
    }
}
