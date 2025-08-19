package com.ss.android.ugc.aweme.o.focusplay;

import X.C02RI;
import X.C0WIC;
import X.C0WID;
import X.C1B91;
import X.C1B93;
import X.C1B94;
import X.C1B95;
import X.C1B97;
import X.C1B98;
import X.C1B99;
import X.C1B9A;
import X.C20133213jL;
import X.C2204221B8n;
import X.C2204281B8t;
import X.C2204291B8u;
import X.C2204481B9n;
import X.C2204501B9p;
import X.C848670XAw;
import X.C949203gd;
import X.InterfaceC1002100c4j;
import X.InterfaceC2204491B9o;
import X.InterfaceC2204511B9q;
import Y.ASListenerS32S0100000_46;
import android.graphics.Rect;
import android.os.SystemClock;
import android.util.Range;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.focusplay.OScrollStateHelper;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes42.dex */
public final class OScrollStateHelper implements RecyclerView.OnChildAttachStateChangeListener {
    public final int A;
    public final ASListenerS32S0100000_46 B;
    public final List<C2204291B8u> C;
    public final List<C2204221B8n> D;
    public final C949203gd<C2204291B8u> E;
    public final C949203gd<C2204221B8n> F;
    public final C1B94 a;
    public final LifecycleOwner b;
    public final C20133213jL c;
    public RecyclerView d;
    public C1B99 e;
    public final Lazy f;
    public int g;
    public ScrollDirection h;
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f11461m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public final C1B9A r;
    public final C02RI s;

    /* renamed from: t, reason: collision with root package name */
    public final List<RecyclerView.OnScrollListener> f11462t;
    public final List<InterfaceC1002100c4j> u;
    public int v;
    public final C1B95 w;
    public final C2204281B8t x;
    public int y;
    public final int z;

    /* JADX WARN: Multi-variable type inference failed */
    public OScrollStateHelper() {
        this(null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 7);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ScrollDirection {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ScrollDirection[] $VALUES;
        public static final ScrollDirection BOTTOM;
        public static final C1B98 Companion;
        public static final ScrollDirection LEFT;
        public static final ScrollDirection NONE;
        public static final ScrollDirection RIGHT;
        public static final ScrollDirection TOP;

        public static EnumEntries<ScrollDirection> getEntries() {
            return $ENTRIES;
        }

        public static ScrollDirection[] values() {
            return (ScrollDirection[]) $VALUES.clone();
        }

        public final boolean isPositive() {
            if (this != RIGHT && this != BOTTOM) {
                return false;
            }
            return true;
        }

        /* JADX WARN: Type inference failed for: r0v8, types: [X.1B98] */
        static {
            ScrollDirection scrollDirection = new ScrollDirection("NONE", 0);
            NONE = scrollDirection;
            ScrollDirection scrollDirection2 = new ScrollDirection("LEFT", 1);
            LEFT = scrollDirection2;
            ScrollDirection scrollDirection3 = new ScrollDirection("TOP", 2);
            TOP = scrollDirection3;
            ScrollDirection scrollDirection4 = new ScrollDirection("RIGHT", 3);
            RIGHT = scrollDirection4;
            ScrollDirection scrollDirection5 = new ScrollDirection("BOTTOM", 4);
            BOTTOM = scrollDirection5;
            ScrollDirection[] scrollDirectionArr = {scrollDirection, scrollDirection2, scrollDirection3, scrollDirection4, scrollDirection5};
            $VALUES = scrollDirectionArr;
            $ENTRIES = EnumEntriesKt.enumEntries(scrollDirectionArr);
            Companion = new Object() { // from class: X.1B98
            };
        }

        public static ScrollDirection valueOf(String str) {
            return (ScrollDirection) Enum.valueOf(ScrollDirection.class, str);
        }

        public ScrollDirection(String str, int i) {
        }
    }

    public final void LJIILIIL() {
        Iterator it = ((ArrayList) this.C).iterator();
        while (it.hasNext()) {
            if (LJIIJ(((C2204291B8u) it.next()).a) != null) {
                it.remove();
            }
        }
        Iterator it2 = ((ArrayList) this.D).iterator();
        while (it2.hasNext()) {
            if (LJIIIZ(((C2204221B8n) it2.next()).a) != null) {
                it2.remove();
            }
        }
        this.s.clear();
        this.b.getLifecycle().removeObserver(this.x);
        RecyclerView recyclerView = this.d;
        if (recyclerView != null) {
            recyclerView.removeOnChildAttachStateChangeListener(this);
            RecyclerView recyclerView2 = null;
            try {
                RecyclerView recyclerView3 = this.d;
                if (recyclerView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
                    recyclerView3 = null;
                }
                recyclerView3.removeOnScrollListener(this.B);
            } catch (IllegalStateException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.foc.osc", "rel", "java/lang/IllegalStateException", ProfileManager.VERSION);
            }
            try {
                RecyclerView recyclerView4 = this.d;
                if (recyclerView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
                } else {
                    recyclerView2 = recyclerView4;
                }
                RecyclerView.Adapter adapter = recyclerView2.getAdapter();
                if (adapter != null) {
                    adapter.unregisterAdapterDataObserver(this.w);
                }
            } catch (IllegalStateException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.o.foc.osc", "rel", "java/lang/IllegalStateException", ProfileManager.VERSION);
            }
        }
        ((ArrayList) this.f11462t).clear();
        ((CopyOnWriteArrayList) this.u).clear();
    }

    public final void LIZ(InterfaceC1002100c4j listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((CopyOnWriteArrayList) this.u).add(listener);
    }

    public final void LIZIZ(RecyclerView.OnScrollListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.f11462t).add(listener);
    }

