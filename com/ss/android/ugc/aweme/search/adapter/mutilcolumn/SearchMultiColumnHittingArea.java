package com.ss.android.ugc.aweme.search.adapter.mutilcolumn;

import X.C0Y3J;
import X.C0YN2;
import X.C671610QFw;
import X.C870870XzG;
import X.C881600YbT;
import X.C881630YbW;
import X.C883290YeC;
import X.InterfaceC883500YeX;
import android.content.Context;
import android.graphics.Rect;
import android.os.Message;
import android.view.View;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.discover.absettings.MemoryLeakLegacyRepairExperiment;
import com.ss.android.ugc.aweme.discover.commodity.helper.SearchCommodityAutoPlayConfig;
import com.ss.android.ugc.aweme.discover.helper.MusicPlayHelper;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.components.absettings.MixAutoPlayExperiment;
import com.ss.android.ugc.aweme.search.components.dynamic.SearchMediaCenter;
import com.ss.android.ugc.aweme.search.components.media.SearchHittingArea;
import com.ss.android.ugc.aweme.search.components.media.SearchPlayer;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.lang.ref.WeakReference;
import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes15.dex */
public final class SearchMultiColumnHittingArea extends SearchHittingArea implements Comparator<ScrollStateObserver>, WeakHandler.IHandler, InterfaceC883500YeX, ByteXGenericLifecycleObserver {
    public final RecyclerView j;
    public final a0 k;
    public final TreeSet<ScrollStateObserver> l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f11992m;
    public final SearchCommodityAutoPlayConfig n;
    public final boolean o;
    public int p;
    public int q;
    public WeakReference<ScrollStateObserver> r;
    public final int s;

