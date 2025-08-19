package com.ss.ugc.android.cachalot.common.container.core;

import X.AbstractC1217050hfQ;
import X.AnonymousClass0142;
import X.C0UUK;
import X.C0Z1L;
import X.C0Z1M;
import X.C0Z4Q;
import X.C0Z51;
import X.C0Z65;
import X.C0Z66;
import X.C0Z67;
import X.C0Z6M;
import X.C0Z73;
import X.C0Z75;
import X.C0Z7E;
import X.C0Z7G;
import X.C0Z7H;
import X.C0Z7L;
import X.C0Z7M;
import X.C0Z7O;
import X.C0Z8N;
import X.C0Z98;
import X.C0ZA1;
import X.C0ZA2;
import X.C0ZEA;
import X.C0ZEL;
import X.C0ZEM;
import X.C0ZEU;
import X.C0ZEW;
import X.C0ZF3;
import X.C0ZF9;
import X.C0ZFW;
import X.C0ZFX;
import X.C0ZFY;
import X.C1218570hhs;
import X.C1EKU;
import X.C1EKV;
import X.C2291491Efw;
import X.C2295601EmZ;
import X.C235300om;
import X.C886800Yjr;
import X.C888820Yn7;
import X.C888840Yn9;
import X.C888850YnA;
import X.C896500YzV;
import X.C898290Z5s;
import X.C898380Z6b;
import X.C898390Z6c;
import X.C900530ZEi;
import X.C900590ZEo;
import X.C900610ZEq;
import X.C900660ZEv;
import X.C900700ZEz;
import X.InterfaceC1334190kiM;
import X.InterfaceC1362310lRi;
import X.InterfaceC1512505pI;
import X.InterfaceC893430YuY;
import X.InterfaceC898440Z6h;
import X.InterfaceC898450Z6i;
import Y.ASListenerS12S0100000_21;
import Y.ASListenerS6S0200000_21;
import android.content.Context;
import android.text.method.LinkMovementMethod;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.util.Pair;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.alibaba.android.vlayout.ExposeLinearLayoutManagerEx;
import com.alibaba.android.vlayout.LayoutHelper;
import com.alibaba.android.vlayout.VirtualLayoutManager;
import com.alibaba.android.vlayout.layout.LinearLayoutHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.discover.commodity.view.NestedCoordinatorLayout;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.cachalot.api.ICachalotCard;
import com.ss.ugc.android.cachalot.api.Trigger;
import com.ss.ugc.android.cachalot.common.abtest.experiment.AsyncFixAB;
import com.ss.ugc.android.cachalot.common.abtest.experiment.CachalotReplaceRefreshExperiment;
import com.ss.ugc.android.cachalot.common.abtest.experiment.LoadMoreDelayFrameFixSettings;
import com.ss.ugc.android.cachalot.common.abtest.experiment.SearchLoadMoreNoPostExperiment;
import com.ss.ugc.android.cachalot.common.abtest.experiment.TriggerCardPreloadAfterOnUpdateData;
import com.ss.ugc.android.cachalot.common.async.controller.AsyncVhManager;
import com.ss.ugc.android.cachalot.common.async.pipeline.AsyncBindManager;
import com.ss.ugc.android.cachalot.common.chunk2.PredictionManagerV2;
import com.ss.ugc.android.cachalot.common.chunk2.PredictionVhManagerV2;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.ab.StaggerLayoutClearSpanCacheExp;
import com.ss.ugc.android.cachalot.core.async.AsyncUtils;
import com.ss.ugc.android.cachalot.core.async.CachalotAsyncConfig;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.model.FeedModelPatchOp;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelper;
import com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelperKt;
import com.ss.ugc.android.cachalot.core.model.RenderInfoItem;
import com.ss.ugc.android.cachalot.core.model.TreeEditApi;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS379S0000000_21;
import kotlin.jvm.internal.AFLambdaS434S0000000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.ALambdaS91S0100100_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes15.dex */
public class GeneralFeedContainerCore implements C0Z65, C0Z7G, InterfaceC1512505pI, InterfaceC898440Z6h {
    public final Map<Function3<Integer, Integer, Integer, Unit>, Pair<View, ViewTreeObserver.OnGlobalLayoutListener>> A;
    public final Context a;
    public final View b;
    public FeedRecyclerView c;
    public C0ZEU d;
    public BaseAdapter<?> e;
    public C0ZA1 f;
    public C0ZA2 g;
    public RecyclerView.LayoutManager h;
    public InterfaceC898450Z6i i;
    public C0Z7G j;
    public CachalotContext k;
    public NestedCoordinatorLayout l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f14124m;
    public boolean n;
    public boolean o;
    public boolean p;
    public final List<Runnable> q;
    public C0Z7H r;
    public FeedModel s;

    /* renamed from: t, reason: collision with root package name */
    public C0Z51 f14125t;
    public final C900610ZEq u;
    public final AtomicBoolean v;
    public Function1<? super FeedModel, Unit> w;
    public Function1<? super FeedModel, Unit> x;
    public Function1<? super FeedModel, Unit> y;
    public final C900660ZEv z;

    @Override // com.ss.ugc.android.cachalot.core.container.ContainerCore
    public final CachalotContext LJIILL() {
        return this.k;
    }

    @Override // com.ss.ugc.android.cachalot.core.container.ContainerCore
    public final FeedModel LJIJJLI() {
        return this.s;
    }

    @Override // X.InterfaceC898280Z5r
    public final FeedModel getData() {
        return this.s;
    }

    @Override // com.ss.ugc.android.cachalot.core.container.ContainerCore
    public final View getView() {
        return this.b;
    }

    @Override // X.InterfaceC898280Z5r
    public final InterfaceC893430YuY LJFF() {
        return LJJIIZI();
    }

    @Override // com.ss.ugc.android.cachalot.core.container.ContainerCore
    public final CachalotContext LJIJJ() {
        CachalotContext cachalotContext = this.k;
        Intrinsics.checkNotNull(cachalotContext);
        return cachalotContext;
    }

    @Override // X.InterfaceC898280Z5r
    public final void LJJJJLI() {
        LJJIIZ().resetLoadMoreState();
    }

    @Override // X.InterfaceC898280Z5r
    public final void LLZIL() {
        LJJIIZ().LLLLJI();
    }

    @Override // X.InterfaceC898280Z5r
    public final C0Z66 P() {
        return LJJIIZI();
    }

    @Override // X.InterfaceC898280Z5r
    public final void W() {
        LJJIIZI().stopScroll();
    }

    @Override // X.InterfaceC898280Z5r
    public final C0Z67 u() {
        return LJJIIZI();
    }

    @Override // X.InterfaceC898280Z5r
    public final void A() {
        RecyclerView.ItemAnimator itemAnimator = LJJIIZI().getItemAnimator();
        if (itemAnimator != null) {
            itemAnimator.setChangeDuration(0L);
        }
    }

    @Override // X.InterfaceC898280Z5r
    public final void G() {
        FeedRecyclerView feedRecyclerViewLJJIIZI = LJJIIZI();
        if (feedRecyclerViewLJJIIZI != null) {
            LJJIIZ().LLLLLLLZIL(feedRecyclerViewLJJIIZI, true);
        }
    }

    public final C0ZA1 LJJIIJZLJL() {
        C0ZA1 c0za1 = this.f;
        if (c0za1 != null) {
            return c0za1;
        }
        Intrinsics.throwUninitializedPropertyAccessException("loadMoreMonitor");
        return null;
    }

