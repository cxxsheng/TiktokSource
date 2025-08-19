package com.bytedance.ies.ugc.aweme.horizon.ui.api;

import X.C0XNL;
import X.C1667480tNv;
import X.C1667520tNz;
import X.InterfaceC1076310e0Q;
import X.InterfaceC1665600tKt;
import X.InterfaceC1667600tO7;
import X.InterfaceC1667610tO8;
import X.InterfaceC1667680tOF;
import X.RunnableC1667540tO1;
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
import com.bytedance.ies.ugc.aweme.horizon.ui.api.FeedListProgressBar;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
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
public final class FeedListProgressBar extends LinearLayout implements InterfaceC1667680tOF {
    public final int A;
    public float B;
    public float C;
    public InterfaceC1076310e0Q D;
    public boolean E;
    public boolean F;
    public final RunnableC1667540tO1 G;
    public boolean H;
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
    public final boolean l;

    /* renamed from: m, reason: collision with root package name */
    public float f7714m;
    public int n;
    public int o;
    public boolean p;
    public Function1<? super Boolean, Unit> q;
    public boolean r;
    public final Scroller s;

    /* renamed from: t, reason: collision with root package name */
    public StyleEdgeTransparentView2 f7715t;
    public MaskState u;
    public View v;
    public Rect w;
    public InterfaceC1667600tO7 x;
    public final C1667520tNz y;
    public final int z;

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

    public int getCurrentPosition() {
        return this.c;
    }

    public final InterfaceC1667600tO7 getMListProgressBarDrawPositionListener() {
        return this.x;
    }

    public final boolean getShouldTriggerProgressbar() {
        return this.H;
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
        this.n = 0;
        this.o = 0;
        this.j = this.i;
        this.w = null;
        if (this.l) {
            this.r = false;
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
        StyleEdgeTransparentView2 styleEdgeTransparentView2;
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
        if ((maskState2 != maskState || this.a != 0) && (styleEdgeTransparentView2 = this.f7715t) != null) {
            int i2 = C1667480tNv.LIZ[maskState.ordinal()];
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
            styleEdgeTransparentView2.setLeftDrawSize((this.n + this.j) - this.a);
            styleEdgeTransparentView2.setRightDrawSize((this.n + this.j) * 3);
        }
    }

    public void setClickEnabled(boolean z) {
        this.p = z;
    }

    public void setIsTouchable(boolean z) {
        this.F = z;
    }

    public final void setMListProgressBarDrawPositionListener(InterfaceC1667600tO7 interfaceC1667600tO7) {
        this.x = interfaceC1667600tO7;
    }

    public void setMusicCoverView(View view) {
        this.v = view;
    }

    public void setOnProgressBarSelected(Function1<? super Boolean, Unit> function1) {
        this.q = function1;
    }

    @Override // X.InterfaceC1667680tOF
    public void setProgressBarDrawPositionListener(InterfaceC1667600tO7 interfaceC1667600tO7) {
        this.x = interfaceC1667600tO7;
    }

    public final void setShouldTriggerProgressbar(boolean z) {
        this.H = z;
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
        this.D = listener;
    }

    public final void setTagProx(Object obj) {
        setTag(obj);
        boolean z = obj instanceof String;
    }

    @Override // X.InterfaceC1661340tE1
    public void setPosition(int i) {
        LJ(i, 1.0f, 300L, true);
    }

    @Override // X.InterfaceC1667680tOF
    public final void q8(boolean z) {
        FeedProgressBar feedProgressBar;
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if ((childAt instanceof FeedProgressBar) && (feedProgressBar = (FeedProgressBar) childAt) != null) {
                feedProgressBar.f7716m = z;
            }
        }
    }

    public void setMaskView(View view) {
        if (view instanceof StyleEdgeTransparentView2) {
            StyleEdgeTransparentView2 styleEdgeTransparentView2 = (StyleEdgeTransparentView2) view;
            this.f7715t = styleEdgeTransparentView2;
            if (styleEdgeTransparentView2 != null) {
                styleEdgeTransparentView2.b = styleEdgeTransparentView2.j;
                styleEdgeTransparentView2.invalidate();
            }
        }
    }

