package com.ss.android.ugc.aweme.teen.base.ui;

import X.C0XNL;
import X.C1323910kRm;
import X.C291440BNr;
import X.InterfaceC1305170jxY;
import X.InterfaceC1307850k1s;
import X.InterfaceC1323930kRo;
import Y.AUListenerS5S0102000_28;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.webkit.WebView;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Scroller;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public class DampScrollableLayout extends LinearLayout implements ViewPager.OnPageChangeListener {
    public static final int M = UnitUtils.dp2px(1200.0d);
    public boolean A;
    public final int B;
    public boolean C;
    public boolean D;
    public final ValueAnimator E;
    public int F;
    public InterfaceC1307850k1s G;
    public boolean H;
    public final List<InterfaceC1323930kRo> I;

    /* renamed from: J, reason: collision with root package name */
    public InterfaceC1323930kRo f12904J;
    public final C1323910kRm K;
    public boolean L;
    public final Scroller a;
    public float b;
    public float c;
    public float d;
    public float e;
    public VelocityTracker f;
    public final int g;
    public final int h;
    public final int i;
    public float j;
    public float k;
    public float l;

    /* renamed from: m, reason: collision with root package name */
    public float f12905m;
    public float n;
    public boolean o;
    public View p;
    public ViewPager q;
    public DIRECTION r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f12906t;
    public boolean u;
    public int v;
    public int w;
    public int x;
    public int y;
    public int z;

    public enum DIRECTION {
        UP,
        DOWN
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
    }

    public int getCurScrollY() {
        return this.z;
    }

    public C1323910kRm getHelper() {
        return this.K;
    }

    public int getMaxY() {
        return this.x;
    }

    public int getMinY() {
        return this.w;
    }

    public int getTabsMarginTop() {
        return this.y;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        View view = this.p;
        if (view != null && !view.isClickable()) {
            this.p.setClickable(true);
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof ViewPager)) {
                ViewPager viewPager = (ViewPager) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                this.q = viewPager;
                viewPager.addOnPageChangeListener(this);
            }
        }
        super.onFinishInflate();
    }

    @Override // android.view.View
    public final void computeScroll() {
        int i;
        View viewLJJI;
        if (this.a.computeScrollOffset()) {
            int currY = this.a.getCurrY();
            DIRECTION direction = this.r;
            DIRECTION direction2 = DIRECTION.UP;
            int i2 = 0;
            if (direction == direction2) {
                if (this.z >= this.x) {
                    int finalY = this.a.getFinalY() - currY;
                    int duration = this.a.getDuration() - this.a.timePassed();
                    C1323910kRm c1323910kRm = this.K;
                    if (this.a != null && duration != 0) {
                        i = finalY / duration;
                    } else {
                        i = 0;
                    }
                    InterfaceC1305170jxY interfaceC1305170jxY = c1323910kRm.LIZ;
                    if (interfaceC1305170jxY == null) {
                        viewLJJI = null;
                    } else {
                        viewLJJI = interfaceC1305170jxY.LJJI();
                    }
                    if (viewLJJI instanceof AbsListView) {
                        AbsListView absListView = (AbsListView) viewLJJI;
                        if (c1323910kRm.LIZIZ >= 21) {
                            absListView.fling(i);
                        } else {
                            absListView.smoothScrollBy(finalY, duration);
                        }
                    } else if (viewLJJI instanceof ScrollView) {
                        ((ScrollView) viewLJJI).fling(i);
                    } else if (viewLJJI instanceof RecyclerView) {
                        ((RecyclerView) viewLJJI).fling(0, i);
                    } else if (viewLJJI instanceof WebView) {
                        ((WebView) viewLJJI).flingScroll(0, i);
                    }
                    this.a.forceFinished(true);
                    return;
                }
                scrollTo(0, currY);
                invalidate();
            } else {
                if (this.K.LIZ()) {
                    scrollTo(0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) + (currY - this.v));
                    int finalY2 = this.a.getFinalY() - currY;
                    int duration2 = this.a.getDuration() - this.a.timePassed();
                    if (this.a != null && duration2 != 0) {
                        i2 = finalY2 / duration2;
                    }
                    if ((Math.abs(i2) < 1 || Math.abs(Math.max(this.a.getFinalY(), this.w) - this.z) < 5) && this.z < 0) {
                        this.a.abortAnimation();
                        Scroller scroller = this.a;
                        int i3 = this.z;
                        scroller.startScroll(0, i3, 0, -i3, Math.abs(i3) * 2);
                        this.r = direction2;
                        return;
                    }
                    if (this.z <= this.w) {
                        this.a.forceFinished(true);
                        return;
                    }
                }
                invalidate();
            }
            this.v = currY;
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
        this.F = i;
    }

    public void setDisallowScrollXThenY(boolean z) {
        this.o = z;
    }

    public void setMinY(int i) {
        this.w = i;
    }

    public void setOnScrollListener(InterfaceC1323930kRo interfaceC1323930kRo) {
        this.f12904J = interfaceC1323930kRo;
    }

    public void setTabsMarginTop(int i) {
        this.y = i;
        this.C = true;
    }

    public void setMaxScrollHeight(int i) {
        int iMin = Math.min(i, this.s - this.y);
        this.x = iMin;
        this.x = Math.max(iMin, 0);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.ba.ui.dam", "com_ss_android_ugc_aweme_teen_base_ui_DampScrollableLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setCanScrollUp(boolean z) {
        if (z) {
            this.x = this.s - this.y;
        }
        if (!this.C && this.H == z) {
            return;
        }
        this.H = z;
        if (!z) {
            if (this.z != 0) {
                scrollTo(0, 0);
            }
            this.x = 0;
        }
        this.C = false;
    }

    public final void LIZJ(InterfaceC1307850k1s interfaceC1307850k1s) {
        InterfaceC1305170jxY interfaceC1305170jxY;
        View viewLJJI;
        int i = this.z;
        if (i != 0) {
            this.G = interfaceC1307850k1s;
            if (i < 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("smoothResetTab but curY < maxYcurY:");
                sb.append(i);
                sb.append("maxY:");
                sb.append(0);
                CrashlyticsWrapper.logException(new RuntimeException(StringBuilderCache.release(sb)));
                LIZ(0, 0);
                return;
            }
            C1323910kRm c1323910kRm = this.K;
            if (c1323910kRm == null || ((interfaceC1305170jxY = c1323910kRm.LIZ) != null && (viewLJJI = interfaceC1305170jxY.LJJI()) != null && (!(viewLJJI instanceof AdapterView) ? !(!(viewLJJI instanceof RecyclerView) || ((ViewGroup) viewLJJI).getChildCount() != 0) : ((ViewGroup) viewLJJI).getChildCount() == 0))) {
                LIZIZ(i, 0);
            } else {
                LIZIZ(i, 0);
            }
        }
    }

    public final void LJJIIJZLJL(boolean z) {
        Float fValueOf = Float.valueOf(1.0f);
        Pair pair = new Pair(fValueOf, fValueOf);
        Pair pair2 = new Pair(fValueOf, Float.valueOf(-3000.0f));
        Intrinsics.checkNotNullParameter(this, "targetView");
        dispatchTouchEvent(C291440BNr.LIZ(((Number) pair.getFirst()).floatValue(), ((Number) pair.getSecond()).floatValue(), 0));
        dispatchTouchEvent(C291440BNr.LIZ(((Number) pair2.getFirst()).floatValue(), ((Number) pair2.getSecond()).floatValue(), 2));
        dispatchTouchEvent(C291440BNr.LIZ(((Number) pair2.getFirst()).floatValue(), ((Number) pair2.getSecond()).floatValue(), 1));
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0130 A[Catch: IllegalArgumentException -> 0x0244, TryCatch #0 {IllegalArgumentException -> 0x0244, blocks: (B:5:0x0008, B:8:0x0011, B:89:0x01c2, B:20:0x0044, B:22:0x0048, B:23:0x004e, B:25:0x005a, B:26:0x0060, B:27:0x0068, B:29:0x0070, B:30:0x0081, B:32:0x0085, B:35:0x008b, B:36:0x0090, B:37:0x0094, B:39:0x0098, B:41:0x009c, B:43:0x00a0, B:44:0x00a4, B:48:0x00b4, B:52:0x00cc, B:54:0x00d8, B:56:0x00dc, B:58:0x00e2, B:60:0x00ea, B:62:0x00ee, B:63:0x00f1, B:65:0x00f5, B:66:0x00fb, B:68:0x0124, B:77:0x0171, B:79:0x0175, B:86:0x0195, B:88:0x019b, B:90:0x01c6, B:93:0x01cc, B:95:0x01d0, B:97:0x01d4, B:99:0x01e9, B:103:0x01f9, B:105:0x01fe, B:107:0x0204, B:114:0x0215, B:104:0x01fc, B:109:0x020a, B:111:0x020e, B:116:0x0235, B:81:0x017b, B:82:0x0183, B:84:0x0189, B:69:0x0130, B:72:0x0156, B:74:0x015c, B:75:0x0162, B:76:0x016d), top: B:121:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0171 A[Catch: IllegalArgumentException -> 0x0244, TryCatch #0 {IllegalArgumentException -> 0x0244, blocks: (B:5:0x0008, B:8:0x0011, B:89:0x01c2, B:20:0x0044, B:22:0x0048, B:23:0x004e, B:25:0x005a, B:26:0x0060, B:27:0x0068, B:29:0x0070, B:30:0x0081, B:32:0x0085, B:35:0x008b, B:36:0x0090, B:37:0x0094, B:39:0x0098, B:41:0x009c, B:43:0x00a0, B:44:0x00a4, B:48:0x00b4, B:52:0x00cc, B:54:0x00d8, B:56:0x00dc, B:58:0x00e2, B:60:0x00ea, B:62:0x00ee, B:63:0x00f1, B:65:0x00f5, B:66:0x00fb, B:68:0x0124, B:77:0x0171, B:79:0x0175, B:86:0x0195, B:88:0x019b, B:90:0x01c6, B:93:0x01cc, B:95:0x01d0, B:97:0x01d4, B:99:0x01e9, B:103:0x01f9, B:105:0x01fe, B:107:0x0204, B:114:0x0215, B:104:0x01fc, B:109:0x020a, B:111:0x020e, B:116:0x0235, B:81:0x017b, B:82:0x0183, B:84:0x0189, B:69:0x0130, B:72:0x0156, B:74:0x015c, B:75:0x0162, B:76:0x016d), top: B:121:0x0008 }] */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean dispatchTouchEvent(android.view.MotionEvent r18) {
        /*
            Method dump skipped, instructions count: 596
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.teen.base.ui.DampScrollableLayout.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public final void scrollTo(int i, int i2) {
        int i3 = this.x;
        if (i2 >= i3 || i2 <= (i3 = this.w)) {
            i2 = i3;
        }
        LIZ(i, i2);
    }

    public final void LIZIZ(int i, int i2) {
        if (i == 0) {
            return;
        }
        this.D = true;
        this.E.cancel();
        this.E.removeAllUpdateListeners();
        this.E.addUpdateListener(new AUListenerS5S0102000_28(this, i, 1));
        this.E.setDuration((Math.abs(i) * 1000) / M);
        this.E.start();
    }

    @Override // android.view.View
    public final void scrollBy(int i, int i2) {
        int i3;
        int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
        if (i2 < 0 && (i3 = iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY + i2) < 0) {
            i2 = (int) (i2 * 1.2f * (1.0f - ((1.0f / this.w) * i3)));
        }
        int i4 = i2 + iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
        int i5 = this.x;
        if (i4 >= i5 || i4 <= (i5 = this.w)) {
            i4 = i5;
        }
        super.scrollBy(0, i4 - iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY);
    }

    public DampScrollableLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.o = true;
        this.B = 10;
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 1);
        this.E = valueAnimatorOfInt;
        this.H = true;
        this.I = new ArrayList();
        this.L = false;
        this.K = new C1323910kRm();
        this.a = new Scroller(context);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.g = viewConfiguration.getScaledTouchSlop();
        this.h = viewConfiguration.getScaledMinimumFlingVelocity();
        this.i = viewConfiguration.getScaledMaximumFlingVelocity();
        setOrientation(1);
        this.y = 0;
        valueAnimatorOfInt.setInterpolator(new AccelerateDecelerateInterpolator());
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new Animator.AnimatorListener() { // from class: X.0kRn
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                this.a.D = false;
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                this.a.D = false;
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ(int i, int i2) {
        this.z = i2;
        InterfaceC1323930kRo interfaceC1323930kRo = this.f12904J;
        if (interfaceC1323930kRo != 0) {
            if (interfaceC1323930kRo instanceof AbsFragment) {
                if (((AbsFragment) interfaceC1323930kRo).isViewValid()) {
                    this.f12904J.onScroll(i2, this.x);
                }
            } else {
                interfaceC1323930kRo.onScroll(i2, this.x);
            }
        }
        Iterator it = ((ArrayList) this.I).iterator();
        while (it.hasNext()) {
            ((InterfaceC1323930kRo) it.next()).onScroll(i2, this.x);
        }
        if (i2 == 0 || i2 <= this.x) {
            this.D = false;
        }
        super.scrollTo(i, i2);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0);
        this.p = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
            measureChildWithMargins(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, i, 0, 0, 0);
            this.s = this.p.getMeasuredHeight();
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2) + (this.s - this.y), 1073741824));
        if (!this.L) {
            this.x = this.s - this.y;
            this.L = true;
        }
        if (!this.H) {
            this.x = 0;
        }
        this.D = false;
    }
}