    public final void LIZLLL(final CardContextState.TriggerReason triggerReason) {
        Intrinsics.checkNotNullParameter(triggerReason, "triggerReason");
        final IllegalStateException illegalStateException = new IllegalStateException("recyclerView没有attach");
        ThreadUtils.LIZJ(200L, new Runnable() { // from class: X.1B9B
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                RecyclerView recyclerView = this.a.d;
                if (recyclerView == null) {
                    CrashlyticsWrapper.catchException(illegalStateException);
                    return;
                }
                RecyclerView.ItemAnimator itemAnimator = recyclerView.getItemAnimator();
                if (itemAnimator != null) {
                    final OScrollStateHelper oScrollStateHelper = this.a;
                    final CardContextState.TriggerReason triggerReason2 = triggerReason;
                    itemAnimator.isRunning(new InterfaceC1362310lRi() { // from class: X.1B9C
                        @Override // X.InterfaceC1362310lRi
                        public final void LIZ() {
                            oScrollStateHelper.LJ(triggerReason2);
                        }
                    });
                    return;
                }
                this.a.LJ(triggerReason);
            }
        });
    }

    public final void LJIIJJI(OIDisplayListener displayListener) {
        Intrinsics.checkNotNullParameter(displayListener, "displayListener");
        ((ArrayList) this.D).add(new C2204221B8n(displayListener));
    }

    public final void LJIIL(C1B93 focusListener) {
        Intrinsics.checkNotNullParameter(focusListener, "focusListener");
        ((ArrayList) this.C).add(new C2204291B8u(focusListener, this.s));
    }

    public final void LJIILJJIL(OIDisplayListener displayListener) {
        Intrinsics.checkNotNullParameter(displayListener, "displayListener");
        C2204221B8n c2204221B8nLJIIIZ = LJIIIZ(displayListener);
        if (c2204221B8nLJIIIZ != null) {
            TypeIntrinsics.asMutableCollection(this.D).remove(c2204221B8nLJIIIZ);
        }
    }

    public final void LJIILL(C1B93 focusListener) {
        Intrinsics.checkNotNullParameter(focusListener, "focusListener");
        C2204291B8u c2204291B8uLJIIJ = LJIIJ(focusListener);
        if (c2204291B8uLJIIJ != null) {
            TypeIntrinsics.asMutableCollection(this.C).remove(c2204291B8uLJIIJ);
        }
    }

    public final void LJ(CardContextState.TriggerReason triggerReason) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(triggerReason, "triggerReason");
        RecyclerView recyclerView = this.d;
        if (recyclerView == null || !recyclerView.isAttachedToWindow()) {
            return;
        }
        try {
            LJIIIIZZ(triggerReason);
            LJII(triggerReason);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.o.foc.osc", "com8foc", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl);
        }
    }

    public final void LJFF(int i) {
        if (this.p) {
            int i2 = this.A;
            if (i < i2 || i > (-i2)) {
                if (this.q) {
                    if (this.y % this.z == 0) {
                        LJ(CardContextState.TriggerReason.SCROLL);
                        this.y = 0;
                        return;
                    }
                    return;
                }
                LJ(CardContextState.TriggerReason.SCROLL);
                return;
            }
            return;
        }
        if (this.q) {
            if (this.y % this.z != 0) {
                return;
            }
            LJ(CardContextState.TriggerReason.SCROLL);
            this.y = 0;
            return;
        }
        LJ(CardContextState.TriggerReason.SCROLL);
    }

    public final C2204291B8u LJIIJ(C1B93 c1b93) {
        Object next;
        Iterator it = ((ArrayList) this.C).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((C2204291B8u) next).a, c1b93)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C2204291B8u c2204291B8u = (C2204291B8u) next;
        if (c2204291B8u == null) {
            return null;
        }
        if (c2204291B8u.LIZIZ()) {
            c2204291B8u.LJJZZI(new CardContextState(this.g, CardContextState.TriggerReason.DETACH, this.v, this.h));
        }
        return c2204291B8u;
    }

    public final float LJI(C2ItemViewHolder delegate) {
        RecyclerView recyclerView;
        Object next;
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Iterator it = ((ArrayList) this.D).iterator();
        while (true) {
            recyclerView = null;
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((C2204221B8n) next).a, delegate)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C2204221B8n c2204221B8n = (C2204221B8n) next;
        if (c2204221B8n == null) {
            return 0.0f;
        }
        C1B99 c1b97 = this.e;
        if (c1b97 == null) {
            RecyclerView recyclerView2 = this.d;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            } else {
                recyclerView = recyclerView2;
            }
            c1b97 = new C1B97(recyclerView);
        }
        Rect rectLIZ = c1b97.LIZ();
        Rect rectLIZ2 = c2204221B8n.LIZ();
        int[] iArr = C848670XAw.LIZ;
        return C848670XAw.LJ(rectLIZ, this.v, rectLIZ2);
    }

    public final C2204221B8n LJIIIZ(OIDisplayListener oIDisplayListener) {
        Object next;
        Iterator it = ((ArrayList) this.D).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((C2204221B8n) next).a, oIDisplayListener)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C2204221B8n c2204221B8n = (C2204221B8n) next;
        if (c2204221B8n == null) {
            return null;
        }
        if (c2204221B8n.LIZIZ()) {
            CardContextState cardContextState = new CardContextState(this.g, CardContextState.TriggerReason.DETACH, this.v, this.h);
            c2204221B8n.onCardGone(cardContextState);
            c2204221B8n.onCardInvisiblePercent(cardContextState, 0.0f);
            c2204221B8n.onCardDisplayRange(cardContextState, new Range<>(Float.valueOf(0.0f), Float.valueOf(0.0f)));
            C20133213jL c20133213jL = this.c;
            String displayItemKey = c2204221B8n.getDisplayItemKey();
            c20133213jL.getClass();
            Intrinsics.checkNotNullParameter(displayItemKey, "displayItemKey");
            c20133213jL.LIZ.remove(displayItemKey);
        }
        return c2204221B8n;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
    public final void onChildViewAttachedToWindow(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        RecyclerView recyclerView = this.d;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            recyclerView = null;
        }
        Object childViewHolder = recyclerView.getChildViewHolder(view);
        if (childViewHolder instanceof C1B93) {
            LJIIL((C1B93) childViewHolder);
        }
        if (childViewHolder instanceof InterfaceC2204511B9q) {
            InterfaceC2204511B9q focusListenerJava = (InterfaceC2204511B9q) childViewHolder;
            Intrinsics.checkNotNullParameter(focusListenerJava, "focusListenerJava");
            LJIIL(new C2204501B9p(focusListenerJava));
        }
        if (childViewHolder instanceof OIDisplayListener) {
            LJIIJJI((OIDisplayListener) childViewHolder);
        }
        if (childViewHolder instanceof InterfaceC2204491B9o) {
            InterfaceC2204491B9o displayListener = (InterfaceC2204491B9o) childViewHolder;
            Intrinsics.checkNotNullParameter(displayListener, "displayListener");
            LJIIJJI(new C2204481B9n(displayListener));
        }
    }

    public final void LIZJ(RecyclerView recyclerView) {
        LinearLayoutManager linearLayoutManager;
        Object childViewHolder;
        StaggeredGridLayoutManager staggeredGridLayoutManager;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        if (adapter == null) {
            CrashlyticsWrapper.catchException(new NullPointerException("adapter is null"));
            return;
        }
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            linearLayoutManager = (LinearLayoutManager) layoutManager;
        } else {
            linearLayoutManager = null;
        }
        if (linearLayoutManager != null) {
            this.v = linearLayoutManager.getOrientation();
            this.n = true;
        }
        RecyclerView.LayoutManager layoutManager2 = recyclerView.getLayoutManager();
        if ((layoutManager2 instanceof StaggeredGridLayoutManager) && (staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager2) != null) {
            this.v = staggeredGridLayoutManager.getOrientation();
            this.n = true;
        }
        if (!this.n) {
            CrashlyticsWrapper.catchException(new IllegalArgumentException("未指定orientation，且无法推断！"));
        }
        this.d = recyclerView;
        recyclerView.addOnScrollListener(this.B);
        adapter.registerAdapterDataObserver(this.w);
        recyclerView.addOnChildAttachStateChangeListener(this);
        Iterator<View> it = new C0WID(recyclerView).iterator();
        while (true) {
            C0WIC c0wic = (C0WIC) it;
            if (c0wic.hasNext()) {
                View view = (View) c0wic.next();
                if (view.isAttachedToWindow() && (childViewHolder = recyclerView.getChildViewHolder(view)) != null) {
                    if (childViewHolder instanceof C1B93) {
                        LJIIL((C1B93) childViewHolder);
                    }
                    if (childViewHolder instanceof InterfaceC2204511B9q) {
                        InterfaceC2204511B9q focusListenerJava = (InterfaceC2204511B9q) childViewHolder;
                        Intrinsics.checkNotNullParameter(focusListenerJava, "focusListenerJava");
                        LJIIL(new C2204501B9p(focusListenerJava));
                    }
                    if (childViewHolder instanceof OIDisplayListener) {
                        LJIIJJI((OIDisplayListener) childViewHolder);
                    }
                    if (childViewHolder instanceof InterfaceC2204491B9o) {
                        InterfaceC2204491B9o displayListener = (InterfaceC2204491B9o) childViewHolder;
                        Intrinsics.checkNotNullParameter(displayListener, "displayListener");
                        LJIIJJI(new C2204481B9n(displayListener));
                    }
                }
            } else {
                this.b.getLifecycle().addObserver(this.x);
                LIZLLL(CardContextState.TriggerReason.INIT);
                return;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
    public final void onChildViewDetachedFromWindow(View view) {
        Object next;
        Intrinsics.checkNotNullParameter(view, "view");
        RecyclerView recyclerView = this.d;
        Object obj = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            recyclerView = null;
        }
        Object displayListenerJava = recyclerView.getChildViewHolder(view);
        if (displayListenerJava instanceof C1B93) {
            LJIILL((C1B93) displayListenerJava);
        }
        if (displayListenerJava instanceof InterfaceC2204511B9q) {
            Intrinsics.checkNotNullParameter(displayListenerJava, "focusListenerJava");
            Iterator it = ((ArrayList) this.C).iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    C1B93 c1b93 = ((C2204291B8u) next).a;
                    if ((c1b93 instanceof C2204501B9p) && Intrinsics.areEqual(((C2204501B9p) c1b93).a, displayListenerJava)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C2204291B8u c2204291B8u = (C2204291B8u) next;
            if (c2204291B8u != null) {
                LJIILL(c2204291B8u.a);
            }
        }
        if (displayListenerJava instanceof OIDisplayListener) {
            LJIILJJIL((OIDisplayListener) displayListenerJava);
        }
        if (displayListenerJava instanceof InterfaceC2204491B9o) {
            Intrinsics.checkNotNullParameter(displayListenerJava, "displayListenerJava");
            Iterator it2 = ((ArrayList) this.D).iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                OIDisplayListener oIDisplayListener = ((C2204221B8n) next2).a;
                if ((oIDisplayListener instanceof C2204481B9n) && Intrinsics.areEqual(((C2204481B9n) oIDisplayListener).a, displayListenerJava)) {
                    obj = next2;
                    break;
                }
            }
            C2204221B8n c2204221B8n = (C2204221B8n) obj;
            if (c2204221B8n != null) {
                LJIILJJIL(c2204221B8n.a);
            }
        }
    }

    public final void LJII(CardContextState.TriggerReason triggerReason) {
        float fFloatValue;
        Range<Float> rangeLIZLLL;
        float fFloatValue2;
        SystemClock.elapsedRealtime();
        if (!this.b.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED) || ((ArrayList) this.D).isEmpty()) {
            return;
        }
        CollectionsKt__MutableCollectionsJVMKt.sortWith(this.D, this.F);
        C20133213jL c20133213jL = this.c;
        C1B99 c1b97 = this.e;
        if (c1b97 == null) {
            RecyclerView recyclerView = this.d;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
                recyclerView = null;
            }
            c1b97 = new C1B97(recyclerView);
        }
        List<C2204221B8n> focusableCards = this.D;
        C1B9A cardActionCallback = this.r;
        c20133213jL.getClass();
        Intrinsics.checkNotNullParameter(focusableCards, "focusableCards");
        Intrinsics.checkNotNullParameter(triggerReason, "triggerReason");
        Intrinsics.checkNotNullParameter(cardActionCallback, "cardActionCallback");
        Rect parentRect = c1b97.LIZ();
        Iterator it = ((ArrayList) focusableCards).iterator();
        while (it.hasNext()) {
            C2204221B8n c2204221B8n = (C2204221B8n) it.next();
            float visiblePercentThrottle = c2204221B8n.getVisiblePercentThrottle();
            float invisiblePercentThrottle = c2204221B8n.getInvisiblePercentThrottle();
            Rect childRect = c2204221B8n.LIZ();
            int[] iArr = C848670XAw.LIZ;
            float fLJ = C848670XAw.LJ(parentRect, this.v, childRect);
            float fFloatValue3 = -0.001f;
            if (fLJ >= visiblePercentThrottle) {
                Float f = c20133213jL.LIZ.get(c2204221B8n.getDisplayItemKey());
                if (f != null) {
                    fFloatValue2 = f.floatValue();
                } else {
                    fFloatValue2 = -0.001f;
                }
                if (fFloatValue2 < visiblePercentThrottle && !c2204221B8n.LIZIZ()) {
                    c2204221B8n.onCardDisplay(new CardContextState(this.g, triggerReason, this.v, this.h), cardActionCallback);
                }
            }
            if (fLJ <= invisiblePercentThrottle) {
                Float f2 = c20133213jL.LIZ.get(c2204221B8n.getDisplayItemKey());
                if (f2 != null) {
                    fFloatValue3 = f2.floatValue();
                }
                if (fFloatValue3 > invisiblePercentThrottle && c2204221B8n.LIZIZ()) {
                    c2204221B8n.onCardGone(new CardContextState(this.g, triggerReason, this.v, this.h));
                    c20133213jL.LIZ.remove(c2204221B8n.getDisplayItemKey());
                }
            }
            Float f3 = c20133213jL.LIZ.get(c2204221B8n.getDisplayItemKey());
            if (f3 != null) {
                fFloatValue = f3.floatValue();
            } else {
                fFloatValue = 0.0f;
            }
            CardContextState cardContextState = new CardContextState(this.g, triggerReason, this.v, this.h);
            if (triggerReason == CardContextState.TriggerReason.LIFECYCLE || fLJ > 0.001f + fFloatValue) {
                c2204221B8n.onCardVisiblePercent(cardContextState, fLJ);
            } else if (fLJ < fFloatValue - 0.001d) {
                c2204221B8n.onCardInvisiblePercent(cardContextState, fLJ);
            }
            int i = this.v;
            Intrinsics.checkNotNullParameter(parentRect, "parentRect");
            Intrinsics.checkNotNullParameter(childRect, "childRect");
            if (i == 0) {
                rangeLIZLLL = C848670XAw.LIZLLL(TuplesKt.to(Integer.valueOf(childRect.left), Integer.valueOf(childRect.right)), TuplesKt.to(Integer.valueOf(parentRect.left), Integer.valueOf(parentRect.right)));
            } else {
                rangeLIZLLL = C848670XAw.LIZLLL(TuplesKt.to(Integer.valueOf(childRect.top), Integer.valueOf(childRect.bottom)), TuplesKt.to(Integer.valueOf(parentRect.top), Integer.valueOf(parentRect.bottom)));
            }
            c2204221B8n.onCardDisplayRange(cardContextState, rangeLIZLLL);
            c20133213jL.LIZ.put(c2204221B8n.getDisplayItemKey(), Float.valueOf(fLJ));
        }
        Iterator it2 = ((CopyOnWriteArrayList) this.u).iterator();
        while (it2.hasNext()) {
            ((InterfaceC1002100c4j) it2.next()).onComplete();
        }
    }

    public final void LJIIIIZZ(CardContextState.TriggerReason triggerReason) {
        C2204291B8u c2204291B8u;
        SystemClock.elapsedRealtime();
        if (!this.b.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED)) {
            return;
        }
        List<C2204291B8u> list = this.C;
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((C2204291B8u) next).LJJIII()) {
                arrayList.add(next);
            }
        }
        List<C2204291B8u> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        if (mutableList.isEmpty() && ((ArrayList) this.C).isEmpty()) {
            return;
        }
        CollectionsKt__MutableCollectionsJVMKt.sortWith(mutableList, this.E);
        CardContextState cardContextState = new CardContextState(this.g, triggerReason, this.v, this.h);
        C1B94 c1b94 = this.a;
        C1B99 c1b97 = this.e;
        Object obj = null;
        if (c1b97 == null) {
            RecyclerView recyclerView = this.d;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
                recyclerView = null;
            }
            c1b97 = new C1B97(recyclerView);
        }
        C2204291B8u c2204291B8uLIZ = c1b94.LIZ(this, c1b97, mutableList, cardContextState);
        Iterator it2 = ((ArrayList) this.C).iterator();
        while (it2.hasNext()) {
            C2204291B8u c2204291B8u2 = (C2204291B8u) it2.next();
            if (!Intrinsics.areEqual(c2204291B8u2, c2204291B8uLIZ) && c2204291B8u2.LIZIZ()) {
                c2204291B8u2.LJJZZI(cardContextState);
            }
        }
        if ((this.k || this.j || this.i || this.g == 0) && c2204291B8uLIZ != null && (!c2204291B8uLIZ.LIZIZ())) {
            c2204291B8uLIZ.LLZZLLIL(cardContextState, this.r);
        }
        if (this.o && triggerReason == CardContextState.TriggerReason.SCROLL && !((ArrayList) this.C).isEmpty()) {
            ScrollDirection scrollDirection = this.h;
            if (scrollDirection != ScrollDirection.LEFT && scrollDirection != ScrollDirection.TOP) {
                ArrayList arrayList2 = (ArrayList) this.C;
                ListIterator listIterator = arrayList2.listIterator(arrayList2.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        break;
                    }
                    Object objPrevious = listIterator.previous();
                    C2204291B8u c2204291B8u3 = (C2204291B8u) objPrevious;
                    if (!c2204291B8u3.LIZIZ() && !Intrinsics.areEqual(c2204291B8u3, c2204291B8uLIZ)) {
                        obj = objPrevious;
                        break;
                    }
                }
                c2204291B8u = (C2204291B8u) obj;
            } else {
                Iterator it3 = ((ArrayList) this.C).iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        break;
                    }
                    Object next2 = it3.next();
                    C2204291B8u c2204291B8u4 = (C2204291B8u) next2;
                    if (!c2204291B8u4.LIZIZ() && !Intrinsics.areEqual(c2204291B8u4, c2204291B8uLIZ)) {
                        obj = next2;
                        break;
                    }
                }
                c2204291B8u = (C2204291B8u) obj;
            }
            if (c2204291B8u != null) {
                c2204291B8u.LLLIZZ(1);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.1B95] */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.03gd, X.03gd<X.1B8u>] */
    /* JADX WARN: Type inference failed for: r2v2, types: [X.03gd, X.03gd<X.1B8n>] */
    public OScrollStateHelper(Integer num, C1B94 focusStrategy, LifecycleOwner parentLifecycleOwner) {
        Intrinsics.checkNotNullParameter(focusStrategy, "focusStrategy");
        Intrinsics.checkNotNullParameter(parentLifecycleOwner, "parentLifecycleOwner");
        this.a = focusStrategy;
        this.b = parentLifecycleOwner;
        this.c = new C20133213jL();
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 968));
        this.h = ScrollDirection.NONE;
        this.f11461m = true;
        this.r = C1B9A.LIZ;
        this.s = new C02RI(new LinkedHashMap());
        this.f11462t = new ArrayList();
        this.u = new CopyOnWriteArrayList();
        this.v = 1;
        if (num != null) {
            this.v = num.intValue();
            this.n = true;
        }
        this.w = new RecyclerView.AdapterDataObserver() { // from class: X.1B95
            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onChanged() {
                super.onChanged();
                OScrollStateHelper oScrollStateHelper = this.LIZ;
                oScrollStateHelper.h = OScrollStateHelper.ScrollDirection.NONE;
                oScrollStateHelper.LIZLLL(CardContextState.TriggerReason.DATA_CHANGE);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeRemoved(int i, int i2) {
                super.onItemRangeRemoved(i, i2);
                this.LIZ.LIZLLL(CardContextState.TriggerReason.DATA_CHANGE);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeInserted(int i, int i2) {
                RecyclerView recyclerView;
                RecyclerView.Adapter adapter;
                super.onItemRangeInserted(i, i2);
                if (i2 > 0 && (recyclerView = this.LIZ.d) != null && (adapter = recyclerView.getAdapter()) != null && adapter.getItemCount() > i2) {
                    return;
                }
                this.LIZ.LIZLLL(CardContextState.TriggerReason.DATA_CHANGE);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeMoved(int i, int i2, int i3) {
                RecyclerView recyclerView;
                RecyclerView.Adapter adapter;
                super.onItemRangeMoved(i, i2, i3);
                if (i3 > 0 && (recyclerView = this.LIZ.d) != null && (adapter = recyclerView.getAdapter()) != null && adapter.getItemCount() > i3) {
                    return;
                }
                this.LIZ.LIZLLL(CardContextState.TriggerReason.DATA_CHANGE);
            }
        };
        this.x = new C2204281B8t(this);
        this.z = 5;
        this.A = 100;
        this.B = new ASListenerS32S0100000_46(this, 16);
        this.C = new ArrayList();
        this.D = new ArrayList();
        final int i = this.v;
        final AFLambdaS405S0000000_46 aFLambdaS405S0000000_46 = AFLambdaS405S0000000_46.get$arr$(247);
        this.E = new Comparator<T>(i, aFLambdaS405S0000000_46) { // from class: X.03gd
            public final int a;
            public final Function1<T, Rect> b;

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(aFLambdaS405S0000000_46, "rectAdapter");
                this.a = i;
                this.b = aFLambdaS405S0000000_46;
            }

            @Override // java.util.Comparator
            public final int compare(T t2, T t3) {
                Rect rectInvoke = this.b.invoke(t2);
                Rect rectInvoke2 = this.b.invoke(t3);
                int i2 = rectInvoke.left - rectInvoke2.left;
                int i3 = rectInvoke.top - rectInvoke2.top;
                if (this.a == 0) {
                    if (i2 == 0) {
                        return i3;
                    }
                    return i2;
                }
                if (i3 != 0) {
                    return i3;
                }
                return i2;
            }
        };
        final int i2 = this.v;
        final AFLambdaS405S0000000_46 aFLambdaS405S0000000_462 = AFLambdaS405S0000000_46.get$arr$(246);
        this.F = new Comparator<T>(i2, aFLambdaS405S0000000_462) { // from class: X.03gd
            public final int a;
            public final Function1<T, Rect> b;

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(aFLambdaS405S0000000_462, "rectAdapter");
                this.a = i2;
                this.b = aFLambdaS405S0000000_462;
            }

            @Override // java.util.Comparator
            public final int compare(T t2, T t3) {
                Rect rectInvoke = this.b.invoke(t2);
                Rect rectInvoke2 = this.b.invoke(t3);
                int i22 = rectInvoke.left - rectInvoke2.left;
                int i3 = rectInvoke.top - rectInvoke2.top;
                if (this.a == 0) {
                    if (i22 == 0) {
                        return i3;
                    }
                    return i22;
                }
                if (i3 != 0) {
                    return i3;
                }
                return i22;
            }
        };
    }

    public /* synthetic */ OScrollStateHelper(Integer num, C1B94 c1b94, LifecycleOwner lifecycleOwner, int i) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? new C1B91() : c1b94, (i & 4) != 0 ? new LifecycleOwner() { // from class: X.0B0U
            public final LifecycleRegistry a;

            @Override // androidx.lifecycle.LifecycleOwner
            public final Lifecycle getLifecycle() {
                return this.a;
            }

            {
                LifecycleRegistry lifecycleRegistry = new LifecycleRegistry(this);
                lifecycleRegistry.setCurrentState(Lifecycle.State.RESUMED);
                this.a = lifecycleRegistry;
            }
        } : lifecycleOwner);
    }
}
