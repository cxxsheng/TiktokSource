package com.ss.android.ugc.aweme.common.widget.scrollablelayout;

import X.C0XNL;
import X.C1323980kRt;
import X.InterfaceC1323930kRo;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.LinearLayout;
import android.widget.Scroller;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.challenge.ui.header.widget.commerce.CommerceCoverManager;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes22.dex */
public class ScrollableLayout extends LinearLayout {
    public boolean A;
    public int B;
    public CommerceCoverManager C;
    public boolean D;
    public boolean E;
    public boolean F;
    public InterfaceC1323930kRo G;
    public final List<InterfaceC1323930kRo> H;
    public C1323980kRt I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f9232J;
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
    public float f9233m;
    public float n;
    public View o;
    public ViewPager p;
    public DIRECTION q;
    public int r;
    public final int s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f9234t;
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

    public int getCurScrollY() {
        return this.z;
    }

    public C1323980kRt getHelper() {
        return this.I;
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
        View view = this.o;
        if (view != null && !view.isClickable()) {
            this.o.setClickable(true);
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof ViewPager)) {
                this.p = (ViewPager) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
            }
        }
        super.onFinishInflate();
    }

    @Override // android.view.View
    public final void computeScroll() {
        if (this.a.computeScrollOffset()) {
            int currY = this.a.getCurrY();
            int currVelocity = 0;
            if (this.q == DIRECTION.UP) {
                if (this.z >= this.x) {
                    int finalY = this.a.getFinalY() - currY;
                    int duration = this.a.getDuration() - this.a.timePassed();
                    C1323980kRt c1323980kRt = this.I;
                    Scroller scroller = this.a;
                    if (scroller != null) {
                        if (this.s >= 14) {
                            currVelocity = (int) scroller.getCurrVelocity();
                        } else {
                            currVelocity = finalY / duration;
                        }
                    }
                    c1323980kRt.LIZJ(currVelocity, finalY, duration);
                    this.a.forceFinished(true);
                    return;
                }
                scrollTo(0, currY);
            } else {
                if (this.I.LIZIZ()) {
                    scrollTo(0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) + (currY - this.v));
                    if (this.E && this.D && this.z <= 0) {
                        this.D = false;
                        scrollTo(0, 0);
                        this.a.forceFinished(true);
                        return;
                    } else if (this.z <= this.w) {
                        this.a.forceFinished(true);
                        return;
                    }
                }
                invalidate();
            }
            this.v = currY;
        }
    }

    public void setMinY(int i) {
        this.w = i;
    }

    public void setOnScrollListener(InterfaceC1323930kRo interfaceC1323930kRo) {
        this.G = interfaceC1323930kRo;
    }

    public void setScrollMinY(int i) {
        this.B = i;
    }

    public void setTabsMarginTop(int i) {
        this.y = i;
    }

    public void setCanScrollUp(boolean z) {
        if (this.F == z) {
            return;
        }
        this.F = z;
        if (z) {
            this.x = this.r - this.y;
            return;
        }
        if (this.z != 0) {
            scrollTo(0, 0);
        }
        this.x = 0;
    }

    public void setMaxScrollHeight(int i) {
        int iMin = Math.min(i, this.r - this.y);
        this.x = iMin;
        this.x = Math.max(iMin, 0);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com.w.scr2.scr20", "com_ss_android_ugc_aweme_common_widget_scrollablelayout_ScrollableLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DIRECTION direction;
        int i;
        CommerceCoverManager commerceCoverManager = this.C;
        if (commerceCoverManager != null) {
            commerceCoverManager.LIZLLL(motionEvent);
        }
        try {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int iAbs = (int) Math.abs(x - this.b);
            int iAbs2 = (int) Math.abs(y - this.c);
            int action = motionEvent.getAction();
            boolean z = false;
            if (action != 0) {
                if (action != 1) {
                    if (action != 2) {
                        if (action == 3) {
                            InterfaceC1323930kRo interfaceC1323930kRo = this.G;
                            if (interfaceC1323930kRo != null) {
                                interfaceC1323930kRo.onScrollEnd();
                            }
                            if (this.u && this.A && (iAbs > (i = this.g) || iAbs2 > i)) {
                                int action2 = motionEvent.getAction();
                                motionEvent.setAction(3);
                                boolean zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
                                motionEvent.setAction(action2);
                                return zDispatchTouchEvent;
                            }
                        }
                    } else {
                        if (this.f == null) {
                            this.f = VelocityTracker.obtain();
                        }
                        this.f.addMovement(motionEvent);
                        float f = this.e - y;
                        InterfaceC1323930kRo interfaceC1323930kRo2 = this.G;
                        if (interfaceC1323930kRo2 != null) {
                            interfaceC1323930kRo2.onScrolled(this.d - x, f);
                        }
                        Iterator it = ((ArrayList) this.H).iterator();
                        while (it.hasNext()) {
                            ((InterfaceC1323930kRo) it.next()).onScrolled(this.d - x, f);
                        }
                        if (this.f9234t) {
                            int i2 = this.g;
                            if (iAbs > i2 && iAbs > iAbs2) {
                                this.f9234t = false;
                                this.u = false;
                            } else if (iAbs2 > i2 && iAbs2 > iAbs) {
                                this.f9234t = false;
                                this.u = true;
                            }
                        }
                        if (this.u && iAbs2 > this.g && iAbs2 > iAbs && (this.z < this.x || this.I.LIZIZ())) {
                            ViewPager viewPager = this.p;
                            if (viewPager != null) {
                                viewPager.requestDisallowInterceptTouchEvent(true);
                            }
                            scrollBy(0, (int) (f + 0.5f));
                        }
                        this.d = x;
                        this.e = y;
                        this.l = motionEvent.getRawX();
                        float rawY = motionEvent.getRawY();
                        this.f9233m = (int) (this.l - this.j);
                        float f2 = (int) (rawY - this.k);
                        this.n = f2;
                        if (Math.abs(f2) > this.B) {
                            Math.abs(this.n);
                            Math.abs(this.f9233m);
                        }
                    }
                } else {
                    InterfaceC1323930kRo interfaceC1323930kRo3 = this.G;
                    if (interfaceC1323930kRo3 != null) {
                        interfaceC1323930kRo3.onScrollEnd();
                    }
                    Iterator it2 = ((ArrayList) this.H).iterator();
                    boolean zOnScrollEnd = false;
                    while (it2.hasNext() && !(zOnScrollEnd = ((InterfaceC1323930kRo) it2.next()).onScrollEnd())) {
                    }
                    if (this.u && iAbs2 > iAbs && iAbs2 > this.g) {
                        this.f.computeCurrentVelocity(1000, this.i);
                        float f3 = -this.f.getYVelocity();
                        if (Math.abs(f3) > this.h && !zOnScrollEnd) {
                            if (f3 > 0.0f) {
                                direction = DIRECTION.UP;
                            } else {
                                direction = DIRECTION.DOWN;
                            }
                            this.q = direction;
                            if (direction != DIRECTION.UP || this.z < this.x) {
                                this.a.fling(0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this), 0, (int) f3, 0, 0, -2147483647, UserPublishActiveness.INVALID_VALUE);
                                if (this.E) {
                                    this.D = true;
                                }
                                this.a.computeScrollOffset();
                                this.v = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
                                invalidate();
                            }
                        }
                        if (this.A || this.z < this.x || zOnScrollEnd) {
                            int action3 = motionEvent.getAction();
                            motionEvent.setAction(3);
                            boolean zDispatchTouchEvent2 = super.dispatchTouchEvent(motionEvent);
                            motionEvent.setAction(action3);
                            return zDispatchTouchEvent2;
                        }
                    }
                }
            } else {
                this.j = motionEvent.getRawX();
                this.k = motionEvent.getRawY();
                this.f9234t = true;
                this.u = true;
                this.b = x;
                this.c = y;
                this.d = x;
                this.e = y;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
                if (((int) y) + GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) <= this.r) {
                    z = true;
                }
                this.A = z;
                VelocityTracker velocityTracker = this.f;
                if (velocityTracker == null) {
                    this.f = VelocityTracker.obtain();
                } else {
                    velocityTracker.clear();
                }
                this.f.addMovement(motionEvent);
                this.a.forceFinished(true);
            }
            super.dispatchTouchEvent(motionEvent);
            return true;
        } catch (IllegalArgumentException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com.w.scr2.scr20", "dis2toe", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return true;
        }
    }

    public ScrollableLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.View
    public final void scrollBy(int i, int i2) {
        int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
        if (iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY + i2 < 0) {
            i2 /= 3;
        }
        int i3 = i2 + iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
        int i4 = this.x;
        if (i3 >= i4 || i3 <= (i4 = this.w)) {
            i3 = i4;
        }
        super.scrollBy(i, i3 - iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0);
        this.o = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
            measureChildWithMargins(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, i, 0, 0, 0);
            this.r = this.o.getMeasuredHeight();
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2) + (this.r - this.y), 1073741824));
        if (!this.f9232J) {
            this.x = this.r - this.y;
            this.f9232J = true;
        }
        if (!this.F) {
            this.x = 0;
        }
    }

    @Override // android.view.View
    public final void scrollTo(int i, int i2) {
        int i3 = this.x;
        if (i2 >= i3) {
            i2 = i3;
        } else {
            int i4 = this.w;
            if (i2 <= i4) {
                i2 = i4;
            }
        }
        this.z = i2;
        InterfaceC1323930kRo interfaceC1323930kRo = this.G;
        if (interfaceC1323930kRo != null) {
            interfaceC1323930kRo.onScroll(i2, i3);
        }
        Iterator it = ((ArrayList) this.H).iterator();
        while (it.hasNext()) {
            ((InterfaceC1323930kRo) it.next()).onScroll(i2, this.x);
        }
        super.scrollTo(i, i2);
    }

    public ScrollableLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.B = 10;
        this.F = true;
        this.H = new ArrayList();
        this.f9232J = false;
        this.I = new C1323980kRt();
        this.a = new Scroller(context);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.g = viewConfiguration.getScaledTouchSlop();
        this.h = viewConfiguration.getScaledMinimumFlingVelocity();
        this.i = viewConfiguration.getScaledMaximumFlingVelocity();
        this.s = Build.VERSION.SDK_INT;
        setOrientation(1);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040d55});
        this.y = (int) typedArrayObtainStyledAttributes.getDimension(0, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
    }
}