    public final void h0(int i) {
        float f;
        this.d = i;
        if (i > this.c) {
            for (int i2 = 0; i2 < i; i2++) {
                View childAt = getChildAt(i2);
                if (childAt instanceof FeedProgressBar) {
                    ((FeedProgressBar) childAt).LIZIZ(1.0f, false);
                }
            }
            return;
        }
        for (int childCount = getChildCount() - 1; -1 < childCount; childCount--) {
            View childAt2 = getChildAt(childCount);
            if (childAt2 instanceof FeedProgressBar) {
                if (childCount >= i) {
                    f = 0.0f;
                } else {
                    f = 1.0f;
                }
                ((FeedProgressBar) childAt2).LIZIZ(f, false);
            }
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        PadCommonServiceImpl.LIZJ().executeOperationInPadMode(new ALambdaS864S0100000_33(this, 72));
        if (IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) {
            final int i = this.c;
            ViewTreeObserver viewTreeObserver = getViewTreeObserver();
            if (viewTreeObserver != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0t8u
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
        if (this.F) {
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
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.hor.ui.api.FeedListProgressBar", "com_bytedance_ies_ugc_aweme_horizon_ui_api_FeedListProgressBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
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
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.hor.ui.api.FeedListProgressBar", "com_bytedance_ies_ugc_aweme_horizon_ui_api_FeedListProgressBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC1667680tOF
    public void setProgressColor(List<Pair<String, String>> colors) {
        FeedProgressBar feedProgressBar;
        Intrinsics.checkNotNullParameter(colors, "colors");
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (i < colors.size()) {
                Pair<String, String> pair = colors.get(i);
                View childAt = getChildAt(i);
                if ((childAt instanceof FeedProgressBar) && (feedProgressBar = (FeedProgressBar) childAt) != null) {
                    String progressColor = pair.getFirst();
                    String progressBgColor = pair.getSecond();
                    Intrinsics.checkNotNullParameter(progressColor, "progressColor");
                    Intrinsics.checkNotNullParameter(progressBgColor, "progressBgColor");
                    if (progressColor.length() > 0) {
                        feedProgressBar.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(progressColor);
                    } else {
                        feedProgressBar.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#73FFFFFF");
                    }
                    feedProgressBar.p.setColor(feedProgressBar.e);
                    if (progressBgColor.length() > 0) {
                        feedProgressBar.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(progressBgColor);
                    } else {
                        feedProgressBar.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(feedProgressBar.getContext(), R.color.__res_0x7f06008e);
                    }
                    feedProgressBar.q.setColor(feedProgressBar.f);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(int r9) {
        /*
            Method dump skipped, instructions count: 188
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.horizon.ui.api.FeedListProgressBar.LIZ(int):void");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        InterfaceC1076310e0Q interfaceC1076310e0Q = this.D;
        if (interfaceC1076310e0Q != null && interfaceC1076310e0Q.LJLI()) {
            int actionMasked = ev.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked != 2) {
                        if (actionMasked != 3) {
                            if (!this.E && !super.dispatchTouchEvent(ev)) {
                                return false;
                            }
                            return true;
                        }
                    } else {
                        if (this.w == null) {
                            Rect rect = new Rect();
                            this.w = rect;
                            View view = this.v;
                            if (view != null) {
                                view.getGlobalVisibleRect(rect);
                            }
                        }
                        float fAbs = Math.abs(ev.getRawX() - this.B);
                        if (this.F && fAbs > this.z && Math.abs(ev.getRawY() - this.C) < fAbs) {
                            this.H = true;
                        }
                        if (fAbs > this.z && this.H) {
                            if (!this.F) {
                                return false;
                            }
                            InterfaceC1076310e0Q interfaceC1076310e0Q2 = this.D;
                            if (interfaceC1076310e0Q2 != null) {
                                interfaceC1076310e0Q2.onMove(ev);
                            }
                            this.E = true;
                        } else {
                            Rect rect2 = this.w;
                            if (rect2 != null && rect2.contains((int) ev.getX(), (int) ev.getY())) {
                                return super.dispatchTouchEvent(ev);
                            }
                        }
                        super.dispatchTouchEvent(ev);
                        return this.E;
                    }
                }
                if (this.E) {
                    InterfaceC1076310e0Q interfaceC1076310e0Q3 = this.D;
                    if (interfaceC1076310e0Q3 != null) {
                        ev.getActionMasked();
                        interfaceC1076310e0Q3.LJIILIIL(ev);
                    }
                    Handler handler = getHandler();
                    if (handler != null) {
                        QmiHandler.removeCallbacks2(handler, this.G);
                    }
                }
                this.H = false;
                if (!this.E && !super.dispatchTouchEvent(ev)) {
                    return false;
                }
                return true;
            }
            this.B = ev.getRawX();
            this.C = ev.getRawY();
            InterfaceC1076310e0Q interfaceC1076310e0Q4 = this.D;
            if (interfaceC1076310e0Q4 != null) {
                interfaceC1076310e0Q4.onDown(ev);
            }
            Handler handler2 = getHandler();
            if (handler2 != null) {
                handler2.postDelayed(this.G, this.A);
            }
            this.E = false;
            return super.dispatchTouchEvent(ev);
        }
        return super.dispatchTouchEvent(ev);
    }

    public final void LJII(final int i) {
        ISeekbarService iSeekbarServiceLIZIZ;
        View childAt;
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
                    View childAt2 = getChildAt(childCount2 - 1);
                    if (childAt2 != null) {
                        for (int i2 = childCount2; i2 < i; i2++) {
                            addView(LIZJ(i2, i));
                        }
                        LIZ(i);
                        if (LIZLLL()) {
                            ViewGroup.LayoutParams layoutParams = childAt2.getLayoutParams();
                            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                            int i3 = (int) this.j;
                            layoutParams2.rightMargin = i3;
                            layoutParams2.setMarginEnd(i3);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(childAt2, layoutParams2);
                            float measuredWidth = childAt2.getMeasuredWidth();
                            float f = this.n;
                            valueAnimatorOfFloat3 = ObjectAnimator.ofFloat(measuredWidth, f);
                            Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat3, "ofFloat(...)");
                            valueAnimatorOfFloat3.addUpdateListener(new AUListenerS20S0101000_1(childCount2, this, 4));
                            valueAnimatorOfFloat4 = ObjectAnimator.ofFloat(0.0f, f);
                            Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat4, "ofFloat(...)");
                            valueAnimatorOfFloat4.addUpdateListener(new AUListenerS1S0102000_1(childCount2, i, (Object) this, 1));
                        } else {
                            ViewGroup.LayoutParams layoutParams3 = childAt2.getLayoutParams();
                            Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                            LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) layoutParams3;
                            layoutParams4.bottomMargin = (int) this.j;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(childAt2, layoutParams4);
                            float measuredHeight = childAt2.getMeasuredHeight();
                            float f2 = this.o;
                            valueAnimatorOfFloat3 = ObjectAnimator.ofFloat(measuredHeight, f2);
                            Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat3, "ofFloat(...)");
                            valueAnimatorOfFloat3.addUpdateListener(new AUListenerS20S0101000_1(childCount2, this, 5));
                            valueAnimatorOfFloat4 = ObjectAnimator.ofFloat(0.0f, f2);
                            Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat4, "ofFloat(...)");
                            valueAnimatorOfFloat4.addUpdateListener(new AUListenerS1S0102000_1(childCount2, i, (Object) this, 2));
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
            if (i < childCount3 && (childAt = getChildAt(i - 1)) != null) {
                if (this.l) {
                    this.c = 0;
                }
                LIZ(i);
                if (LIZLLL()) {
                    ViewGroup.LayoutParams layoutParams5 = childAt.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams5, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    LinearLayout.LayoutParams layoutParams6 = (LinearLayout.LayoutParams) layoutParams5;
                    layoutParams6.rightMargin = 0;
                    layoutParams6.setMarginEnd(0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(childAt, layoutParams6);
                    float measuredWidth2 = childAt.getMeasuredWidth();
                    valueAnimatorOfFloat = ObjectAnimator.ofFloat(measuredWidth2, this.n);
                    Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat, "ofFloat(...)");
                    valueAnimatorOfFloat.addUpdateListener(new AUListenerS20S0101000_1(i, this, 6));
                    valueAnimatorOfFloat2 = ObjectAnimator.ofFloat(measuredWidth2, 0.0f);
                    Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat2, "ofFloat(...)");
                    valueAnimatorOfFloat2.addUpdateListener(new AUListenerS1S0102000_1(i, childCount3, (Object) this, 3));
                } else {
                    ViewGroup.LayoutParams layoutParams7 = childAt.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams7, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    LinearLayout.LayoutParams layoutParams8 = (LinearLayout.LayoutParams) layoutParams7;
                    layoutParams8.bottomMargin = 0;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(childAt, layoutParams8);
                    float measuredHeight2 = childAt.getMeasuredHeight();
                    float f3 = this.o;
                    valueAnimatorOfFloat = ObjectAnimator.ofFloat(measuredHeight2, f3);
                    Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat, "ofFloat(...)");
                    valueAnimatorOfFloat.addUpdateListener(new AUListenerS20S0101000_1(i, this, 7));
                    valueAnimatorOfFloat2 = ObjectAnimator.ofFloat(f3, 0.0f);
                    Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat2, "ofFloat(...)");
                    valueAnimatorOfFloat2.addUpdateListener(new AUListenerS1S0102000_1(i, childCount3, (Object) this, 4));
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.play(valueAnimatorOfFloat2).with(valueAnimatorOfFloat);
                TimonTransmit.android_animation_Animator_addListener(animatorSet2, new Animator.AnimatorListener() { // from class: X.03o4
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
                            View childAt3 = this.getChildAt(i4);
                            if (childAt3 != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, childAt3);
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
                            View childAt3 = this.getChildAt(i4);
                            if (childAt3 != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, childAt3);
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
            FeedProgressBar feedProgressBarLIZJ = LIZJ(i4, i);
            addView(feedProgressBarLIZJ);
            if (i == 1) {
                Set<InterfaceC1665600tKt> customProgressDrawer = feedProgressBarLIZJ.getCustomProgressDrawer();
                Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISeekbarService.class, false);
                if (serviceFromMap != null) {
                    iSeekbarServiceLIZIZ = (ISeekbarService) serviceFromMap;
                } else {
                    iSeekbarServiceLIZIZ = SeekbarServiceImpl.LIZIZ();
                }
                customProgressDrawer.addAll(iSeekbarServiceLIZIZ.LIZ(feedProgressBarLIZJ));
            }
        }
    }

    public final void LJI(float f, int i) {
        LJ(i, 0.0f, 300L, true);
        LJ(i, f, 300L, true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.0tO1] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0tNz] */
    public FeedListProgressBar(Context ctx, AttributeSet attributeSet) {
        super(ctx, attributeSet, 0);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Context context = getContext();
        this.b = context;
        float fDip2Px = UIUtils.dip2Px(context, 3.0f);
        this.i = fDip2Px;
        this.j = fDip2Px;
        this.k = true;
        this.l = true;
        this.f7714m = Math.max(3.0f, UIUtils.dip2Px(context, 3.0f));
        this.s = new Scroller(ctx);
        this.u = MaskState.NONE;
        this.y = new InterfaceC1667610tO8() { // from class: X.0tNz
            @Override // X.InterfaceC1667610tO8
            public final void LIZ(float f) {
                int left;
                InterfaceC1667600tO7 mListProgressBarDrawPositionListener = this.LIZ.getMListProgressBarDrawPositionListener();
                if (mListProgressBarDrawPositionListener != null) {
                    FeedListProgressBar feedListProgressBar = this.LIZ;
                    int i = feedListProgressBar.c;
                    View childAt = feedListProgressBar.getChildAt(i);
                    if (childAt != null) {
                        left = childAt.getLeft();
                    } else {
                        left = 0;
                    }
                    mListProgressBarDrawPositionListener.LIZ(left + f, i);
                }
            }
        };
        this.z = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        this.A = ViewConfiguration.getLongPressTimeout();
        this.F = true;
        this.G = new Runnable() { // from class: X.0tO1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC1076310e0Q interfaceC1076310e0Q = this.a.D;
                if (interfaceC1076310e0Q != null) {
                    interfaceC1076310e0Q.onLongPress();
                }
                this.a.E = true;
            }
        };
    }

    public final FeedProgressBar LIZJ(int i, int i2) {
        LinearLayout.LayoutParams layoutParams;
        Context mContext = this.b;
        Intrinsics.checkNotNullExpressionValue(mContext, "mContext");
        FeedProgressBar feedProgressBar = new FeedProgressBar(mContext);
        if (LIZLLL()) {
            layoutParams = new LinearLayout.LayoutParams(-2, -1);
            layoutParams.width = this.n;
            if (i < i2 - 1) {
                int i3 = (int) this.j;
                layoutParams.rightMargin = i3;
                layoutParams.setMarginEnd(i3);
            }
        } else {
            feedProgressBar.setOrientation(1);
            layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.height = this.o;
            layoutParams.width = this.n;
            if (i < i2 - 1) {
                layoutParams.bottomMargin = (int) this.j;
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(feedProgressBar, layoutParams);
        if (this.p && LIZLLL()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(feedProgressBar, new ACListenerS7S0101000_2(i, this, 11));
        }
        return feedProgressBar;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int childCount = getChildCount();
        if (childCount > 0) {
            LIZ(childCount);
            int i3 = 0;
            do {
                View childAt = getChildAt(i3);
                if (childAt != null) {
                    ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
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
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(childAt, layoutParams2);
                }
                i3++;
            } while (i3 < childCount);
            this.k = false;
        }
    }

    public final void LJIIIIZZ(int i, int i2, boolean z) {
        int iMax;
        if (this.r && this.l) {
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
                float f = (this.n + this.j) * iMax;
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
                        this.s.startScroll(getScrollX(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this), scrollX, 0);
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
        FeedProgressBar feedProgressBar;
        FeedProgressBar feedProgressBar2;
        this.d = i;
        if (this.c != i) {
            h0(i);
            LJIIIIZZ(this.c, i, true);
            View childAt = getChildAt(this.c);
            if ((childAt instanceof FeedProgressBar) && (feedProgressBar2 = (FeedProgressBar) childAt) != null) {
                feedProgressBar2.setMProgressBarDrawPositionListener(null);
            }
            View childAt2 = getChildAt(i);
            if ((childAt2 instanceof FeedProgressBar) && (feedProgressBar = (FeedProgressBar) childAt2) != null) {
                feedProgressBar.setMProgressBarDrawPositionListener(this.y);
            }
            this.c = i;
            LJI(f, i);
        } else {
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt3 = getChildAt(i2);
                if (childAt3 instanceof FeedProgressBar) {
                    if (i2 < i) {
                        ((FeedProgressBar) childAt3).LIZIZ(1.0f, false);
                    } else if (i2 == i) {
                        FeedProgressBar feedProgressBar3 = (FeedProgressBar) childAt3;
                        if (feedProgressBar3.getMProgressBarDrawPositionListener() == null) {
                            feedProgressBar3.setMProgressBarDrawPositionListener(this.y);
                        }
                        feedProgressBar3.setAnimationInterval(j);
                        feedProgressBar3.LIZIZ(f, z);
                    } else {
                        ((FeedProgressBar) childAt3).LIZIZ(0.0f, false);
                    }
                }
            }
        }
        this.c = i;
    }
}
