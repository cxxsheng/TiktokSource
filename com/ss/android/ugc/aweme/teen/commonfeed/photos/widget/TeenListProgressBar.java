package com.ss.android.ugc.aweme.teen.commonfeed.photos.widget;

import X.C049P;
import X.C049T;
import X.C049U;
import X.C0XNL;
import X.C460350Hug;
import Y.ACListenerS7S0101000_2;
import Y.AUListenerS1S0102000_1;
import Y.AUListenerS20S0101000_1;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import android.widget.Scroller;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes12.dex */
public final class TeenListProgressBar extends LinearLayout {
    public int a;
    public final Context b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public final float i;
    public float j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public float f12929m;
    public int n;
    public int o;
    public boolean p;
    public Function1<? super Boolean, Unit> q;
    public boolean r;
    public final Scroller s;

    /* renamed from: t, reason: collision with root package name */
    public TeenFeedEdgeTransparentView f12930t;
    public MaskState u;
    public boolean v;

    public final void setProgressBarConfig(C049U c049u) {
    }

    public final void setProgressBarGestureListener(C049T listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    public final int getCurrentPosition() {
        return this.c;
    }

    public final Function1<Boolean, Unit> getOnProgressBarSelected() {
        return this.q;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class MaskState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ MaskState[] $VALUES;
        public static final MaskState BOTH_SIDES;
        public static final MaskState NONE;
        public static final MaskState ONLY_LEFT;
        public static final MaskState ONLY_RIGHT;

        public static EnumEntries<MaskState> getEntries() {
            return $ENTRIES;
        }

        public static MaskState[] values() {
            return (MaskState[]) $VALUES.clone();
        }

        static {
            MaskState maskState = new MaskState("NONE", 0);
            NONE = maskState;
            MaskState maskState2 = new MaskState("ONLY_LEFT", 1);
            ONLY_LEFT = maskState2;
            MaskState maskState3 = new MaskState("ONLY_RIGHT", 2);
            ONLY_RIGHT = maskState3;
            MaskState maskState4 = new MaskState("BOTH_SIDES", 3);
            BOTH_SIDES = maskState4;
            MaskState[] maskStateArr = {maskState, maskState2, maskState3, maskState4};
            $VALUES = maskStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(maskStateArr);
        }

        public static MaskState valueOf(String str) {
            return (MaskState) Enum.valueOf(MaskState.class, str);
        }

        public MaskState(String str, int i) {
        }
    }

    public final boolean LIZLLL() {
        if (getOrientation() == 0) {
            return true;
        }
        return false;
    }

    public final void LJ() {
        this.c = 0;
        this.n = 0;
        this.o = 0;
        this.j = this.i;
        if (this.l) {
            this.r = false;
            this.h = 0;
            this.a = 0;
            this.f = 0;
            this.g = this.e - 1;
            scrollTo(0, 0);
        }
        LJFF(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
    }

    @Override // android.view.View
    public final void computeScroll() {
        if (this.r && this.l) {
            if (this.s.computeScrollOffset()) {
                scrollTo(this.s.getCurrX(), this.s.getCurrY());
                postInvalidate();
                return;
            }
            int i = (int) (this.f * (this.n + this.j));
            Math.max(0, i);
            int iMin = Math.min(this.h, i);
            scrollTo(iMin, 0);
            this.a = iMin - i;
            LIZIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("computeScroll() accurateDistance = ");
            sb.append(iMin);
            sb.append(", mOverOffset = ");
            sb.append(this.a);
            StringBuilderCache.release(sb);
            return;
        }
        super.computeScroll();
    }

    public final void LIZIZ() {
        MaskState maskState;
        TeenFeedEdgeTransparentView teenFeedEdgeTransparentView;
        MaskState maskState2 = this.u;
        int i = this.c;
        if (this.r && this.l) {
            if (i >= getChildCount() - 5) {
                maskState = MaskState.ONLY_LEFT;
            } else if (i >= this.e - 5) {
                maskState = MaskState.BOTH_SIDES;
            } else {
                maskState = MaskState.ONLY_RIGHT;
            }
        } else {
            maskState = MaskState.NONE;
        }
        this.u = maskState;
        if ((maskState2 != maskState || this.a != 0) && (teenFeedEdgeTransparentView = this.f12930t) != null) {
            int i2 = C049P.LIZ[maskState.ordinal()];
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 == 4) {
                            teenFeedEdgeTransparentView.b = teenFeedEdgeTransparentView.j;
                            teenFeedEdgeTransparentView.invalidate();
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        teenFeedEdgeTransparentView.b = teenFeedEdgeTransparentView.i | teenFeedEdgeTransparentView.h;
                        teenFeedEdgeTransparentView.invalidate();
                    }
                } else {
                    teenFeedEdgeTransparentView.b = teenFeedEdgeTransparentView.i;
                    teenFeedEdgeTransparentView.invalidate();
                }
            } else {
                teenFeedEdgeTransparentView.b = teenFeedEdgeTransparentView.h;
                teenFeedEdgeTransparentView.invalidate();
            }
            teenFeedEdgeTransparentView.setLeftDrawSize((this.n + this.j) - this.a);
            teenFeedEdgeTransparentView.setRightDrawSize((this.n + this.j) * 3);
        }
    }

    public final void setClickEnabled(boolean z) {
        this.p = z;
    }

    public final void setIsTouchable(boolean z) {
        this.v = z;
    }

    public final void setOnProgressBarSelected(Function1<? super Boolean, Unit> function1) {
        this.q = function1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        return super.dispatchTouchEvent(ev);
    }

    public final void setMaskView(View view) {
        if (view instanceof TeenFeedEdgeTransparentView) {
            TeenFeedEdgeTransparentView teenFeedEdgeTransparentView = (TeenFeedEdgeTransparentView) view;
            this.f12930t = teenFeedEdgeTransparentView;
            if (teenFeedEdgeTransparentView != null) {
                teenFeedEdgeTransparentView.b = teenFeedEdgeTransparentView.j;
                teenFeedEdgeTransparentView.invalidate();
            }
        }
    }

    public final void LJFF(int i) {
        float f;
        float f2;
        int childCount = getChildCount();
        this.d = i;
        if (i > this.c) {
            for (int i2 = 0; i2 < i; i2++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i2);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof StoryProgressBar) {
                    if (i2 < i) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.0f;
                    }
                    ((StoryProgressBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt).LIZIZ(f2, false);
                }
            }
            return;
        }
        for (int i3 = childCount - 1; -1 < i3; i3--) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i3);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 instanceof StoryProgressBar) {
                if (i3 >= i) {
                    f = 0.0f;
                } else {
                    f = 1.0f;
                }
                ((StoryProgressBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2).LIZIZ(f, false);
            }
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        if (C460350Hug.LIZ(context)) {
            final int i = this.c;
            ViewTreeObserver viewTreeObserver = getViewTreeObserver();
            if (viewTreeObserver != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.049Q
                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public final void onGlobalLayout() {
                        int childCount = this.getChildCount();
                        this.LJ();
                        this.LJIIIIZZ(childCount);
                        this.LJII(0.0f, i);
                        ViewTreeObserver viewTreeObserver2 = this.getViewTreeObserver();
                        if (viewTreeObserver2 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver2, this);
                        }
                    }
                });
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean zOnInterceptTouchEvent;
        if (this.v) {
            zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        } else {
            zOnInterceptTouchEvent = false;
        }
        Boolean boolValueOf = Boolean.valueOf(zOnInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.com12.ph.w.TeenListProgressBar", "com_ss_android_ugc_aweme_teen_commonfeed_photos_widget_TeenListProgressBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.com12.ph.w.TeenListProgressBar", "com_ss_android_ugc_aweme_teen_commonfeed_photos_widget_TeenListProgressBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(int r10) {
        /*
            r9 = this;
            if (r10 > 0) goto L3
            return
        L3:
            float r0 = r9.i
            r9.j = r0
            boolean r0 = r9.LIZLLL()
            r4 = 1
            if (r0 == 0) goto L80
            int r3 = r9.getMeasuredWidth()
            if (r3 > 0) goto L15
            return
        L15:
            int r0 = r9.getMeasuredHeight()
            r9.o = r0
            float r7 = (float) r3
            float r8 = r9.j
            int r0 = r10 + (-1)
            float r6 = (float) r0
            float r0 = r8 * r6
            float r1 = r7 - r0
            float r0 = (float) r10
            float r1 = r1 / r0
            int r0 = (int) r1
            r9.n = r0
            r5 = 0
            r9.r = r5
            float r2 = (float) r0
            int r0 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
            if (r0 < 0) goto L3c
            float r0 = r9.f12929m
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 >= 0) goto L70
            boolean r0 = r9.l
            if (r0 == 0) goto L70
        L3c:
            boolean r0 = r9.l
            if (r0 == 0) goto L74
            float r1 = r9.f12929m
            int r0 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r0 >= 0) goto L74
            int r3 = (int) r1
            r9.n = r3
            float r0 = r9.i
            int r0 = (int) r0
            float r2 = (float) r0
            r9.j = r2
            r9.r = r4
            float r1 = r7 + r2
            float r0 = (float) r3
            float r0 = r0 + r2
            float r1 = r1 / r0
            int r1 = (int) r1
            r9.e = r1
            int r3 = r3 * r10
            float r0 = (float) r3
            float r2 = r2 * r6
            float r0 = r0 + r2
            float r0 = r0 - r7
            int r0 = (int) r0
            r9.h = r0
            r9.f = r5
            int r0 = r1 + (-1)
            r9.g = r0
            int r1 = r9.d
            int r0 = r9.c
            if (r1 == r0) goto L70
            r9.LJIIIZ(r0, r1, r5)
        L70:
            r9.LIZIZ()
            return
        L74:
            int r0 = r10 * 2
            int r0 = r0 - r4
            int r3 = r3 / r0
            int r0 = r3 + 1
            r9.n = r0
            float r0 = (float) r0
            r9.j = r0
            goto L70
        L80:
            int r3 = r9.getMeasuredHeight()
            if (r3 > 0) goto L87
            return
        L87:
            int r0 = r9.getMeasuredWidth()
            r9.n = r0
            float r2 = (float) r3
            float r1 = r9.j
            int r0 = r10 + (-1)
            float r0 = (float) r0
            float r0 = r0 * r1
            float r2 = r2 - r0
            float r0 = (float) r10
            float r2 = r2 / r0
            int r0 = (int) r2
            r9.o = r0
            float r0 = (float) r0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 >= 0) goto Laa
            int r0 = r10 * 2
            int r0 = r0 - r4
            int r3 = r3 / r0
            int r0 = r3 + 1
            r9.o = r0
            float r0 = (float) r0
            r9.j = r0
        Laa:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.teen.commonfeed.photos.widget.TeenListProgressBar.LIZ(int):void");
    }

    public final void LJIIIIZZ(final int i) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        ValueAnimator valueAnimatorOfFloat;
        ValueAnimator valueAnimatorOfFloat2;
        ValueAnimator valueAnimatorOfFloat3;
        ValueAnimator valueAnimatorOfFloat4;
        int childCount = getChildCount();
        if (childCount == i) {
            return;
        }
        if (childCount > 0 && !this.k) {
            if (childCount < i) {
                int childCount2 = getChildCount();
                if (i > childCount2) {
                    if (this.l) {
                        this.c = 0;
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, childCount2 - 1);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 != null) {
                        for (int i2 = childCount2; i2 < i; i2++) {
                            addView(LIZJ(i2, i));
                        }
                        LIZ(i);
                        if (LIZLLL()) {
                            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getLayoutParams();
                            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                            int i3 = (int) this.j;
                            layoutParams2.rightMargin = i3;
                            layoutParams2.setMarginEnd(i3);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2, layoutParams2);
                            float measuredWidth = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getMeasuredWidth();
                            float f = this.n;
                            valueAnimatorOfFloat3 = ObjectAnimator.ofFloat(measuredWidth, f);
                            Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat3, "ofFloat(...)");
                            valueAnimatorOfFloat3.addUpdateListener(new AUListenerS20S0101000_1(childCount2, this, 28));
                            valueAnimatorOfFloat4 = ObjectAnimator.ofFloat(0.0f, f);
                            Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat4, "ofFloat(...)");
                            valueAnimatorOfFloat4.addUpdateListener(new AUListenerS1S0102000_1(childCount2, i, (Object) this, 21));
                        } else {
                            ViewGroup.LayoutParams layoutParams3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getLayoutParams();
                            Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                            LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) layoutParams3;
                            layoutParams4.bottomMargin = (int) this.j;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2, layoutParams4);
                            float measuredHeight = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getMeasuredHeight();
                            float f2 = this.o;
                            valueAnimatorOfFloat3 = ObjectAnimator.ofFloat(measuredHeight, f2);
                            Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat3, "ofFloat(...)");
                            valueAnimatorOfFloat3.addUpdateListener(new AUListenerS20S0101000_1(childCount2, this, 29));
                            valueAnimatorOfFloat4 = ObjectAnimator.ofFloat(0.0f, f2);
                            Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat4, "ofFloat(...)");
                            valueAnimatorOfFloat4.addUpdateListener(new AUListenerS1S0102000_1(childCount2, i, (Object) this, 22));
                        }
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.play(valueAnimatorOfFloat3).with(valueAnimatorOfFloat4);
                        animatorSet.start();
                        return;
                    }
                    return;
                }
                return;
            }
            final int childCount3 = getChildCount();
            if (i < childCount3 && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i - 1)) != null) {
                if (this.l) {
                    this.c = 0;
                }
                LIZ(i);
                if (LIZLLL()) {
                    ViewGroup.LayoutParams layoutParams5 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams5, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    LinearLayout.LayoutParams layoutParams6 = (LinearLayout.LayoutParams) layoutParams5;
                    layoutParams6.rightMargin = 0;
                    layoutParams6.setMarginEnd(0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, layoutParams6);
                    float measuredWidth2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredWidth();
                    valueAnimatorOfFloat = ObjectAnimator.ofFloat(measuredWidth2, this.n);
                    Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat, "ofFloat(...)");
                    valueAnimatorOfFloat.addUpdateListener(new AUListenerS20S0101000_1(i, this, 30));
                    valueAnimatorOfFloat2 = ObjectAnimator.ofFloat(measuredWidth2, 0.0f);
                    Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat2, "ofFloat(...)");
                    valueAnimatorOfFloat2.addUpdateListener(new AUListenerS1S0102000_1(i, childCount3, (Object) this, 23));
                } else {
                    ViewGroup.LayoutParams layoutParams7 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams7, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    LinearLayout.LayoutParams layoutParams8 = (LinearLayout.LayoutParams) layoutParams7;
                    layoutParams8.bottomMargin = 0;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, layoutParams8);
                    float measuredHeight2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredHeight();
                    float f3 = this.o;
                    valueAnimatorOfFloat = ObjectAnimator.ofFloat(measuredHeight2, f3);
                    Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat, "ofFloat(...)");
                    valueAnimatorOfFloat.addUpdateListener(new AUListenerS20S0101000_1(i, this, 31));
                    valueAnimatorOfFloat2 = ObjectAnimator.ofFloat(f3, 0.0f);
                    Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat2, "ofFloat(...)");
                    valueAnimatorOfFloat2.addUpdateListener(new AUListenerS1S0102000_1(i, childCount3, (Object) this, 24));
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.play(valueAnimatorOfFloat2).with(valueAnimatorOfFloat);
                TimonTransmit.android_animation_Animator_addListener(animatorSet2, new Animator.AnimatorListener() { // from class: X.03jk
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        int i4 = childCount3 - 1;
                        if (i > i4) {
                            return;
                        }
                        while (true) {
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i4);
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3 != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3);
                            }
                            if (i4 != i) {
                                i4--;
                            } else {
                                return;
                            }
                        }
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        int i4 = childCount3 - 1;
                        if (i > i4) {
                            return;
                        }
                        while (true) {
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i4);
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3 != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3);
                            }
                            if (i4 != i) {
                                i4--;
                            } else {
                                return;
                            }
                        }
                    }
                });
                animatorSet2.start();
                return;
            }
            return;
        }
        LJ();
        LIZ(i);
        for (int i4 = 0; i4 < i; i4++) {
            addView(LIZJ(i4, i));
        }
    }

    public final void LJII(float f, int i) {
        LJI(this, i, 0.0f, 0L, 12);
        LJI(this, i, f, 0L, 12);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TeenListProgressBar(Context ctx, AttributeSet attributeSet) {
        super(ctx, attributeSet, 0);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Context context = getContext();
        this.b = context;
        float fDip2Px = UIUtils.dip2Px(context, 3.0f);
        this.i = fDip2Px;
        this.j = fDip2Px;
        this.k = true;
        this.l = true;
        this.f12929m = Math.max(3.0f, UIUtils.dip2Px(context, 3.0f));
        this.s = new Scroller(ctx);
        this.u = MaskState.NONE;
        ViewConfiguration.get(getContext()).getScaledTouchSlop();
        ViewConfiguration.getLongPressTimeout();
        this.v = true;
        new Runnable() { // from class: X.049R
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.getClass();
                this.a.getClass();
            }
        };
    }

    public final StoryProgressBar LIZJ(int i, int i2) {
        LinearLayout.LayoutParams layoutParams;
        Context mContext = this.b;
        Intrinsics.checkNotNullExpressionValue(mContext, "mContext");
        StoryProgressBar storyProgressBar = new StoryProgressBar(mContext);
        if (LIZLLL()) {
            layoutParams = new LinearLayout.LayoutParams(-2, -1);
            layoutParams.width = this.n;
            if (i < i2 - 1) {
                int i3 = (int) this.j;
                layoutParams.rightMargin = i3;
                layoutParams.setMarginEnd(i3);
            }
        } else {
            storyProgressBar.setOrientation(1);
            layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.height = this.o;
            layoutParams.width = this.n;
            if (i < i2 - 1) {
                layoutParams.bottomMargin = (int) this.j;
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(storyProgressBar, layoutParams);
        if (this.p && LIZLLL()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(storyProgressBar, new ACListenerS7S0101000_2(i, this, 50));
        }
        return storyProgressBar;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int childCount = getChildCount();
        if (childCount > 0) {
            LIZ(childCount);
            int i3 = 0;
            do {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i3);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                    ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                    layoutParams2.height = this.o;
                    layoutParams2.width = this.n;
                    if (i3 < childCount - 1) {
                        if (LIZLLL()) {
                            float f = this.j;
                            layoutParams2.rightMargin = (int) f;
                            layoutParams2.setMarginEnd((int) f);
                        } else {
                            layoutParams2.bottomMargin = (int) this.j;
                        }
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, layoutParams2);
                }
                i3++;
            } while (i3 < childCount);
            this.k = false;
        }
    }

    public final void LJIIIZ(int i, int i2, boolean z) {
        int iMax;
        if (this.r && this.l) {
            int childCount = getChildCount() - 1;
            int i3 = i2 - i;
            if (i3 > 0) {
                iMax = Math.min(Math.max(0, (i2 - this.g) + 5), childCount - this.g);
            } else {
                if (i3 >= 0) {
                    return;
                }
                iMax = Math.max(-this.f, Math.min(0, (i2 - this.g) + 5));
            }
            if (iMax != 0) {
                this.f += iMax;
                this.g += iMax;
                float f = (this.n + this.j) * iMax;
                if (z) {
                    int scrollX = (int) f;
                    if (i2 == 0) {
                        this.f = 0;
                        this.g = this.e - 1;
                        scrollTo(0, 0);
                        return;
                    } else {
                        int scrollX2 = getScrollX() + scrollX;
                        int i4 = this.h;
                        if (scrollX2 > i4) {
                            scrollX = i4 - getScrollX();
                        }
                        this.s.startScroll(getScrollX(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this), scrollX, 0);
                        invalidate();
                        return;
                    }
                }
                scrollTo(this.h, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this));
            }
        }
    }

    public static void LJI(TeenListProgressBar teenListProgressBar, int i, float f, long j, int i2) {
        boolean z;
        if ((i2 & 4) != 0) {
            j = 300;
        }
        if ((i2 & 8) != 0) {
            z = true;
        } else {
            z = false;
        }
        teenListProgressBar.d = i;
        if (teenListProgressBar.c != i) {
            if (f == 1.0f) {
                teenListProgressBar.LJII(f, i);
            } else {
                teenListProgressBar.LJFF(i);
            }
            teenListProgressBar.LJIIIZ(teenListProgressBar.c, i, true);
        } else {
            int childCount = teenListProgressBar.getChildCount();
            for (int i3 = i + 1; i3 < childCount; i3++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(teenListProgressBar, i3);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof StoryProgressBar) {
                    ((StoryProgressBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt).LIZIZ(0.0f, false);
                }
            }
            if (i >= 0 && i < teenListProgressBar.getChildCount()) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(teenListProgressBar, i);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 instanceof StoryProgressBar) {
                    StoryProgressBar storyProgressBar = (StoryProgressBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2;
                    storyProgressBar.setAnimationInterval(j);
                    storyProgressBar.LIZIZ(f, z);
                }
            }
        }
        teenListProgressBar.c = i;
    }
}
