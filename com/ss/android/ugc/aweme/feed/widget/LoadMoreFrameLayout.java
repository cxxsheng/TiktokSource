package com.ss.android.ugc.aweme.feed.widget;

import X.AbstractC2139508Jq;
import X.C0XNL;
import X.C1275350jBS;
import X.C14HE;
import X.C1700910uFq;
import X.C920003bv;
import X.InterfaceC1017880cUB;
import X.InterfaceC1313910kBe;
import X.InterfaceC1690630tzG;
import X.InterfaceC1700880uFn;
import X.InterfaceC1700890uFo;
import X.InterfaceC1700900uFp;
import X.InterfaceC928370a9o;
import Y.ACListenerS42S0100000_4;
import Y.AObjectS40S0000000_33;
import Y.AObjectS487S0100000_4;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.article.common.monitor.stack.ExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.exp.BottomTabHeightOptimizeExp;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.experiment.MeasureOnceOpt;
import com.ss.android.ugc.aweme.feed.experiment.LoadMoreScrollOpt;
import com.ss.android.ugc.aweme.feed.experiment.LoadMoreUIOpt;
import com.ss.android.ugc.aweme.feed.widget.LoadMoreFrameLayout;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public class LoadMoreFrameLayout extends FrameLayout {

    /* renamed from: J, reason: collision with root package name */
    public static final /* synthetic */ int f10171J = 0;
    public InterfaceC1700880uFn A;
    public InterfaceC1313910kBe B;
    public boolean C;
    public boolean D;
    public boolean E;
    public final AObjectS40S0000000_33 F;
    public final AObjectS40S0000000_33 G;
    public int H;
    public InterfaceC1690630tzG I;
    public DmtStatusView a;
    public DmtStatusView b;
    public AbstractC2139508Jq c;
    public InterfaceC1017880cUB d;
    public int e;
    public boolean f;
    public float g;
    public float h;
    public InterfaceC928370a9o i;
    public InterfaceC928370a9o j;
    public InterfaceC928370a9o k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f10172m;
    public int n;
    public int o;
    public ValueAnimator p;
    public long q;
    public String r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public Drawable f10173t;
    public View u;
    public InterfaceC1700890uFo v;
    public List<InterfaceC1700890uFo> w;
    public InterfaceC1700900uFp x;
    public boolean y;
    public List<InterfaceC1700900uFp> z;

    public boolean getIsDragged() {
        return this.f;
    }

    private int getBottomMargin() {
        if (BottomTabHeightOptimizeExp.LIZIZ()) {
            int i = C14HE.LJIIL;
            C14HE c14he = C920003bv.LIZ;
            Context context = getContext();
            c14he.getClass();
            return C14HE.LJIIJ(context) - 10;
        }
        return 49;
    }

    public final void LJIIIIZZ() {
        this.l = 0;
        if (this.q == -1) {
            this.q = System.currentTimeMillis();
        }
    }

    public final void LJIIL() {
        DmtStatusView dmtStatusViewLJI = LJI(true);
        if (dmtStatusViewLJI != null) {
            dmtStatusViewLJI.showError();
        }
        this.l = 2;
        LJIIIZ();
    }

    public int getViewPagerMarginTop() {
        if (this.c == null) {
            return 0;
        }
        if (LoadMoreScrollOpt.LIZ()) {
            return (int) this.c.getTranslationY();
        }
        return ((ViewGroup.MarginLayoutParams) this.c.getLayoutParams()).topMargin;
    }

    private int getTargetScrollHeight() {
        AbstractC2139508Jq abstractC2139508Jq;
        DmtStatusView dmtStatusViewLJI = LJI(false);
        if (dmtStatusViewLJI != null && (abstractC2139508Jq = this.c) != null) {
            int bottom = abstractC2139508Jq.getBottom() - dmtStatusViewLJI.getTop();
            if (bottom > 0 && bottom < this.n) {
                return bottom;
            }
            return this.n;
        }
        return this.n;
    }

    public final void LJFF() {
        final int i = ((int) (this.n * 1.5f)) / 100;
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 100);
        valueAnimatorOfInt.setDuration(300L);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0uFi
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                int i2 = i;
                LoadMoreFrameLayout loadMoreFrameLayout = this;
                int i3 = i2 * (iIntValue - loadMoreFrameLayout.H);
                loadMoreFrameLayout.H = iIntValue;
                DmtStatusView dmtStatusViewLJI = loadMoreFrameLayout.LJI(true);
                if (dmtStatusViewLJI != null) {
                    if (dmtStatusViewLJI.isReset()) {
                        dmtStatusViewLJI.showLoading();
                    } else {
                        this.LJIIJ();
                    }
                }
                this.setViewPagerMarginTopByDelta(-i3);
            }
        });
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new Animator.AnimatorListener() { // from class: X.0uFm
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                this.a.LIZLLL();
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                this.a.H = 0;
            }
        });
        valueAnimatorOfInt.start();
    }

    public final void LJII() {
        DmtStatusView dmtStatusViewLJI = LJI(false);
        if (dmtStatusViewLJI != null) {
            dmtStatusViewLJI.setVisibility(8);
        }
        InterfaceC1700890uFo interfaceC1700890uFo = this.v;
        if (interfaceC1700890uFo != null) {
            interfaceC1700890uFo.onHide();
        }
        List<InterfaceC1700890uFo> list = this.w;
        if (list != null) {
            for (int size = ((ArrayList) list).size() - 1; size >= 0; size--) {
                ((InterfaceC1700890uFo) ((ArrayList) this.w).get(size)).onHide();
            }
        }
        this.E = false;
    }

    public final void LJIIIZ() {
        DmtStatusView dmtStatusViewLJI = LJI(false);
        if (dmtStatusViewLJI != null) {
            dmtStatusViewLJI.reset();
        }
        DmtStatusView dmtStatusView = this.b;
        if (dmtStatusView != null) {
            dmtStatusView.reset();
        }
        this.l = -1;
        if (this.c != null) {
            LIZJ();
        }
        if (this.q != -1 && !TextUtils.isEmpty(this.r)) {
            TerminalMonitor.monitorOnTimer("aweme_feed_load_more_duration", this.r, System.currentTimeMillis() - this.q);
            this.q = -1L;
        }
    }

    public final void LJIIJJI() {
        DmtStatusView dmtStatusViewLJI = LJI(true);
        if (dmtStatusViewLJI != null) {
            dmtStatusViewLJI.showEmpty();
        }
        this.l = 1;
        if (this.c != null) {
            LIZJ();
        }
        if (this.q != -1 && !TextUtils.isEmpty(this.r)) {
            TerminalMonitor.monitorOnTimer("aweme_feed_load_more_duration", this.r, System.currentTimeMillis() - this.q);
            this.q = -1L;
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        try {
            super.onFinishInflate();
            this.s = true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.loa13", "ofin1inf", "java/lang/Exception", ProfileManager.VERSION);
            C1700910uFq c1700910uFq = C1700910uFq.LIZ;
            AObjectS487S0100000_4 aObjectS487S0100000_4 = new AObjectS487S0100000_4(e, 8);
            c1700910uFq.getClass();
            C1700910uFq.LIZ(aObjectS487S0100000_4);
            CrashlyticsWrapper.catchException("BlackScreenIssueLogger", e);
            ExceptionMonitor.ensureNotReachHere(e, "BlackScreenIssueLogger");
        }
    }

    public final void LIZJ() {
        int i;
        final int viewPagerMarginTop = getViewPagerMarginTop();
        boolean zLIZ = LoadMoreUIOpt.LIZ();
        int i2 = CameraPositionSearchWaitTime.DEFAULT;
        if (zLIZ) {
            i = LivePhotoEditExperiments.DEFAULT;
        } else {
            i = CameraPositionSearchWaitTime.DEFAULT;
        }
        int i3 = ((-i) * viewPagerMarginTop) / this.f10172m;
        if (i3 >= 0) {
            i2 = i3;
        }
        if (LoadMoreScrollOpt.LIZ() && viewPagerMarginTop == 0) {
            this.p = null;
        } else {
            this.p = ValueAnimator.ofFloat(0.0f, 1.0f);
        }
        ValueAnimator valueAnimator = this.p;
        if (valueAnimator != null) {
            valueAnimator.setDuration(i2);
            this.p.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0uFj
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    int i4;
                    int iPow;
                    float animatedFraction = valueAnimator2.getAnimatedFraction();
                    int viewPagerMarginTop2 = this.getViewPagerMarginTop();
                    if (LoadMoreUIOpt.LIZ()) {
                        i4 = 1;
                    } else {
                        i4 = 3;
                    }
                    LoadMoreFrameLayout loadMoreFrameLayout = this;
                    if (animatedFraction == 1.0f) {
                        iPow = -viewPagerMarginTop2;
                    } else {
                        iPow = (int) (((1.0d - Math.pow(animatedFraction, i4)) * viewPagerMarginTop) - this.getViewPagerMarginTop());
                    }
                    loadMoreFrameLayout.setViewPagerMarginTopByDelta(iPow);
                }
            });
            TimonTransmit.android_animation_Animator_addListener(this.p, new Animator.AnimatorListener() { // from class: X.0uFh
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    InterfaceC1700880uFn interfaceC1700880uFn;
                    C1275350jBS.LIZ.getClass();
                    if (!C1275350jBS.LIZJ() || !C1275350jBS.LIZ("remove_load_more_bg")) {
                        this.a.setBackground(null);
                    }
                    LoadMoreFrameLayout loadMoreFrameLayout = this.a;
                    if (loadMoreFrameLayout.y && (interfaceC1700880uFn = loadMoreFrameLayout.A) != null) {
                        interfaceC1700880uFn.LIZ();
                    }
                    this.a.y = false;
                }
            });
            this.p.start();
        }
        LJII();
    }

    public final void LIZLLL() {
        int i;
        final int targetScrollHeight;
        this.p = ValueAnimator.ofFloat(0.0f, 1.0f);
        final int viewPagerMarginTop = getViewPagerMarginTop();
        boolean zLIZ = LoadMoreUIOpt.LIZ();
        int i2 = CameraPositionSearchWaitTime.DEFAULT;
        if (zLIZ) {
            i = 300;
        } else {
            i = CameraPositionSearchWaitTime.DEFAULT;
        }
        if (LoadMoreUIOpt.LIZ()) {
            targetScrollHeight = getTargetScrollHeight();
        } else {
            targetScrollHeight = this.n;
        }
        int i3 = ((-i) * (viewPagerMarginTop + targetScrollHeight)) / this.f10172m;
        if (i3 >= 0) {
            i2 = i3;
        }
        ValueAnimator valueAnimator = this.p;
        if (valueAnimator != null) {
            valueAnimator.setDuration(i2);
            this.p.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0uFk
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    int i4;
                    int iPow;
                    float animatedFraction = valueAnimator2.getAnimatedFraction();
                    int viewPagerMarginTop2 = this.c.getViewPagerMarginTop();
                    if (LoadMoreUIOpt.LIZ()) {
                        i4 = 1;
                    } else {
                        i4 = 3;
                    }
                    LoadMoreFrameLayout loadMoreFrameLayout = this.c;
                    if (animatedFraction == 1.0f) {
                        iPow = -(viewPagerMarginTop2 + targetScrollHeight);
                    } else {
                        iPow = (int) (((1.0d - Math.pow(animatedFraction, i4)) * (viewPagerMarginTop + targetScrollHeight)) - (this.c.getViewPagerMarginTop() + targetScrollHeight));
                    }
                    loadMoreFrameLayout.setViewPagerMarginTopByDelta(iPow);
                }
            });
            TimonTransmit.android_animation_Animator_addListener(this.p, new Animator.AnimatorListener() { // from class: X.0uFl
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    LoadMoreFrameLayout loadMoreFrameLayout = this.a;
                    InterfaceC928370a9o interfaceC928370a9o = loadMoreFrameLayout.i;
                    if (interfaceC928370a9o != null && loadMoreFrameLayout.l == -1) {
                        interfaceC928370a9o.onLoadMore();
                    }
                }
            });
            this.p.start();
        }
    }

    public final void LJIIJ() {
        DmtStatusView dmtStatusViewLJI = LJI(true);
        if (dmtStatusViewLJI != null && dmtStatusViewLJI.getVisibility() == 0) {
            this.E = true;
            return;
        }
        if (dmtStatusViewLJI != null) {
            dmtStatusViewLJI.setVisibility(0);
        }
        C1275350jBS.LIZ.getClass();
        if (!C1275350jBS.LIZJ() || !C1275350jBS.LIZ("remove_load_more_bg")) {
            setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.ConstBGInverse));
        }
        InterfaceC1700890uFo interfaceC1700890uFo = this.v;
        if (interfaceC1700890uFo != null) {
            interfaceC1700890uFo.onShow();
        }
        List<InterfaceC1700890uFo> list = this.w;
        if (list != null) {
            for (int size = ((ArrayList) list).size() - 1; size >= 0; size--) {
                ((InterfaceC1700890uFo) ((ArrayList) this.w).get(size)).onShow();
            }
        }
        this.E = true;
    }

    public void setCheckChildCanScroll(boolean z) {
        this.D = z;
    }

    public void setEnableMoveViewPager(boolean z) {
        this.C = z;
    }

    public void setInterceptPredicate(InterfaceC1313910kBe interfaceC1313910kBe) {
        this.B = interfaceC1313910kBe;
    }

    public void setLabel(String str) {
        this.r = str;
    }

    public void setLoadMoreListener(InterfaceC928370a9o interfaceC928370a9o) {
        this.i = interfaceC928370a9o;
    }

    public void setLoadMoreWithEmptyStatusListener(InterfaceC928370a9o interfaceC928370a9o) {
        this.j = interfaceC928370a9o;
    }

    public void setOnLoadMoreShowingListener(InterfaceC1700900uFp interfaceC1700900uFp) {
        this.x = interfaceC1700900uFp;
    }

    public void setOnLoadMoreUiListener(InterfaceC1700890uFo interfaceC1700890uFo) {
        this.v = interfaceC1700890uFo;
    }

    public void setOnScrolledListener(InterfaceC1690630tzG interfaceC1690630tzG) {
        this.I = interfaceC1690630tzG;
    }

    public void setPullUp2LeaveListener(InterfaceC928370a9o interfaceC928370a9o) {
        this.k = interfaceC928370a9o;
    }

    public void setReleaseListener(InterfaceC1700880uFn interfaceC1700880uFn) {
        this.A = interfaceC1700880uFn;
    }

    public void setBottomViewBackground(Drawable drawable) {
        DmtStatusView dmtStatusViewLJI = LJI(false);
        if (dmtStatusViewLJI != null) {
            dmtStatusViewLJI.setBackgroundDrawable(drawable);
        } else {
            this.f10173t = drawable;
        }
    }

    public final void LIZ(InterfaceC1700900uFp interfaceC1700900uFp) {
        if (this.z == null) {
            this.z = new ArrayList();
        }
        ((ArrayList) this.z).add(interfaceC1700900uFp);
    }

    public final void LIZIZ(InterfaceC1700890uFo interfaceC1700890uFo) {
        if (this.w == null) {
            this.w = new ArrayList();
        }
        this.w.add(interfaceC1700890uFo);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        C1700910uFq c1700910uFq = C1700910uFq.LIZ;
        AObjectS40S0000000_33 logger = this.F;
        c1700910uFq.getClass();
        Intrinsics.checkNotNullParameter(logger, "logger");
        C1700910uFq.LIZIZ(3, logger);
        super.onDraw(canvas);
        AObjectS40S0000000_33 logger2 = this.G;
        Intrinsics.checkNotNullParameter(logger2, "logger");
        C1700910uFq.LIZIZ(3, logger2);
    }

    public void setBottomViewHeight(int i) {
        DmtStatusView dmtStatusViewLJI = LJI(true);
        if (dmtStatusViewLJI != null) {
            ViewGroup.LayoutParams layoutParams = dmtStatusViewLJI.getLayoutParams();
            layoutParams.height = UnitUtils.dp2px(i);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtStatusViewLJI, layoutParams);
            dmtStatusViewLJI.requestLayout();
        }
    }

    public void setLoadMoreEmptyView(View view) {
        this.u = view;
        DmtStatusView dmtStatusView = this.a;
        if (dmtStatusView != null && indexOfChild(dmtStatusView) != -1) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, this.a);
        }
        this.a = null;
    }

    public void setViewPagerMarginTopByDelta(int i) {
        if (this.c == null) {
            return;
        }
        if (LoadMoreScrollOpt.LIZ()) {
            AbstractC2139508Jq abstractC2139508Jq = this.c;
            abstractC2139508Jq.setTranslationY(abstractC2139508Jq.getTranslationY() + i);
            InterfaceC1690630tzG interfaceC1690630tzG = this.I;
            if (interfaceC1690630tzG != null) {
                interfaceC1690630tzG.onScrolled((int) this.c.getTranslationY());
                return;
            }
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.c.getLayoutParams();
        int i2 = marginLayoutParams.topMargin + i;
        marginLayoutParams.topMargin = i2;
        marginLayoutParams.bottomMargin = -i2;
        InterfaceC1690630tzG interfaceC1690630tzG2 = this.I;
        if (interfaceC1690630tzG2 != null) {
            interfaceC1690630tzG2.onScrolled(i2);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.c, marginLayoutParams);
    }

    public final DmtStatusView LJI(boolean z) {
        if (this.a == null && z && this.s) {
            try {
                this.a = new DmtStatusView(getContext());
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, UnitUtils.dp2px(60.0d));
                layoutParams.gravity = 80;
                layoutParams.setMargins(0, 0, 0, UnitUtils.dp2px(getBottomMargin()));
                addView(this.a, 0, layoutParams);
                if (this.u == null) {
                    TextView textView = (TextView) LayoutInflater.from(getContext()).inflate(R.layout.view_default_empty_list, (ViewGroup) null);
                    textView.setGravity(17);
                    textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f060097));
                    this.u = textView;
                }
                if ((this.u.getParent() instanceof ViewGroup) && ((ViewGroup) this.u.getParent()).indexOfChild(this.u) != -1) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) this.u.getParent(), this.u);
                }
                DmtStatusView dmtStatusView = this.a;
                DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
                builderCreateDefaultBuilder.LJ(R.string.load_status_click_retry, new ACListenerS42S0100000_4(this, 291));
                builderCreateDefaultBuilder.setEmptyView(this.u);
                dmtStatusView.setBuilder(builderCreateDefaultBuilder);
                Drawable drawable = this.f10173t;
                if (drawable != null) {
                    this.a.setBackgroundDrawable(drawable);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.loa13", "gbotvsaf1", "java/lang/Exception", ProfileManager.VERSION);
                this.a = null;
                this.f10173t = null;
                CrashlyticsWrapper.catchException("BlackScreenIssueLogger", e);
                ExceptionMonitor.ensureNotReachHere(e, "BlackScreenIssueLogger");
            }
        }
        DmtStatusView dmtStatusView2 = this.a;
        if (dmtStatusView2 != null && dmtStatusView2.isReset()) {
            this.l = -1;
        }
        return this.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x00d0  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            Method dump skipped, instructions count: 261
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.widget.LoadMoreFrameLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        AbstractC2139508Jq abstractC2139508Jq;
        InterfaceC1017880cUB interfaceC1017880cUB;
        int i;
        DmtStatusView dmtStatusViewLJI = LJI(true);
        boolean zOnTouchEvent = false;
        if (dmtStatusViewLJI != null && (abstractC2139508Jq = this.c) != null && abstractC2139508Jq.getAdapter() != null && this.c.getAdapter().getCount() != 0 && this.c.getAdapter().getCount() - 1 == this.c.getCurrentItem() && !this.c.LJI() && ((interfaceC1017880cUB = this.d) == null || !interfaceC1017880cUB.isRefreshing())) {
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action != 1) {
                    if (action != 2) {
                        if (action == 3 && this.f) {
                            LIZJ();
                            this.f = false;
                        }
                    } else if (this.f) {
                        float y = motionEvent.getY();
                        int i2 = (int) ((y - this.h) / 1.0f);
                        this.h = y;
                        int viewPagerMarginTop = getViewPagerMarginTop();
                        int i3 = viewPagerMarginTop + i2;
                        if (i3 > 0) {
                            i2 = -viewPagerMarginTop;
                        }
                        if (i3 >= (-this.f10172m)) {
                            if (this.C) {
                                setViewPagerMarginTopByDelta(i2);
                            }
                            if (dmtStatusViewLJI.isReset()) {
                                dmtStatusViewLJI.showLoading();
                                InterfaceC1700900uFp interfaceC1700900uFp = this.x;
                                if (interfaceC1700900uFp != null) {
                                    interfaceC1700900uFp.onShow();
                                }
                                List<InterfaceC1700900uFp> list = this.z;
                                if (list != null) {
                                    for (int size = ((ArrayList) list).size() - 1; size >= 0; size--) {
                                        ((InterfaceC1700900uFp) ((ArrayList) this.z).get(size)).onShow();
                                    }
                                }
                                InterfaceC928370a9o interfaceC928370a9o = this.i;
                                if (interfaceC928370a9o != null) {
                                    interfaceC928370a9o.Cc();
                                }
                            } else {
                                LJIIJ();
                            }
                        }
                    }
                } else if (this.f) {
                    if (this.k != null && this.l == 1 && getViewPagerMarginTop() < (-this.o)) {
                        this.k.onLoadMore();
                    } else if (getViewPagerMarginTop() <= (-this.n) && (i = this.l) != 1 && i != 2) {
                        LIZLLL();
                    } else {
                        InterfaceC928370a9o interfaceC928370a9o2 = this.j;
                        if (interfaceC928370a9o2 != null && this.l == 1) {
                            interfaceC928370a9o2.onLoadMore();
                        }
                        InterfaceC1700880uFn interfaceC1700880uFn = this.A;
                        if (interfaceC1700880uFn != null && interfaceC1700880uFn.LIZIZ(getViewPagerMarginTop(), this.l)) {
                            this.y = true;
                            this.A.onRelease();
                        }
                        LIZJ();
                    }
                    this.f = false;
                }
            } else {
                this.f = false;
            }
            zOnTouchEvent = super.onTouchEvent(motionEvent);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.loa13", "com_ss_android_ugc_aweme_feed_widget_LoadMoreFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public LoadMoreFrameLayout(Context context, AttributeSet attributeSet) throws Throwable {
        int i;
        super(context, attributeSet, 0);
        this.l = -1;
        this.q = -1L;
        this.C = true;
        this.F = new AObjectS40S0000000_33(2);
        this.G = new AObjectS40S0000000_33(3);
        this.H = 0;
        this.e = ViewConfiguration.get(context).getScaledTouchSlop();
        this.n = (int) (getContext().getResources().getDisplayMetrics().density * 109.0f);
        this.f10172m = (int) (getContext().getResources().getDisplayMetrics().density * 218.0f);
        this.o = (int) (getContext().getResources().getDisplayMetrics().density * 100.0f);
        int iLIZ = MeasureOnceOpt.LIZ();
        if (iLIZ != 0 && iLIZ != 3 && iLIZ != 4) {
            i = R.layout.__res_0x7f0d0873;
        } else {
            i = R.layout.__res_0x7f0d0872;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), i, this, true);
    }

    public static boolean LJ(View view, int i, int i2) {
        int i3;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(view);
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, childCount);
                int i4 = i + scrollX;
                if (i4 >= viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLeft() && i4 < viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getRight() && (i3 = i2 + iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY) >= viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTop() && i3 < viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getBottom() && LJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, i4 - viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLeft(), i3 - viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTop())) {
                    return true;
                }
            }
        }
        if (view.canScrollVertically(1)) {
            return true;
        }
        return false;
    }
}
