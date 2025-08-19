package com.ss.android.ugc.aweme.teen.fallback.feed.ui;

import X.C06S7;
import X.C0XNL;
import X.InterfaceC1017880cUB;
import X.InterfaceC1308320k2d;
import X.InterfaceC1308330k2e;
import X.InterfaceC1308350k2g;
import Y.ACListenerS41S0100000_3;
import Y.AUListenerS27S0101000_28;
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
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.teen.fallback.feed.ui.FallbackLoadMoreFrameLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public class FallbackLoadMoreFrameLayout extends FrameLayout {
    public DmtStatusView a;
    public FallbackVerticalViewPager b;
    public InterfaceC1017880cUB c;
    public int d;
    public boolean e;
    public float f;
    public float g;
    public C06S7 h;
    public int i;
    public int j;
    public int k;
    public ValueAnimator l;

    /* renamed from: m, reason: collision with root package name */
    public long f12967m;
    public String n;
    public boolean o;
    public Drawable p;
    public View q;
    public Boolean r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public Boolean f12968t;

    public void setGestureSlideUpListener(InterfaceC1308320k2d interfaceC1308320k2d) {
    }

    public void setOnLoadMoreUiListener(InterfaceC1308330k2e interfaceC1308330k2e) {
    }

    public void setOnScrolledListener(InterfaceC1308350k2g interfaceC1308350k2g) {
    }

    public int getViewPagerMarginTop() {
        FallbackVerticalViewPager fallbackVerticalViewPager = this.b;
        if (fallbackVerticalViewPager == null) {
            return 0;
        }
        return ((ViewGroup.MarginLayoutParams) fallbackVerticalViewPager.getLayoutParams()).topMargin;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        try {
            super.onFinishInflate();
            this.o = true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.fal.f.ui.fal5", "ofin1inf", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final void LIZJ() {
        DmtStatusView dmtStatusViewLIZIZ = LIZIZ(false);
        if (dmtStatusViewLIZIZ != null) {
            dmtStatusViewLIZIZ.reset();
        }
        this.i = -1;
        if (this.b != null) {
            LIZ();
        }
        if (this.f12967m != -1 && !TextUtils.isEmpty(this.n)) {
            this.f12967m = -1L;
        }
    }

    public final void LIZ() {
        this.l = ValueAnimator.ofFloat(0.0f, 1.0f);
        int viewPagerMarginTop = getViewPagerMarginTop();
        int i = (viewPagerMarginTop * (-200)) / this.j;
        if (i < 0) {
            i = CameraPositionSearchWaitTime.DEFAULT;
        }
        this.l.setDuration(i);
        this.l.addUpdateListener(new AUListenerS27S0101000_28(this, viewPagerMarginTop, 2));
        TimonTransmit.android_animation_Animator_addListener(this.l, new Animator.AnimatorListener() { // from class: X.0k2a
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
                this.a.setBackground(null);
            }
        });
        this.l.start();
        DmtStatusView dmtStatusViewLIZIZ = LIZIZ(false);
        if (dmtStatusViewLIZIZ != null) {
            dmtStatusViewLIZIZ.setVisibility(8);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    public void setLabel(String str) {
        this.n = str;
    }

    public void setLoadMoreListener(C06S7 c06s7) {
        this.h = c06s7;
    }

    public void setEnableLoadMore(boolean z) {
        this.f12968t = Boolean.valueOf(z);
    }

    public void setLoadMoreEmptyView(View view) {
        this.q = view;
        this.a = null;
    }

    public void setOnlyDispatchSlide(boolean z) {
        this.r = Boolean.valueOf(z);
    }

    public void setBottomViewBackground(Drawable drawable) {
        DmtStatusView dmtStatusViewLIZIZ = LIZIZ(false);
        if (dmtStatusViewLIZIZ != null) {
            dmtStatusViewLIZIZ.setBackgroundDrawable(drawable);
        } else {
            this.p = drawable;
        }
    }

    public void setLoadMoreEmptyText(String str) {
        this.s = str;
        View view = this.q;
        if (view instanceof TextView) {
            ((TextView) view).setText(str);
        }
    }

    public void setViewPagerMarginTopByDelta(int i) {
        FallbackVerticalViewPager fallbackVerticalViewPager = this.b;
        if (fallbackVerticalViewPager == null) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) fallbackVerticalViewPager.getLayoutParams();
        int i2 = marginLayoutParams.topMargin + i;
        marginLayoutParams.topMargin = i2;
        marginLayoutParams.bottomMargin = -i2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.b, marginLayoutParams);
    }

    public final DmtStatusView LIZIZ(boolean z) {
        if (this.a == null && z && this.o) {
            try {
                this.a = new DmtStatusView(getContext());
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, UnitUtils.dp2px(60.0d));
                layoutParams.gravity = 80;
                layoutParams.setMargins(0, 0, 0, UnitUtils.dp2px(58.0d));
                addView(this.a, 0, layoutParams);
                if (this.q == null) {
                    TextView textView = (TextView) LayoutInflater.from(getContext()).inflate(R.layout.view_default_empty_list, (ViewGroup) null);
                    textView.setGravity(17);
                    textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f060097));
                    this.q = textView;
                    String str = this.s;
                    if (str != null && !TextUtils.isEmpty(str)) {
                        textView.setText(this.s);
                    }
                }
                DmtStatusView dmtStatusView = this.a;
                DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
                builderCreateDefaultBuilder.LJ(R.string.load_status_click_retry, new ACListenerS41S0100000_3(this, 426));
                builderCreateDefaultBuilder.setEmptyView(this.q);
                dmtStatusView.setBuilder(builderCreateDefaultBuilder);
                Drawable drawable = this.p;
                if (drawable != null) {
                    this.a.setBackgroundDrawable(drawable);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.fal.f.ui.fal5", "gbotvsaf1", "java/lang/Exception", ProfileManager.VERSION);
                this.a = null;
                this.p = null;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        DmtStatusView dmtStatusView2 = this.a;
        if (dmtStatusView2 != null && dmtStatusView2.isReset()) {
            this.i = -1;
        }
        return this.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x009c  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            com.ss.android.ugc.aweme.teen.fallback.feed.ui.FallbackVerticalViewPager r0 = r6.b
            r2 = 0
            if (r0 == 0) goto L43
            androidx.viewpager.widget.PagerAdapter r0 = r0.getAdapter()
            if (r0 == 0) goto L43
            com.ss.android.ugc.aweme.teen.fallback.feed.ui.FallbackVerticalViewPager r0 = r6.b
            androidx.viewpager.widget.PagerAdapter r0 = r0.getAdapter()
            int r0 = r0.getCount()
            if (r0 == 0) goto L43
            com.ss.android.ugc.aweme.teen.fallback.feed.ui.FallbackVerticalViewPager r0 = r6.b
            androidx.viewpager.widget.PagerAdapter r0 = r0.getAdapter()
            int r1 = r0.getCount()
            r5 = 1
            int r1 = r1 - r5
            com.ss.android.ugc.aweme.teen.fallback.feed.ui.FallbackVerticalViewPager r0 = r6.b
            int r0 = r0.getCurrentItem()
            if (r1 != r0) goto L43
            com.ss.android.ugc.aweme.teen.fallback.feed.ui.FallbackVerticalViewPager r0 = r6.b
            boolean r0 = r0.L0
            if (r0 != 0) goto L43
            java.lang.Boolean r0 = r6.f12968t
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L43
            X.0cUB r0 = r6.c
            if (r0 == 0) goto L4e
            boolean r0 = r0.isRefreshing()
            if (r0 == 0) goto L4e
        L43:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            if (r0 == 0) goto Lc9
            boolean r5 = r0.booleanValue()
            goto Laa
        L4e:
            int r1 = r7.getAction()
            if (r1 == 0) goto L9f
            if (r1 == r5) goto L9c
            r0 = 2
            if (r1 == r0) goto L5f
            r0 = 3
            if (r1 == r0) goto L9c
        L5c:
            boolean r2 = r6.e
            goto L43
        L5f:
            float r4 = r7.getY()
            float r3 = r6.f
            float r2 = r3 - r4
            int r0 = r6.d
            float r1 = (float) r0
            int r0 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r0 <= 0) goto L81
            boolean r0 = r6.e
            if (r0 != 0) goto L81
            r6.e = r5
            android.animation.ValueAnimator r0 = r6.l
            if (r0 == 0) goto L7b
            r0.cancel()
        L7b:
            java.lang.Boolean r0 = r6.r
            r0.booleanValue()
            goto L5c
        L81:
            float r4 = r4 - r3
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r0 <= 0) goto L5c
            boolean r0 = r6.e
            if (r0 != 0) goto L5c
            com.ss.android.ugc.aweme.teen.fallback.feed.ui.FallbackVerticalViewPager r0 = r6.b
            int r0 = r0.getTop()
            if (r0 >= 0) goto L5c
            r6.e = r5
            android.animation.ValueAnimator r0 = r6.l
            if (r0 == 0) goto L5c
            r0.cancel()
            goto L5c
        L9c:
            r6.e = r2
            goto L5c
        L9f:
            r6.e = r2
            float r0 = r7.getY()
            r6.f = r0
            r6.g = r0
            goto L5c
        Laa:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> Lbc
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> Lbc
            if (r0 == 0) goto Lc8
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> Lbc
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> Lbc
            if (r0 == 0) goto Lc8
            defpackage.v2.LIZIZ(r5, r7, r6)     // Catch: java.lang.Exception -> Lbc
            return r5
        Lbc:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.te.fal.f.ui.fal5"
            java.lang.String r0 = "com_ss_android_ugc_aweme_teen_fallback_feed_ui_FallbackLoadMoreFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        Lc8:
            return r5
        Lc9:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.teen.fallback.feed.ui.FallbackLoadMoreFrameLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        InterfaceC1017880cUB interfaceC1017880cUB;
        DmtStatusView dmtStatusViewLIZIZ;
        int i;
        FallbackVerticalViewPager fallbackVerticalViewPager = this.b;
        boolean zOnTouchEvent = false;
        if (fallbackVerticalViewPager != null && fallbackVerticalViewPager.getAdapter() != null && this.b.getAdapter().getCount() != 0 && this.b.getAdapter().getCount() - 1 == this.b.getCurrentItem() && !this.b.L0 && (((interfaceC1017880cUB = this.c) == null || !interfaceC1017880cUB.isRefreshing()) && (dmtStatusViewLIZIZ = LIZIZ(true)) != null)) {
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action != 1) {
                    if (action != 2) {
                        if (action == 3 && this.e) {
                            LIZ();
                            this.e = false;
                        }
                    } else if (this.e) {
                        float y = motionEvent.getY();
                        int i2 = (int) ((y - this.g) / 1.0f);
                        this.g = y;
                        this.r.booleanValue();
                        int viewPagerMarginTop = getViewPagerMarginTop();
                        int i3 = viewPagerMarginTop + i2;
                        if (i3 > 0) {
                            i2 = -viewPagerMarginTop;
                        }
                        if (i3 >= (-this.j)) {
                            setViewPagerMarginTopByDelta(i2);
                            if (dmtStatusViewLIZIZ.isReset()) {
                                dmtStatusViewLIZIZ.showLoading();
                            } else {
                                DmtStatusView dmtStatusViewLIZIZ2 = LIZIZ(true);
                                if (dmtStatusViewLIZIZ2 != null) {
                                    dmtStatusViewLIZIZ2.setVisibility(0);
                                }
                                setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.ConstBGInverse));
                            }
                        }
                    }
                } else if (this.e) {
                    if (getViewPagerMarginTop() <= (-this.k) && (i = this.i) != 1 && i != 2) {
                        this.l = ValueAnimator.ofFloat(0.0f, 1.0f);
                        int viewPagerMarginTop2 = getViewPagerMarginTop();
                        int i4 = ((this.k + viewPagerMarginTop2) * (-200)) / this.j;
                        if (i4 < 0) {
                            i4 = CameraPositionSearchWaitTime.DEFAULT;
                        }
                        this.l.setDuration(i4);
                        this.l.addUpdateListener(new AUListenerS27S0101000_28(this, viewPagerMarginTop2, 3));
                        TimonTransmit.android_animation_Animator_addListener(this.l, new Animator.AnimatorListener() { // from class: X.06S8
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
                                FallbackLoadMoreFrameLayout fallbackLoadMoreFrameLayout = this.a;
                                C06S7 c06s7 = fallbackLoadMoreFrameLayout.h;
                                if (c06s7 != null && fallbackLoadMoreFrameLayout.i == -1) {
                                    c06s7.onLoadMore();
                                }
                            }
                        });
                        this.l.start();
                    } else {
                        LIZ();
                    }
                    this.e = false;
                }
            } else {
                this.e = false;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.fal.f.ui.fal5", "com_ss_android_ugc_aweme_teen_fallback_feed_ui_FallbackLoadMoreFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public FallbackLoadMoreFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.i = -1;
        this.f12967m = -1L;
        this.r = Boolean.FALSE;
        this.s = null;
        this.f12968t = Boolean.TRUE;
        this.d = ViewConfiguration.get(context).getScaledTouchSlop();
        this.k = (int) (getContext().getResources().getDisplayMetrics().density * 109.0f);
        this.j = (int) (getContext().getResources().getDisplayMetrics().density * 218.0f);
    }
}
