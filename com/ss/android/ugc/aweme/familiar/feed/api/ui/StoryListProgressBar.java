package com.ss.android.ugc.aweme.familiar.feed.api.ui;

import X.C0XNL;
import X.C1667490tNw;
import X.C1667590tO6;
import X.C460350Hug;
import X.InterfaceC1076310e0Q;
import X.InterfaceC1076330e0S;
import X.InterfaceC1661340tE1;
import X.InterfaceC1665600tKt;
import X.InterfaceC1667660tOD;
import X.InterfaceC1667670tOE;
import X.RunnableC1667530tO0;
import Y.ACListenerS7S0101000_2;
import Y.AUListenerS1S0102000_1;
import Y.AUListenerS20S0101000_1;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.Handler;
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
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.feed.api.model.ProgressBarConfig;
import com.ss.android.ugc.aweme.seekbar.ISeekbarService;
import com.ss.android.ugc.aweme.seekbar.SeekbarServiceImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.util.List;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public final class StoryListProgressBar extends LinearLayout implements InterfaceC1661340tE1 {
    public final int A;
    public final int B;
    public float C;
    public float D;
    public InterfaceC1076330e0S E;
    public boolean F;
    public boolean G;
    public final RunnableC1667530tO0 H;
    public boolean I;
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
    public ProgressBarConfig k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f9732m;
    public float n;
    public int o;
    public int p;
    public int q;
    public boolean r;
    public Function1<? super Boolean, Unit> s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f9733t;
    public final Scroller u;
    public StyleEdgeTransparentView2 v;
    public MaskState w;
    public View x;
    public Rect y;
    public final C1667590tO6 z;

    public final InterfaceC1667670tOE getMListProgressBarDrawPositionListener() {
        return null;
    }

    @Override // X.InterfaceC1661340tE1
    public View getRealView() {
        return this;
    }

    @Override // X.InterfaceC1661340tE1, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
    }

    @Override // X.InterfaceC1661340tE1, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
    }

    @Override // X.InterfaceC1661340tE1, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
    }

    public final void setMListProgressBarDrawPositionListener(InterfaceC1667670tOE interfaceC1667670tOE) {
    }

    public void setProgressBarDrawPositionListener(InterfaceC1667670tOE interfaceC1667670tOE) {
    }

    public int getCurrentPosition() {
        return this.c;
    }

    public final boolean getShouldTriggerProgressbar() {
        return this.I;
    }

    public int getPosition() {
        return getCurrentPosition();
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

    public final void LJIIIZ() {
        this.f = 0;
        this.g = RangesKt___RangesKt.coerceAtMost(this.e - 1, getChildCount() - 1);
    }

    @Override // X.InterfaceC1661340tE1
    public final void reset() {
        this.c = 0;
        this.p = 0;
        this.q = 0;
        this.j = this.i;
        this.y = null;
        if (this.f9732m) {
            this.f9733t = false;
            this.h = 0;
            this.a = 0;
            LJIIIZ();
            scrollTo(0, 0);
        }
        h0(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
    }

    @Override // android.view.View
    public final void computeScroll() {
        if (this.f9733t && this.f9732m) {
            if (this.u.computeScrollOffset()) {
                scrollTo(this.u.getCurrX(), this.u.getCurrY());
                postInvalidate();
                return;
            }
            int i = (int) (this.f * (this.p + this.j));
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
        StyleEdgeTransparentView2 styleEdgeTransparentView2;
        MaskState maskState2 = this.w;
        int i = this.c;
        if (this.f9733t && this.f9732m) {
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
        this.w = maskState;
        if ((maskState2 != maskState || this.a != 0) && (styleEdgeTransparentView2 = this.v) != null) {
            int i2 = C1667490tNw.LIZ[maskState.ordinal()];
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 == 4) {
                            styleEdgeTransparentView2.b = styleEdgeTransparentView2.j;
                            styleEdgeTransparentView2.invalidate();
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        styleEdgeTransparentView2.b = styleEdgeTransparentView2.i | styleEdgeTransparentView2.h;
                        styleEdgeTransparentView2.invalidate();
                    }
                } else {
                    styleEdgeTransparentView2.b = styleEdgeTransparentView2.i;
                    styleEdgeTransparentView2.invalidate();
                }
            } else {
                styleEdgeTransparentView2.b = styleEdgeTransparentView2.h;
                styleEdgeTransparentView2.invalidate();
            }
            ProgressBarConfig progressBarConfig = this.k;
            if (progressBarConfig != null) {
                float f = progressBarConfig.LIZLLL;
                if (f >= 0.0f) {
                    styleEdgeTransparentView2.setLeftDrawSize(f);
                    styleEdgeTransparentView2.setRightDrawSize(f);
                    return;
                }
            }
            styleEdgeTransparentView2.setLeftDrawSize((this.p + this.j) - this.a);
            styleEdgeTransparentView2.setRightDrawSize((this.p + this.j) * 3);
        }
    }

    public void setClickEnabled(boolean z) {
        this.r = z;
    }

    public void setIsTouchable(boolean z) {
        this.G = z;
    }

    public void setMusicCoverView(View view) {
        this.x = view;
    }

    public void setOnProgressBarSelected(Function1<? super Boolean, Unit> function1) {
        this.s = function1;
    }

    public final void setShouldTriggerProgressbar(boolean z) {
        this.I = z;
    }

    public void setTagProx(Object obj) {
        setTag(obj);
    }

    public void setVisibilityProx(int i) {
        setVisibility(i);
    }

    @Override // X.InterfaceC1661340tE1
    public final void show(int i) {
        LJII(i);
    }

    public void setProgressBarGestureListener(InterfaceC1076310e0Q listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // X.InterfaceC1661340tE1
    public void setPosition(int i) {
        LJ(i, 1.0f, 300L, true);
    }

    public void setProgressBarConfig(ProgressBarConfig progressBarConfig) {
        boolean z;
        this.k = progressBarConfig;
        if (progressBarConfig != null && (z = progressBarConfig.LIZIZ)) {
            this.f9732m = z;
            this.o = progressBarConfig.LIZJ;
        }
    }

    public void setProgressBarGestureListener(InterfaceC1076330e0S listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.E = listener;
    }

    public void setMaskView(View view) {
        if (view instanceof StyleEdgeTransparentView2) {
            StyleEdgeTransparentView2 styleEdgeTransparentView2 = (StyleEdgeTransparentView2) view;
            this.v = styleEdgeTransparentView2;
            if (styleEdgeTransparentView2 != null) {
                styleEdgeTransparentView2.b = styleEdgeTransparentView2.j;
                styleEdgeTransparentView2.invalidate();
            }
        }
    }

    public final void h0(int i) {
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
        FamiliarFeedService.INSTANCE.executeOperationInPadMode(new ALambdaS864S0100000_33(this, 262));
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        if (C460350Hug.LIZ(context)) {
            final int i = this.c;
            ViewTreeObserver viewTreeObserver = getViewTreeObserver();
            if (viewTreeObserver != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0t8Q
                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public final void onGlobalLayout() {
                        int childCount = this.getChildCount();
                        this.reset();
                        this.LJII(childCount);
                        this.LJI(0.0f, i);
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
        if (this.G) {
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fa.f.api.ui.StoryListProgressBar", "com_ss_android_ugc_aweme_familiar_feed_api_ui_StoryListProgressBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fa.f.api.ui.StoryListProgressBar", "com_ss_android_ugc_aweme_familiar_feed_api_ui_StoryListProgressBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setProgressColor(List<Pair<String, String>> colors) {
        StoryProgressBar storyProgressBar;
        Intrinsics.checkNotNullParameter(colors, "colors");
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (i < colors.size()) {
                Pair<String, String> pair = colors.get(i);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i);
                if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof StoryProgressBar) && (storyProgressBar = (StoryProgressBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) != null) {
                    String progressColor = pair.getFirst();
                    String progressBgColor = pair.getSecond();
                    Intrinsics.checkNotNullParameter(progressColor, "progressColor");
                    Intrinsics.checkNotNullParameter(progressBgColor, "progressBgColor");
                    if (progressColor.length() > 0) {
                        storyProgressBar.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(progressColor);
                    } else {
                        storyProgressBar.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#73FFFFFF");
                    }
                    storyProgressBar.p.setColor(storyProgressBar.e);
                    if (progressBgColor.length() > 0) {
                        storyProgressBar.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(progressBgColor);
                    } else {
                        storyProgressBar.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(storyProgressBar.getContext(), R.color.__res_0x7f06008e);
                    }
                    storyProgressBar.q.setColor(storyProgressBar.f);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(int r9) {
        /*
            Method dump skipped, instructions count: 212
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.familiar.feed.api.ui.StoryListProgressBar.LIZ(int):void");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        InterfaceC1076330e0S interfaceC1076330e0S = this.E;
        if (interfaceC1076330e0S != null && interfaceC1076330e0S.LJLI()) {
            int actionMasked = ev.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked != 2) {
                        if (actionMasked != 3) {
                            if (!this.F && !super.dispatchTouchEvent(ev)) {
                                return false;
                            }
                            return true;
                        }
                    } else {
                        if (this.y == null) {
                            Rect rect = new Rect();
                            this.y = rect;
                            View view = this.x;
                            if (view != null) {
                                view.getGlobalVisibleRect(rect);
                            }
                        }
                        float fAbs = Math.abs(ev.getRawX() - this.C);
                        if (this.G && fAbs > this.A && Math.abs(ev.getRawY() - this.D) < fAbs) {
                            this.I = true;
                        }
                        if (fAbs > this.A && this.I) {
                            if (!this.G) {
                                return false;
                            }
                            InterfaceC1076330e0S interfaceC1076330e0S2 = this.E;
                            if (interfaceC1076330e0S2 != null) {
                                interfaceC1076330e0S2.onMove(ev);
                            }
                            this.F = true;
                        } else {
                            Rect rect2 = this.y;
                            if (rect2 != null && rect2.contains((int) ev.getX(), (int) ev.getY())) {
                                return super.dispatchTouchEvent(ev);
                            }
                        }
                        super.dispatchTouchEvent(ev);
                        return this.F;
                    }
                }
                if (this.F) {
                    InterfaceC1076330e0S interfaceC1076330e0S3 = this.E;
                    if (interfaceC1076330e0S3 != null) {
                        ev.getActionMasked();
                        interfaceC1076330e0S3.LJIILIIL(ev);
                    }
                    Handler handler = getHandler();
                    if (handler != null) {
                        QmiHandler.removeCallbacks2(handler, this.H);
                    }
                }
                this.I = false;
                if (!this.F && !super.dispatchTouchEvent(ev)) {
                    return false;
                }
                return true;
            }
            this.C = ev.getRawX();
            this.D = ev.getRawY();
            InterfaceC1076330e0S interfaceC1076330e0S4 = this.E;
            if (interfaceC1076330e0S4 != null) {
                interfaceC1076330e0S4.onDown(ev);
            }
            Handler handler2 = getHandler();
            if (handler2 != null) {
                handler2.postDelayed(this.H, this.B);
            }
            this.F = false;
            return super.dispatchTouchEvent(ev);
        }
        return super.dispatchTouchEvent(ev);
    }

    public final void LJII(final int i) {
        ISeekbarService iSeekbarServiceLIZIZ;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        ValueAnimator valueAnimatorOfFloat;
        ValueAnimator valueAnimatorOfFloat2;
        ValueAnimator valueAnimatorOfFloat3;
        ValueAnimator valueAnimatorOfFloat4;
        int childCount = getChildCount();
        if (childCount == i) {
            return;
        }
        if (childCount > 0 && !this.l) {
            if (childCount < i) {
                int childCount2 = getChildCount();
                if (i > childCount2) {
                    if (this.f9732m) {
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
                            float f = this.p;
                            valueAnimatorOfFloat3 = ObjectAnimator.ofFloat(measuredWidth, f);
                            Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat3, "ofFloat(...)");
                            valueAnimatorOfFloat3.addUpdateListener(new AUListenerS20S0101000_1(childCount2, this, 9));
                            valueAnimatorOfFloat4 = ObjectAnimator.ofFloat(0.0f, f);
                            Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat4, "ofFloat(...)");
                            valueAnimatorOfFloat4.addUpdateListener(new AUListenerS1S0102000_1(childCount2, i, (Object) this, 8));
                        } else {
                            ViewGroup.LayoutParams layoutParams3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getLayoutParams();
                            Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                            LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) layoutParams3;
                            layoutParams4.bottomMargin = (int) this.j;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2, layoutParams4);
                            float measuredHeight = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getMeasuredHeight();
                            float f2 = this.q;
                            valueAnimatorOfFloat3 = ObjectAnimator.ofFloat(measuredHeight, f2);
                            Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat3, "ofFloat(...)");
                            valueAnimatorOfFloat3.addUpdateListener(new AUListenerS20S0101000_1(childCount2, this, 10));
                            valueAnimatorOfFloat4 = ObjectAnimator.ofFloat(0.0f, f2);
                            Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat4, "ofFloat(...)");
                            valueAnimatorOfFloat4.addUpdateListener(new AUListenerS1S0102000_1(childCount2, i, (Object) this, 9));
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
                if (this.f9732m) {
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
                    valueAnimatorOfFloat = ObjectAnimator.ofFloat(measuredWidth2, this.p);
                    Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat, "ofFloat(...)");
                    valueAnimatorOfFloat.addUpdateListener(new AUListenerS20S0101000_1(i, this, 11));
                    valueAnimatorOfFloat2 = ObjectAnimator.ofFloat(measuredWidth2, 0.0f);
                    Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat2, "ofFloat(...)");
                    valueAnimatorOfFloat2.addUpdateListener(new AUListenerS1S0102000_1(i, childCount3, (Object) this, 10));
                } else {
                    ViewGroup.LayoutParams layoutParams7 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams7, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    LinearLayout.LayoutParams layoutParams8 = (LinearLayout.LayoutParams) layoutParams7;
                    layoutParams8.bottomMargin = 0;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, layoutParams8);
                    float measuredHeight2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredHeight();
                    float f3 = this.q;
                    valueAnimatorOfFloat = ObjectAnimator.ofFloat(measuredHeight2, f3);
                    Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat, "ofFloat(...)");
                    valueAnimatorOfFloat.addUpdateListener(new AUListenerS20S0101000_1(i, this, 12));
                    valueAnimatorOfFloat2 = ObjectAnimator.ofFloat(f3, 0.0f);
                    Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat2, "ofFloat(...)");
                    valueAnimatorOfFloat2.addUpdateListener(new AUListenerS1S0102000_1(i, childCount3, (Object) this, 11));
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.play(valueAnimatorOfFloat2).with(valueAnimatorOfFloat);
                TimonTransmit.android_animation_Animator_addListener(animatorSet2, new Animator.AnimatorListener() { // from class: X.03ji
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
        reset();
        LIZ(i);
        for (int i4 = 0; i4 < i; i4++) {
            StoryProgressBar storyProgressBarLIZJ = LIZJ(i4, i);
            addView(storyProgressBarLIZJ);
            if (i == 1) {
                Set<InterfaceC1665600tKt> customProgressDrawer = storyProgressBarLIZJ.getCustomProgressDrawer();
                Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISeekbarService.class, false);
                if (serviceFromMap != null) {
                    iSeekbarServiceLIZIZ = (ISeekbarService) serviceFromMap;
                } else {
                    iSeekbarServiceLIZIZ = SeekbarServiceImpl.LIZIZ();
                }
                customProgressDrawer.addAll(iSeekbarServiceLIZIZ.LIZ(storyProgressBarLIZJ));
            }
        }
    }

    public final void LJI(float f, int i) {
        LJ(i, 0.0f, 300L, true);
        LJ(i, f, 300L, true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.0tO0] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0tO6] */
    public StoryListProgressBar(Context ctx, AttributeSet attributeSet) {
        super(ctx, attributeSet, 0);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Context context = getContext();
        this.b = context;
        float fDip2Px = UIUtils.dip2Px(context, 3.0f);
        this.i = fDip2Px;
        this.j = fDip2Px;
        this.l = true;
        this.f9732m = true;
        this.n = Math.max(3.0f, UIUtils.dip2Px(context, 3.0f));
        this.u = new Scroller(ctx);
        this.w = MaskState.NONE;
        this.z = new InterfaceC1667660tOD() { // from class: X.0tO6
            @Override // X.InterfaceC1667660tOD
            public final void LIZ() {
                this.LIZ.getMListProgressBarDrawPositionListener();
            }
        };
        this.A = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        this.B = ViewConfiguration.getLongPressTimeout();
        this.G = true;
        this.H = new Runnable() { // from class: X.0tO0
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC1076330e0S interfaceC1076330e0S = this.a.E;
                if (interfaceC1076330e0S != null) {
                    interfaceC1076330e0S.onLongPress();
                }
                this.a.F = true;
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
            layoutParams.width = this.p;
            if (i < i2 - 1) {
                int i3 = (int) this.j;
                layoutParams.rightMargin = i3;
                layoutParams.setMarginEnd(i3);
            }
        } else {
            storyProgressBar.setOrientation(1);
            layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.height = this.q;
            layoutParams.width = this.p;
            if (i < i2 - 1) {
                layoutParams.bottomMargin = (int) this.j;
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(storyProgressBar, layoutParams);
        ProgressBarConfig progressBarConfig = this.k;
        if (progressBarConfig != null) {
            storyProgressBar.setProgressBarConfig(progressBarConfig);
        }
        if (this.r && LIZLLL()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(storyProgressBar, new ACListenerS7S0101000_2(i, this, 27));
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
                    layoutParams2.height = this.q;
                    layoutParams2.width = this.p;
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
            this.l = false;
        }
    }

    public final void LJIIIIZZ(int i, int i2, boolean z) {
        int iMax;
        if (this.f9733t && this.f9732m) {
            int childCount = getChildCount() - 1;
            int i3 = i2 - i;
            if (i3 > 0) {
                iMax = Math.min(Math.max(0, (i2 - this.g) + 5), childCount - this.g);
            } else {
                if (i3 < 0) {
                    iMax = Math.max(-this.f, Math.min(0, (i2 - this.g) + 5));
                }
                this.c = i2;
            }
            if (iMax != 0) {
                this.f += iMax;
                this.g += iMax;
                float f = (this.p + this.j) * iMax;
                if (z) {
                    int scrollX = (int) f;
                    if (i2 == 0) {
                        LJIIIZ();
                        scrollTo(0, 0);
                    } else {
                        int scrollX2 = getScrollX() + scrollX;
                        int i4 = this.h;
                        if (scrollX2 > i4) {
                            scrollX = i4 - getScrollX();
                        }
                        this.u.startScroll(getScrollX(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this), scrollX, 0);
                        invalidate();
                    }
                } else {
                    scrollTo(this.h, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this));
                }
            }
            this.c = i2;
        }
    }

    @Override // X.InterfaceC1661340tE1
    public final void hB(int i, float f, boolean z, long j) {
        LJ(i, f, j, z);
    }

    public final void LJ(int i, float f, long j, boolean z) {
        StoryProgressBar storyProgressBar;
        StoryProgressBar storyProgressBar2;
        this.d = i;
        if (this.c != i) {
            h0(i);
            LJIIIIZZ(this.c, i, true);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, this.c);
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof StoryProgressBar) && (storyProgressBar2 = (StoryProgressBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) != null) {
                storyProgressBar2.setMProgressBarDrawPositionListener(null);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i);
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 instanceof StoryProgressBar) && (storyProgressBar = (StoryProgressBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2) != null) {
                storyProgressBar.setMProgressBarDrawPositionListener(this.z);
            }
            this.c = i;
            LJI(f, i);
        } else {
            int childCount = getChildCount();
            for (int i2 = i + 1; i2 < childCount; i2++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i2);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3 instanceof StoryProgressBar) {
                    ((StoryProgressBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3).LIZIZ(0.0f, false);
                }
            }
            for (int i3 = 0; i3 < i; i3++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i3);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt4 instanceof StoryProgressBar) {
                    ((StoryProgressBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt4).LIZIZ(1.0f, false);
                }
            }
            if (i >= 0 && i < getChildCount()) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt5 instanceof StoryProgressBar) {
                    StoryProgressBar storyProgressBar3 = (StoryProgressBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt5;
                    if (storyProgressBar3.getMProgressBarDrawPositionListener() == null) {
                        storyProgressBar3.setMProgressBarDrawPositionListener(this.z);
                    }
                    storyProgressBar3.setAnimationInterval(j);
                    storyProgressBar3.LIZIZ(f, z);
                }
            }
        }
        this.c = i;
    }
}