    /* renamed from: t, reason: collision with root package name */
    public final HashSet<Integer> f11993t;
    public Integer u;
    public final Set<Integer> v;
    public MusicPlayHelper w;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_CREATE) {
            onActivityCreate();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onActivityDestroy();
        }
    }

    @Override // X.InterfaceC883500YeX
    public final HashSet<Integer> LJII() {
        return this.f11993t;
    }

    @Override // com.ss.android.ugc.aweme.search.components.media.SearchHittingArea
    public final a0 LJIJ() {
        return this.k;
    }

    @Override // com.ss.android.ugc.aweme.search.components.media.SearchHittingArea
    public final View LJIJJ() {
        return this.j;
    }

    @Override // X.InterfaceC883500YeX
    public final Integer LIZIZ() {
        if (!this.o) {
            return null;
        }
        return this.u;
    }

    public final WeakHandler LJJIFFI() {
        return (WeakHandler) this.f11992m.getValue();
    }

    @Override // X.InterfaceC883500YeX
    public final void onDestroy() {
        if (!MemoryLeakLegacyRepairExperiment.LIZ()) {
            EventBusWrapper.unregister(this);
        }
    }

    @Override // X.InterfaceC883500YeX
    public final void LJ() {
        if (QmiHandler.hasMessages2(LJJIFFI(), 999)) {
            QmiHandler.removeMessages2(LJJIFFI(), 999);
        }
        MusicPlayHelper musicPlayHelperLJJII = LJJII();
        if (musicPlayHelperLJJII != null) {
            musicPlayHelperLJJII.jl1();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public final void onActivityCreate() {
        FragmentActivity fragmentActivity;
        if (MemoryLeakLegacyRepairExperiment.LIZ()) {
            Context context = this.j.getContext();
            if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
                C870870XzG.LIZ(fragmentActivity, this);
            }
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onActivityDestroy() {
        FragmentActivity fragmentActivity;
        if (MemoryLeakLegacyRepairExperiment.LIZ()) {
            Context context = this.j.getContext();
            if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
                C870870XzG.LIZIZ(fragmentActivity, this);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.search.components.media.SearchHittingArea
    public final void LJIILLIIL() {
        int i;
        int iComputeVerticalScrollOffset = this.j.computeVerticalScrollOffset();
        int i2 = this.q;
        if (i2 < iComputeVerticalScrollOffset) {
            i = 0;
        } else if (i2 == iComputeVerticalScrollOffset) {
            i = 2;
        } else {
            i = 1;
        }
        this.p = i;
        this.q = iComputeVerticalScrollOffset;
        if (i == 2 && !this.g) {
            return;
        }
        this.g = true;
        this.j.getGlobalVisibleRect(this.f);
        Rect rect = this.e;
        Rect rect2 = this.f;
        rect.left = rect2.left;
        int i3 = rect2.top;
        int i4 = C881600YbT.LIZ;
        rect.top = i3 + i4;
        rect.right = rect2.right;
        rect.bottom = rect2.bottom - i4;
    }

    public final MusicPlayHelper LJJII() {
        if (this.w == null && (this.j.getContext() instanceof FragmentActivity)) {
            Context context = this.j.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            MusicPlayHelper musicPlayHelper = (MusicPlayHelper) ViewModelProviders.of((FragmentActivity) context).get(MusicPlayHelper.class);
            this.w = musicPlayHelper;
            return musicPlayHelper;
        }
        return this.w;
    }

    public final void LJJIIJZLJL() {
        if (!QmiHandler.hasMessages2(LJJIFFI(), 999) && this.o) {
            QmiHandler.removeMessages2(LJJIFFI(), 999);
            Message messageObtain = Message.obtain();
            messageObtain.what = 999;
            if (this.n.getAutoPlaySession() > 0) {
                LJJIFFI().sendMessageDelayed(messageObtain, this.n.getAutoPlaySession());
            }
        }
    }

    @Override // X.InterfaceC883500YeX
    public final void LJI(int i) {
        this.f11993t.add(Integer.valueOf(i));
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (msg.what == 999) {
            LJJIIJ(null);
        }
    }

    @Subscribe
    public final void onStopAutoPlayEvent(C881630YbW event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LJ();
    }

    @Subscribe
    public final void onAutoPlayFinishEvent(C0Y3J event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!CollectionsKt___CollectionsKt.contains(this.f11993t, this.u) && !CollectionsKt___CollectionsKt.contains(this.f11993t, event.LIZ) && this.o) {
            LJ();
            LJJIIJ(null);
        }
    }

    public final void LJJIIZI(WeakReference<ScrollStateObserver> weakReference) {
        ScrollStateObserver scrollStateObserver;
        View view;
        int iLIZJ;
        SearchPlayer searchPlayer;
        if (weakReference != null && (scrollStateObserver = weakReference.get()) != null) {
            boolean z = true;
            if (this.n.isSearchResultMuted() != 1) {
                z = false;
            }
            int iIdentityHashCode = System.identityHashCode(scrollStateObserver);
            if (!this.v.contains(Integer.valueOf(iIdentityHashCode))) {
                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = this.j.findViewHolderForAdapterPosition(scrollStateObserver.LJIIJJI());
                if (viewHolderFindViewHolderForAdapterPosition != null && (view = viewHolderFindViewHolderForAdapterPosition.itemView) != null && (iLIZJ = C883290YeC.LIZJ(view)) != -2 && iLIZJ != -1 && (searchPlayer = (SearchPlayer) C0YN2.LIZIZ(view, SearchPlayer.class)) != null) {
                    searchPlayer.muteInCurrentPage(z);
                }
                this.v.add(Integer.valueOf(iIdentityHashCode));
            }
        }
        this.r = weakReference;
    }

    public final void LJJI(Set<? extends ScrollStateObserver> set) {
        ScrollStateObserver scrollStateObserver;
        ScrollStateObserver scrollStateObserver2;
        int iIntValue;
        boolean zIsEmpty = this.l.isEmpty();
        for (ScrollStateObserver scrollStateObserver3 : set) {
            if (!this.l.contains(scrollStateObserver3)) {
                WeakReference<ScrollStateObserver> weakReference = this.r;
                if (weakReference != null) {
                    scrollStateObserver2 = weakReference.get();
                } else {
                    scrollStateObserver2 = null;
                }
                if (!Intrinsics.areEqual(scrollStateObserver2, scrollStateObserver3)) {
                    if (this.p == 0) {
                        int iLJIIJJI = scrollStateObserver3.LJIIJJI();
                        Integer num = this.u;
                        if (num != null) {
                            iIntValue = num.intValue();
                        } else {
                            iIntValue = -1;
                        }
                        if (iLJIIJJI > iIntValue || zIsEmpty) {
                        }
                    }
                    if (!LJJIII(this, this.e, scrollStateObserver3.getLocation(), scrollStateObserver3, false, false, 24)) {
                        this.l.add(scrollStateObserver3);
                    }
                }
            }
        }
        WeakReference<ScrollStateObserver> weakReference2 = this.r;
        if (weakReference2 != null && (scrollStateObserver = weakReference2.get()) != null) {
            int iLJIIJJI2 = scrollStateObserver.LJIIJJI();
            if ((!this.l.isEmpty()) && this.l.first().LJIIJJI() < iLJIIJJI2) {
                this.l.add(scrollStateObserver);
            }
        }
    }

    public final void LJJIIJ(Integer num) {
        ScrollStateObserver scrollStateObserver;
        Integer numValueOf;
        WeakReference<ScrollStateObserver> weakReference = this.r;
        if (weakReference != null) {
            scrollStateObserver = weakReference.get();
        } else {
            scrollStateObserver = null;
        }
        if (num != null) {
            if (scrollStateObserver != null) {
                numValueOf = Integer.valueOf(scrollStateObserver.LJIIJJI());
            } else {
                numValueOf = null;
            }
            if (Intrinsics.areEqual(numValueOf, num)) {
                if (this.f11993t.contains(Integer.valueOf(scrollStateObserver.LJIIJJI()))) {
                    LJ();
                } else {
                    LJJIIJZLJL();
                }
                LJIL(0, scrollStateObserver);
                scrollStateObserver.LJIJJLI(0);
                return;
            }
        }
        while (!this.l.isEmpty()) {
            ScrollStateObserver scrollStateObserverPollFirst = this.l.pollFirst();
            if (scrollStateObserverPollFirst != null) {
                if (LJJIII(this, this.e, scrollStateObserverPollFirst.getLocation(), scrollStateObserverPollFirst, false, false, 24) || num != null) {
                    int iLJIIJJI = scrollStateObserverPollFirst.LJIIJJI();
                    if (num == null || num.intValue() != iLJIIJJI) {
                        if (LJIL(32, scrollStateObserverPollFirst)) {
                            scrollStateObserverPollFirst.LJIJ();
                        }
                    }
                }
                if (this.f11993t.contains(Integer.valueOf(scrollStateObserverPollFirst.LJIIJJI()))) {
                    LJ();
                } else {
                    LJJIIJZLJL();
                }
                LJJIIZ(scrollStateObserverPollFirst, true, true);
                return;
            }
        }
        LJJIIZI(null);
        this.u = null;
        LJ();
        SearchMediaCenter.LIZ.LJIIJJI();
        QmiHandler.removeMessages2(LJJIFFI(), 16);
    }

    /* JADX WARN: Code restructure failed: missing block: B:71:0x0170, code lost:
    
        if (r3.jl1() == true) goto L72;
     */
    @Override // com.ss.android.ugc.aweme.search.components.media.SearchHittingArea, com.ss.android.ugc.aweme.flowfeed.utils.IHittingArea
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver LJIILJJIL(java.util.Set<? extends com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver> r21) {
        /*
            Method dump skipped, instructions count: 663
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.adapter.mutilcolumn.SearchMultiColumnHittingArea.LJIILJJIL(java.util.Set):com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver");
    }

    @Override // java.util.Comparator
    public final int compare(ScrollStateObserver scrollStateObserver, ScrollStateObserver scrollStateObserver2) {
        int i;
        int i2;
        int i3;
        ScrollStateObserver o1 = scrollStateObserver;
        ScrollStateObserver o2 = scrollStateObserver2;
        Intrinsics.checkNotNullParameter(o1, "o1");
        Intrinsics.checkNotNullParameter(o2, "o2");
        if (o1.getLocation().top == o2.getLocation().top) {
            i = o1.getLocation().left;
            i2 = o2.getLocation().left;
        } else if (o1.getLocation().bottom < o2.getLocation().top && o1.getLocation().top > o2.getLocation().bottom) {
            if (o1.getLocation().left < this.s / 2) {
                i3 = C881600YbT.LIZIZ;
            } else {
                i3 = -C881600YbT.LIZIZ;
            }
            i = o1.getLocation().top - i3;
            i2 = o2.getLocation().top;
        } else {
            i = o1.getLocation().top;
            i2 = o2.getLocation().top;
        }
        return i - i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchMultiColumnHittingArea(RecyclerView view, a0 manager) {
        ComponentActivity componentActivity;
        Lifecycle lifecycle;
        super(view, manager);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.j = view;
        this.k = manager;
        this.l = new TreeSet<>(this);
        this.f11992m = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 819));
        SearchCommodityAutoPlayConfig searchCommodityAutoPlayConfigLIZIZ = C881600YbT.LIZJ.LIZIZ();
        this.n = searchCommodityAutoPlayConfigLIZIZ == null ? new SearchCommodityAutoPlayConfig(0.0f, 0.0f, 1.0f, 0.7f, 5000L, 10.0f, 5000L, 5000L, CollectionsKt__CollectionsJVMKt.listOf("toutiao_article"), 0.5f, 1, CollectionsKt__CollectionsKt.emptyList(), null) : searchCommodityAutoPlayConfigLIZIZ;
        this.o = MixAutoPlayExperiment.LIZIZ;
        this.p = 3;
        this.q = -1;
        this.s = C671610QFw.LIZ();
        this.f11993t = new HashSet<>();
        new HashSet();
        this.v = new LinkedHashSet();
        if (!MemoryLeakLegacyRepairExperiment.LIZ()) {
            EventBusWrapper.register(this);
        }
        Context context = view.getContext();
        if ((context instanceof FragmentActivity) && (componentActivity = (ComponentActivity) context) != null && (lifecycle = componentActivity.getLifecycle()) != null) {
            lifecycle.addObserver(this);
        }
    }

    public final void LJJIIZ(ScrollStateObserver scrollStateObserver, boolean z, boolean z2) {
        ScrollStateObserver scrollStateObserver2;
        if (scrollStateObserver == null) {
            return;
        }
        if (z) {
            SearchMediaCenter.LIZ.LJIIJJI();
        }
        WeakReference<ScrollStateObserver> weakReference = this.r;
        ScrollStateObserver scrollStateObserver3 = null;
        if (weakReference != null) {
            scrollStateObserver2 = weakReference.get();
        } else {
            scrollStateObserver2 = null;
        }
        if (Intrinsics.areEqual(scrollStateObserver2, scrollStateObserver)) {
            return;
        }
        WeakReference<ScrollStateObserver> weakReference2 = this.r;
        if (weakReference2 != null) {
            scrollStateObserver3 = weakReference2.get();
        }
        if (!Intrinsics.areEqual(scrollStateObserver3, scrollStateObserver)) {
            if (LJIL(32, scrollStateObserver3) && scrollStateObserver3 != null) {
                scrollStateObserver3.LJIJ();
            }
            LJJIIZI(new WeakReference<>(scrollStateObserver));
            this.u = Integer.valueOf(scrollStateObserver.LJIIJJI());
            if (scrollStateObserver.getLocation().height() == 0) {
                this.e.height();
            }
        }
        if (z2) {
            scrollStateObserver.LJIJJLI(0);
        }
    }

    public static boolean LJJIII(SearchMultiColumnHittingArea searchMultiColumnHittingArea, Rect playRect, Rect rect, ScrollStateObserver scrollStateObserver, boolean z, boolean z2, int i) {
        float rollInAreaPercent;
        if ((i & 8) != 0) {
            z = false;
        }
        if ((i & 16) != 0) {
            z2 = false;
        }
        searchMultiColumnHittingArea.getClass();
        Intrinsics.checkNotNullParameter(playRect, "playRect");
        if (rect != null) {
            int i2 = rect.top;
            int i3 = rect.bottom;
            float f = i3 - i2;
            if (z2) {
                rollInAreaPercent = 0.5f;
            } else if (z) {
                rollInAreaPercent = searchMultiColumnHittingArea.n.getRollOutAreaPercent();
                if (scrollStateObserver != null && searchMultiColumnHittingArea.f11993t.contains(Integer.valueOf(scrollStateObserver.LJIIJJI()))) {
                    rollInAreaPercent = searchMultiColumnHittingArea.n.getSingleCoumnCardActiveRatio();
                }
            } else {
                rollInAreaPercent = searchMultiColumnHittingArea.n.getRollInAreaPercent();
                if (scrollStateObserver != null && searchMultiColumnHittingArea.f11993t.contains(Integer.valueOf(scrollStateObserver.LJIIJJI()))) {
                    rollInAreaPercent = searchMultiColumnHittingArea.n.getSingleCoumnCardActiveRatio();
                }
            }
            float f2 = f * rollInAreaPercent;
            if (i2 < playRect.top) {
                if (f2 <= i3 - r0) {
                    return false;
                }
            } else {
                if (playRect.bottom >= i3 || f2 <= r0 - i2) {
                    return false;
                }
            }
        }
        return true;
    }
}