    public final BaseAdapter<?> LJJIIZ() {
        BaseAdapter<?> baseAdapter = this.e;
        if (baseAdapter != null) {
            return baseAdapter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        return null;
    }

    public final FeedRecyclerView LJJIIZI() {
        FeedRecyclerView feedRecyclerView = this.c;
        if (feedRecyclerView != null) {
            return feedRecyclerView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
        return null;
    }

    @Override // X.InterfaceC898280Z5r, X.InterfaceC896970Z0q
    public final TreeEditApi LLZZ() {
        FeedModel feedModel = this.s;
        if (feedModel != null) {
            return FlatFeedModelToListHelperKt.LJIIIIZZ(feedModel);
        }
        return null;
    }

    @Override // X.InterfaceC898280Z5r
    public final AsyncVhManager<FeedStructModel> LLZZZIL() {
        C0Z73 c0z73;
        BaseAdapter<?> baseAdapterLJJIIZ = LJJIIZ();
        if (!(baseAdapterLJJIIZ instanceof C0Z73) || (c0z73 = (C0Z73) baseAdapterLJJIIZ) == null) {
            return null;
        }
        return c0z73.M;
    }

    @Override // X.InterfaceC898280Z5r
    public final void M() {
        RecyclerView.LayoutManager layoutManager = LJJIIZI().getLayoutManager();
        if (layoutManager != null) {
            layoutManager.setAutoMeasureEnabled(false);
        }
    }

    @Override // X.InterfaceC898280Z5r
    public final C1EKV b0() {
        Object objLJJIIZ = LJJIIZ();
        if (objLJJIIZ instanceof C1EKV) {
            return (C1EKV) objLJJIIZ;
        }
        return null;
    }

    @Override // X.C0Z7G
    public final boolean d0() {
        C0Z7G c0z7g = this.j;
        if (c0z7g != null) {
            return c0z7g.d0();
        }
        return true;
    }

    @Override // X.InterfaceC898280Z5r
    public final AbstractC1217050hfQ f() {
        return LJJIII().getNestedCoordinatorController();
    }

    @Override // X.InterfaceC898280Z5r
    public final int getItemCount() {
        return LJJIIZ().getItemCount();
    }

    @Override // X.InterfaceC898280Z5r
    public final int getPaddingBottom() {
        return LJJIIZI().getPaddingBottom();
    }

    @Override // X.InterfaceC898280Z5r
    public final RecyclerView getRecyclerView() {
        if (this.c != null) {
            return LJJIIZI();
        }
        return null;
    }

    @Override // X.InterfaceC898280Z5r
    public final C0Z75 j() {
        C0Z73 c0z73;
        BaseAdapter<?> baseAdapterLJJIIZ = LJJIIZ();
        if (!(baseAdapterLJJIIZ instanceof C0Z73) || (c0z73 = (C0Z73) baseAdapterLJJIIZ) == null) {
            return null;
        }
        return c0z73.I;
    }

    @Override // X.InterfaceC898280Z5r
    public final C1EKV k() {
        Object objLJJIIZ = LJJIIZ();
        if (objLJJIIZ instanceof C1EKV) {
            return (C1EKV) objLJJIIZ;
        }
        return null;
    }

    @Override // X.InterfaceC898280Z5r
    public final boolean w() {
        return LJJIIZI().hasPendingAdapterUpdates();
    }

    @Override // X.InterfaceC898280Z5r
    public final int B() {
        if (!(LJJIIZ() instanceof C0Z73)) {
            return 0;
        }
        BaseAdapter<?> baseAdapterLJJIIZ = LJJIIZ();
        Intrinsics.checkNotNull(baseAdapterLJJIIZ, "null cannot be cast to non-null type com.ss.ugc.android.cachalot.common.container.core.FeedAdapter");
        return ((C0Z73) baseAdapterLJJIIZ).G;
    }

    @Override // X.InterfaceC898280Z5r
    public final void LIZ() {
        BaseAdapter<?> baseAdapterLJJIIZ = LJJIIZ();
        Intrinsics.checkNotNull(baseAdapterLJJIIZ, "null cannot be cast to non-null type com.ss.ugc.android.cachalot.common.container.core.FeedAdapter");
        AsyncVhManager<FeedStructModel> asyncVhManager = ((C0Z73) baseAdapterLJJIIZ).M;
        if (asyncVhManager != null) {
            asyncVhManager.LIZ();
        }
    }

    public final void LJJIFFI() {
        Iterator<Runnable> it = this.q.iterator();
        while (it.hasNext()) {
            it.next().run();
        }
        ((ArrayList) this.q).clear();
    }

    public final C0Z73 LJJII() {
        if (this.e == null) {
            return null;
        }
        BaseAdapter<?> baseAdapterLJJIIZ = LJJIIZ();
        if (!(baseAdapterLJJIIZ instanceof C0Z73)) {
            return null;
        }
        return (C0Z73) baseAdapterLJJIIZ;
    }

    public final NestedCoordinatorLayout LJJIII() {
        NestedCoordinatorLayout nestedCoordinatorLayout = this.l;
        if (nestedCoordinatorLayout != null) {
            return nestedCoordinatorLayout;
        }
        NestedCoordinatorLayout nestedCoordinatorLayout2 = (NestedCoordinatorLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.if2);
        this.l = nestedCoordinatorLayout2;
        Intrinsics.checkNotNull(nestedCoordinatorLayout2);
        return nestedCoordinatorLayout2;
    }

    @Override // X.InterfaceC898280Z5r
    public final void LJJJJIZL() {
        CachalotLayoutManager cachalotLayoutManager;
        RecyclerView.LayoutManager layoutManager = this.h;
        if (layoutManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLayoutManager");
            layoutManager = null;
        }
        if ((layoutManager instanceof CachalotLayoutManager) && (cachalotLayoutManager = (CachalotLayoutManager) layoutManager) != null) {
            cachalotLayoutManager.LJIJJ();
        }
    }

    @Override // X.InterfaceC898280Z5r
    public final void LJJJJL() {
        if (this.f14124m) {
            LJJIIZ().LLLLLLLLLL();
        } else {
            LJJJJJL(false);
        }
    }

    @Override // X.C0Z63
    public final void LLJJIJIIJIL() {
        if (!(LJJIIZ() instanceof C0Z73)) {
            return;
        }
        BaseAdapter<?> baseAdapterLJJIIZ = LJJIIZ();
        Intrinsics.checkNotNull(baseAdapterLJJIIZ, "null cannot be cast to non-null type com.ss.ugc.android.cachalot.common.container.core.FeedAdapter");
        ((C0Z73) baseAdapterLJJIIZ).LLJJIJIIJIL();
    }

    @Override // X.C0Z63
    public final void LLLIZZ() {
        if (!(LJJIIZ() instanceof C0Z73)) {
            return;
        }
        BaseAdapter<?> baseAdapterLJJIIZ = LJJIIZ();
        Intrinsics.checkNotNull(baseAdapterLJJIIZ, "null cannot be cast to non-null type com.ss.ugc.android.cachalot.common.container.core.FeedAdapter");
        ((C0Z73) baseAdapterLJJIIZ).LLLIZZ();
    }

    @Override // X.InterfaceC898280Z5r
    public final boolean a0() {
        RecyclerView.LayoutManager layoutManager = LJJIIZI().getLayoutManager();
        if ((layoutManager instanceof LinearLayoutManager) && ((LinearLayoutManager) layoutManager).getOrientation() == 0) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC898280Z5r
    public final C0Z8N e() {
        Object layoutManager = LJJIIZI().getLayoutManager();
        if (layoutManager instanceof C0Z8N) {
            return (C0Z8N) layoutManager;
        }
        return null;
    }

    @Override // X.InterfaceC898280Z5r
    public final void e0() {
        RecyclerView.LayoutManager layoutManager = this.h;
        RecyclerView.LayoutManager layoutManager2 = null;
        if (layoutManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLayoutManager");
            layoutManager = null;
        }
        if (layoutManager instanceof CachalotLayoutManager) {
            RecyclerView.LayoutManager layoutManager3 = this.h;
            if (layoutManager3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLayoutManager");
            } else {
                layoutManager2 = layoutManager3;
            }
            ((ExposeLinearLayoutManagerEx) layoutManager2).resetLayoutInfo();
        }
    }

    @Override // X.InterfaceC898280Z5r
    public final void f0() {
        RecyclerView.ItemAnimator itemAnimator = LJJIIZI().getItemAnimator();
        if ((itemAnimator instanceof SimpleItemAnimator) && itemAnimator != null) {
            itemAnimator.setAddDuration(400L);
        }
    }

    @Override // X.InterfaceC898280Z5r
    public final boolean g0() {
        RecyclerView.LayoutManager layoutManager = this.h;
        CachalotLayoutManager cachalotLayoutManager = null;
        if (layoutManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLayoutManager");
            layoutManager = null;
        }
        if (layoutManager instanceof CachalotLayoutManager) {
            cachalotLayoutManager = (CachalotLayoutManager) layoutManager;
        }
        if (cachalotLayoutManager == null || cachalotLayoutManager.g.LJFF[1] <= 0) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC898280Z5r
    public final void showLoadMoreLoading() {
        C0Z7H c0z7h = this.r;
        if (c0z7h == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHostHandler");
            c0z7h = null;
        }
        if (!c0z7h.isViewValid()) {
            return;
        }
        LJJIIZ().showLoadMoreLoading();
    }

    @Override // X.InterfaceC898280Z5r
    public final int H() {
        int scrollDy = 0;
        try {
            RecyclerView.LayoutManager layoutManager = this.h;
            RecyclerView.LayoutManager layoutManager2 = null;
            if (layoutManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLayoutManager");
                layoutManager = null;
            }
            if (layoutManager instanceof CachalotLayoutManager) {
                RecyclerView.LayoutManager layoutManager3 = this.h;
                if (layoutManager3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mLayoutManager");
                } else {
                    layoutManager2 = layoutManager3;
                }
                scrollDy = ((CachalotLayoutManager) layoutManager2).getScrollDy();
                return scrollDy;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.u.a.cac.com.con.co.gen9", "gscr1dy", "java/lang/Exception", ProfileManager.VERSION);
        }
        return scrollDy;
    }

    @Override // X.InterfaceC898280Z5r
    public final int LJI() {
        List<?> list;
        FeedStructModel feedStructModel;
        Integer layoutType;
        int iLIZLLL = LIZLLL();
        if (iLIZLLL < 0) {
            return -1;
        }
        BaseAdapter<?> baseAdapterLJJIIZ = LJJIIZ();
        if (!(baseAdapterLJJIIZ instanceof C0Z73) || baseAdapterLJJIIZ == null || (list = baseAdapterLJJIIZ.mItems) == null || (feedStructModel = (FeedStructModel) CollectionsKt___CollectionsKt.getOrNull(list, iLIZLLL)) == null || (layoutType = feedStructModel.getLayoutType()) == null) {
            return -1;
        }
        return layoutType.intValue();
    }

    @Override // X.InterfaceC896970Z0q
    public final void LJIILJJIL() {
        C0Z7M c0z7m;
        RecyclerView.RecycledViewPool recycledViewPool = LJJIIZI().getRecycledViewPool();
        if (!(recycledViewPool instanceof C888840Yn9)) {
            recycledViewPool = null;
        }
        Object objLJJIIZ = LJJIIZ();
        if ((objLJJIIZ instanceof C0Z7M) && (c0z7m = (C0Z7M) objLJJIIZ) != null) {
            CachalotContext cachalotContext = this.k;
            Intrinsics.checkNotNull(cachalotContext);
            Integer numValueOf = Integer.valueOf(c0z7m.LJJIIJ(cachalotContext, "0", "140160"));
            if (numValueOf != null && recycledViewPool != null) {
                recycledViewPool.setMaxRecycledViews(numValueOf.intValue(), 5);
            }
        }
    }

    @Override // X.InterfaceC898280Z5r
    public final List<CachalotCard<?>> LLZZZZ() {
        RecyclerView.ViewHolder childViewHolder;
        ArrayList arrayList = new ArrayList();
        int childCount = LJJIIZI().getChildCount();
        for (int i = 0; i < childCount; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(LJJIIZI(), i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null && (childViewHolder = LJJIIZI().getChildViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt)) != null && (childViewHolder instanceof C896500YzV)) {
                arrayList.add(((C896500YzV) childViewHolder).b);
            }
        }
        return arrayList;
    }

    @Override // X.InterfaceC898280Z5r
    public final int findLastVisibleItemPosition() {
        LinearLayoutManager linearLayoutManager;
        RecyclerView.LayoutManager layoutManager = this.h;
        if (layoutManager == null || !(layoutManager instanceof LinearLayoutManager)) {
            return -1;
        }
        RecyclerView.LayoutManager layoutManager2 = this.h;
        if (layoutManager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLayoutManager");
            layoutManager2 = null;
        }
        if (!(layoutManager2 instanceof LinearLayoutManager) || (linearLayoutManager = (LinearLayoutManager) layoutManager2) == null) {
            return -1;
        }
        return linearLayoutManager.findLastVisibleItemPosition();
    }

    @Override // X.InterfaceC898280Z5r
    public final void scrollToTop() {
        LJJIIZI().scrollToPosition(0);
        final C0ZEU c0zeu = this.d;
        if (c0zeu != null) {
            final C0Z7H host = this.r;
            if (host == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mHostHandler");
                host = null;
            }
            Intrinsics.checkNotNullParameter(host, "host");
            TimonTransmit.android_view_View_postDelayed(c0zeu.LIZIZ, new Runnable() { // from class: X.0ZEd
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (host.isViewValid()) {
                        c0zeu.LIZIZ.setExpanded(true);
                    }
                }
            }, 400L);
        }
    }

    @Override // X.InterfaceC898280Z5r
    public final void C() {
        SimpleItemAnimator simpleItemAnimator;
        RecyclerView.ItemAnimator itemAnimator = LJJIIZI().getItemAnimator();
        if ((itemAnimator instanceof SimpleItemAnimator) && (simpleItemAnimator = (SimpleItemAnimator) itemAnimator) != null) {
            simpleItemAnimator.setSupportsChangeAnimations(false);
        }
        RecyclerView.ItemAnimator itemAnimator2 = LJJIIZI().getItemAnimator();
        if (itemAnimator2 != null) {
            itemAnimator2.setChangeDuration(0L);
        }
        RecyclerView.ItemAnimator itemAnimator3 = LJJIIZI().getItemAnimator();
        if (itemAnimator3 != null) {
            itemAnimator3.setMoveDuration(0L);
        }
        RecyclerView.ItemAnimator itemAnimator4 = LJJIIZI().getItemAnimator();
        if (itemAnimator4 != null) {
            itemAnimator4.setAddDuration(0L);
        }
        RecyclerView.ItemAnimator itemAnimator5 = LJJIIZI().getItemAnimator();
        if (itemAnimator5 != null) {
            itemAnimator5.setRemoveDuration(0L);
        }
    }

    @Override // X.InterfaceC898280Z5r
    public final int LIZIZ() {
        RecyclerView.LayoutManager layoutManager = this.h;
        if (layoutManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLayoutManager");
            layoutManager = null;
        }
        if (layoutManager instanceof LinearLayoutManager) {
            return ((LinearLayoutManager) layoutManager).findFirstCompletelyVisibleItemPosition();
        }
        if (layoutManager instanceof StaggeredGridLayoutManager) {
            int[] iArrFindFirstCompletelyVisibleItemPositions = ((StaggeredGridLayoutManager) layoutManager).findFirstCompletelyVisibleItemPositions(null);
            Intrinsics.checkNotNullExpressionValue(iArrFindFirstCompletelyVisibleItemPositions, "findFirstCompletelyVisibleItemPositions(...)");
            ArrayList arrayList = new ArrayList();
            for (int i : iArrFindFirstCompletelyVisibleItemPositions) {
                if (i >= 0) {
                    arrayList.add(Integer.valueOf(i));
                }
            }
            if (!arrayList.isEmpty()) {
                return ((Number) arrayList.get(0)).intValue();
            }
            return -1;
        }
        return -1;
    }

    @Override // X.InterfaceC898280Z5r
    public final int LIZLLL() {
        RecyclerView.LayoutManager layoutManager = this.h;
        if (layoutManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLayoutManager");
            layoutManager = null;
        }
        if (layoutManager instanceof LinearLayoutManager) {
            return ((LinearLayoutManager) layoutManager).findLastVisibleItemPosition();
        }
        if (layoutManager instanceof StaggeredGridLayoutManager) {
            int[] iArrFindLastVisibleItemPositions = ((StaggeredGridLayoutManager) layoutManager).findLastVisibleItemPositions(null);
            Intrinsics.checkNotNullExpressionValue(iArrFindLastVisibleItemPositions, "findLastVisibleItemPositions(...)");
            ArrayList arrayList = new ArrayList();
            for (int i : iArrFindLastVisibleItemPositions) {
                if (i >= 0) {
                    arrayList.add(Integer.valueOf(i));
                }
            }
            if (!arrayList.isEmpty()) {
                return ((Number) arrayList.get(0)).intValue();
            }
            return -1;
        }
        return -1;
    }

    @Override // X.InterfaceC898280Z5r
    public final int LJIIJJI() {
        RecyclerView.LayoutManager layoutManager = this.h;
        if (layoutManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLayoutManager");
            layoutManager = null;
        }
        if (layoutManager instanceof LinearLayoutManager) {
            return ((LinearLayoutManager) layoutManager).findLastCompletelyVisibleItemPosition();
        }
        if (layoutManager instanceof StaggeredGridLayoutManager) {
            int[] iArrFindLastCompletelyVisibleItemPositions = ((StaggeredGridLayoutManager) layoutManager).findLastCompletelyVisibleItemPositions(null);
            Intrinsics.checkNotNullExpressionValue(iArrFindLastCompletelyVisibleItemPositions, "findLastCompletelyVisibleItemPositions(...)");
            ArrayList arrayList = new ArrayList();
            for (int i : iArrFindLastCompletelyVisibleItemPositions) {
                if (i >= 0) {
                    arrayList.add(Integer.valueOf(i));
                }
            }
            if (!arrayList.isEmpty()) {
                return ((Number) arrayList.get(0)).intValue();
            }
            return -1;
        }
        return -1;
    }

    @Override // X.InterfaceC898280Z5r
    public final void Q() {
        C0Z73 c0z73;
        AsyncVhManager<FeedStructModel> asyncVhManager;
        AsyncBindManager<FeedStructModel> asyncBindManager;
        CachalotLayoutManager cachalotLayoutManager;
        CachalotLayoutManager cachalotLayoutManager2;
        BaseAdapter<?> baseAdapterLJJIIZ = LJJIIZ();
        if ((baseAdapterLJJIIZ instanceof C0Z73) && (c0z73 = (C0Z73) baseAdapterLJJIIZ) != null && (asyncVhManager = c0z73.M) != null && (asyncBindManager = asyncVhManager.LJI) != null) {
            asyncBindManager.LJIILIIL = true;
            CachalotAsyncConfig<FeedStructModel> cachalotAsyncConfig = asyncBindManager.LIZ.LIZ;
            if (cachalotAsyncConfig.LJI && cachalotAsyncConfig.LJ > 0.0f) {
                RecyclerView.LayoutManager layoutManager = asyncBindManager.LIZJ.getLayoutManager();
                if ((layoutManager instanceof CachalotLayoutManager) && (cachalotLayoutManager2 = (CachalotLayoutManager) layoutManager) != null) {
                    C1218570hhs c1218570hhs = cachalotLayoutManager2.g;
                    int[] iArr = c1218570hhs.LJFF;
                    iArr[0] = 0;
                    iArr[1] = 0;
                    c1218570hhs.LIZJ = 0;
                    ((LinkedHashMap) cachalotLayoutManager2.h.LIZLLL).clear();
                }
            }
            CachalotAsyncConfig<FeedStructModel> cachalotAsyncConfig2 = asyncBindManager.LIZ.LIZ;
            if (cachalotAsyncConfig2.LJII && cachalotAsyncConfig2.LJFF > 0.0f) {
                RecyclerView.LayoutManager layoutManager2 = asyncBindManager.LIZJ.getLayoutManager();
                if ((layoutManager2 instanceof CachalotLayoutManager) && (cachalotLayoutManager = (CachalotLayoutManager) layoutManager2) != null) {
                    cachalotLayoutManager.LJIJ();
                }
            }
        }
    }

    @Override // X.InterfaceC898280Z5r
    public final void clearData() {
        RecyclerView.LayoutManager layoutManager = null;
        this.s = null;
        LJJIIZ().setData(null);
        BaseAdapter<?> baseAdapterLJJIIZ = LJJIIZ();
        Intrinsics.checkNotNull(baseAdapterLJJIIZ, "null cannot be cast to non-null type com.ss.ugc.android.cachalot.common.container.core.FeedAdapter");
        PredictionManagerV2 predictionManagerV2 = (PredictionManagerV2) ((C0Z73) baseAdapterLJJIIZ).f2649O.getValue();
        if (predictionManagerV2 != null) {
            predictionManagerV2.LJFF = 0;
            PredictionVhManagerV2 predictionVhManagerV2 = predictionManagerV2.LJ;
            predictionVhManagerV2.LJ = false;
            ((ArrayList) predictionVhManagerV2.LIZJ).clear();
        }
        RecyclerView.LayoutManager layoutManager2 = this.h;
        if (layoutManager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLayoutManager");
            layoutManager2 = null;
        }
        if (layoutManager2 instanceof CachalotLayoutManager) {
            RecyclerView.LayoutManager layoutManager3 = this.h;
            if (layoutManager3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLayoutManager");
            } else {
                layoutManager = layoutManager3;
            }
            ((VirtualLayoutManager) layoutManager).setLayoutHelpers(new ArrayList());
        }
    }

    @Override // X.InterfaceC898280Z5r
    public final void detach() {
        FeedModel feedModel;
        FlatFeedModelToListHelper flatFeedModelToListHelperLJIIIIZZ;
        C900530ZEi c900530ZEi;
        C0Z73 c0z73;
        AsyncVhManager<FeedStructModel> asyncVhManager;
        CachalotALog.LJ("FeedContainerCore", "detach");
        BaseAdapter<?> baseAdapterLJJIIZ = LJJIIZ();
        if ((baseAdapterLJJIIZ instanceof C0Z73) && (c0z73 = (C0Z73) baseAdapterLJJIIZ) != null && (asyncVhManager = c0z73.M) != null) {
            asyncVhManager.LJII();
        }
        CachalotContext cachalotContext = this.k;
        Intrinsics.checkNotNull(cachalotContext);
        Intrinsics.checkNotNullParameter(cachalotContext, "<this>");
        Object objLJFF = cachalotContext.LJFF("LifecycleDispatcher");
        if ((objLJFF instanceof C900530ZEi) && (c900530ZEi = (C900530ZEi) objLJFF) != null) {
            Iterator<C0ZFY> it = c900530ZEi.LIZ.iterator();
            while (it.hasNext()) {
                it.next().dV();
            }
            c900530ZEi.LIZ.clear();
        }
        ViewParent parent = this.b.getParent();
        if (parent instanceof ViewGroup) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, this.b);
        }
        this.j = null;
        this.k = null;
        if (C235300om.LIZ() && (feedModel = this.s) != null && (flatFeedModelToListHelperLJIIIIZZ = FlatFeedModelToListHelperKt.LJIIIIZZ(feedModel)) != null) {
            flatFeedModelToListHelperLJIIIIZZ.d = null;
        }
    }

    @Override // X.InterfaceC898280Z5r
    public final int ge() {
        int iLJJIIJ;
        List<FeedStructModel> flatList;
        int scrollDy = 0;
        try {
            RecyclerView.LayoutManager layoutManager = this.h;
            RecyclerView.LayoutManager layoutManager2 = null;
            if (layoutManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLayoutManager");
                layoutManager = null;
            }
            if (!(layoutManager instanceof CachalotLayoutManager)) {
                return 0;
            }
            int firstVisibleItemPosition = getFirstVisibleItemPosition();
            FeedModel feedModel = this.s;
            if (feedModel != null && (flatList = feedModel.getFlatList()) != null && !flatList.isEmpty()) {
                if (firstVisibleItemPosition != -1) {
                    iLJJIIJ = LJJIIJ(firstVisibleItemPosition);
                } else {
                    iLJJIIJ = LJJIIJ(0);
                }
            } else {
                iLJJIIJ = 0;
            }
            RecyclerView.LayoutManager layoutManager3 = this.h;
            if (layoutManager3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLayoutManager");
            } else {
                layoutManager2 = layoutManager3;
            }
            scrollDy = ((CachalotLayoutManager) layoutManager2).getScrollDy() - iLJJIIJ;
            return scrollDy;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.u.a.cac.com.con.co.gen9", "getFirstVisibleItemContentOffset", "java/lang/Exception", ProfileManager.VERSION);
            return scrollDy;
        }
    }

    @Override // X.InterfaceC898280Z5r
    public final int getFirstVisibleItemPosition() {
        RecyclerView.LayoutManager layoutManager = this.h;
        if (layoutManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLayoutManager");
            layoutManager = null;
        }
        if (layoutManager instanceof LinearLayoutManager) {
            return ((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition();
        }
        if (layoutManager instanceof StaggeredGridLayoutManager) {
            int[] iArrFindFirstVisibleItemPositions = ((StaggeredGridLayoutManager) layoutManager).findFirstVisibleItemPositions(null);
            Intrinsics.checkNotNullExpressionValue(iArrFindFirstVisibleItemPositions, "findFirstVisibleItemPositions(...)");
            ArrayList arrayList = new ArrayList();
            for (int i : iArrFindFirstVisibleItemPositions) {
                if (i >= 0) {
                    arrayList.add(Integer.valueOf(i));
                }
            }
            if (!arrayList.isEmpty()) {
                return ((Number) arrayList.get(0)).intValue();
            }
            return -1;
        }
        return -1;
    }

    @Override // X.InterfaceC898280Z5r
    public final void l() {
        SimpleItemAnimator simpleItemAnimator;
        RecyclerView.ItemAnimator itemAnimator = LJJIIZI().getItemAnimator();
        if ((itemAnimator instanceof SimpleItemAnimator) && (simpleItemAnimator = (SimpleItemAnimator) itemAnimator) != null) {
            simpleItemAnimator.setSupportsChangeAnimations(true);
        }
        RecyclerView.ItemAnimator itemAnimator2 = LJJIIZI().getItemAnimator();
        if (itemAnimator2 != null) {
            itemAnimator2.setChangeDuration(250L);
        }
        RecyclerView.ItemAnimator itemAnimator3 = LJJIIZI().getItemAnimator();
        if (itemAnimator3 != null) {
            itemAnimator3.setMoveDuration(250L);
        }
        RecyclerView.ItemAnimator itemAnimator4 = LJJIIZI().getItemAnimator();
        if (itemAnimator4 != null) {
            itemAnimator4.setAddDuration(120L);
        }
        RecyclerView.ItemAnimator itemAnimator5 = LJJIIZI().getItemAnimator();
        if (itemAnimator5 != null) {
            itemAnimator5.setRemoveDuration(120L);
        }
    }

    @Override // X.C0Z7G
    public final void loadMore() {
        if (!this.v.get()) {
            return;
        }
        C0ZA1 c0za1LJJIIJZLJL = LJJIIJZLJL();
        c0za1LJJIIJZLJL.getClass();
        C0ZEA c0zea = new C0ZEA(c0za1LJJIIJZLJL.LIZ);
        c0za1LJJIIJZLJL.LIZIZ = c0zea;
        c0zea.LIZIZ = System.currentTimeMillis();
        C0ZA2 c0za2 = this.g;
        if (c0za2 != null) {
            Iterator<C0Z98> it = c0za2.LIZIZ.iterator();
            while (it.hasNext()) {
                it.next().H2();
            }
        }
        showLoadMoreLoading();
        if (((Number) SearchLoadMoreNoPostExperiment.LIZ.getValue()).intValue() == 1) {
            C0Z7G c0z7g = this.j;
            if (c0z7g != null) {
                c0z7g.loadMore();
                return;
            }
            return;
        }
        TimonTransmit.android_view_View_post(this.b, new Runnable() { // from class: X.0ZEh
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C0Z7G c0z7g2 = this.a.j;
                if (c0z7g2 != null) {
                    c0z7g2.loadMore();
                }
            }
        });
    }

    @Override // com.ss.ugc.android.cachalot.core.container.ContainerCore
    public final void LJIILIIL(boolean z) {
        this.f14124m = z;
    }

    @Override // X.InterfaceC898280Z5r
    public final void R(boolean z) {
        this.n = z;
    }

    @Override // X.InterfaceC898280Z5r
    public final void L(C898290Z5s loadMoreFunction) {
        Intrinsics.checkNotNullParameter(loadMoreFunction, "loadMoreFunction");
        this.j = loadMoreFunction;
    }

    @Override // X.C0Z64
    public final void LJIIIIZZ(Function1<? super FeedModel, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.y = function1;
    }

    @Override // X.C0Z64
    public final void LJIIZILJ(Function1<? super FeedModel, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.x = function1;
    }

    @Override // X.C0Z64
    public final void LJIJI(Function1<? super FeedModel, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.w = function1;
    }

    @Override // X.InterfaceC898280Z5r
    public final void LJJJJJL(boolean z) {
        LJJIIZ().setShowFooter(z);
    }

    @Override // X.InterfaceC898280Z5r
    public final void X(int i) {
        LJJIIZ().b = i;
    }

    @Override // X.InterfaceC898280Z5r
    public final void b(boolean z) {
        LJJIIZ().l = z;
    }

    @Override // X.InterfaceC898280Z5r
    public final void r(AbstractC1217050hfQ abstractC1217050hfQ) {
        LJJIII().setNestedCoordinator(abstractC1217050hfQ);
    }

    @Override // X.InterfaceC898280Z5r
    public final void E(View.OnLayoutChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LJJIIZI().addOnLayoutChangeListener(listener);
    }

    @Override // X.InterfaceC898280Z5r
    public final void I(C0Z6M rvPrefetchTraceRecorder) {
        Intrinsics.checkNotNullParameter(rvPrefetchTraceRecorder, "rvPrefetchTraceRecorder");
        AsyncUtils.attachRvPrefetchTraceRecorder(LJJIIZI(), rvPrefetchTraceRecorder);
    }

    @Override // X.InterfaceC898280Z5r
    public final void LJIIJ(View.OnLayoutChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LJJIIZI().removeOnLayoutChangeListener(listener);
    }

    public final void LJJ(ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
        container.addView(this.b);
    }

    public RecyclerView.LayoutManager LJJIJIL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new CachalotLayoutManager(context);
    }

    @Override // X.InterfaceC898280Z5r
    public final void LLZILL(InterfaceC1334190kiM loadMoreStatusViewCreator) {
        Intrinsics.checkNotNullParameter(loadMoreStatusViewCreator, "loadMoreStatusViewCreator");
        LJJIIZ().LLLLLLJ(loadMoreStatusViewCreator);
    }

    @Override // X.InterfaceC898280Z5r
    public final void addOnAttachStateChangeListener(View.OnAttachStateChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        FeedRecyclerView feedRecyclerViewLJJIIZI = LJJIIZI();
        if (feedRecyclerViewLJJIIZI != null) {
            feedRecyclerViewLJJIIZI.addOnAttachStateChangeListener(listener);
        }
    }

    @Override // X.InterfaceC898280Z5r
    public final boolean canScrollVertically(int i) {
        return LJJIIZI().canScrollVertically(i);
    }

    @Override // X.InterfaceC898280Z5r
    public final void g(boolean z) {
        if (z) {
            this.v.compareAndSet(false, true);
        } else {
            this.v.compareAndSet(true, false);
        }
    }

    @Override // X.InterfaceC898280Z5r
    public final void h(FeedStructModel node) {
        Intrinsics.checkNotNullParameter(node, "node");
        LJJIJIIJI(node, 0);
    }

    @Override // X.InterfaceC898280Z5r
    public final void q(C888820Yn7 recycledViewPool) {
        Intrinsics.checkNotNullParameter(recycledViewPool, "recycledViewPool");
        FeedRecyclerView feedRecyclerViewLJJIIZI = LJJIIZI();
        Intrinsics.checkNotNull(feedRecyclerViewLJJIIZI);
        feedRecyclerViewLJJIIZI.setRecycledViewPool(recycledViewPool);
    }

    @Override // X.InterfaceC898280Z5r
    public final void x(int i) {
        LJJIIZI().setOverScrollMode(2);
    }

    @Override // X.InterfaceC898280Z5r
    public final void J(C900590ZEo listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ASListenerS12S0100000_21 aSListenerS12S0100000_21 = new ASListenerS12S0100000_21(listener, 14);
        listener.a = aSListenerS12S0100000_21;
        LJJIIZI().addOnScrollListener(aSListenerS12S0100000_21);
    }

    @Override // X.InterfaceC898280Z5r
    public final CachalotCard<?> LIZJ(int i) {
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = LJJIIZI().findViewHolderForAdapterPosition(i);
        if (viewHolderFindViewHolderForAdapterPosition == null || !(viewHolderFindViewHolderForAdapterPosition instanceof C896500YzV)) {
            return null;
        }
        return ((C896500YzV) viewHolderFindViewHolderForAdapterPosition).b;
    }

    @Override // X.InterfaceC898280Z5r
    public final void LJ(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        if (this.p) {
            ((ArrayList) this.q).add(runnable);
        } else {
            runnable.run();
        }
    }

    public final void LJIL(VirtualLayoutManager.ILayoutChildrenChangeListener listener) {
        RecyclerView.LayoutManager layoutManager;
        VirtualLayoutManager virtualLayoutManager;
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.c != null && (layoutManager = this.h) != null && (layoutManager instanceof VirtualLayoutManager) && (virtualLayoutManager = (VirtualLayoutManager) layoutManager) != null) {
            virtualLayoutManager.registerLayoutChildrenChangeListener(listener);
        }
    }

