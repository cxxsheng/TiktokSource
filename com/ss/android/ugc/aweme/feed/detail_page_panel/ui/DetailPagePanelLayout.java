package com.ss.android.ugc.aweme.feed.detail_page_panel.ui;

import X.AbstractC1227330hw0;
import X.C0XNL;
import X.C1070760drT;
import X.C1227400hw7;
import X.C1227450hwC;
import X.C1227480hwF;
import X.C1227770hwi;
import X.C1DEE;
import X.C2252511CzG;
import X.InterfaceC1225400hst;
import X.InterfaceC1227510hwI;
import X.InterfaceC1227520hwJ;
import X.InterfaceC1227530hwK;
import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.Interpolator;
import android.view.animation.TranslateAnimation;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.math.MathUtils;
import androidx.core.view.NestedScrollingChild;
import androidx.core.view.ViewCompat;
import androidx.core.view.animation.PathInterpolatorCompat;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.ECHybridExtensionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DetailPagePanelAnimChangeExperiment;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DetailPagePanelCloseSpeedExperiment;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DetailPagePanelOpenSpeedExperiment;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DppAIPanelExp;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DppPrefExp;
import com.ss.android.ugc.aweme.feed.detail_page_panel.ui.DetailPagePanelLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS551S0200000_26;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public final class DetailPagePanelLayout extends CoordinatorLayout implements C1DEE {
    public static final /* synthetic */ int V0 = 0;
    public boolean A;
    public boolean B;
    public int C;
    public int D;
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public int H0;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public int f9869J;
    public float K;
    public int L;
    public boolean L0;
    public int M;
    public Function1<? super Integer, Unit> N;

    /* renamed from: O, reason: collision with root package name */
    public int f9870O;
    public final HashSet<InterfaceC1227510hwI> P;
    public boolean P0;
    public DetailPagePanelState Q;
    public DetailPagePanelState R;
    public DetailPagePanelState S;
    public boolean T;
    public final Set<InterfaceC1227520hwJ> U;
    public final Set<InterfaceC1225400hst> V;
    public Interpolator W;
    public int a;
    public float b;
    public final int c;
    public final int d;
    public View e;
    public RecyclerView f;
    public NestedScrollView g;
    public float h;
    public float i;
    public float j;
    public boolean k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f9871m;
    public final int n;
    public boolean o;
    public final Lazy p;
    public final C1227400hw7 q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f9872t;
    public boolean u;
    public int v;
    public final TranslateAnimation w;
    public boolean x;
    public boolean y;
    public int z;

    public final InterfaceC1227530hwK getRecyclerViewPositionCallBack() {
        return null;
    }

    public final void setRecyclerViewPositionCallBack(InterfaceC1227530hwK interfaceC1227530hwK) {
    }

    @Override // X.C1DEE
    public final Object za() {
        return this;
    }

    public final int getClosePanelDuration() {
        return this.D;
    }

    public final float getCollapsedHeight() {
        return this.K;
    }

    public final boolean getDefaultFullScreen() {
        return this.F;
    }

    public final boolean getEnableRightSwipeQuit() {
        return this.A;
    }

    public final boolean getEnableSlideUpAction() {
        return this.x;
    }

    public final boolean getEnableSlideWhenFix() {
        return this.H;
    }

    public final boolean getFixInCollapsedMode() {
        return this.G;
    }

    public final int getFollowThreshold() {
        return this.M;
    }

    public final int getFreeScrollMaxY() {
        return this.z;
    }

    public final boolean getFreeScrollTitle() {
        return this.y;
    }

    public final int getMaxSettleDuration() {
        return this.v;
    }

    public final Function1<Integer, Unit> getOnRecycleViewCalc() {
        return this.N;
    }

    public final int getOpenPanelDuration() {
        return this.C;
    }

    public final int getPanelExpandHeight() {
        return this.f9869J;
    }

    public final RecyclerView getRecyclerView() {
        return this.f;
    }

    public final boolean getSkipCollapsed() {
        return this.E;
    }

    public final boolean getSlideUpDisableEntrance() {
        return this.B;
    }

    public final int getSnapDuration() {
        return this.L;
    }

    public Interpolator getSnapInterpolator() {
        return this.W;
    }

    public int getSnapTimeCoefficient() {
        return this.H0;
    }

    public final DetailPagePanelState getState() {
        return this.Q;
    }

    public final DetailPagePanelState getStateBeforeUnSettled() {
        return this.S;
    }

    public final DetailPagePanelState getTargetState() {
        return this.R;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class DetailPagePanelState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ DetailPagePanelState[] $VALUES;
        public static final DetailPagePanelState STATE_COLLAPSED;
        public static final DetailPagePanelState STATE_DRAGGING;
        public static final DetailPagePanelState STATE_EXPANDED;
        public static final DetailPagePanelState STATE_HIDDEN;
        public static final DetailPagePanelState STATE_HOLD;
        public static final DetailPagePanelState STATE_SETTLING;

        public static EnumEntries<DetailPagePanelState> getEntries() {
            return $ENTRIES;
        }

        public static DetailPagePanelState[] values() {
            return (DetailPagePanelState[]) $VALUES.clone();
        }

        static {
            DetailPagePanelState detailPagePanelState = new DetailPagePanelState("STATE_HIDDEN", 0);
            STATE_HIDDEN = detailPagePanelState;
            DetailPagePanelState detailPagePanelState2 = new DetailPagePanelState("STATE_DRAGGING", 1);
            STATE_DRAGGING = detailPagePanelState2;
            DetailPagePanelState detailPagePanelState3 = new DetailPagePanelState("STATE_COLLAPSED", 2);
            STATE_COLLAPSED = detailPagePanelState3;
            DetailPagePanelState detailPagePanelState4 = new DetailPagePanelState("STATE_SETTLING", 3);
            STATE_SETTLING = detailPagePanelState4;
            DetailPagePanelState detailPagePanelState5 = new DetailPagePanelState("STATE_EXPANDED", 4);
            STATE_EXPANDED = detailPagePanelState5;
            DetailPagePanelState detailPagePanelState6 = new DetailPagePanelState("STATE_HOLD", 5);
            STATE_HOLD = detailPagePanelState6;
            DetailPagePanelState[] detailPagePanelStateArr = {detailPagePanelState, detailPagePanelState2, detailPagePanelState3, detailPagePanelState4, detailPagePanelState5, detailPagePanelState6};
            $VALUES = detailPagePanelStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(detailPagePanelStateArr);
        }

        public static DetailPagePanelState valueOf(String str) {
            return (DetailPagePanelState) Enum.valueOf(DetailPagePanelState.class, str);
        }

        public DetailPagePanelState(String str, int i) {
        }
    }

    private final OverScroller getInScroller() {
        return (OverScroller) this.s.getValue();
    }

    private final OverScroller getOutScroller() {
        return (OverScroller) this.f9872t.getValue();
    }

    private final OverScroller getPathScroller() {
        return (OverScroller) this.r.getValue();
    }

    public final boolean getEnableFollow() {
        if (this.G) {
            return false;
        }
        return this.I;
    }

    @Override // X.C1DEE
    public Activity getOwnerActivity() {
        return ECHybridExtensionsKt.findActivity(getContext());
    }

    public final View getPanelContainer() {
        if (this.e == null) {
            this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, this.c);
        }
        return this.e;
    }

    public final Interpolator getPathInterpolator() {
        return (Interpolator) this.p.getValue();
    }

    @Override // X.C1DEE
    public final boolean isShowing() {
        if (this.Q != DetailPagePanelState.STATE_HIDDEN) {
            return true;
        }
        return false;
    }

    static {
        Math.log(0.78d);
        Math.log(0.9d);
    }

    private final int getWrappedScrollViewMaxScroll() {
        if (this.z > 0 && C1227480hwF.LIZ(this.Q) && !this.G) {
            return this.z;
        }
        return getRecyclerViewToPanelDistance();
    }

    public final int getExpandOffset() {
        int height;
        if (this.a < 0) {
            int height2 = getHeight();
            View panelContainer = getPanelContainer();
            if (panelContainer != null) {
                height = panelContainer.getHeight();
            } else {
                height = 0;
            }
            this.a = height2 - height;
        }
        return this.a;
    }

    public final NestedScrollView getRecyclerViewContainer() {
        if (this.g == null) {
            this.g = (NestedScrollView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, this.d);
        }
        return this.g;
    }

    public final float getCollapsedOffset() {
        if (this.G) {
            return getHeight() - this.K;
        }
        if (this.b < 0.0f) {
            this.b = getHeight() - this.K;
        }
        return this.b;
    }

    public final int getRecyclerViewToPanelDistance() {
        if (this.f9870O < 0) {
            View panelContainer = getPanelContainer();
            if (panelContainer == null) {
                return this.f9870O;
            }
            RecyclerView recyclerView = this.f;
            if (recyclerView == null) {
                return this.f9870O;
            }
            int i = C1227770hwi.LIZIZ(recyclerView, panelContainer)[1];
            this.f9870O = i;
            Function1<? super Integer, Unit> function1 = this.N;
            if (function1 != null) {
                function1.invoke(Integer.valueOf(i));
            }
        }
        return this.f9870O;
    }

    @Override // android.view.View
    public final void computeScroll() {
        DetailPagePanelState detailPagePanelState;
        super.computeScroll();
        if (!getEnableFollow() || this.Q != DetailPagePanelState.STATE_HOLD || !this.o) {
            return;
        }
        Integer numValueOf = null;
        if (this.q.LJII()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("computeScroll : continueSettling, top = ");
            View panelContainer = getPanelContainer();
            if (panelContainer != null) {
                numValueOf = Integer.valueOf(panelContainer.getTop());
            }
            sb.append(numValueOf);
            C1070760drT.LIZ("DetailPagePanelLayout", StringBuilderCache.release(sb), true);
            invalidate();
            return;
        }
        View panelContainer2 = getPanelContainer();
        if (panelContainer2 != null) {
            int top = panelContainer2.getTop();
            if (LJIIIZ(top)) {
                detailPagePanelState = DetailPagePanelState.STATE_COLLAPSED;
            } else if (top + getRecyclerViewToPanelDistance() <= this.M) {
                detailPagePanelState = DetailPagePanelState.STATE_EXPANDED;
            } else {
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("computeScroll : top = ");
            View panelContainer3 = getPanelContainer();
            if (panelContainer3 != null) {
                numValueOf = Integer.valueOf(panelContainer3.getTop());
            }
            sb2.append(numValueOf);
            sb2.append(", target = ");
            sb2.append(detailPagePanelState);
            C1070760drT.LIZ("DetailPagePanelLayout", StringBuilderCache.release(sb2), true);
            LIZIZ(this, detailPagePanelState, true, null, null, false, 28);
            this.o = false;
        }
    }

    public final void setClosePanelDuration(int i) {
        this.D = i;
    }

    public final void setEnableFollow(boolean z) {
        this.I = z;
    }

    public final void setEnableRightSwipeQuit(boolean z) {
        this.A = z;
    }

    public final void setEnableSlideUpAction(boolean z) {
        this.x = z;
    }

    public final void setEnableSlideWhenFix(boolean z) {
        this.H = z;
    }

    public final void setFixInCollapsedMode(boolean z) {
        this.G = z;
    }

    public final void setFollowThreshold(int i) {
        this.M = i;
    }

    public final void setFreeScrollMaxY(int i) {
        this.z = i;
    }

    public final void setFreeScrollTitle(boolean z) {
        this.y = z;
    }

    public final void setMaxSettleDuration(int i) {
        this.v = i;
    }

    public final void setOnRecycleViewCalc(Function1<? super Integer, Unit> function1) {
        this.N = function1;
    }

    public final void setOpenPanelDuration(int i) {
        this.C = i;
    }

    public final void setPanelExpandHeight(int i) {
        this.f9869J = i;
    }

    public final void setRecyclerView(RecyclerView recyclerView) {
        this.f = recyclerView;
    }

    public final void setRecyclerViewToPanelDistance(int i) {
        this.f9870O = i;
    }

    public final void setSkipCollapsed(boolean z) {
        this.E = z;
    }

    public final void setSlideUpDisableEntrance(boolean z) {
        this.B = z;
    }

    public final void setSnapDuration(int i) {
        this.L = i;
    }

    public void setSnapInterpolator(Interpolator interpolator) {
        this.W = interpolator;
    }

    public void setSnapTimeCoefficient(int i) {
        this.H0 = i;
    }

    public final boolean LJIIIZ(int i) {
        if (i >= getCollapsedOffset()) {
            return true;
        }
        return false;
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i) {
        View panelContainer = getPanelContainer();
        if (panelContainer != null) {
            return panelContainer.canScrollVertically(i);
        }
        return false;
    }

    public final void LIZ(InterfaceC1227510hwI callBack) {
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        if (!this.P.contains(callBack)) {
            this.P.add(callBack);
        }
    }

    public final void LJIIJJI(InterfaceC1227510hwI callBack) {
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        if (this.P.contains(callBack)) {
            this.P.remove(callBack);
        }
    }

    public final void setDefaultFullScreen(boolean z) {
        this.F = z;
        if (z) {
            LIZIZ(this, DetailPagePanelState.STATE_EXPANDED, false, null, null, false, 28);
        }
    }

    public final void LIZJ(int i) {
        if (this.Q == DetailPagePanelState.STATE_SETTLING) {
            return;
        }
        if (getRecyclerViewToPanelDistance() + i <= this.M) {
            DetailPagePanelState detailPagePanelState = this.Q;
            DetailPagePanelState detailPagePanelState2 = DetailPagePanelState.STATE_EXPANDED;
            if (detailPagePanelState != detailPagePanelState2) {
                LIZIZ(this, detailPagePanelState2, false, null, null, false, 28);
                return;
            }
            return;
        }
        if (LJIIIZ(i) || this.R == DetailPagePanelState.STATE_HIDDEN) {
            return;
        }
        DetailPagePanelState detailPagePanelState3 = this.Q;
        DetailPagePanelState detailPagePanelState4 = DetailPagePanelState.STATE_HOLD;
        if (detailPagePanelState3 == detailPagePanelState4) {
            return;
        }
        LIZIZ(this, detailPagePanelState4, false, null, null, false, 28);
    }

    public final int LIZLLL(int i) {
        NestedScrollView recyclerViewContainer = getRecyclerViewContainer();
        if (recyclerViewContainer == null) {
            return 0;
        }
        int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(recyclerViewContainer);
        if (i > 0) {
            return Math.max(Math.min(getWrappedScrollViewMaxScroll() - iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY, i), 0);
        }
        if (i >= 0) {
            return 0;
        }
        if (this.x && this.B && this.Q == DetailPagePanelState.STATE_EXPANDED) {
            return 0;
        }
        return Math.max(i, -iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY);
    }

    public final DetailPagePanelState LJII(float f) {
        float f2 = 2;
        float collapsedOffset = getCollapsedOffset() / f2;
        float height = getHeight() - ((getHeight() - getCollapsedOffset()) / f2);
        if (f < collapsedOffset) {
            return DetailPagePanelState.STATE_EXPANDED;
        }
        if (f < height && !this.E && !this.T) {
            return DetailPagePanelState.STATE_COLLAPSED;
        }
        return DetailPagePanelState.STATE_HIDDEN;
    }

    public final void setCollapsedHeight(float f) {
        View panelContainer;
        this.K = f;
        this.b = getHeight() - f;
        if (this.Q != DetailPagePanelState.STATE_COLLAPSED || (panelContainer = getPanelContainer()) == null) {
            return;
        }
        ViewCompat.offsetTopAndBottom(panelContainer, (int) (getCollapsedOffset() - panelContainer.getTop()));
    }

    public final void LJ(int i) {
        float collapsedOffset;
        float collapsedOffset2;
        float expandOffset;
        float fFloatValue;
        if (this.G && i < getCollapsedOffset()) {
            return;
        }
        if (getEnableFollow()) {
            collapsedOffset = getCollapsedOffset() - i;
            collapsedOffset2 = getHeight();
            expandOffset = getCollapsedOffset();
        } else {
            float f = i;
            if (f >= getCollapsedOffset()) {
                collapsedOffset = getCollapsedOffset() - f;
                collapsedOffset2 = getHeight();
                expandOffset = getCollapsedOffset();
            } else {
                collapsedOffset = getCollapsedOffset() - f;
                collapsedOffset2 = getCollapsedOffset();
                expandOffset = getExpandOffset();
            }
        }
        Float fValueOf = Float.valueOf(collapsedOffset / (collapsedOffset2 - expandOffset));
        float fFloatValue2 = fValueOf.floatValue();
        if (!Float.isInfinite(fFloatValue2) && !Float.isNaN(fFloatValue2)) {
            fFloatValue = fValueOf.floatValue();
        } else {
            fFloatValue = -1.0f;
        }
        Iterator<InterfaceC1227510hwI> it = this.P.iterator();
        while (it.hasNext()) {
            it.next().LIZLLL(fFloatValue);
        }
    }

    public final int LJFF(int i) {
        boolean z;
        RecyclerView recyclerView;
        if (this.Q == DetailPagePanelState.STATE_DRAGGING) {
            return i;
        }
        NestedScrollView recyclerViewContainer = getRecyclerViewContainer();
        if (recyclerViewContainer == null) {
            return 0;
        }
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(recyclerViewContainer) >= getWrappedScrollViewMaxScroll()) {
            z = true;
        } else {
            z = false;
        }
        this.f9871m = z;
        if (i < 0 && (recyclerView = this.f) != null && !recyclerView.canScrollVertically(-1)) {
            this.f9871m = false;
        } else {
            DetailPagePanelState detailPagePanelState = this.Q;
            if (detailPagePanelState != DetailPagePanelState.STATE_EXPANDED && !this.G) {
                this.f9871m = false;
            } else if (detailPagePanelState != DetailPagePanelState.STATE_COLLAPSED && this.G) {
                this.f9871m = false;
            }
            if (i > 0) {
                i = Math.min(i, getWrappedScrollViewMaxScroll() - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(recyclerViewContainer));
            }
        }
        if (this.f9871m) {
            return 0;
        }
        return i;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        DetailPagePanelState detailPagePanelState = this.Q;
        DetailPagePanelState detailPagePanelState2 = DetailPagePanelState.STATE_SETTLING;
        boolean z = true;
        if (detailPagePanelState == detailPagePanelState2) {
            zOnTouchEvent = true;
        } else {
            zOnTouchEvent = super.onTouchEvent(motionEvent);
        }
        if (this.F) {
            z = zOnTouchEvent;
        } else if (this.Q != detailPagePanelState2 || this.R != DetailPagePanelState.STATE_HIDDEN) {
            if (motionEvent == null) {
                z = false;
            } else {
                LJIIIIZZ(motionEvent);
            }
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.det4.ui.det21", "com_ss_android_ugc_aweme_feed_detail_page_panel_ui_DetailPagePanelLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJIIIIZZ(MotionEvent motionEvent) {
        float height;
        View panelContainer = getPanelContainer();
        if (panelContainer == null) {
            return;
        }
        if (this.Q != DetailPagePanelState.STATE_DRAGGING && motionEvent.getY() < panelContainer.getTop()) {
            return;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked == 3) {
                        this.h = -1.0f;
                        this.i = -1.0f;
                        this.j = -1.0f;
                    }
                } else {
                    float x = this.h - motionEvent.getX();
                    float y = this.i - motionEvent.getY();
                    if (x < 0.0f && LJIIJ(x, y) && this.j >= 0.0f && this.A) {
                        float x2 = motionEvent.getX() - this.j;
                        if (this.T) {
                            height = panelContainer.getHeight() / this.K;
                        } else {
                            height = 1.0f;
                        }
                        int i = (int) (x2 * height);
                        if (panelContainer.getTop() + i >= getTop() && panelContainer.getTop() + i <= getBottom()) {
                            ViewCompat.offsetTopAndBottom(panelContainer, i);
                            LJ(panelContainer.getTop());
                        }
                    }
                    if (getEnableFollow() && panelContainer.getTop() <= getHeight() - this.f9869J) {
                        if (!this.P0) {
                            this.P0 = true;
                            MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                            motionEventObtain.setAction(0);
                            View panelContainer2 = getPanelContainer();
                            if (panelContainer2 != null) {
                                panelContainer2.dispatchTouchEvent(motionEventObtain);
                                return;
                            }
                            return;
                        }
                        View panelContainer3 = getPanelContainer();
                        if (panelContainer3 == null) {
                            return;
                        }
                        panelContainer3.dispatchTouchEvent(motionEvent);
                        return;
                    }
                }
            } else {
                this.h = -1.0f;
                this.i = -1.0f;
                this.j = -1.0f;
            }
        } else {
            this.P0 = false;
            this.h = motionEvent.getX();
            this.i = motionEvent.getY();
            this.q.LIZIZ(panelContainer, motionEvent.getPointerId(motionEvent.getActionIndex()));
        }
        this.j = motionEvent.getX();
        motionEvent.getY();
        this.q.LJIIJ(motionEvent);
    }

    public final void setState(DetailPagePanelState detailPagePanelState) {
        if (this.Q != detailPagePanelState) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("state change from ");
            sb.append(this.Q);
            sb.append(" to ");
            sb.append(detailPagePanelState);
            sb.append(" targetState:");
            sb.append(this.R);
            sb.append(", stateBeforeUnSettled:");
            sb.append(this.S);
            C1070760drT.LIZ("DetailPagePanelLayout", StringBuilderCache.release(sb), true);
            if (detailPagePanelState == DetailPagePanelState.STATE_DRAGGING || detailPagePanelState == DetailPagePanelState.STATE_SETTLING) {
                DetailPagePanelState detailPagePanelState2 = this.Q;
                Intrinsics.checkNotNullParameter(detailPagePanelState2, "<this>");
                if (detailPagePanelState2 == DetailPagePanelState.STATE_HIDDEN || detailPagePanelState2 == DetailPagePanelState.STATE_COLLAPSED || detailPagePanelState2 == DetailPagePanelState.STATE_EXPANDED || detailPagePanelState2 == DetailPagePanelState.STATE_HOLD) {
                    this.S = this.Q;
                }
            }
            this.Q = detailPagePanelState;
            if (detailPagePanelState != DetailPagePanelState.STATE_HIDDEN) {
                C2252511CzG.LIZIZ.LIZIZ(this);
            }
            if (detailPagePanelState == DetailPagePanelState.STATE_SETTLING && this.x && !this.G) {
                DetailPagePanelState detailPagePanelState3 = this.R;
                DetailPagePanelState detailPagePanelState4 = DetailPagePanelState.STATE_EXPANDED;
                if (detailPagePanelState3 == detailPagePanelState4) {
                    if (this.S != detailPagePanelState4 && !getEnableFollow()) {
                        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0hwH
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                NestedScrollView recyclerViewContainer = this.a.getRecyclerViewContainer();
                                if (recyclerViewContainer != null) {
                                    recyclerViewContainer.smoothScrollTo(0, this.a.getRecyclerViewToPanelDistance(), 300);
                                }
                            }
                        });
                        if (!this.u) {
                            this.u = true;
                        }
                    }
                } else if (!this.y || !C1227480hwF.LIZ(this.S) || !C1227480hwF.LIZ(this.R) || this.u) {
                    TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0hwG
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            int freeScrollMaxY;
                            NestedScrollView recyclerViewContainer = this.a.getRecyclerViewContainer();
                            if (recyclerViewContainer != null) {
                                if (this.a.getSlideUpDisableEntrance() && this.a.getFreeScrollTitle()) {
                                    freeScrollMaxY = this.a.getFreeScrollMaxY();
                                } else {
                                    freeScrollMaxY = 0;
                                }
                                recyclerViewContainer.smoothScrollTo(0, freeScrollMaxY, 300);
                            }
                        }
                    });
                    if (this.u) {
                        this.u = false;
                    }
                }
            }
            Iterator<InterfaceC1227510hwI> it = this.P.iterator();
            while (it.hasNext()) {
                it.next().LIZIZ(detailPagePanelState);
            }
        }
    }

    public final DetailPagePanelState LJI(float f) {
        View panelContainer = getPanelContainer();
        if (panelContainer == null) {
            return DetailPagePanelState.STATE_HIDDEN;
        }
        boolean z = false;
        if (getEnableFollow()) {
            DetailPagePanelState detailPagePanelState = this.Q;
            DetailPagePanelState detailPagePanelState2 = DetailPagePanelState.STATE_HOLD;
            if (detailPagePanelState != detailPagePanelState2 && detailPagePanelState != DetailPagePanelState.STATE_DRAGGING) {
                DetailPagePanelState detailPagePanelState3 = DetailPagePanelState.STATE_EXPANDED;
                if (detailPagePanelState == detailPagePanelState3) {
                    return detailPagePanelState3;
                }
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getNextStateByTop , enableHold = ");
                sb.append(LJIIIZ(panelContainer.getTop()));
                sb.append(", top = ");
                sb.append(panelContainer.getTop());
                sb.append(", yVel = ");
                sb.append(f);
                C1070760drT.LIZ("DetailPagePanelLayout", StringBuilderCache.release(sb), true);
                if (LJIIIZ(panelContainer.getTop())) {
                    if (f == 0.0f) {
                        return LJII(panelContainer.getTop());
                    }
                    if (f < 0.0f) {
                        return DetailPagePanelState.STATE_COLLAPSED;
                    }
                    return LJII(panelContainer.getTop() + f);
                }
                return detailPagePanelState2;
            }
        }
        if (f < 0.0f) {
            return DetailPagePanelState.STATE_EXPANDED;
        }
        if (f == 0.0f) {
            z = true;
        }
        if (z) {
            if (this.S == DetailPagePanelState.STATE_COLLAPSED) {
                if (panelContainer.getTop() <= getCollapsedOffset()) {
                    return DetailPagePanelState.STATE_EXPANDED;
                }
                float top = panelContainer.getTop() + 50.0f;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("getNextStateByTop = ");
                sb2.append(top);
                sb2.append(", top = ");
                sb2.append(panelContainer.getTop());
                sb2.append(", yVel = ");
                sb2.append(f);
                C1070760drT.LIZ("DetailPagePanelLayout", StringBuilderCache.release(sb2), true);
                return LJII(top);
            }
            return LJII(panelContainer.getTop());
        }
        if (this.S == DetailPagePanelState.STATE_EXPANDED) {
            return DetailPagePanelState.STATE_COLLAPSED;
        }
        float top2 = panelContainer.getTop() + f;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("getNextStateByTop = ");
        sb3.append(top2);
        sb3.append(", top = ");
        sb3.append(panelContainer.getTop());
        sb3.append(", yVel = ");
        sb3.append(f);
        C1070760drT.LIZ("DetailPagePanelLayout", StringBuilderCache.release(sb3), true);
        return LJII(top2);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0051  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r11) {
        /*
            Method dump skipped, instructions count: 431
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.detail_page_panel.ui.DetailPagePanelLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DetailPagePanelLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.view.View
    public final void scrollTo(int i, int i2) {
        NestedScrollView recyclerViewContainer = getRecyclerViewContainer();
        if (recyclerViewContainer == null) {
            return;
        }
        scrollBy(i, i2 - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(recyclerViewContainer));
    }

    public final boolean LJIIJ(float f, float f2) {
        if (Math.abs(f) > this.n && Math.abs(f) * 0.5f > Math.abs(f2)) {
            return true;
        }
        return false;
    }

    @Override // android.view.View
    public final void scrollBy(int i, int i2) {
        NestedScrollView recyclerViewContainer;
        int iLJFF = LJFF(i2);
        if (iLJFF != 0 && (recyclerViewContainer = getRecyclerViewContainer()) != null) {
            recyclerViewContainer.scrollBy(0, iLJFF);
        }
        RecyclerView recyclerView = this.f;
        if (recyclerView != null) {
            recyclerView.scrollBy(0, i2 - iLJFF);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout, androidx.core.view.NestedScrollingParent2
    public final void onStopNestedScroll(View target, int i) {
        Intrinsics.checkNotNullParameter(target, "target");
        if (!this.k) {
            Iterator it = ((HashSet) this.V).iterator();
            while (it.hasNext()) {
                ((InterfaceC1225400hst) it.next()).onScrollStop();
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStopNestedScroll : yvel=");
        sb.append(this.l);
        sb.append(", current state = ");
        sb.append(this.Q);
        C1070760drT.LIZ("DetailPagePanelLayout", StringBuilderCache.release(sb), true);
        DetailPagePanelState detailPagePanelStateLJI = LJI((-this.l) * 50.0f);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onStopNestedScroll: ");
        sb2.append(detailPagePanelStateLJI);
        C1070760drT.LIZ("DetailPagePanelLayout", StringBuilderCache.release(sb2), true);
        this.k = false;
        LIZIZ(this, detailPagePanelStateLJI, true, new ALambdaS857S0100000_26(this, 276), null, false, 24);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout
    public final void onLayoutChild(View child, int i) {
        Intrinsics.checkNotNullParameter(child, "child");
        if (Intrinsics.areEqual(child, getPanelContainer()) && !this.F) {
            if (this.G && !this.H) {
                int bottom = child.getBottom();
                int y = (int) child.getY();
                int height = child.getHeight();
                super.onLayoutChild(child, i);
                int i2 = C1227450hwC.LIZ[this.Q.ordinal()];
                if (i2 != 1) {
                    if (i2 != 3) {
                        ViewCompat.offsetTopAndBottom(child, bottom - child.getBottom());
                    } else {
                        ViewCompat.offsetTopAndBottom(child, getHeight());
                    }
                } else {
                    ViewCompat.offsetTopAndBottom(child, getHeight() - child.getHeight());
                }
                if (y != ((int) child.getY())) {
                    LJ((int) child.getY());
                }
                if (child.getHeight() != height) {
                    setCollapsedHeight(child.getHeight());
                    return;
                }
                return;
            }
            int top = child.getTop();
            this.f9870O = -1;
            try {
                super.onLayoutChild(child, i);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.det4.ui.det21", "olaychi1", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            int i3 = C1227450hwC.LIZ[this.Q.ordinal()];
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        ViewCompat.offsetTopAndBottom(child, top - child.getTop());
                    } else {
                        ViewCompat.offsetTopAndBottom(child, getHeight());
                    }
                } else if (DppAIPanelExp.LIZLLL()) {
                    ViewCompat.offsetTopAndBottom(child, top - child.getTop());
                } else {
                    ViewCompat.offsetTopAndBottom(child, getExpandOffset());
                }
            } else {
                ViewCompat.offsetTopAndBottom(child, (int) getCollapsedOffset());
            }
            getRecyclerViewToPanelDistance();
            return;
        }
        super.onLayoutChild(child, i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DetailPagePanelLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        float screenHeight = ScreenUtils.getScreenHeight(context);
        this.a = -1;
        this.b = -1.0f;
        this.c = R.id.fz8;
        this.d = R.id.f0a;
        this.h = -1.0f;
        this.i = -1.0f;
        this.j = -1.0f;
        this.n = ViewConfiguration.get(context).getScaledTouchSlop();
        ViewConfiguration.getScrollFriction();
        context.getResources().getDisplayMetrics();
        AbstractC1227330hw0 abstractC1227330hw0 = new AbstractC1227330hw0() { // from class: com.ss.android.ugc.aweme.feed.detail_page_panel.ui.DetailPagePanelLayout$dragCallback$1
            @Override // X.AbstractC1227330hw0
            public final void LIZLLL(int i2) {
                if (i2 == 0) {
                    Iterator it = ((HashSet) this.LIZ.V).iterator();
                    while (it.hasNext()) {
                        ((InterfaceC1225400hst) it.next()).onScrollStop();
                    }
                }
                if (this.LIZ.getState() != DetailPagePanelLayout.DetailPagePanelState.STATE_HOLD && i2 == 1) {
                    DetailPagePanelLayout.DetailPagePanelState state = this.LIZ.getState();
                    DetailPagePanelLayout.DetailPagePanelState detailPagePanelState = DetailPagePanelLayout.DetailPagePanelState.STATE_DRAGGING;
                    if (state != detailPagePanelState) {
                        this.LIZ.setState(detailPagePanelState);
                    }
                }
            }

            @Override // X.AbstractC1227330hw0
            public final boolean LJI(View child, int i2) {
                Intrinsics.checkNotNullParameter(child, "child");
                return Intrinsics.areEqual(child, this.LIZ.getPanelContainer());
            }

            @Override // X.AbstractC1227330hw0
            public final int LIZ(View child, int i2, int i3) {
                Intrinsics.checkNotNullParameter(child, "child");
                return child.getLeft();
            }

            @Override // X.AbstractC1227330hw0
            public final int LIZIZ(View child, int i2, int i3) {
                Intrinsics.checkNotNullParameter(child, "child");
                if (this.LIZ.getFixInCollapsedMode()) {
                    return MathUtils.clamp(i2, this.LIZ.getHeight() - child.getHeight(), this.LIZ.getHeight());
                }
                if (this.LIZ.getEnableFollow()) {
                    return MathUtils.clamp(i2, this.LIZ.getHeight() - this.LIZ.getPanelExpandHeight(), this.LIZ.getHeight());
                }
                return MathUtils.clamp(i2, this.LIZ.getExpandOffset(), this.LIZ.getHeight());
            }

            @Override // X.AbstractC1227330hw0
            public final void LJFF(View releasedChild, float f, float f2) {
                Intrinsics.checkNotNullParameter(releasedChild, "releasedChild");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onViewReleased : yvel=");
                sb.append(f2);
                sb.append(", xvel = ");
                sb.append(f);
                C1070760drT.LIZ("DetailPagePanelLayout", StringBuilderCache.release(sb), true);
                DetailPagePanelLayout detailPagePanelLayout = this.LIZ;
                float f3 = -f;
                float f4 = -f2;
                if (f3 < 0.0f) {
                    if (detailPagePanelLayout.LJIIJ(f3, f4) && this.LIZ.getEnableRightSwipeQuit()) {
                        C1070760drT.LIZ("DetailPagePanelLayout", "onViewReleased: RightSwipe", true);
                        DetailPagePanelLayout.LIZIZ(this.LIZ, DetailPagePanelLayout.DetailPagePanelState.STATE_HIDDEN, true, null, null, false, 28);
                        return;
                    }
                } else {
                    detailPagePanelLayout.getClass();
                }
                DetailPagePanelLayout.DetailPagePanelState detailPagePanelStateLJI = this.LIZ.LJI(f2);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onViewReleased : ");
                sb2.append(detailPagePanelStateLJI);
                C1070760drT.LIZ("DetailPagePanelLayout", StringBuilderCache.release(sb2), true);
                DetailPagePanelLayout detailPagePanelLayout2 = this.LIZ;
                DetailPagePanelLayout.LIZIZ(detailPagePanelLayout2, detailPagePanelStateLJI, true, new ALambdaS551S0200000_26(detailPagePanelLayout2, detailPagePanelStateLJI, 23), null, false, 24);
            }

            @Override // X.AbstractC1227330hw0
            public final void LJ(View changedView, int i2, int i3, int i4, int i5) {
                Intrinsics.checkNotNullParameter(changedView, "changedView");
                this.LIZ.LJ(i3);
                if (this.LIZ.getEnableFollow()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onViewPositionChanged, top: ");
                    sb.append(i3);
                    sb.append(", collapsedOffset: ");
                    sb.append(this.LIZ.getCollapsedOffset());
                    sb.append(", state = ");
                    sb.append(this.LIZ.getState());
                    C1070760drT.LIZIZ(StringBuilderCache.release(sb), true);
                    this.LIZ.LIZJ(i3);
                }
            }
        };
        this.p = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(315));
        C1227400hw7 c1227400hw7 = new C1227400hw7(getContext(), this, abstractC1227330hw0, getPathInterpolator());
        c1227400hw7.LJIL = 0.4f;
        this.q = c1227400hw7;
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS551S0200000_26(context, this, 24));
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(context, 390));
        this.f9872t = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(context, 391));
        this.v = 300;
        TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 1.0f, 1, 0.0f);
        translateAnimation.setInterpolator(PathInterpolatorCompat.create(0.42f, 0.0f, 0.58f, 1.0f));
        translateAnimation.setDuration(this.v);
        this.w = translateAnimation;
        this.z = -1;
        this.C = DetailPagePanelOpenSpeedExperiment.LIZ();
        this.D = DetailPagePanelCloseSpeedExperiment.LIZ();
        this.f9869J = -1;
        this.K = screenHeight / 2;
        this.L = 250;
        this.M = 420;
        this.f9870O = -1;
        this.P = new HashSet<>();
        this.Q = DetailPagePanelState.STATE_HIDDEN;
        this.R = DetailPagePanelState.STATE_COLLAPSED;
        this.U = new HashSet();
        this.V = new HashSet();
        this.H0 = 300;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00e4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ef  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onNestedPreFling(android.view.View r13, float r14, float r15) {
        /*
            Method dump skipped, instructions count: 245
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.detail_page_panel.ui.DetailPagePanelLayout.onNestedPreFling(android.view.View, float, float):boolean");
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout, androidx.core.view.NestedScrollingParent2
    public final boolean onStartNestedScroll(View child, View target, int i, int i2) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        if ((target instanceof NestedScrollingChild) && (i & 2) != 0) {
            return true;
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout, androidx.core.view.NestedScrollingParent2
    public final void onNestedPreScroll(View target, int i, int i2, int[] consumed, int i3) {
        View panelContainer;
        View panelContainer2;
        RecyclerView recyclerView;
        View panelContainer3;
        View panelContainer4;
        View panelContainer5;
        int recyclerViewToPanelDistance;
        RecyclerView recyclerView2;
        Integer enableNestScrollOpt;
        int height;
        View panelContainer6;
        RecyclerView recyclerView3;
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(consumed, "consumed");
        super.onNestedPreScroll(target, i, i2, consumed, i3);
        NestedScrollView recyclerViewContainer = getRecyclerViewContainer();
        if (recyclerViewContainer == null || (panelContainer = getPanelContainer()) == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onNestedPreScroll: type:");
        sb.append(i3);
        sb.append(", dy:");
        sb.append(i2);
        sb.append(", consumed:");
        sb.append(consumed[1]);
        sb.append(", current state:");
        sb.append(this.Q);
        C1070760drT.LIZ("DetailPagePanelLayout", StringBuilderCache.release(sb), true);
        this.o = false;
        if (i3 == 1) {
            NestedScrollView recyclerViewContainer2 = getRecyclerViewContainer();
            if (recyclerViewContainer2 != null && (panelContainer6 = getPanelContainer()) != null) {
                DetailPagePanelState detailPagePanelState = this.Q;
                DetailPagePanelState detailPagePanelState2 = DetailPagePanelState.STATE_COLLAPSED;
                if (detailPagePanelState == detailPagePanelState2) {
                    if (this.G) {
                        int iLIZLLL = LIZLLL(i2);
                        if (iLIZLLL > 0) {
                            consumed[1] = consumed[1] + iLIZLLL;
                            recyclerViewContainer2.scrollBy(0, iLIZLLL);
                        }
                        Iterator<InterfaceC1227510hwI> it = this.P.iterator();
                        while (it.hasNext()) {
                            it.next().LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(recyclerViewContainer2));
                        }
                    } else {
                        int iLIZLLL2 = LIZLLL(i2);
                        if (iLIZLLL2 != i2) {
                            consumed[1] = consumed[1] + (i2 - iLIZLLL2);
                        }
                    }
                } else if (getEnableFollow()) {
                    int i4 = C1227450hwC.LIZ[this.Q.ordinal()];
                    if (i4 != 2) {
                        if (i4 == 4) {
                            int top = panelContainer6.getTop();
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("handlePreScrollWhenFling, STATE_HOLD: top = ");
                            sb2.append(top);
                            C1070760drT.LIZ("DetailPagePanelLayout", StringBuilderCache.release(sb2), true);
                            if (getRecyclerViewToPanelDistance() + top <= this.M) {
                                LIZIZ(this, DetailPagePanelState.STATE_EXPANDED, false, null, null, false, 28);
                                this.L0 = true;
                            } else if (LJIIIZ(top)) {
                                LIZIZ(this, detailPagePanelState2, false, null, null, false, 28);
                            } else {
                                this.l = i2;
                                ViewCompat.offsetTopAndBottom(panelContainer6, -i2);
                                LJ(top);
                                consumed[1] = consumed[1] + i2;
                            }
                        }
                    } else if (!this.L0) {
                        int top2 = panelContainer6.getTop();
                        if (i2 < 0 && ((recyclerView3 = this.f) == null || !recyclerView3.canScrollVertically(-1))) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("handlePreScrollWhenFling, STATE_EXPANDED: top = ");
                            sb3.append(top2);
                            C1070760drT.LIZ("DetailPagePanelLayout", StringBuilderCache.release(sb3), true);
                            setState(DetailPagePanelState.STATE_HOLD);
                            this.l = i2;
                            ViewCompat.offsetTopAndBottom(panelContainer6, -i2);
                            LJ(top2);
                            consumed[1] = consumed[1] + i2;
                        }
                    }
                }
            }
        } else {
            DetailPagePanelState detailPagePanelState3 = this.Q;
            if (detailPagePanelState3 == DetailPagePanelState.STATE_EXPANDED) {
                NestedScrollView recyclerViewContainer3 = getRecyclerViewContainer();
                if (recyclerViewContainer3 != null && (panelContainer5 = getPanelContainer()) != null) {
                    int iLJFF = LJFF(i2);
                    if (iLJFF != 0) {
                        if (this.x && this.B) {
                            recyclerViewToPanelDistance = getRecyclerViewToPanelDistance();
                        } else {
                            recyclerViewToPanelDistance = 0;
                        }
                        if (!getEnableFollow() || (i2 <= 0 && ((recyclerView2 = this.f) == null || !recyclerView2.canScrollVertically(-1)))) {
                            if (!this.F && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(recyclerViewContainer3) + iLJFF <= recyclerViewToPanelDistance) {
                                int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(recyclerViewContainer3) - recyclerViewToPanelDistance, 0) + iLJFF;
                                recyclerViewContainer3.scrollTo(0, recyclerViewToPanelDistance);
                                this.l = iLJFF;
                                this.k = true;
                                if (getEnableFollow()) {
                                    LIZJ(panelContainer5.getTop() - iLJFF);
                                    ViewCompat.offsetTopAndBottom(panelContainer5, -iCoerceAtLeast);
                                } else {
                                    setState(DetailPagePanelState.STATE_DRAGGING);
                                    ViewCompat.offsetTopAndBottom(panelContainer5, -RangesKt___RangesKt.coerceAtMost(iCoerceAtLeast, panelContainer5.getTop() - getExpandOffset()));
                                }
                                LJ(panelContainer5.getTop());
                            } else {
                                recyclerViewContainer3.scrollBy(0, iLJFF);
                            }
                            consumed[1] = consumed[1] + iLJFF;
                        }
                    } else {
                        consumed[1] = consumed[1] + iLJFF;
                    }
                }
            } else {
                DetailPagePanelState detailPagePanelState4 = DetailPagePanelState.STATE_COLLAPSED;
                if (detailPagePanelState3 == detailPagePanelState4) {
                    NestedScrollView recyclerViewContainer4 = getRecyclerViewContainer();
                    if (recyclerViewContainer4 != null && (panelContainer4 = getPanelContainer()) != null) {
                        int iLJFF2 = LJFF(i2);
                        int iLIZLLL3 = LIZLLL(iLJFF2);
                        if ((this.G && iLJFF2 >= 0) || (!getEnableFollow() && ((!this.y && i2 >= 0) || (iLJFF2 == i2 && iLIZLLL3 == iLJFF2)))) {
                            recyclerViewContainer4.scrollBy(0, iLJFF2);
                            Iterator<InterfaceC1227510hwI> it2 = this.P.iterator();
                            while (it2.hasNext()) {
                                it2.next().LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(recyclerViewContainer4));
                            }
                        } else {
                            this.l = iLJFF2;
                            this.k = true;
                            if (getEnableFollow()) {
                                ViewCompat.offsetTopAndBottom(panelContainer4, -iLJFF2);
                                LIZJ(panelContainer4.getTop() - iLJFF2);
                            } else {
                                recyclerViewContainer4.scrollBy(0, iLJFF2);
                                ViewCompat.offsetTopAndBottom(panelContainer4, -(i2 - iLJFF2));
                                setState(DetailPagePanelState.STATE_DRAGGING);
                            }
                            LJ(panelContainer4.getTop());
                        }
                        consumed[1] = consumed[1] + iLJFF2;
                    }
                } else {
                    DetailPagePanelState detailPagePanelState5 = DetailPagePanelState.STATE_DRAGGING;
                    if (detailPagePanelState3 == detailPagePanelState5) {
                        if (getRecyclerViewContainer() != null && (panelContainer3 = getPanelContainer()) != null) {
                            if (this.G && panelContainer3.getTop() <= getCollapsedOffset() && i2 > 0) {
                                LIZIZ(this, detailPagePanelState4, false, null, null, false, 28);
                            } else {
                                this.l = i2;
                                this.k = true;
                                setState(detailPagePanelState5);
                                ViewCompat.offsetTopAndBottom(panelContainer3, -RangesKt___RangesKt.coerceAtMost(i2, panelContainer3.getTop() - getExpandOffset()));
                                LJ(panelContainer3.getTop());
                                consumed[1] = consumed[1] + i2;
                            }
                        }
                    } else if (detailPagePanelState3 == DetailPagePanelState.STATE_HOLD) {
                        if (getRecyclerViewContainer() != null && (panelContainer2 = getPanelContainer()) != null && getEnableFollow() && (i2 >= 0 || (recyclerView = this.f) == null || !recyclerView.canScrollVertically(-1))) {
                            this.l = i2;
                            this.k = true;
                            ViewCompat.offsetTopAndBottom(panelContainer2, -i2);
                            LIZJ(panelContainer2.getTop());
                            LJ(panelContainer2.getTop());
                            consumed[1] = consumed[1] + i2;
                        }
                    } else {
                        this.l = i2;
                        this.k = true;
                        setState(detailPagePanelState5);
                        ViewCompat.offsetTopAndBottom(panelContainer, -RangesKt___RangesKt.coerceAtMost(i2, panelContainer.getTop() - getExpandOffset()));
                        LJ(panelContainer.getTop());
                        consumed[1] = consumed[1] + i2;
                    }
                }
            }
        }
        if (DppPrefExp.LIZ() && (enableNestScrollOpt = ((DppPrefExp.Config) DppPrefExp.LIZIZ.getValue()).getEnableNestScrollOpt()) != null && enableNestScrollOpt.intValue() == 1 && panelContainer.getTop() < (height = getHeight() - panelContainer.getHeight())) {
            ViewCompat.offsetTopAndBottom(panelContainer, height - panelContainer.getTop());
            LJ(panelContainer.getTop());
        }
        if (this.Q != DetailPagePanelState.STATE_EXPANDED) {
            return;
        }
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(recyclerViewContainer) >= getRecyclerViewToPanelDistance() && !this.u) {
            this.u = true;
        } else {
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(recyclerViewContainer) >= getRecyclerViewToPanelDistance() || !this.u) {
                return;
            }
            this.u = false;
        }
    }

    public static void LIZIZ(final DetailPagePanelLayout detailPagePanelLayout, final DetailPagePanelState targetState, boolean z, Function0 function0, Function0 function02, boolean z2, int i) {
        C1227400hw7 c1227400hw7;
        C1227400hw7 c1227400hw72;
        C1227400hw7 c1227400hw73;
        float collapsedOffset;
        int expandOffset;
        final Function0 function03 = function02;
        final Function0 function04 = function0;
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            function04 = null;
        }
        if ((i & 8) != 0) {
            function03 = null;
        }
        if ((i & 16) != 0) {
            z2 = false;
        }
        detailPagePanelLayout.getClass();
        Intrinsics.checkNotNullParameter(targetState, "targetState");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeToState: nowState ");
        sb.append(detailPagePanelLayout.Q);
        sb.append(", targetState:");
        sb.append(targetState);
        C1070760drT.LIZ("DetailPagePanelLayout", StringBuilderCache.release(sb), true);
        DetailPagePanelState detailPagePanelState = DetailPagePanelState.STATE_COLLAPSED;
        if (targetState == detailPagePanelState && detailPagePanelLayout.S == DetailPagePanelState.STATE_HIDDEN) {
            C1227400hw7 c1227400hw74 = detailPagePanelLayout.q;
            if (c1227400hw74 != null) {
                c1227400hw74.LJIJJ = detailPagePanelLayout.C;
            }
        } else if (targetState == detailPagePanelState && detailPagePanelLayout.Q == DetailPagePanelState.STATE_HIDDEN) {
            C1227400hw7 c1227400hw75 = detailPagePanelLayout.q;
            if (c1227400hw75 != null) {
                c1227400hw75.LJIJJ = detailPagePanelLayout.C;
            }
            if (((Boolean) DetailPagePanelAnimChangeExperiment.LIZ.getValue()).booleanValue() && (c1227400hw73 = detailPagePanelLayout.q) != null) {
                c1227400hw73.LJIILL = detailPagePanelLayout.getInScroller();
            }
        } else if (targetState == DetailPagePanelState.STATE_HIDDEN) {
            C1227400hw7 c1227400hw76 = detailPagePanelLayout.q;
            if (c1227400hw76 != null) {
                c1227400hw76.LJIJJ = detailPagePanelLayout.D;
            }
            if (((Boolean) DetailPagePanelAnimChangeExperiment.LIZ.getValue()).booleanValue() && (c1227400hw72 = detailPagePanelLayout.q) != null) {
                c1227400hw72.LJIILL = detailPagePanelLayout.getOutScroller();
            }
        } else {
            C1227400hw7 c1227400hw77 = detailPagePanelLayout.q;
            if (c1227400hw77 != null) {
                c1227400hw77.LJIJJ = detailPagePanelLayout.v;
            }
            if (((Boolean) DetailPagePanelAnimChangeExperiment.LIZ.getValue()).booleanValue() && (c1227400hw7 = detailPagePanelLayout.q) != null) {
                c1227400hw7.LJIILL = detailPagePanelLayout.getPathScroller();
            }
        }
        if (detailPagePanelLayout.G && (targetState == detailPagePanelState || targetState == DetailPagePanelState.STATE_EXPANDED)) {
            final View panelContainer = detailPagePanelLayout.getPanelContainer();
            if (panelContainer == null) {
                detailPagePanelLayout.setState(detailPagePanelState);
                return;
            }
            int collapsedOffset2 = (int) (detailPagePanelLayout.getCollapsedOffset() + panelContainer.getHeight());
            if (!z) {
                ViewCompat.offsetTopAndBottom(panelContainer, collapsedOffset2 - panelContainer.getBottom());
                detailPagePanelLayout.LJ(panelContainer.getTop());
                detailPagePanelLayout.setState(detailPagePanelLayout.R);
                if (function04 == null) {
                    return;
                }
                function04.invoke();
                return;
            }
            DetailPagePanelState detailPagePanelState2 = detailPagePanelLayout.Q;
            DetailPagePanelState detailPagePanelState3 = DetailPagePanelState.STATE_SETTLING;
            if (detailPagePanelState2 == detailPagePanelState3) {
                return;
            }
            C1227400hw7 c1227400hw78 = detailPagePanelLayout.q;
            c1227400hw78.LJIIZILJ = panelContainer;
            c1227400hw78.LIZJ = -1;
            int bottom = panelContainer.getBottom();
            int i2 = collapsedOffset2 - bottom;
            if (i2 == 0) {
                c1227400hw78.LJIILL.abortAnimation();
                c1227400hw78.LJIILL(0);
                if (c1227400hw78.LIZ == 0 && c1227400hw78.LJIIZILJ != null) {
                    c1227400hw78.LJIIZILJ = null;
                }
                detailPagePanelLayout.setState(detailPagePanelLayout.R);
                if (function04 != null) {
                    function04.invoke();
                }
            } else {
                c1227400hw78.LJIILL.startScroll(c1227400hw78.LJIIZILJ.getLeft(), bottom, 0, i2, c1227400hw78.LJI(c1227400hw78.LJIIZILJ, 0, i2, 0, 0));
                c1227400hw78.LJIILL(2);
                detailPagePanelLayout.R = detailPagePanelState;
                detailPagePanelLayout.setState(detailPagePanelState3);
                detailPagePanelLayout.T = false;
                ViewCompat.postOnAnimation(panelContainer, new Runnable() { // from class: X.0hw8
                    public CallbackRunnable _d_p;
                    public final DetailPagePanelLayout.DetailPagePanelState a = DetailPagePanelLayout.DetailPagePanelState.STATE_COLLAPSED;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (this.b.getState() == DetailPagePanelLayout.DetailPagePanelState.STATE_SETTLING && this.a == this.b.getTargetState()) {
                            C1227400hw7 c1227400hw79 = this.b.q;
                            if (c1227400hw79.LIZ == 2) {
                                boolean zComputeScrollOffset = c1227400hw79.LJIILL.computeScrollOffset();
                                int currY = c1227400hw79.LJIILL.getCurrY();
                                int bottom2 = currY - c1227400hw79.LJIIZILJ.getBottom();
                                if (bottom2 != 0) {
                                    ViewCompat.offsetTopAndBottom(c1227400hw79.LJIIZILJ, bottom2);
                                    AbstractC1227330hw0 abstractC1227330hw0 = c1227400hw79.LJIILLIIL;
                                    View view = c1227400hw79.LJIIZILJ;
                                    abstractC1227330hw0.LJ(view, view.getLeft(), c1227400hw79.LJIIZILJ.getTop(), 0, bottom2);
                                }
                                if (zComputeScrollOffset) {
                                    if (currY == c1227400hw79.LJIILL.getFinalY()) {
                                        c1227400hw79.LJIILL.abortAnimation();
                                        TimonTransmit.android_view_View_post(c1227400hw79.LJIJI, c1227400hw79.LJIJJLI);
                                    }
                                } else {
                                    TimonTransmit.android_view_View_post(c1227400hw79.LJIJI, c1227400hw79.LJIJJLI);
                                }
                            }
                            if (c1227400hw79.LIZ == 2) {
                                ViewCompat.postOnAnimation(panelContainer, this);
                                return;
                            }
                            this.b.setState(this.a);
                            Function0<Unit> function05 = function04;
                            if (function05 == null) {
                                return;
                            }
                            function05.invoke();
                            return;
                        }
                        Function0<Unit> function06 = function03;
                        if (function06 != null) {
                            function06.invoke();
                        }
                    }
                });
            }
            if (detailPagePanelLayout.w.hasEnded() || detailPagePanelLayout.w.hasStarted()) {
                return;
            }
            detailPagePanelLayout.w.setDuration(detailPagePanelLayout.C);
            panelContainer.startAnimation(detailPagePanelLayout.w);
            return;
        }
        final View panelContainer2 = detailPagePanelLayout.getPanelContainer();
        if (panelContainer2 == null) {
            detailPagePanelLayout.setState(targetState);
            return;
        }
        if ((targetState == DetailPagePanelState.STATE_HOLD || targetState == DetailPagePanelState.STATE_EXPANDED) && !z2 && detailPagePanelLayout.getEnableFollow()) {
            detailPagePanelLayout.setState(targetState);
            if (function04 == null) {
                return;
            }
            function04.invoke();
            return;
        }
        int i3 = C1227450hwC.LIZ[targetState.ordinal()];
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 3) {
                    return;
                } else {
                    expandOffset = detailPagePanelLayout.getHeight();
                }
            } else {
                expandOffset = detailPagePanelLayout.getExpandOffset();
            }
            collapsedOffset = expandOffset;
        } else {
            collapsedOffset = detailPagePanelLayout.getCollapsedOffset();
        }
        if (!z) {
            ViewCompat.offsetTopAndBottom(panelContainer2, (int) (collapsedOffset - panelContainer2.getTop()));
            detailPagePanelLayout.LJ((int) collapsedOffset);
            detailPagePanelLayout.setState(targetState);
            if (function04 == null) {
                return;
            }
            function04.invoke();
            return;
        }
        DetailPagePanelState detailPagePanelState4 = detailPagePanelLayout.Q;
        DetailPagePanelState detailPagePanelState5 = DetailPagePanelState.STATE_SETTLING;
        if (detailPagePanelState4 == detailPagePanelState5 && targetState == detailPagePanelLayout.R) {
            return;
        }
        detailPagePanelLayout.R = targetState;
        detailPagePanelLayout.setState(detailPagePanelState5);
        if (detailPagePanelLayout.q.LJIJ(panelContainer2, panelContainer2.getLeft(), (int) collapsedOffset)) {
            detailPagePanelLayout.T = false;
            final Function0 function05 = function04;
            final Function0 function06 = function03;
            ViewCompat.postOnAnimation(panelContainer2, new Runnable(targetState, detailPagePanelLayout, function06, panelContainer2, function05) { // from class: X.0hw9
                public CallbackRunnable _d_p;
                public final DetailPagePanelLayout.DetailPagePanelState a;
                public final /* synthetic */ DetailPagePanelLayout b;
                public final /* synthetic */ Function0<Unit> c;
                public final /* synthetic */ View d;
                public final /* synthetic */ Function0<Unit> e;

                @Override // java.lang.Runnable
                public final void run() {
                    if (this.b.getState() == DetailPagePanelLayout.DetailPagePanelState.STATE_SETTLING && this.a == this.b.getTargetState()) {
                        if (this.b.q.LJII()) {
                            ViewCompat.postOnAnimation(this.d, this);
                            return;
                        }
                        this.b.setState(this.a);
                        Function0<Unit> function07 = this.e;
                        if (function07 == null) {
                            return;
                        }
                        function07.invoke();
                        return;
                    }
                    Function0<Unit> function08 = this.c;
                    if (function08 != null) {
                        function08.invoke();
                    }
                }

                {
                    this.b = detailPagePanelLayout;
                    this.c = function06;
                    this.d = panelContainer2;
                    this.e = function05;
                    this.a = targetState;
                }
            });
            return;
        }
        detailPagePanelLayout.setState(targetState);
        if (function04 == null) {
            return;
        }
        function04.invoke();
    }
}
