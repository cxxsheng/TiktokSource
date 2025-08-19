package com.ss.android.ugc.aweme.feed.detail_page_panel.pause.view;

import X.AbstractC1227330hw0;
import X.C0XNL;
import X.C0XUJ;
import X.C1070760drT;
import X.C1227400hw7;
import X.C1227770hwi;
import X.C1229050hym;
import X.InterfaceC1229060hyn;
import X.InterpolatorC836940Wld;
import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.detail_page_panel.pause.view.DetailPagePausePanelLayout;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.utils.UtilsKt;
import com.ss.android.ugc.aweme.feed.utils.ScrollDetector;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes20.dex */
public final class DetailPagePausePanelLayout extends CoordinatorLayout {
    public final HashSet<InterfaceC1229060hyn> a;
    public boolean b;
    public boolean c;
    public boolean d;
    public long e;
    public boolean f;
    public final Lazy g;
    public boolean h;
    public int i;
    public String j;
    public DetailPagePausePanelState k;
    public DetailPagePausePanelState l;

    /* renamed from: m, reason: collision with root package name */
    public final OverScroller f9854m;
    public final C1227400hw7 n;
    public View o;
    public View p;
    public RecyclerView q;
    public int r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public int f9855t;

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout, androidx.core.view.NestedScrollingParent2
    public final boolean onStartNestedScroll(View child, View target, int i, int i2) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        return (i & 2) != 0;
    }

    public final String getChangeMethod() {
        return this.j;
    }

    public final int getCollapsedHeight() {
        return this.r;
    }

    public final boolean getEnableDragOpen() {
        return this.b;
    }

    public final RecyclerView getRecycleView() {
        return this.q;
    }

    public final DetailPagePausePanelState getTargetState() {
        return this.k;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class DetailPagePausePanelState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ DetailPagePausePanelState[] $VALUES;
        public static final DetailPagePausePanelState STATE_COLLAPSED;
        public static final DetailPagePausePanelState STATE_DRAGGING;
        public static final DetailPagePausePanelState STATE_EXPANDED;
        public static final DetailPagePausePanelState STATE_FULLSCREEN;
        public static final DetailPagePausePanelState STATE_HIDDEN;
        public static final DetailPagePausePanelState STATE_SETTLING;

        public static EnumEntries<DetailPagePausePanelState> getEntries() {
            return $ENTRIES;
        }

        public static DetailPagePausePanelState[] values() {
            return (DetailPagePausePanelState[]) $VALUES.clone();
        }

        static {
            DetailPagePausePanelState detailPagePausePanelState = new DetailPagePausePanelState("STATE_HIDDEN", 0);
            STATE_HIDDEN = detailPagePausePanelState;
            DetailPagePausePanelState detailPagePausePanelState2 = new DetailPagePausePanelState("STATE_DRAGGING", 1);
            STATE_DRAGGING = detailPagePausePanelState2;
            DetailPagePausePanelState detailPagePausePanelState3 = new DetailPagePausePanelState("STATE_COLLAPSED", 2);
            STATE_COLLAPSED = detailPagePausePanelState3;
            DetailPagePausePanelState detailPagePausePanelState4 = new DetailPagePausePanelState("STATE_SETTLING", 3);
            STATE_SETTLING = detailPagePausePanelState4;
            DetailPagePausePanelState detailPagePausePanelState5 = new DetailPagePausePanelState("STATE_EXPANDED", 4);
            STATE_EXPANDED = detailPagePausePanelState5;
            DetailPagePausePanelState detailPagePausePanelState6 = new DetailPagePausePanelState("STATE_FULLSCREEN", 5);
            STATE_FULLSCREEN = detailPagePausePanelState6;
            DetailPagePausePanelState[] detailPagePausePanelStateArr = {detailPagePausePanelState, detailPagePausePanelState2, detailPagePausePanelState3, detailPagePausePanelState4, detailPagePausePanelState5, detailPagePausePanelState6};
            $VALUES = detailPagePausePanelStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(detailPagePausePanelStateArr);
        }

        public static DetailPagePausePanelState valueOf(String str) {
            return (DetailPagePausePanelState) Enum.valueOf(DetailPagePausePanelState.class, str);
        }

        public final boolean isAtLeast(DetailPagePausePanelState state) {
            Intrinsics.checkNotNullParameter(state, "state");
            if (compareTo(state) >= 0) {
                return true;
            }
            return false;
        }

        public DetailPagePausePanelState(String str, int i) {
        }
    }

    private final View getCloseBtn() {
        if (this.p == null) {
            this.p = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ggt);
        }
        return this.p;
    }

    private final ScrollDetector getDetector() {
        return (ScrollDetector) this.g.getValue();
    }

    @Override // android.view.View
    public final void computeScroll() {
        super.computeScroll();
        if (this.n.LJII()) {
            invalidate();
        }
    }

    public final int getCollapsedOffset() {
        if (this.f9855t < 0) {
            this.f9855t = getHeight() - this.r;
        }
        return this.f9855t;
    }

    public final View getPanelContainer() {
        if (this.o == null) {
            this.o = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.f0h);
        }
        return this.o;
    }

    public final int getExpandOffset() {
        int height;
        if (this.s < 0) {
            int height2 = getHeight();
            View panelContainer = getPanelContainer();
            if (panelContainer != null) {
                height = panelContainer.getHeight();
            } else {
                height = 0;
            }
            this.s = height2 - height;
        }
        return this.s;
    }

    public final void setEnableDragOpen(boolean z) {
        this.b = z;
    }

    public final void setRecycleView(RecyclerView recyclerView) {
        this.q = recyclerView;
    }

    public final void setChangeMethod(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.j = str;
    }

    public final void setTargetState(DetailPagePausePanelState detailPagePausePanelState) {
        Intrinsics.checkNotNullParameter(detailPagePausePanelState, "<set-?>");
        this.k = detailPagePausePanelState;
    }

    public final void LIZ(InterfaceC1229060hyn callBack) {
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        if (!this.a.contains(callBack)) {
            this.a.add(callBack);
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        View panelContainer = getPanelContainer();
        if (panelContainer != null) {
            UtilsKt.LJI((int) (ScreenUtils.getScreenHeight() * 0.9f), panelContainer);
        }
    }

    public final void setCurState(DetailPagePausePanelState detailPagePausePanelState) {
        if (this.l == detailPagePausePanelState) {
            return;
        }
        this.l = detailPagePausePanelState;
        Iterator<InterfaceC1229060hyn> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().LIZIZ(detailPagePausePanelState);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ViewParent parent;
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        if (this.l == DetailPagePausePanelState.STATE_EXPANDED && motionEvent != null) {
            if (motionEvent.getActionMasked() == 0) {
                ViewParent parent2 = getParent();
                if (parent2 != null) {
                    parent2.requestDisallowInterceptTouchEvent(true);
                }
            } else if ((motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(false);
                return zDispatchTouchEvent;
            }
        }
        return zDispatchTouchEvent;
    }

    public final void setCollapsedHeight(int i) {
        View panelContainer;
        this.r = i;
        this.f9855t = getHeight() - i;
        if (this.l != DetailPagePausePanelState.STATE_COLLAPSED || (panelContainer = getPanelContainer()) == null) {
            return;
        }
        ViewCompat.offsetTopAndBottom(panelContainer, getHeight() - panelContainer.getTop());
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        DetailPagePausePanelState detailPagePausePanelState = this.l;
        boolean zLJIIZILJ = false;
        int top = 0;
        if (detailPagePausePanelState != DetailPagePausePanelState.STATE_SETTLING) {
            if (detailPagePausePanelState == DetailPagePausePanelState.STATE_COLLAPSED) {
                View closeBtn = getCloseBtn();
                float x = ev.getX();
                float y = ev.getY();
                View panelContainer = getPanelContainer();
                if (panelContainer != null) {
                    top = panelContainer.getTop();
                }
                zLJIIZILJ = !C1227770hwi.LIZJ(x, y - top, closeBtn);
            } else {
                zLJIIZILJ = this.n.LJIIZILJ(ev);
            }
        }
        Boolean boolValueOf = Boolean.valueOf(zLJIIZILJ);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, ev, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.det4.pau1.v.DetailPagePausePanelLayout", "com_ss_android_ugc_aweme_feed_detail_page_panel_pause_view_DetailPagePausePanelLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent event) {
        boolean z;
        Intrinsics.checkNotNullParameter(event, "event");
        boolean z2 = false;
        if (this.l != DetailPagePausePanelState.STATE_SETTLING) {
            getDetector().onTouchEvent(event);
            int actionMasked = event.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked != 2) {
                        if (actionMasked == 3) {
                            this.c = false;
                            this.d = true;
                        }
                    } else if (this.n.LIZ == 1) {
                        DetailPagePausePanelState detailPagePausePanelState = this.l;
                        if (detailPagePausePanelState == DetailPagePausePanelState.STATE_EXPANDED) {
                            if (this.c) {
                                setCurState(DetailPagePausePanelState.STATE_DRAGGING);
                            }
                        } else {
                            DetailPagePausePanelState detailPagePausePanelState2 = DetailPagePausePanelState.STATE_DRAGGING;
                            if (detailPagePausePanelState != detailPagePausePanelState2) {
                                if (this.b && getDetector().LJIIIZ.isUpScroll()) {
                                    C1070760drT.LIZ("DetailPagePausePanelLayout", "isVMove = true", true);
                                    requestDisallowInterceptTouchEvent(true);
                                    setCurState(detailPagePausePanelState2);
                                } else {
                                    C1070760drT.LIZ("DetailPagePausePanelLayout", "isVMove = false", true);
                                }
                            }
                        }
                    }
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("up, isTouchInPanel = ");
                    sb.append(this.c);
                    sb.append(", curState = ");
                    sb.append(this.l);
                    C1070760drT.LIZ("DetailPagePausePanelLayout", StringBuilderCache.release(sb), true);
                    if (!this.c) {
                        if (this.l == DetailPagePausePanelState.STATE_EXPANDED) {
                            LIZIZ(this, DetailPagePausePanelState.STATE_COLLAPSED, false, null, null, "click_blank", 14);
                        } else {
                            LIZIZ(this, DetailPagePausePanelState.STATE_HIDDEN, false, null, null, "click_blank", 14);
                        }
                    } else if (this.l == DetailPagePausePanelState.STATE_COLLAPSED) {
                        if (C1227770hwi.LIZJ(event.getX(), event.getY(), getPanelContainer()) && !this.f) {
                            if (getDetector().LJIIIZ.isDownScroll()) {
                                LIZIZ(this, DetailPagePausePanelState.STATE_HIDDEN, false, null, null, "slide_down", 14);
                            } else {
                                LIZIZ(this, DetailPagePausePanelState.STATE_EXPANDED, false, null, null, "click", 14);
                            }
                        }
                    }
                    this.c = false;
                    this.d = false;
                }
                z2 = true;
                this.n.LJIIJ(event);
            } else {
                this.d = false;
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (Math.abs(jCurrentTimeMillis - this.e) <= 300) {
                    z = true;
                } else {
                    z = false;
                }
                this.f = z;
                this.e = jCurrentTimeMillis;
                boolean zLIZJ = C1227770hwi.LIZJ(event.getX(), event.getY(), getPanelContainer());
                this.c = zLIZJ;
                if (zLIZJ || this.l == DetailPagePausePanelState.STATE_EXPANDED) {
                    z2 = true;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("down, isTouchInPanel = ");
                sb2.append(this.c);
                sb2.append(", curState = ");
                sb2.append(this.l);
                sb2.append(", isDebounceDown = ");
                sb2.append(this.f);
                C1070760drT.LIZ("DetailPagePausePanelLayout", StringBuilderCache.release(sb2), true);
                if (z2) {
                    this.n.LJIIJ(event);
                }
            }
        }
        Boolean boolValueOf = Boolean.valueOf(z2);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, event, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.det4.pau1.v.DetailPagePausePanelLayout", "com_ss_android_ugc_aweme_feed_detail_page_panel_pause_view_DetailPagePausePanelLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DetailPagePausePanelLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout
    public final void onLayoutChild(View child, int i) {
        Intrinsics.checkNotNullParameter(child, "child");
        if (!Intrinsics.areEqual(child, getPanelContainer())) {
            super.onLayoutChild(child, i);
            return;
        }
        int top = child.getTop();
        try {
            super.onLayoutChild(child, i);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.det4.pau1.v.DetailPagePausePanelLayout", "olaychi1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        this.f9855t = -1;
        this.s = -1;
        int i2 = C1229050hym.LIZ[this.l.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    ViewCompat.offsetTopAndBottom(child, top - child.getTop());
                    return;
                } else {
                    ViewCompat.offsetTopAndBottom(child, getHeight());
                    return;
                }
            }
            ViewCompat.offsetTopAndBottom(child, getExpandOffset());
            return;
        }
        ViewCompat.offsetTopAndBottom(child, getCollapsedOffset());
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout, androidx.core.view.NestedScrollingParent2
    public final void onStopNestedScroll(View target, int i) {
        DetailPagePausePanelState detailPagePausePanelState;
        Intrinsics.checkNotNullParameter(target, "target");
        if (!this.h) {
            return;
        }
        this.h = false;
        View panelContainer = getPanelContainer();
        if (panelContainer == null) {
            return;
        }
        float top = ((-this.i) * 50.0f) + panelContainer.getTop();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStopNestedScroll : yvel=");
        sb.append(this.i);
        sb.append(", top = ");
        sb.append(panelContainer.getTop());
        sb.append(", predictY = ");
        sb.append(top);
        C1070760drT.LIZ("DetailPagePausePanelLayout", StringBuilderCache.release(sb), true);
        if (top > ((getCollapsedOffset() - getExpandOffset()) / 2) + getExpandOffset()) {
            detailPagePausePanelState = DetailPagePausePanelState.STATE_COLLAPSED;
        } else {
            detailPagePausePanelState = DetailPagePausePanelState.STATE_EXPANDED;
        }
        LIZIZ(this, detailPagePausePanelState, false, null, null, "slide_down", 14);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DetailPagePausePanelLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new HashSet<>();
        this.b = true;
        this.g = FeedDescExternalKt.LIZLLL(new ALambdaS857S0100000_26(context, 271));
        this.j = "";
        this.k = DetailPagePausePanelState.STATE_COLLAPSED;
        this.l = DetailPagePausePanelState.STATE_HIDDEN;
        AbstractC1227330hw0 abstractC1227330hw0 = new AbstractC1227330hw0() { // from class: X.0hyk
            @Override // X.AbstractC1227330hw0
            public final void LIZLLL(int i2) {
            }

            @Override // X.AbstractC1227330hw0
            public final boolean LJI(View child, int i2) {
                Intrinsics.checkNotNullParameter(child, "child");
                if (child == this.LIZ.getPanelContainer()) {
                    return true;
                }
                return false;
            }

            @Override // X.AbstractC1227330hw0
            public final int LIZIZ(View child, int i2, int i3) {
                Intrinsics.checkNotNullParameter(child, "child");
                return Math.min(this.LIZ.getCollapsedOffset(), Math.max(i2, this.LIZ.getExpandOffset()));
            }

            @Override // X.AbstractC1227330hw0
            public final void LJFF(View releasedChild, float f, float f2) {
                DetailPagePausePanelLayout.DetailPagePausePanelState detailPagePausePanelState;
                Intrinsics.checkNotNullParameter(releasedChild, "releasedChild");
                DetailPagePausePanelLayout detailPagePausePanelLayout = this.LIZ;
                if (detailPagePausePanelLayout.d) {
                    DetailPagePausePanelLayout.LIZIZ(detailPagePausePanelLayout, detailPagePausePanelLayout.getTargetState(), false, null, null, "slide", 12);
                    return;
                }
                if (detailPagePausePanelLayout.getPanelContainer() == null) {
                    return;
                }
                if (f2 < 0.0f) {
                    DetailPagePausePanelLayout.LIZIZ(this.LIZ, DetailPagePausePanelLayout.DetailPagePausePanelState.STATE_EXPANDED, false, null, null, "slide", 14);
                    return;
                }
                if (f2 > 0.0f) {
                    DetailPagePausePanelLayout.LIZIZ(this.LIZ, DetailPagePausePanelLayout.DetailPagePausePanelState.STATE_COLLAPSED, false, null, null, "slide", 14);
                    return;
                }
                DetailPagePausePanelLayout detailPagePausePanelLayout2 = this.LIZ;
                if (detailPagePausePanelLayout2.l != DetailPagePausePanelLayout.DetailPagePausePanelState.STATE_DRAGGING) {
                    return;
                }
                if (r2.getTop() > ((detailPagePausePanelLayout2.getCollapsedOffset() - detailPagePausePanelLayout2.getExpandOffset()) / 2) + detailPagePausePanelLayout2.getExpandOffset()) {
                    detailPagePausePanelState = DetailPagePausePanelLayout.DetailPagePausePanelState.STATE_COLLAPSED;
                } else {
                    detailPagePausePanelState = DetailPagePausePanelLayout.DetailPagePausePanelState.STATE_EXPANDED;
                }
                DetailPagePausePanelLayout.LIZIZ(detailPagePausePanelLayout2, detailPagePausePanelState, false, null, null, "slide", 14);
            }

            @Override // X.AbstractC1227330hw0
            public final void LJ(View changedView, int i2, int i3, int i4, int i5) {
                Intrinsics.checkNotNullParameter(changedView, "changedView");
                if (this.LIZ.getTargetState() == DetailPagePausePanelLayout.DetailPagePausePanelState.STATE_HIDDEN) {
                    float collapsedOffset = 1 - ((i3 - this.LIZ.getCollapsedOffset()) / this.LIZ.getCollapsedHeight());
                    View panelContainer = this.LIZ.getPanelContainer();
                    if (panelContainer != null) {
                        panelContainer.setAlpha(collapsedOffset);
                    }
                }
                Iterator<InterfaceC1229060hyn> it = this.LIZ.a.iterator();
                while (it.hasNext()) {
                    it.next().LIZ(i3);
                }
            }
        };
        C0XUJ c0xuj = new C0XUJ(1.0f);
        this.f9854m = new OverScroller(context, new InterpolatorC836940Wld(0.33f, 0.0f, 0.67f, 1.0f));
        this.n = new C1227400hw7(getContext(), this, abstractC1227330hw0, c0xuj);
        this.r = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 50, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.s = -1;
        this.f9855t = -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x007e  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout, androidx.core.view.NestedScrollingParent2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onNestedPreScroll(android.view.View r8, int r9, int r10, int[] r11, int r12) {
        /*
            r7 = this;
            java.lang.String r0 = "target"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "consumed"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            super.onNestedPreScroll(r8, r9, r10, r11, r12)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onNestedPreScroll: type:"
            r1.append(r0)
            r1.append(r12)
            java.lang.String r0 = ", dy:"
            r1.append(r0)
            r1.append(r10)
            java.lang.String r0 = ", current state:"
            r1.append(r0)
            com.ss.android.ugc.aweme.feed.detail_page_panel.pause.view.DetailPagePausePanelLayout$DetailPagePausePanelState r0 = r7.l
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "DetailPagePausePanelLayout"
            r5 = 1
            X.C1070760drT.LIZ(r0, r1, r5)
            if (r12 != r5) goto L38
            return
        L38:
            android.view.View r6 = r7.getPanelContainer()
            if (r6 != 0) goto L3f
            return
        L3f:
            com.ss.android.ugc.aweme.feed.detail_page_panel.pause.view.DetailPagePausePanelLayout$DetailPagePausePanelState r1 = r7.l
            com.ss.android.ugc.aweme.feed.detail_page_panel.pause.view.DetailPagePausePanelLayout$DetailPagePausePanelState r2 = com.ss.android.ugc.aweme.feed.detail_page_panel.pause.view.DetailPagePausePanelLayout.DetailPagePausePanelState.STATE_EXPANDED
            r4 = 0
            if (r1 != r2) goto L58
            if (r10 >= 0) goto L53
            androidx.recyclerview.widget.RecyclerView r1 = r7.q
            if (r1 == 0) goto L7e
            r0 = -1
            boolean r0 = r1.canScrollVertically(r0)
            if (r0 != r5) goto L7e
        L53:
            r7.i = r10
            r7.h = r4
            return
        L58:
            com.ss.android.ugc.aweme.feed.detail_page_panel.pause.view.DetailPagePausePanelLayout$DetailPagePausePanelState r0 = com.ss.android.ugc.aweme.feed.detail_page_panel.pause.view.DetailPagePausePanelLayout.DetailPagePausePanelState.STATE_DRAGGING
            if (r1 != r0) goto L53
            if (r10 <= 0) goto L6c
            int r1 = r6.getTop()
            int r0 = r7.getExpandOffset()
            if (r1 > r0) goto L7e
            r7.setCurState(r2)
            goto L53
        L6c:
            if (r10 >= 0) goto L7e
            int r1 = r6.getTop()
            int r0 = r7.getCollapsedOffset()
            if (r1 < r0) goto L7e
            com.ss.android.ugc.aweme.feed.detail_page_panel.pause.view.DetailPagePausePanelLayout$DetailPagePausePanelState r0 = com.ss.android.ugc.aweme.feed.detail_page_panel.pause.view.DetailPagePausePanelLayout.DetailPagePausePanelState.STATE_COLLAPSED
            r7.setCurState(r0)
            goto L53
        L7e:
            r4 = 1
            com.ss.android.ugc.aweme.feed.detail_page_panel.pause.view.DetailPagePausePanelLayout$DetailPagePausePanelState r0 = com.ss.android.ugc.aweme.feed.detail_page_panel.pause.view.DetailPagePausePanelLayout.DetailPagePausePanelState.STATE_DRAGGING
            r7.setCurState(r0)
            int r3 = -r10
            int r2 = r7.getExpandOffset()
            int r0 = r6.getTop()
            int r2 = r2 - r0
            int r1 = r7.getCollapsedOffset()
            int r0 = r6.getTop()
            int r1 = r1 - r0
            int r0 = java.lang.Math.max(r3, r2)
            int r0 = java.lang.Math.min(r1, r0)
            androidx.core.view.ViewCompat.offsetTopAndBottom(r6, r0)
            r0 = r11[r5]
            int r0 = r0 + r10
            r11[r5] = r0
            goto L53
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.detail_page_panel.pause.view.DetailPagePausePanelLayout.onNestedPreScroll(android.view.View, int, int, int[], int):void");
    }

    public static void LIZIZ(final DetailPagePausePanelLayout detailPagePausePanelLayout, final DetailPagePausePanelState targetState, boolean z, Function0 function0, Function0 function02, String changeMethod, int i) {
        int collapsedOffset;
        final Function0 function03 = function0;
        if ((i & 2) != 0) {
            z = true;
        }
        final Function0 function04 = null;
        if ((i & 4) != 0) {
            function03 = null;
        }
        if ((i & 8) == 0) {
            function04 = function02;
        }
        if ((i & 16) != 0) {
            changeMethod = "";
        }
        detailPagePausePanelLayout.getClass();
        Intrinsics.checkNotNullParameter(targetState, "targetState");
        Intrinsics.checkNotNullParameter(changeMethod, "changeMethod");
        DetailPagePausePanelState detailPagePausePanelState = DetailPagePausePanelState.STATE_COLLAPSED;
        if (targetState == detailPagePausePanelState && detailPagePausePanelLayout.l == DetailPagePausePanelState.STATE_HIDDEN) {
            detailPagePausePanelLayout.n.LJIJJ = 600;
        } else {
            DetailPagePausePanelState detailPagePausePanelState2 = DetailPagePausePanelState.STATE_EXPANDED;
            if (targetState == detailPagePausePanelState2) {
                detailPagePausePanelLayout.n.LJIJJ = 330;
            } else if (targetState == detailPagePausePanelState && detailPagePausePanelLayout.l == detailPagePausePanelState2) {
                detailPagePausePanelLayout.n.LJIJJ = 330;
            } else if (targetState == DetailPagePausePanelState.STATE_HIDDEN) {
                C1227400hw7 c1227400hw7 = detailPagePausePanelLayout.n;
                c1227400hw7.LJIJJ = 167;
                c1227400hw7.LJIILL = detailPagePausePanelLayout.f9854m;
            }
        }
        final View panelContainer = detailPagePausePanelLayout.getPanelContainer();
        if (panelContainer != null) {
            int i2 = C1229050hym.LIZ[targetState.ordinal()];
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        collapsedOffset = detailPagePausePanelLayout.getHeight();
                    } else {
                        return;
                    }
                } else {
                    collapsedOffset = detailPagePausePanelLayout.getExpandOffset();
                }
            } else {
                collapsedOffset = detailPagePausePanelLayout.getCollapsedOffset();
            }
            detailPagePausePanelLayout.j = changeMethod;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("changeToState: ");
            sb.append(detailPagePausePanelLayout.l);
            sb.append(" -> ");
            sb.append(targetState);
            sb.append(", withAnimation=");
            sb.append(z);
            sb.append(", method=");
            sb.append(changeMethod);
            C1070760drT.LIZ("DetailPagePausePanelLayout", StringBuilderCache.release(sb), true);
            if (!z) {
                ViewCompat.offsetTopAndBottom(panelContainer, collapsedOffset - panelContainer.getTop());
                detailPagePausePanelLayout.setCurState(targetState);
                if (function03 != null) {
                    function03.invoke();
                    return;
                }
                return;
            }
            DetailPagePausePanelState detailPagePausePanelState3 = detailPagePausePanelLayout.l;
            DetailPagePausePanelState detailPagePausePanelState4 = DetailPagePausePanelState.STATE_SETTLING;
            if (detailPagePausePanelState3 == detailPagePausePanelState4 && targetState == detailPagePausePanelLayout.k) {
                return;
            }
            detailPagePausePanelLayout.k = targetState;
            detailPagePausePanelLayout.setCurState(detailPagePausePanelState4);
            if (detailPagePausePanelLayout.n.LJIJ(panelContainer, panelContainer.getLeft(), collapsedOffset)) {
                ViewCompat.postOnAnimation(panelContainer, new Runnable(targetState, detailPagePausePanelLayout, function04, panelContainer, function03) { // from class: X.0hyl
                    public CallbackRunnable _d_p;
                    public final DetailPagePausePanelLayout.DetailPagePausePanelState a;
                    public final /* synthetic */ DetailPagePausePanelLayout b;
                    public final /* synthetic */ Function0<Unit> c;
                    public final /* synthetic */ View d;
                    public final /* synthetic */ Function0<Unit> e;

                    @Override // java.lang.Runnable
                    public final void run() {
                        DetailPagePausePanelLayout detailPagePausePanelLayout2 = this.b;
                        if (detailPagePausePanelLayout2.l == DetailPagePausePanelLayout.DetailPagePausePanelState.STATE_SETTLING && this.a == detailPagePausePanelLayout2.getTargetState()) {
                            if (this.b.n.LJII()) {
                                ViewCompat.postOnAnimation(this.d, this);
                                return;
                            }
                            this.b.setCurState(this.a);
                            Function0<Unit> function05 = this.e;
                            if (function05 == null) {
                                return;
                            }
                            function05.invoke();
                            return;
                        }
                        Function0<Unit> function06 = this.c;
                        if (function06 != null) {
                            function06.invoke();
                        }
                    }

                    {
                        this.b = detailPagePausePanelLayout;
                        this.c = function04;
                        this.d = panelContainer;
                        this.e = function03;
                        this.a = targetState;
                    }
                });
                return;
            }
            detailPagePausePanelLayout.setCurState(targetState);
            if (function03 == null) {
                return;
            }
            function03.invoke();
        }
    }
}