    public final void LJJIJ(boolean z) {
        if (!z) {
            LJJJJL();
            return;
        }
        BaseAdapter<?> baseAdapterLJJIIZ = LJJIIZ();
        Intrinsics.checkNotNull(baseAdapterLJJIIZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.common.adapter.LoadMoreRecyclerViewAdapter");
        baseAdapterLJJIIZ.resetLoadMoreState();
    }

    public final void LJJIL(boolean z) {
        RecyclerView.LayoutManager layoutManager = this.h;
        RecyclerView.LayoutManager layoutManager2 = null;
        if (layoutManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLayoutManager");
            layoutManager = null;
        }
        if (layoutManager instanceof CachalotLayoutManager) {
            RecyclerView.LayoutManager layoutManager3 = this.h;
            if (layoutManager3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLayoutManager");
            } else {
                layoutManager2 = layoutManager3;
            }
            ((VirtualLayoutManager) layoutManager2).setCanScrollVertically(false);
        }
    }

    @Override // X.InterfaceC898280Z5r
    public final void LLZL(int i) {
        LJJIIZI().setPadding(LJJIIZI().getPaddingLeft(), LJJIIZI().getPaddingTop(), LJJIIZI().getPaddingRight(), i);
    }

    @Override // X.InterfaceC898280Z5r
    public final FeedStructModel LLZLL(int i) {
        List<?> list;
        BaseAdapter<?> baseAdapterLJJIIZ = LJJIIZ();
        if (!(baseAdapterLJJIIZ instanceof C0Z73) || baseAdapterLJJIIZ == null || (list = baseAdapterLJJIIZ.mItems) == null || i < 0 || i >= list.size()) {
            return null;
        }
        return (FeedStructModel) list.get(i);
    }

    @Override // X.InterfaceC898280Z5r
    public final void N(C0Z51 c0z51) {
        C0Z73 c0z73;
        this.f14125t = c0z51;
        BaseAdapter<?> baseAdapterLJJIIZ = LJJIIZ();
        if ((baseAdapterLJJIIZ instanceof C0Z73) && (c0z73 = (C0Z73) baseAdapterLJJIIZ) != null) {
            c0z73.f2648J = c0z51;
        }
    }

    @Override // X.InterfaceC898280Z5r
    public final void V(FeedModel feedModel) {
        Intrinsics.checkNotNullParameter(feedModel, "feedModel");
        CachalotALog.LJ("FeedContainerCore", "forceFlatList");
        FlatFeedModelToListHelperKt.LJIIIIZZ(feedModel).f = this.i;
        feedModel.getFlatListHelper().LJI();
    }

    @Override // X.InterfaceC898280Z5r
    public final void c(FeedModel data) {
        Intrinsics.checkNotNullParameter(data, "data");
        BaseAdapter<?> baseAdapterLJJIIZ = LJJIIZ();
        Intrinsics.checkNotNull(baseAdapterLJJIIZ, "null cannot be cast to non-null type com.ss.ugc.android.cachalot.common.container.core.FeedAdapter");
        baseAdapterLJJIIZ.LLLLLZIL(data.getFlatList());
    }

    @Override // X.InterfaceC898280Z5r
    public final void d(C0Z98 loadMoreListener) {
        Intrinsics.checkNotNullParameter(loadMoreListener, "loadMoreListener");
        C0ZA2 c0za2 = this.g;
        if (c0za2 != null) {
            loadMoreListener.K2(c0za2.LIZ);
            c0za2.LIZIZ.add(loadMoreListener);
        }
    }

    @Override // X.InterfaceC898280Z5r
    public final View findViewByPosition(int i) {
        RecyclerView.LayoutManager layoutManager = this.h;
        if (layoutManager == null || !(layoutManager instanceof LinearLayoutManager)) {
            return null;
        }
        RecyclerView.LayoutManager layoutManager2 = this.h;
        if (layoutManager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLayoutManager");
            layoutManager2 = null;
        }
        if (!(layoutManager2 instanceof LinearLayoutManager) || layoutManager2 == null) {
            return null;
        }
        return layoutManager2.findViewByPosition(i);
    }

    @Override // X.InterfaceC898280Z5r
    public final void n(FeedModel data) {
        Intrinsics.checkNotNullParameter(data, "data");
        BaseAdapter<?> baseAdapterLJJIIZ = LJJIIZ();
        Intrinsics.checkNotNull(baseAdapterLJJIIZ, "null cannot be cast to non-null type com.ss.ugc.android.cachalot.common.container.core.FeedAdapter");
        baseAdapterLJJIIZ.setData(data.getFlatList());
    }

    @Override // X.InterfaceC898280Z5r
    public final void onRequest(boolean z) {
        C0Z73 c0z73;
        AsyncVhManager<FeedStructModel> asyncVhManager;
        BaseAdapter<?> baseAdapterLJJIIZ = LJJIIZ();
        if ((baseAdapterLJJIIZ instanceof C0Z73) && (c0z73 = (C0Z73) baseAdapterLJJIIZ) != null && !z && AsyncFixAB.LIZJ && (asyncVhManager = c0z73.M) != null) {
            asyncVhManager.LIZ();
        }
    }

    @Override // X.InterfaceC898280Z5r
    public final void z(C900590ZEo listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        RecyclerView.OnScrollListener onScrollListener = listener.a;
        if (onScrollListener != null) {
            LJJIIZI().removeOnScrollListener(onScrollListener);
        }
    }

    @Override // X.InterfaceC898280Z5r
    public final void LJIIIZ(final a0.b runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        if (LJJIIZI().getItemAnimator() != null) {
            RecyclerView.ItemAnimator itemAnimator = LJJIIZI().getItemAnimator();
            Intrinsics.checkNotNull(itemAnimator);
            itemAnimator.isRunning(new InterfaceC1362310lRi() { // from class: X.0ZEs
                @Override // X.InterfaceC1362310lRi
                public final void LIZ() {
                    runnable.run();
                }
            });
            return;
        }
        runnable.run();
    }

    public final int LJJIIJ(int i) {
        List<FeedStructModel> flatList;
        FeedStructModel feedStructModel;
        FeedStructModel feedStructModelM1036getParent;
        Map<String, String> layoutInfo;
        String str;
        Integer intOrNull;
        FeedModel feedModel = this.s;
        if (feedModel != null && (flatList = feedModel.getFlatList()) != null && (feedStructModel = (FeedStructModel) CollectionsKt___CollectionsKt.getOrNull(flatList, i)) != null && (feedStructModelM1036getParent = feedStructModel.m1036getParent()) != null && (layoutInfo = feedStructModelM1036getParent.getLayoutInfo()) != null && (str = layoutInfo.get("item_gap")) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) != null) {
            return (int) C886800Yjr.LIZ(intOrNull.intValue());
        }
        return 0;
    }

    public final void LJJIZ(FeedStructModel node) {
        List<FeedStructModel> flatList;
        Intrinsics.checkNotNullParameter(node, "node");
        FeedModel feedModel = this.s;
        if (feedModel != null && (flatList = feedModel.getFlatList()) != null) {
            int i = 0;
            for (Object obj : flatList) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                if (Intrinsics.areEqual(obj, node)) {
                    LJJIIZI().smoothScrollToPosition(i);
                    return;
                }
                i = i2;
            }
        }
    }

    @Override // X.InterfaceC898280Z5r
    public final CachalotCard<?> LLZLLIL(FeedStructModel node) {
        Intrinsics.checkNotNullParameter(node, "node");
        Iterator it = ((ArrayList) LLZZZZ()).iterator();
        while (it.hasNext()) {
            CachalotCard<?> cachalotCard = (CachalotCard) it.next();
            if (node == cachalotCard.getModel()) {
                return cachalotCard;
            }
        }
        return null;
    }

    @Override // X.InterfaceC898280Z5r
    public final Integer LLZZJLIL(FeedStructModel structModel) {
        List<FeedStructModel> flatList;
        Intrinsics.checkNotNullParameter(structModel, "structModel");
        FeedModel feedModel = this.s;
        if (feedModel != null && (flatList = feedModel.getFlatList()) != null) {
            int i = 0;
            for (Object obj : flatList) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                if (Intrinsics.areEqual(obj, structModel)) {
                    return Integer.valueOf(i);
                }
                i = i2;
            }
            return null;
        }
        return null;
    }

    @Override // X.InterfaceC898280Z5r
    public final void LLZZLLIL(CharSequence text) {
        Intrinsics.checkNotNullParameter(text, "text");
        BaseAdapter<?> baseAdapterLJJIIZ = LJJIIZ();
        Intrinsics.checkNotNull(baseAdapterLJJIIZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.common.adapter.LoadMoreRecyclerViewAdapter");
        TextView textView = baseAdapterLJJIIZ.g;
        if (textView != null) {
            textView.setHighlightColor(0);
        }
        BaseAdapter<?> baseAdapterLJJIIZ2 = LJJIIZ();
        Intrinsics.checkNotNull(baseAdapterLJJIIZ2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.common.adapter.LoadMoreRecyclerViewAdapter");
        baseAdapterLJJIIZ2.LLLLLJLJLL(LinkMovementMethod.getInstance());
        BaseAdapter<?> baseAdapterLJJIIZ3 = LJJIIZ();
        Intrinsics.checkNotNull(baseAdapterLJJIIZ3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.common.adapter.LoadMoreRecyclerViewAdapter");
        baseAdapterLJJIIZ3.LLLLLILLIL(text);
    }

    @Override // X.InterfaceC898280Z5r
    public final void S(C0Z7E observer) {
        C0Z73 c0z73;
        ArrayList<C0Z7E> arrayList;
        Intrinsics.checkNotNullParameter(observer, "observer");
        BaseAdapter<?> baseAdapterLJJIIZ = LJJIIZ();
        if ((baseAdapterLJJIIZ instanceof C0Z73) && (c0z73 = (C0Z73) baseAdapterLJJIIZ) != null && (arrayList = c0z73.H) != null) {
            arrayList.remove(observer);
        }
        C0Z8N c0z8nE = e();
        if (c0z8nE != null) {
            c0z8nE.LJIILL(observer);
        }
    }

    @Override // X.InterfaceC898280Z5r
    public final void T(int i) {
        LJJIIZI().setPadding(LJJIIZI().getPaddingLeft(), LJJIIZI().getPaddingTop(), LJJIIZI().getPaddingRight(), i);
        LJJIIZI().setClipToPadding(false);
    }

    @Override // X.InterfaceC898280Z5r
    public final <T> List<T> U(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) LLZZZZ()).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (clazz.isInstance(next) && (next instanceof Object) && next != null) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    @Override // X.InterfaceC898280Z5r
    public final void Z(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        RecyclerView.LayoutManager layoutManager = this.h;
        RecyclerView.LayoutManager layoutManager2 = null;
        if (layoutManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLayoutManager");
            layoutManager = null;
        }
        if (layoutManager instanceof CachalotLayoutManager) {
            RecyclerView.LayoutManager layoutManager3 = this.h;
            if (layoutManager3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLayoutManager");
            } else {
                layoutManager2 = layoutManager3;
            }
            CachalotLayoutManager cachalotLayoutManager = (CachalotLayoutManager) layoutManager2;
            cachalotLayoutManager.getClass();
            cachalotLayoutManager.b.add(runnable);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC898280Z5r
    public final void o(Function3<? super Integer, ? super Integer, ? super Integer, Unit> fetchCardInfo) {
        Pair pair;
        View view;
        ViewTreeObserver viewTreeObserver;
        Intrinsics.checkNotNullParameter(fetchCardInfo, "fetchCardInfo");
        if (this.A.containsKey(fetchCardInfo) && (pair = (Pair) ((LinkedHashMap) this.A).get(fetchCardInfo)) != null && (view = (View) pair.first) != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, (ViewTreeObserver.OnGlobalLayoutListener) pair.second);
        }
    }

    @Override // X.InterfaceC898280Z5r
    public final void p(C0Z7E observer) {
        C0Z73 c0z73;
        ArrayList<C0Z7E> arrayList;
        Intrinsics.checkNotNullParameter(observer, "observer");
        BaseAdapter<?> baseAdapterLJJIIZ = LJJIIZ();
        if ((baseAdapterLJJIIZ instanceof C0Z73) && (c0z73 = (C0Z73) baseAdapterLJJIIZ) != null && (arrayList = c0z73.H) != null) {
            arrayList.add(observer);
        }
        C0Z8N c0z8nE = e();
        if (c0z8nE != null) {
            c0z8nE.LIZLLL(observer);
        }
    }

    @Override // X.InterfaceC898280Z5r
    public final void s(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        RecyclerView.LayoutManager layoutManager = this.h;
        RecyclerView.LayoutManager layoutManager2 = null;
        if (layoutManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLayoutManager");
            layoutManager = null;
        }
        if (layoutManager instanceof CachalotLayoutManager) {
            RecyclerView.LayoutManager layoutManager3 = this.h;
            if (layoutManager3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLayoutManager");
            } else {
                layoutManager2 = layoutManager3;
            }
            CachalotLayoutManager cachalotLayoutManager = (CachalotLayoutManager) layoutManager2;
            cachalotLayoutManager.getClass();
            cachalotLayoutManager.b.remove(runnable);
        }
    }

    @Override // X.InterfaceC896970Z0q
    public final Integer LJII(RenderInfoItem renderInfoItem) {
        C888840Yn9 c888840Yn9;
        C0Z73 c0z73;
        Integer numValueOf;
        C888850YnA c888850YnALJII;
        Intrinsics.checkNotNullParameter(renderInfoItem, "renderInfoItem");
        RecyclerView.RecycledViewPool recycledViewPool = LJJIIZI().getRecycledViewPool();
        if (recycledViewPool instanceof C888840Yn9) {
            c888840Yn9 = (C888840Yn9) recycledViewPool;
        } else {
            c888840Yn9 = null;
        }
        BaseAdapter<?> baseAdapterLJJIIZ = LJJIIZ();
        if (baseAdapterLJJIIZ instanceof C0Z73) {
            c0z73 = (C0Z73) baseAdapterLJJIIZ;
        } else {
            c0z73 = null;
        }
        if (c0z73 != null) {
            CachalotContext cachalotContext = this.k;
            Intrinsics.checkNotNull(cachalotContext);
            Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
            numValueOf = Integer.valueOf(c0z73.B.getCombinedTypeByRenderInfo(cachalotContext, renderInfoItem).getViewTypeInt());
        } else {
            numValueOf = null;
        }
        if (numValueOf == null) {
            return null;
        }
        int iIntValue = numValueOf.intValue();
        if (c888840Yn9 == null) {
            return null;
        }
        synchronized (c888840Yn9) {
            c888850YnALJII = c888840Yn9.LJII(iIntValue);
        }
        ArrayList<RecyclerView.ViewHolder> arrayList = c888850YnALJII.LIZIZ;
        if (arrayList == null) {
            return null;
        }
        return Integer.valueOf(arrayList.size());
    }

    public final boolean LJJIJIIJIL(FeedStructModel structModel) {
        RecyclerView.ViewHolder childViewHolder;
        Intrinsics.checkNotNullParameter(structModel, "structModel");
        Object objLLZZJLIL = LLZZJLIL(structModel);
        if (objLLZZJLIL == null) {
            objLLZZJLIL = Boolean.FALSE;
        }
        int top = LJJIIZI().getTop();
        int bottom = LJJIIZI().getBottom();
        RecyclerView.LayoutManager layoutManager = LJJIIZI().getLayoutManager();
        if (layoutManager != null) {
            int childCount = layoutManager.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(LJJIIZI(), i);
                RecyclerView.LayoutManager layoutManager2 = LJJIIZI().getLayoutManager();
                if (layoutManager2 != null) {
                    int decoratedTop = layoutManager2.getDecoratedTop(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                    RecyclerView.LayoutManager layoutManager3 = LJJIIZI().getLayoutManager();
                    if (layoutManager3 != null) {
                        int decoratedBottom = layoutManager3.getDecoratedBottom(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                        if (decoratedTop >= top && decoratedBottom <= bottom && (childViewHolder = LJJIIZI().getChildViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt)) != null) {
                            int adapterPosition = childViewHolder.getAdapterPosition();
                            if ((objLLZZJLIL instanceof Integer) && adapterPosition == ((Number) objLLZZJLIL).intValue()) {
                                return true;
                            }
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
        return false;
    }

    public final void LJJIJL(Set<C898380Z6b> set) {
        Integer num;
        RecyclerView.LayoutManager layoutManager = this.h;
        VirtualLayoutManager virtualLayoutManager = null;
        if (layoutManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLayoutManager");
            layoutManager = null;
        }
        if (layoutManager instanceof CachalotLayoutManager) {
            virtualLayoutManager = (VirtualLayoutManager) layoutManager;
        }
        if (set != null) {
            for (C898380Z6b c898380Z6b : set) {
                int i = C898390Z6c.LIZ[c898380Z6b.LIZ.ordinal()];
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4 && (num = c898380Z6b.LIZJ) != null) {
                            int iIntValue = num.intValue();
                            Integer num2 = c898380Z6b.LIZIZ;
                            if (num2 != null) {
                                int iIntValue2 = num2.intValue();
                                if (virtualLayoutManager != null) {
                                    virtualLayoutManager.resetLayoutHelperCache(iIntValue2, iIntValue, LayoutHelper.ItemChangeType.REMOVE);
                                }
                            }
                        }
                    } else {
                        Integer num3 = c898380Z6b.LIZJ;
                        if (num3 != null) {
                            int iIntValue3 = num3.intValue();
                            Integer num4 = c898380Z6b.LIZIZ;
                            if (num4 != null) {
                                int iIntValue4 = num4.intValue();
                                if (virtualLayoutManager != null) {
                                    virtualLayoutManager.resetLayoutHelperCache(iIntValue4, iIntValue3, LayoutHelper.ItemChangeType.UPDATE);
                                }
                            }
                        }
                    }
                } else {
                    Integer num5 = c898380Z6b.LIZJ;
                    if (num5 != null) {
                        int iIntValue5 = num5.intValue();
                        Integer num6 = c898380Z6b.LIZIZ;
                        if (num6 != null) {
                            int iIntValue6 = num6.intValue();
                            if (virtualLayoutManager != null) {
                                virtualLayoutManager.resetLayoutHelperCache(iIntValue6, iIntValue5, LayoutHelper.ItemChangeType.ADD);
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0044 A[ORIG_RETURN, RETURN] */
    @Override // X.InterfaceC898280Z5r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int a(int r5) {
        /*
            r4 = this;
            com.ss.android.ugc.aweme.common.adapter.BaseAdapter r1 = r4.LJJIIZ()
            boolean r0 = r1 instanceof X.C0Z73
            r2 = 0
            if (r0 == 0) goto L2b
            if (r1 == 0) goto L2b
            java.util.List<T> r0 = r1.mItems
            if (r0 == 0) goto L2b
            java.lang.Object r3 = kotlin.collections.CollectionsKt.getOrNull(r0, r5)
            com.ss.ugc.android.cachalot.core.model.FeedStructModel r3 = (com.ss.ugc.android.cachalot.core.model.FeedStructModel) r3
            if (r3 == 0) goto L2c
            java.lang.Integer r0 = r3.getLayoutType()
            if (r0 == 0) goto L26
            int r1 = r0.intValue()
            r0 = 1
            if (r1 != r0) goto L26
            r0 = -2
            return r0
        L26:
            com.alibaba.android.vlayout.LayoutHelper r0 = com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelperKt.LJIIIZ(r3)
            goto L2d
        L2b:
            r3 = r2
        L2c:
            r0 = r2
        L2d:
            boolean r0 = r0 instanceof com.alibaba.android.vlayout.layout.StaggeredGridLayoutHelper
            if (r0 == 0) goto L44
            if (r3 == 0) goto L37
            com.alibaba.android.vlayout.LayoutHelper r2 = com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelperKt.LJIIIZ(r3)
        L37:
            boolean r0 = r2 instanceof com.alibaba.android.vlayout.layout.StaggeredGridLayoutHelper
            if (r0 == 0) goto L44
            com.alibaba.android.vlayout.layout.StaggeredGridLayoutHelper r2 = (com.alibaba.android.vlayout.layout.StaggeredGridLayoutHelper) r2
            if (r2 == 0) goto L44
            int r0 = r2.getSpanIndex(r5)
            return r0
        L44:
            r0 = -1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ugc.android.cachalot.common.container.core.GeneralFeedContainerCore.a(int):int");
    }

    @Override // X.InterfaceC898280Z5r
    public final int i(int i) {
        int cardBottom;
        int bottom;
        RecyclerView.LayoutManager layoutManager = this.h;
        if (layoutManager == null || this.c == null) {
            return -1;
        }
        View viewFindViewByPosition = layoutManager.findViewByPosition(i);
        if (viewFindViewByPosition != null && (cardBottom = viewFindViewByPosition.getBottom()) != -1) {
            bottom = LJJIIZI().getBottom();
        } else {
            ArrayList arrayList = (ArrayList) LLZZZZ();
            if (arrayList.isEmpty()) {
                return -1;
            }
            cardBottom = ((CachalotCard) arrayList.get(arrayList.size() - 1)).getCardBottom();
            bottom = LJJIIZI().getBottom();
        }
        return cardBottom - bottom;
    }

    @Override // X.InterfaceC898280Z5r
    public final void showLoadMoreError(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        C0Z7H c0z7h = this.r;
        if (c0z7h == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHostHandler");
            c0z7h = null;
        }
        if (!c0z7h.isViewValid()) {
            return;
        }
        LJJIIZ().showLoadMoreError();
        C0ZA1 c0za1LJJIIJZLJL = LJJIIJZLJL();
        C0ZEA c0zea = c0za1LJJIIJZLJL.LIZIZ;
        c0zea.getClass();
        C0ZEA c0zea2 = C0Z7O.LIZ;
        if (!Intrinsics.areEqual(c0zea, c0zea2)) {
            c0zea.LJII = 1;
        }
        c0zea.LIZIZ();
        c0zea.LIZ();
        c0za1LJJIIJZLJL.LIZIZ = c0zea2;
        C0ZA2 c0za2 = this.g;
        if (c0za2 != null) {
            Iterator<C0Z98> it = c0za2.LIZIZ.iterator();
            while (it.hasNext()) {
                it.next().E2();
            }
        }
    }

    @Override // X.InterfaceC898280Z5r
    public final void y(final Function3<? super Integer, ? super Integer, ? super Integer, Unit> fetchCardInfo) {
        Intrinsics.checkNotNullParameter(fetchCardInfo, "fetchCardInfo");
        final CachalotCard<?> cachalotCardLIZJ = LIZJ(findLastVisibleItemPosition());
        if (cachalotCardLIZJ != null) {
            ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0Yki
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    fetchCardInfo.invoke(Integer.valueOf(cachalotCardLIZJ.getCardBottom()), Integer.valueOf(cachalotCardLIZJ.getBindPosition()), Integer.valueOf(cachalotCardLIZJ.getCardTop()));
                }
            };
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(cachalotCardLIZJ.getView().getViewTreeObserver(), onGlobalLayoutListener);
            this.A.put(fetchCardInfo, new Pair<>(cachalotCardLIZJ.getView(), onGlobalLayoutListener));
            return;
        }
        ArrayList arrayList = (ArrayList) LLZZZZ();
        if (arrayList.isEmpty()) {
            return;
        }
        final CachalotCard cachalotCard = (CachalotCard) arrayList.get(arrayList.size() - 1);
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener2 = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0Ykj
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                fetchCardInfo.invoke(Integer.valueOf(cachalotCard.getCardBottom()), Integer.valueOf(cachalotCard.getBindPosition()), Integer.valueOf(cachalotCard.getCardTop()));
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(cachalotCard.getView().getViewTreeObserver(), onGlobalLayoutListener2);
        this.A.put(fetchCardInfo, new Pair<>(cachalotCard.getView(), onGlobalLayoutListener2));
    }

    @Override // X.InterfaceC898280Z5r
    public final void D(FeedModel feedModel) {
        String simpleName;
        if (feedModel == null) {
            return;
        }
        this.s = feedModel;
        List<LayoutHelper> listLJIIJ = FlatFeedModelToListHelperKt.LJIIIIZZ(feedModel).LJIIJ();
        RecyclerView.LayoutManager layoutManager = this.h;
        RecyclerView.LayoutManager layoutManager2 = null;
        if (layoutManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLayoutManager");
            layoutManager = null;
        }
        if (!(layoutManager instanceof CachalotLayoutManager)) {
            this.h = LJJIJIL(this.a);
            FeedRecyclerView feedRecyclerViewLJJIIZI = LJJIIZI();
            RecyclerView.LayoutManager layoutManager3 = this.h;
            if (layoutManager3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLayoutManager");
                layoutManager3 = null;
            }
            feedRecyclerViewLJJIIZI.setLayoutManager(layoutManager3);
        }
        RecyclerView.LayoutManager layoutManager4 = this.h;
        if (layoutManager4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLayoutManager");
            layoutManager4 = null;
        }
        if (layoutManager4 instanceof CachalotLayoutManager) {
            RecyclerView.LayoutManager layoutManager5 = this.h;
            if (layoutManager5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLayoutManager");
                layoutManager5 = null;
            }
            ((VirtualLayoutManager) layoutManager5).setLayoutHelpers(listLJIIJ);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[updateFeedModel] mRecyclerView.layoutManager:");
        RecyclerView.LayoutManager layoutManager6 = LJJIIZI().getLayoutManager();
        if (layoutManager6 != null) {
            simpleName = layoutManager6.getClass().getSimpleName();
        } else {
            simpleName = null;
        }
        sb.append(simpleName);
        sb.append(" mLayoutManager:");
        RecyclerView.LayoutManager layoutManager7 = this.h;
        if (layoutManager7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLayoutManager");
        } else {
            layoutManager2 = layoutManager7;
        }
        sb.append(layoutManager2.getClass().getSimpleName());
        sb.append(" layoutHelpers:");
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(listLJIIJ, null, null, null, 0, null, AFLambdaS379S0000000_21.get$arr$(128), 31, null));
        StringBuilderCache.release(sb);
        ArrayList<String> arrayList = CachalotReplaceRefreshExperiment.LIZ;
        CachalotContext cachalotContext = this.k;
        Intrinsics.checkNotNull(cachalotContext);
        if (CachalotReplaceRefreshExperiment.LIZ(cachalotContext.LIZIZ)) {
            this.x.invoke(feedModel);
            return;
        }
        BaseAdapter<?> baseAdapterLJJIIZ = LJJIIZ();
        Intrinsics.checkNotNull(baseAdapterLJJIIZ, "null cannot be cast to non-null type com.ss.ugc.android.cachalot.common.container.core.FeedAdapter");
        baseAdapterLJJIIZ.setData(feedModel.getFlatList());
    }

    @Override // X.InterfaceC896970Z0q
    public final ICachalotCard LJIIL(Function1<? super FeedStructModel, Boolean> condition) {
        List<FeedStructModel> flatList;
        RecyclerView.ViewHolder viewHolderLIZLLL;
        C896500YzV c896500YzV;
        RecyclerView.Recycler recyclerLIZJ;
        Intrinsics.checkNotNullParameter(condition, "condition");
        Iterator it = ((ArrayList) LLZZZZ()).iterator();
        while (it.hasNext()) {
            CachalotCard cachalotCard = (CachalotCard) it.next();
            if (condition.invoke(cachalotCard.getModel()).booleanValue()) {
                return cachalotCard;
            }
        }
        FeedModel feedModel = this.s;
        CachalotCard<?> cachalotCard2 = null;
        if (feedModel != null && (flatList = feedModel.getFlatList()) != null) {
            Iterator<FeedStructModel> it2 = flatList.iterator();
            int i = 0;
            while (true) {
                if (it2.hasNext()) {
                    if (!condition.invoke(it2.next()).booleanValue()) {
                        i++;
                    }
                } else {
                    i = -1;
                    break;
                }
            }
            try {
                RecyclerView recyclerView = getRecyclerView();
                if (recyclerView != null && (recyclerLIZJ = C2291491Efw.LIZJ(recyclerView)) != null) {
                    viewHolderLIZLLL = C2291491Efw.LIZLLL(i, recyclerLIZJ);
                } else {
                    viewHolderLIZLLL = null;
                }
                if (!(viewHolderLIZLLL instanceof C896500YzV) || (c896500YzV = (C896500YzV) viewHolderLIZLLL) == null) {
                    return null;
                }
                cachalotCard2 = c896500YzV.b;
                return cachalotCard2;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.u.a.cac.com.con.co.gen9", "gunrec7carbcon18", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        return cachalotCard2;
    }

    @Override // X.InterfaceC898280Z5r
    public final void K(FeedModel data) {
        String str;
        String str2;
        C0ZEM c0zem;
        String str3;
        Intrinsics.checkNotNullParameter(data, "data");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadMoreResult, feedModel: ");
        sb.append(System.identityHashCode(data));
        CachalotALog.LJ("FeedContainerCore", StringBuilderCache.release(sb));
        FeedModel feedModel = this.s;
        if (feedModel == null) {
            return;
        }
        final C0ZA1 c0za1LJJIIJZLJL = LJJIIJZLJL();
        C0ZEA c0zea = c0za1LJJIIJZLJL.LIZIZ;
        c0zea.getClass();
        if (!Intrinsics.areEqual(c0zea, C0Z7O.LIZ)) {
            c0zea.LIZJ = System.currentTimeMillis();
        }
        c0za1LJJIIJZLJL.LIZJ.post(new Runnable() { // from class: X.0ZES
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                int iCurrentTimeMillis;
                C0ZEA c0zea2 = c0za1LJJIIJZLJL.LIZIZ;
                c0zea2.getClass();
                C0ZEA c0zea3 = C0Z7O.LIZ;
                if (!Intrinsics.areEqual(c0zea2, c0zea3)) {
                    if (c0zea2.LIZJ != 0) {
                        iCurrentTimeMillis = (int) (System.currentTimeMillis() - c0zea2.LIZJ);
                    } else {
                        iCurrentTimeMillis = 0;
                    }
                    c0zea2.LJFF = iCurrentTimeMillis;
                    c0zea2.LIZJ = 0L;
                }
                c0zea2.LIZIZ();
                if (!Intrinsics.areEqual(c0zea2, c0zea3)) {
                    c0zea2.LJII = 0;
                }
                c0zea2.LIZ();
                c0za1LJJIIJZLJL.LIZIZ = c0zea3;
            }
        });
        C0ZA2 c0za2 = this.g;
        if (c0za2 != null) {
            Iterator<C0Z98> it = c0za2.LIZIZ.iterator();
            while (it.hasNext()) {
                it.next().F2();
            }
        }
        CachalotContext cachalotContext = this.k;
        RecyclerView.LayoutManager layoutManager = null;
        if (cachalotContext != null) {
            str = cachalotContext.LIZLLL;
            str2 = cachalotContext.LIZIZ;
        } else {
            str = null;
            str2 = null;
        }
        if (str != null && str2 != null) {
            CachalotContext cachalotContext2 = this.k;
            Intrinsics.checkNotNull(cachalotContext2);
            c0zem = new C0ZEM(cachalotContext2, str);
            c0zem.LJIIIIZZ = str2;
            Intrinsics.checkNotNull(c0zem, "null cannot be cast to non-null type T of com.ss.ugc.android.cachalot.common.monitor.event.container.BaseContainerMonitorEvent");
            C0ZEW.LIZIZ(c0zem, this.k);
            long jCurrentTimeMillis = System.currentTimeMillis();
            ((C900700ZEz) c0zem.LJII.getValue()).LIZ = jCurrentTimeMillis;
            ((C900700ZEz) c0zem.LJIIL.getValue()).LIZ = jCurrentTimeMillis;
        } else {
            c0zem = null;
        }
        try {
            try {
                FlatFeedModelToListHelperKt.LJIIIIZZ(data).f = this.i;
                this.y.invoke(data);
                List<FeedStructModel> flatList = feedModel.getFlatList();
                if (str != null && str2 != null) {
                    boolean zLJJI = LJJI(str, str2, flatList);
                    if (c0zem != null) {
                        if (zLJJI) {
                            str3 = ProfileManager.VERSION;
                        } else {
                            str3 = "0";
                        }
                        c0zem.LJIIIZ = str3;
                        Intrinsics.checkNotNull(c0zem, "null cannot be cast to non-null type T of com.ss.ugc.android.cachalot.common.monitor.event.container.BaseContainerMonitorEvent");
                    }
                }
                RecyclerView.LayoutManager layoutManager2 = this.h;
                if (layoutManager2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mLayoutManager");
                    layoutManager2 = null;
                }
                if (layoutManager2 instanceof CachalotLayoutManager) {
                    RecyclerView.LayoutManager layoutManager3 = this.h;
                    if (layoutManager3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mLayoutManager");
                        layoutManager3 = null;
                    }
                    ((CachalotLayoutManager) layoutManager3).setLayoutHelpers(FlatFeedModelToListHelperKt.LJIIIIZZ(feedModel).LJIIJ());
                    if (!((Boolean) LoadMoreDelayFrameFixSettings.LIZ.getValue()).booleanValue()) {
                        RecyclerView.LayoutManager layoutManager4 = this.h;
                        if (layoutManager4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mLayoutManager");
                        } else {
                            layoutManager = layoutManager4;
                        }
                        ((CachalotLayoutManager) layoutManager).interceptLayoutChildrenOnce = true;
                    }
                }
                BaseAdapter<?> baseAdapterLJJIIZ = LJJIIZ();
                Intrinsics.checkNotNull(baseAdapterLJJIIZ, "null cannot be cast to non-null type com.ss.ugc.android.cachalot.common.container.core.FeedAdapter");
                ((C0Z73) baseAdapterLJJIIZ).L = this.o;
                BaseAdapter<?> baseAdapterLJJIIZ2 = LJJIIZ();
                Intrinsics.checkNotNull(baseAdapterLJJIIZ2, "null cannot be cast to non-null type com.ss.ugc.android.cachalot.common.container.core.FeedAdapter");
                ((C0Z73) baseAdapterLJJIIZ2).LLLLZI(flatList);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.u.a.cac.com.con.co.gen9", "olomorres", "java/lang/Exception", ProfileManager.VERSION);
                C0Z4Q.LJI(C0Z4Q.LIZJ("cachalot_container", str, 4), e);
                if (c0zem != null) {
                }
            }
            LJJIJ(data.hasMore());
            C0ZA2 c0za22 = this.g;
            if (c0za22 != null) {
                Iterator<C0Z98> it2 = c0za22.LIZIZ.iterator();
                while (it2.hasNext()) {
                    it2.next().J2();
                }
            }
        } finally {
            if (c0zem != null) {
                c0zem.LIZLLL();
            }
        }
    }

    @Override // X.InterfaceC898440Z6h
    public final void LJIILLIIL(Set<C898380Z6b> set) {
        List<FeedStructModel> arrayList;
        AsyncVhManager<FeedStructModel> asyncVhManagerLLZZZIL;
        C0Z51 c0z51;
        FlatFeedModelToListHelper flatFeedModelToListHelperLJIIIIZZ;
        try {
            if (((Boolean) StaggerLayoutClearSpanCacheExp.LIZ.getValue()).booleanValue()) {
                LJJIJL(set);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.u.a.cac.com.con.co.gen9", "ou", "java/lang/Exception", ProfileManager.VERSION);
            CachalotALog.LIZJ("FeedContainerCore", "FeedContainerCore onUpdate error in resetLayoutHelperCache: ", e);
        }
        FeedModel feedModel = this.s;
        if (feedModel == null || (arrayList = feedModel.getFlatList()) == null) {
            arrayList = new ArrayList<>();
        }
        BaseAdapter<?> baseAdapterLJJIIZ = LJJIIZ();
        List<LayoutHelper> listLJIIJ = null;
        if ((baseAdapterLJJIIZ instanceof C0Z73) && baseAdapterLJJIIZ != null) {
            baseAdapterLJJIIZ.LLLLLZIL(arrayList);
        }
        RecyclerView.LayoutManager layoutManager = this.h;
        if (layoutManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLayoutManager");
            layoutManager = null;
        }
        if (layoutManager instanceof CachalotLayoutManager) {
            RecyclerView.LayoutManager layoutManager2 = this.h;
            if (layoutManager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLayoutManager");
                layoutManager2 = null;
            }
            VirtualLayoutManager virtualLayoutManager = (VirtualLayoutManager) layoutManager2;
            FeedModel feedModel2 = this.s;
            if (feedModel2 != null && (flatFeedModelToListHelperLJIIIIZZ = FlatFeedModelToListHelperKt.LJIIIIZZ(feedModel2)) != null) {
                listLJIIJ = flatFeedModelToListHelperLJIIIIZZ.LJIIJ();
            }
            virtualLayoutManager.setLayoutHelpers(listLJIIJ);
        }
        if (set != null && !set.isEmpty()) {
            for (C898380Z6b c898380Z6b : set) {
                int i = C898390Z6c.LIZ[c898380Z6b.LIZ.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                BaseAdapter<?> baseAdapterLJJIIZ2 = LJJIIZ();
                                Intrinsics.checkNotNull(baseAdapterLJJIIZ2, "null cannot be cast to non-null type com.ss.ugc.android.cachalot.common.container.core.FeedAdapter");
                                baseAdapterLJJIIZ2.LLLLLZL(arrayList, AFLambdaS434S0000000_21.get$arr$(20));
                            } else {
                                BaseAdapter<?> baseAdapterLJJIIZ3 = LJJIIZ();
                                Integer num = c898380Z6b.LIZIZ;
                                Intrinsics.checkNotNull(num);
                                int iIntValue = num.intValue();
                                Integer num2 = c898380Z6b.LIZJ;
                                Intrinsics.checkNotNull(num2);
                                baseAdapterLJJIIZ3.notifyItemRangeRemoved(iIntValue, num2.intValue());
                            }
                        } else {
                            BaseAdapter<?> baseAdapterLJJIIZ4 = LJJIIZ();
                            Integer num3 = c898380Z6b.LIZIZ;
                            Intrinsics.checkNotNull(num3);
                            int iIntValue2 = num3.intValue();
                            Integer num4 = c898380Z6b.LIZJ;
                            Intrinsics.checkNotNull(num4);
                            baseAdapterLJJIIZ4.notifyItemRangeChanged(iIntValue2, num4.intValue());
                        }
                    } else {
                        BaseAdapter<?> baseAdapterLJJIIZ5 = LJJIIZ();
                        Integer num5 = c898380Z6b.LIZIZ;
                        Intrinsics.checkNotNull(num5);
                        int iIntValue3 = num5.intValue();
                        Integer num6 = c898380Z6b.LIZJ;
                        Intrinsics.checkNotNull(num6);
                        baseAdapterLJJIIZ5.notifyItemRangeInserted(iIntValue3, num6.intValue());
                    }
                } else {
                    LJJIIZ().notifyDataSetChanged();
                }
            }
        } else {
            LJJIIZ().notifyDataSetChanged();
        }
        if (arrayList.isEmpty() && (c0z51 = this.f14125t) != null) {
            c0z51.showLoadEmpty();
        }
        if (((Boolean) TriggerCardPreloadAfterOnUpdateData.LIZ.getValue()).booleanValue() && (asyncVhManagerLLZZZIL = LLZZZIL()) != null && asyncVhManagerLLZZZIL.LJI != null && AsyncUtils.LIZIZ(asyncVhManagerLLZZZIL.LIZ)) {
            final AsyncBindManager<FeedStructModel> asyncBindManager = asyncVhManagerLLZZZIL.LJI;
            TimonTransmit.android_view_View_postDelayed(asyncBindManager.LIZJ, new Runnable() { // from class: com.ss.ugc.android.cachalot.common.async.pipeline.AsyncBindManager$onUpdateData$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Long l;
                    if (!asyncBindManager.LIZJ()) {
                        return;
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    asyncBindManager.LJIJI = Long.valueOf(jCurrentTimeMillis);
                    AsyncBindManager<Object> asyncBindManager2 = asyncBindManager;
                    Queue<Integer> queueOnScrollStateChanged = asyncBindManager2.LJI.onScrollStateChanged(asyncBindManager2.LIZJ, 0);
                    if (queueOnScrollStateChanged != null) {
                        AsyncBindManager<Object> asyncBindManager3 = asyncBindManager;
                        if ((!queueOnScrollStateChanged.isEmpty()) && asyncBindManager3.LJIJ == 0 && (l = asyncBindManager3.LJIJI) != null && jCurrentTimeMillis == l.longValue()) {
                            asyncBindManager3.LJIIIIZZ.LIZIZ(queueOnScrollStateChanged);
                            SerialPreloader serialPreloader = new SerialPreloader(asyncBindManager3, queueOnScrollStateChanged, new ALambdaS91S0100100_49(asyncBindManager3, (AsyncBindManager<Object>) jCurrentTimeMillis, 6), false, Trigger.DATA_UPDATED, false, new ALambdaS880S0100000_49(asyncBindManager3, 276), 40);
                            serialPreloader.LIZ();
                            asyncBindManager3.LJIJJ.add(serialPreloader);
                        }
                    }
                }
            }, asyncBindManager.LJI.LIZJ() + 50);
        }
        List<?> data = LJJIIZ().getData();
        if (data != null) {
            data.size();
        }
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [X.0Z1M] */
    public final void LJJIJLIJ(CachalotContext value) {
        Intrinsics.checkNotNullParameter(value, "value");
        RecyclerView.LayoutManager layoutManager = this.h;
        final C2295601EmZ c2295601EmZ = null;
        if (layoutManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLayoutManager");
            layoutManager = null;
        }
        if (layoutManager instanceof CachalotLayoutManager) {
            RecyclerView.LayoutManager layoutManager2 = this.h;
            if (layoutManager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLayoutManager");
                layoutManager2 = null;
            }
            layoutManager2.getClass();
            String str = value.LIZIZ;
            if (str != null) {
                C0UUK[] c0uukArr = AnonymousClass0142.LIZ;
                C0UUK[] c0uukArr2 = AnonymousClass0142.LIZ;
                if (c0uukArr2 != null) {
                    int length = c0uukArr2.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            break;
                        }
                        C0UUK c0uuk = c0uukArr2[i];
                        Boolean boolLIZIZ = c0uuk.LIZIZ();
                        if (boolLIZIZ != null) {
                            boolLIZIZ.booleanValue();
                            if (Intrinsics.areEqual(str, c0uuk.LIZ())) {
                                Boolean boolValueOf = Boolean.valueOf(boolLIZIZ.booleanValue());
                                if (boolValueOf != null) {
                                    layoutManager2.setItemPrefetchEnabled(boolValueOf.booleanValue());
                                }
                            }
                        }
                        i++;
                    }
                }
            }
        }
        this.k = value;
        this.f = new C0ZA1(value.LIZIZ);
        C0ZA2 c0za2 = new C0ZA2(value.LIZIZ);
        this.g = c0za2;
        C0ZF3 c0zf3 = (C0ZF3) this;
        C0Z73 c0z73 = new C0Z73(value.LJ, value, LJJIIZI(), c0zf3, LJJIIJZLJL(), c0za2);
        AsyncVhManager<FeedStructModel> asyncVhManager = c0z73.M;
        if (asyncVhManager != null) {
            c2295601EmZ = asyncVhManager.LJII;
        }
        new Object(c2295601EmZ) { // from class: X.0ZEx
            {
                new LinkedList();
            }
        };
        this.e = c0z73;
        LJJIIZ().LLLLLL(this);
        BaseAdapter<?> baseAdapterLJJIIZ = LJJIIZ();
        Intrinsics.checkNotNull(baseAdapterLJJIIZ, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.Adapter<androidx.recyclerview.widget.RecyclerView.ViewHolder>");
        LJJIIZI().setAdapter(new C1EKU(baseAdapterLJJIIZ));
        LJJIIZI().addOnScrollListener(new ASListenerS12S0100000_21(c0zf3, 15));
        CachalotContext cachalotContext = this.k;
        Intrinsics.checkNotNull(cachalotContext);
        C900610ZEq manager = this.u;
        Intrinsics.checkNotNullParameter(cachalotContext, "<this>");
        Intrinsics.checkNotNullParameter(manager, "manager");
        cachalotContext.LIZJ("KEY_SCROLL", manager);
        CachalotContext cachalotContext2 = this.k;
        Intrinsics.checkNotNull(cachalotContext2);
        cachalotContext2.LIZIZ(FragmentActivity.class, new ALambdaS852S0100000_21(this, 1129));
        ?? r5 = new C0Z1L() { // from class: X.0Z1M
            public final ArrayList<C0Z1J> LIZ = new ArrayList<>();

            @Override // X.C0Z1L
            public final void LIZ(C0Z1J c0z1j) {
                this.LIZ.remove(c0z1j);
            }

            @Override // X.C0Z1L
            public final void LIZJ(C0Z1J c0z1j) {
                this.LIZ.add(c0z1j);
            }

            @Override // X.C0Z1L
            public final void LIZIZ(Function1<? super C0Z1J, Unit> listenerCallback) {
                Intrinsics.checkNotNullParameter(listenerCallback, "listenerCallback");
                Iterator<C0Z1J> it = this.LIZ.iterator();
                while (it.hasNext()) {
                    listenerCallback.invoke(it.next());
                }
            }
        };
        CachalotContext cachalotContext3 = this.k;
        Intrinsics.checkNotNull(cachalotContext3);
        cachalotContext3.LIZIZ(C0Z1L.class, new ALambdaS852S0100000_21((C0Z1M) r5, 1130));
        C0Z7H c0z7h = value.LJFF;
        Intrinsics.checkNotNullParameter(c0z7h, "<set-?>");
        this.r = c0z7h;
        AppBarLayout appBarLayout = (AppBarLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.w33);
        appBarLayout.setElevation(0.0f);
        appBarLayout.setFadingEdgeLength(0);
        appBarLayout.setVerticalFadingEdgeEnabled(false);
        CachalotContext cachalotContext4 = this.k;
        Intrinsics.checkNotNull(cachalotContext4);
        Intrinsics.checkNotNull(appBarLayout);
        this.d = new C0ZEU(cachalotContext4, appBarLayout);
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x02a2 A[LOOP:4: B:107:0x029c->B:109:0x02a2, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0298 A[EDGE_INSN: B:144:0x0298->B:106:0x0298 BREAK  A[LOOP:2: B:92:0x022b->B:105:0x0295], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0230  */
    @Override // X.InterfaceC898280Z5r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void t(com.ss.ugc.android.cachalot.core.model.FeedModel r18) {
        /*
            Method dump skipped, instructions count: 897
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ugc.android.cachalot.common.container.core.GeneralFeedContainerCore.t(com.ss.ugc.android.cachalot.core.model.FeedModel):void");
    }

    @Override // X.InterfaceC898280Z5r
    public final void Y(float f, int i) {
        LJJIIZI().setFlingVelocityLimit(i);
        LJJIIZI().setFlingVelocityDiscount(f);
    }

    @Override // X.InterfaceC898280Z5r
    public final void scrollBy(int i, int i2) {
        FeedRecyclerView feedRecyclerViewLJJIIZI = LJJIIZI();
        if (feedRecyclerViewLJJIIZI != null) {
            feedRecyclerViewLJJIIZI.scrollBy(0, i2);
        }
    }

    @Override // X.C0Z63
    public final void LLJLL(int i, List<FeedStructModel> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (!(LJJIIZ() instanceof C0Z73)) {
            return;
        }
        BaseAdapter<?> baseAdapterLJJIIZ = LJJIIZ();
        Intrinsics.checkNotNull(baseAdapterLJJIIZ, "null cannot be cast to non-null type com.ss.ugc.android.cachalot.common.container.core.FeedAdapter");
        ((C0Z73) baseAdapterLJJIIZ).LLJLL(i, data);
    }

    @Override // X.InterfaceC898280Z5r
    public final void smoothScrollBy(int i, int i2) {
        RecyclerView.LayoutManager layoutManager;
        if (this.c != null && (layoutManager = this.h) != null && (layoutManager instanceof LinearLayoutManager)) {
            LJJIIZI().smoothScrollBy(0, i2);
        }
    }

    @Override // X.InterfaceC896970Z0q
    public final Runnable LJIJ(String renderType, String cardType) {
        C0Z7M c0z7m;
        Intrinsics.checkNotNullParameter(renderType, "renderType");
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        CachalotContext cachalotContext = this.k;
        Intrinsics.checkNotNull(cachalotContext);
        RecyclerView.RecycledViewPool recycledViewPool = LJJIIZI().getRecycledViewPool();
        Object objLJJIIZ = LJJIIZ();
        if (objLJJIIZ instanceof C0Z7M) {
            c0z7m = (C0Z7M) objLJJIIZ;
        } else {
            c0z7m = null;
        }
        return new C0Z7L(cachalotContext, renderType, cardType, recycledViewPool, c0z7m);
    }

    @Override // X.C0Z63
    public final void LLLI(List<FeedStructModel> data, List<FeedModelPatchOp> ops) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(ops, "ops");
        if ((LJJIIZ() instanceof C0Z73) && !ops.isEmpty()) {
            BaseAdapter<?> baseAdapterLJJIIZ = LJJIIZ();
            Intrinsics.checkNotNull(baseAdapterLJJIIZ, "null cannot be cast to non-null type com.ss.ugc.android.cachalot.common.container.core.FeedAdapter");
            ((C0Z73) baseAdapterLJJIIZ).LLLI(data, ops);
        }
    }

    @Override // X.InterfaceC898280Z5r
    public final FeedStructModel LLZLLLL(Function2<Object, ? super Long, Boolean> condition, long j) {
        List<FeedStructModel> flatList;
        Object data;
        Intrinsics.checkNotNullParameter(condition, "condition");
        FeedModel feedModel = this.s;
        if (feedModel != null && (flatList = feedModel.getFlatList()) != null) {
            int i = 0;
            for (Object obj : flatList) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                FeedStructModel feedStructModel = (FeedStructModel) obj;
                BusinessDataItem businessDataItem = feedStructModel.getBusinessDataItem();
                if (businessDataItem != null) {
                    data = businessDataItem.getData();
                } else {
                    data = null;
                }
                if (condition.invoke(data, Long.valueOf(j)).booleanValue()) {
                    return feedStructModel;
                }
                i = i2;
            }
        }
        return null;
    }

    @Override // X.InterfaceC898280Z5r
    public final void O(FeedStructModel node, C0ZFX c0zfx) {
        List<FeedStructModel> flatList;
        Intrinsics.checkNotNullParameter(node, "node");
        FeedModel feedModel = this.s;
        if (feedModel != null && (flatList = feedModel.getFlatList()) != null) {
            int i = 0;
            for (Object obj : flatList) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                if (Intrinsics.areEqual(obj, node)) {
                    this.z.setTargetPosition(i);
                    this.z.LIZ = c0zfx;
                    RecyclerView.LayoutManager layoutManager = this.h;
                    if (layoutManager == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mLayoutManager");
                        layoutManager = null;
                    }
                    layoutManager.startSmoothScroll(this.z);
                    return;
                }
                i = i2;
            }
        }
    }

    @Override // X.InterfaceC898280Z5r
    public final int c0(int i, int i2) {
        try {
            RecyclerView.LayoutManager layoutManager = this.h;
            RecyclerView.LayoutManager layoutManager2 = null;
            if (layoutManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLayoutManager");
                layoutManager = null;
            }
            if (!(layoutManager instanceof CachalotLayoutManager)) {
                return 0;
            }
            if (i == i2) {
                Iterator it = ((ArrayList) U(CachalotCard.class)).iterator();
                while (it.hasNext()) {
                    CachalotCard cachalotCard = (CachalotCard) it.next();
                    if (i == cachalotCard.getBindPosition()) {
                        RecyclerView.LayoutManager layoutManager3 = this.h;
                        if (layoutManager3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mLayoutManager");
                            layoutManager3 = null;
                        }
                        int decoratedBottom = layoutManager3.getDecoratedBottom(cachalotCard.getView());
                        RecyclerView.LayoutManager layoutManager4 = this.h;
                        if (layoutManager4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mLayoutManager");
                        } else {
                            layoutManager2 = layoutManager4;
                        }
                        return decoratedBottom - layoutManager2.getDecoratedTop(cachalotCard.getView());
                    }
                }
            }
            RecyclerView.LayoutManager layoutManager5 = this.h;
            if (layoutManager5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLayoutManager");
            } else {
                layoutManager2 = layoutManager5;
            }
            return ((CachalotLayoutManager) layoutManager2).getCardDistance(i, i2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.u.a.cac.com.con.co.gen9", "gcardis5", "java/lang/Exception", ProfileManager.VERSION);
            return 0;
        }
    }

    @Override // X.InterfaceC898280Z5r
    public final void m(FeedStructModel node, int i) {
        List<FeedStructModel> flatList;
        Intrinsics.checkNotNullParameter(node, "node");
        FeedModel feedModel = this.s;
        if (feedModel != null && (flatList = feedModel.getFlatList()) != null) {
            int i2 = 0;
            for (Object obj : flatList) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                if (Intrinsics.areEqual(obj, node)) {
                    RecyclerView.LayoutManager layoutManager = this.h;
                    RecyclerView.LayoutManager layoutManager2 = null;
                    if (layoutManager == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mLayoutManager");
                        layoutManager = null;
                    }
                    if (layoutManager instanceof LinearLayoutManager) {
                        RecyclerView.LayoutManager layoutManager3 = this.h;
                        if (layoutManager3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mLayoutManager");
                        } else {
                            layoutManager2 = layoutManager3;
                        }
                        Intrinsics.checkNotNull(layoutManager2, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                        ((LinearLayoutManager) layoutManager2).scrollToPositionWithOffset(i2, i);
                        return;
                    }
                    RecyclerView.LayoutManager layoutManager4 = this.h;
                    if (layoutManager4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mLayoutManager");
                        layoutManager4 = null;
                    }
                    if (!(layoutManager4 instanceof CachalotLayoutManager)) {
                        return;
                    }
                    RecyclerView.LayoutManager layoutManager5 = this.h;
                    if (layoutManager5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mLayoutManager");
                    } else {
                        layoutManager2 = layoutManager5;
                    }
                    Intrinsics.checkNotNull(layoutManager2, "null cannot be cast to non-null type com.ss.ugc.android.cachalot.common.container.core.CachalotLayoutManager");
                    ((LinearLayoutManager) layoutManager2).scrollToPositionWithOffset(i2, i);
                    return;
                }
                i2 = i3;
            }
        }
    }

    @Override // X.InterfaceC898280Z5r
    public final void v(FeedStructModel node, final int i) {
        List<FeedStructModel> flatList;
        Intrinsics.checkNotNullParameter(node, "node");
        final Context context = this.b.getContext();
        LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(context) { // from class: X.0OHf
            @Override // androidx.recyclerview.widget.LinearSmoothScroller, androidx.recyclerview.widget.RecyclerView.SmoothScroller
            public final void onTargetFound(View targetView, RecyclerView.State state, RecyclerView.SmoothScroller.Action action) {
                Intrinsics.checkNotNullParameter(targetView, "targetView");
                Intrinsics.checkNotNullParameter(state, "state");
                Intrinsics.checkNotNullParameter(action, "action");
                super.onTargetFound(targetView, state, action);
                int iCalculateDxToMakeVisible = calculateDxToMakeVisible(targetView, getHorizontalSnapPreference());
                int iCalculateDyToMakeVisible = calculateDyToMakeVisible(targetView, -1);
                int iCalculateTimeForDeceleration = calculateTimeForDeceleration((int) Math.sqrt((iCalculateDxToMakeVisible * iCalculateDxToMakeVisible) + (iCalculateDyToMakeVisible * iCalculateDyToMakeVisible)));
                if (iCalculateTimeForDeceleration > 0) {
                    action.update(-iCalculateDxToMakeVisible, (-iCalculateDyToMakeVisible) - i, iCalculateTimeForDeceleration, this.mDecelerateInterpolator);
                }
            }
        };
        FeedModel feedModel = this.s;
        if (feedModel != null && (flatList = feedModel.getFlatList()) != null) {
            int i2 = 0;
            for (Object obj : flatList) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                if (Intrinsics.areEqual(obj, node)) {
                    linearSmoothScroller.setTargetPosition(i2);
                    RecyclerView.LayoutManager layoutManager = this.h;
                    if (layoutManager == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mLayoutManager");
                        layoutManager = null;
                    }
                    layoutManager.startSmoothScroll(linearSmoothScroller);
                    return;
                }
                i2 = i3;
            }
        }
    }

    @Override // X.InterfaceC898280Z5r
    public final void LJJIJIIJI(FeedStructModel node, int i) {
        List<FeedStructModel> flatList;
        Object data;
        Object data2;
        Intrinsics.checkNotNullParameter(node, "node");
        FeedModel feedModel = this.s;
        if (feedModel != null && (flatList = feedModel.getFlatList()) != null) {
            int i2 = 0;
            for (Object obj : flatList) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                FeedStructModel feedStructModel = (FeedStructModel) obj;
                RecyclerView.LayoutManager layoutManager = null;
                if (!Intrinsics.areEqual(feedStructModel, node)) {
                    BusinessDataItem businessDataItem = feedStructModel.getBusinessDataItem();
                    if (businessDataItem != null && businessDataItem.getData() != null) {
                        BusinessDataItem businessDataItem2 = feedStructModel.getBusinessDataItem();
                        if (businessDataItem2 != null) {
                            data = businessDataItem2.getData();
                        } else {
                            data = null;
                        }
                        BusinessDataItem businessDataItem3 = node.getBusinessDataItem();
                        if (businessDataItem3 != null) {
                            data2 = businessDataItem3.getData();
                        } else {
                            data2 = null;
                        }
                        if (Intrinsics.areEqual(data, data2)) {
                        }
                    }
                    i2 = i3;
                }
                RecyclerView.LayoutManager layoutManager2 = this.h;
                if (layoutManager2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mLayoutManager");
                    layoutManager2 = null;
                }
                if (layoutManager2 instanceof LinearLayoutManager) {
                    RecyclerView.LayoutManager layoutManager3 = this.h;
                    if (layoutManager3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mLayoutManager");
                    } else {
                        layoutManager = layoutManager3;
                    }
                    Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                    ((LinearLayoutManager) layoutManager).scrollToPositionWithOffset(i2, i);
                    return;
                }
                RecyclerView.LayoutManager layoutManager4 = this.h;
                if (layoutManager4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mLayoutManager");
                    layoutManager4 = null;
                }
                if (layoutManager4 instanceof CachalotLayoutManager) {
                    RecyclerView.LayoutManager layoutManager5 = this.h;
                    if (layoutManager5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mLayoutManager");
                    } else {
                        layoutManager = layoutManager5;
                    }
                    Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type com.ss.ugc.android.cachalot.common.container.core.CachalotLayoutManager");
                    ((LinearLayoutManager) layoutManager).scrollToPositionWithOffset(i2, i);
                    return;
                }
                RecyclerView.LayoutManager layoutManager6 = this.h;
                if (layoutManager6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mLayoutManager");
                    layoutManager6 = null;
                }
                if (!(layoutManager6 instanceof StaggeredGridLayoutManager)) {
                    return;
                }
                RecyclerView.LayoutManager layoutManager7 = this.h;
                if (layoutManager7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mLayoutManager");
                } else {
                    layoutManager = layoutManager7;
                }
                Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager");
                ((StaggeredGridLayoutManager) layoutManager).scrollToPositionWithOffset(i2, i);
                return;
            }
        }
    }

    @Override // X.InterfaceC898280Z5r
    public final void LJJJJ(FeedStructModel node, C0ZF9 c0zf9) {
        List<FeedStructModel> flatList;
        Integer numValueOf;
        CachalotLayoutManager cachalotLayoutManager;
        Intrinsics.checkNotNullParameter(node, "node");
        final Context context = this.b.getContext();
        LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(context) { // from class: X.0ZEp
            @Override // androidx.recyclerview.widget.LinearSmoothScroller
            public final int getVerticalSnapPreference() {
                return -1;
            }

            @Override // androidx.recyclerview.widget.LinearSmoothScroller
            public final float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
                Intrinsics.checkNotNullParameter(displayMetrics, "displayMetrics");
                return 38.0f / displayMetrics.densityDpi;
            }
        };
        FeedModel feedModel = this.s;
        if (feedModel != null && (flatList = feedModel.getFlatList()) != null) {
            int i = 0;
            for (Object obj : flatList) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                if (Intrinsics.areEqual(obj, node)) {
                    RecyclerView.LayoutManager layoutManager = this.h;
                    if (layoutManager == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mLayoutManager");
                        layoutManager = null;
                    }
                    if ((layoutManager instanceof CachalotLayoutManager) && (cachalotLayoutManager = (CachalotLayoutManager) layoutManager) != null) {
                        cachalotLayoutManager.LJIJJ();
                    }
                    linearSmoothScroller.setTargetPosition(i);
                    RecyclerView.LayoutManager layoutManager2 = this.h;
                    if (layoutManager2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mLayoutManager");
                        layoutManager2 = null;
                    }
                    layoutManager2.startSmoothScroll(linearSmoothScroller);
                    if (c0zf9 != null) {
                        c0zf9.onStart();
                    }
                    View viewFindViewByPosition = linearSmoothScroller.findViewByPosition(i);
                    if (viewFindViewByPosition != null && (numValueOf = Integer.valueOf(viewFindViewByPosition.getTop())) != null && numValueOf.intValue() == 0) {
                        if (c0zf9 != null) {
                            c0zf9.onStop();
                        }
                        LJJIFFI();
                        return;
                    } else {
                        this.p = true;
                        LJJIIZI().addOnScrollListener(new ASListenerS6S0200000_21(this, c0zf9, 3));
                        return;
                    }
                }
                i = i2;
            }
        }
    }

    @Override // X.InterfaceC898280Z5r
    public final void LLZLI(FeedStructModel node, int i) {
        List<FeedStructModel> flatList;
        CachalotLayoutManager cachalotLayoutManager;
        Intrinsics.checkNotNullParameter(node, "node");
        FeedModel feedModel = this.s;
        if (feedModel != null && (flatList = feedModel.getFlatList()) != null) {
            int i2 = 0;
            for (Object obj : flatList) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                if (Intrinsics.areEqual(obj, node)) {
                    RecyclerView.LayoutManager layoutManager = this.h;
                    RecyclerView.LayoutManager layoutManager2 = null;
                    if (layoutManager == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mLayoutManager");
                        layoutManager = null;
                    }
                    if ((layoutManager instanceof CachalotLayoutManager) && (cachalotLayoutManager = (CachalotLayoutManager) layoutManager) != null) {
                        cachalotLayoutManager.LJIJJ();
                    }
                    RecyclerView.LayoutManager layoutManager3 = this.h;
                    if (layoutManager3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mLayoutManager");
                        layoutManager3 = null;
                    }
                    if (layoutManager3 instanceof LinearLayoutManager) {
                        RecyclerView.LayoutManager layoutManager4 = this.h;
                        if (layoutManager4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mLayoutManager");
                        } else {
                            layoutManager2 = layoutManager4;
                        }
                        Intrinsics.checkNotNull(layoutManager2, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                        ((LinearLayoutManager) layoutManager2).scrollToPositionWithOffset(i2, i);
                        return;
                    }
                    RecyclerView.LayoutManager layoutManager5 = this.h;
                    if (layoutManager5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mLayoutManager");
                        layoutManager5 = null;
                    }
                    if (layoutManager5 instanceof CachalotLayoutManager) {
                        RecyclerView.LayoutManager layoutManager6 = this.h;
                        if (layoutManager6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mLayoutManager");
                        } else {
                            layoutManager2 = layoutManager6;
                        }
                        Intrinsics.checkNotNull(layoutManager2, "null cannot be cast to non-null type com.ss.ugc.android.cachalot.common.container.core.CachalotLayoutManager");
                        ((LinearLayoutManager) layoutManager2).scrollToPositionWithOffset(i2, i);
                        return;
                    }
                    RecyclerView.LayoutManager layoutManager7 = this.h;
                    if (layoutManager7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mLayoutManager");
                        layoutManager7 = null;
                    }
                    if (!(layoutManager7 instanceof StaggeredGridLayoutManager)) {
                        return;
                    }
                    RecyclerView.LayoutManager layoutManager8 = this.h;
                    if (layoutManager8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mLayoutManager");
                    } else {
                        layoutManager2 = layoutManager8;
                    }
                    Intrinsics.checkNotNull(layoutManager2, "null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager");
                    ((StaggeredGridLayoutManager) layoutManager2).scrollToPositionWithOffset(i2, i);
                    return;
                }
                i2 = i3;
            }
        }
    }

    public final boolean LJJI(String str, String containerId, List list) {
        Iterator it = list.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (((FeedStructModel) it.next()).getError() != null) {
                C0ZEL c0zel = new C0ZEL(str);
                Intrinsics.checkNotNullParameter(containerId, "containerId");
                c0zel.LJIIIIZZ = containerId;
                Intrinsics.checkNotNull(c0zel, "null cannot be cast to non-null type T of com.ss.ugc.android.cachalot.common.monitor.event.common.CommonMonitorEvent");
                c0zel.LJIIZILJ = "container";
                c0zel.LJIILLIIL = "cachalot_container_parse_duration";
                C0ZEW.LIZIZ(c0zel, this.k);
                c0zel.LIZLLL();
                z = true;
            }
        }
        return z;
    }

    public GeneralFeedContainerCore(Context mContext, C0ZFW c0zfw, Integer num) {
        int iIntValue;
        final View viewInflate;
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.a = mContext;
        this.i = new InterfaceC898450Z6i() { // from class: X.0ZF1
            @Override // X.InterfaceC898450Z6i
            public final LayoutHelper get(int i) {
                return new LinearLayoutHelper();
            }
        };
        this.f14124m = true;
        this.o = true;
        this.q = new ArrayList();
        this.u = new C900610ZEq();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(mContext);
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = R.layout.__res_0x7f0d1f7f;
        }
        if (c0zfw == null || (viewInflate = c0zfw.LIZ(mContext, iIntValue)) == null) {
            viewInflate = layoutInflaterFrom.inflate(iIntValue, (ViewGroup) null);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        }
        this.b = viewInflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.cj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        FeedRecyclerView feedRecyclerView = (FeedRecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(feedRecyclerView, "<set-?>");
        this.c = feedRecyclerView;
        this.h = LJJIJIL(mContext);
        FeedRecyclerView feedRecyclerViewLJJIIZI = LJJIIZI();
        RecyclerView.LayoutManager layoutManager = this.h;
        if (layoutManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLayoutManager");
            layoutManager = null;
        }
        feedRecyclerViewLJJIIZI.setLayoutManager(layoutManager);
        LJJIIZI().setOverScrollMode(2);
        RecyclerView.ItemAnimator itemAnimator = LJJIIZI().getItemAnimator();
        Intrinsics.checkNotNull(itemAnimator);
        itemAnimator.setChangeDuration(0L);
        LJJIIZI().setRecycledViewPool(new C888840Yn9());
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.vua);
        ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null ? viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams() : null;
        if (layoutParams instanceof CoordinatorLayout.LayoutParams) {
            ((CoordinatorLayout.LayoutParams) layoutParams).setBehavior(new AppBarLayout.ScrollingViewBehavior());
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setEnabled(false);
        }
        this.v = new AtomicBoolean(true);
        this.w = new ALambdaS905S0100000_21(this, 266);
        this.x = new ALambdaS905S0100000_21(this, 265);
        this.y = new ALambdaS905S0100000_21(this, 264);
        this.z = new C900660ZEv(mContext);
        new LinkedHashMap();
        this.A = new LinkedHashMap();
        new Object(viewInflate) { // from class: X.0ZEe
            {
                Intrinsics.checkNotNullParameter(viewInflate, "view");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.vua);
                ((DoubleBallSwipeRefreshLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3).setDoNotCatchException(true);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "apply(...)");
                Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.vt__res_0x7f0a8efe), "findViewById(...)");
            }
        };
    }

    @Override // X.InterfaceC898280Z5r
    public final void F(Integer num, Integer num2, Integer num3, Integer num4) {
        int paddingLeft;
        int paddingTop;
        int paddingRight;
        int paddingBottom;
        FeedRecyclerView feedRecyclerViewLJJIIZI = LJJIIZI();
        if (num != null) {
            paddingLeft = num.intValue();
        } else {
            paddingLeft = LJJIIZI().getPaddingLeft();
        }
        if (num2 != null) {
            paddingTop = num2.intValue();
        } else {
            paddingTop = LJJIIZI().getPaddingTop();
        }
        if (num3 != null) {
            paddingRight = num3.intValue();
        } else {
            paddingRight = LJJIIZI().getPaddingRight();
        }
        if (num4 != null) {
            paddingBottom = num4.intValue();
        } else {
            paddingBottom = LJJIIZI().getPaddingBottom();
        }
        feedRecyclerViewLJJIIZI.setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
    }
}
