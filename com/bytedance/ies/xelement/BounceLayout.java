package com.bytedance.ies.xelement;

import X.C0XNL;
import X.C1EUD;
import X.C1EUE;
import X.C1EUF;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import androidx.core.view.NestedScrollingChild2;
import androidx.core.view.NestedScrollingChildHelper;
import androidx.core.view.NestedScrollingParent2;
import androidx.core.view.NestedScrollingParentHelper;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.base.LLog;
import defpackage.v2;
import java.util.LinkedHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class BounceLayout extends FrameLayout implements NestedScrollingParent2, NestedScrollingChild2 {
    public ScrollDirection a;
    public boolean b;
    public final NestedScrollingParentHelper c;
    public final NestedScrollingChildHelper d;
    public int e;
    public boolean f;
    public int g;
    public int h;
    public final OverScroller i;
    public View j;
    public View k;
    public C1EUE l;

    /* renamed from: m, reason: collision with root package name */
    public C1EUF f7826m;

    public enum ScrollDirection {
        VERTICAL_TOP,
        VERTICAL_BOTTOM,
        HORIZONTAL_LEFT,
        HORIZONTAL_RIGHT
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final boolean onNestedFling(View target, float f, float f2, boolean z) {
        Intrinsics.checkNotNullParameter(target, "target");
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final boolean onNestedPreFling(View target, float f, float f2) {
        Intrinsics.checkNotNullParameter(target, "target");
        return false;
    }

    public final View getMBounceView() {
        return this.k;
    }

    public final View getMContentView() {
        return this.j;
    }

    public final boolean getMEnableBounce() {
        return this.b;
    }

    public final ScrollDirection getMScrollDirection() {
        return this.a;
    }

    @Override // android.view.ViewGroup, androidx.core.view.NestedScrollingParent
    public int getNestedScrollAxes() {
        return this.c.getNestedScrollAxes();
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean isNestedScrollingEnabled() {
        return this.d.isNestedScrollingEnabled();
    }

    @Override // android.view.View
    public final int computeHorizontalScrollRange() {
        ScrollDirection scrollDirection = this.a;
        if (scrollDirection == ScrollDirection.HORIZONTAL_RIGHT && scrollDirection == ScrollDirection.HORIZONTAL_LEFT) {
            int childCount = getChildCount();
            int width = 0;
            if (childCount >= 0) {
                int i = 0;
                while (true) {
                    width += getChildAt(i).getWidth();
                    if (i == childCount) {
                        break;
                    }
                    i++;
                }
            }
            return width;
        }
        return super.computeHorizontalScrollRange();
    }

    @Override // android.view.View
    public final int computeVerticalScrollRange() {
        ScrollDirection scrollDirection = this.a;
        if (scrollDirection == ScrollDirection.VERTICAL_BOTTOM && scrollDirection == ScrollDirection.VERTICAL_TOP) {
            int childCount = getChildCount();
            int height = 0;
            if (childCount >= 0) {
                int i = 0;
                while (true) {
                    height += getChildAt(i).getHeight();
                    if (i == childCount) {
                        break;
                    }
                    i++;
                }
            }
            return height;
        }
        return super.computeVerticalScrollRange();
    }

    @Override // android.view.View
    public final void computeScroll() {
        if (this.i.computeScrollOffset()) {
            scrollTo(this.i.getCurrX(), this.i.getCurrY());
            C1EUE c1eue = this.l;
            if (c1eue != null) {
                c1eue.LIZ(this.i.getCurrX(), this.i.getCurrY(), this.g, this.h);
            }
            this.g = this.i.getCurrX();
            this.h = this.i.getCurrY();
            postInvalidate();
        }
    }

    public final void setMEnableBounce(boolean z) {
        this.b = z;
    }

    public final void setOnBounceScrollListener(C1EUE c1eue) {
        this.l = c1eue;
    }

    public final void setOnScrollToEndListener(C1EUF c1euf) {
        this.f7826m = c1euf;
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public final boolean hasNestedScrollingParent(int i) {
        return this.d.hasNestedScrollingParent(i);
    }

    public final void setMScrollDirection(ScrollDirection scrollDirection) {
        Intrinsics.checkNotNullParameter(scrollDirection, "<set-?>");
        this.a = scrollDirection;
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public void setNestedScrollingEnabled(boolean z) {
        this.d.setNestedScrollingEnabled(z);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public final void stopNestedScroll(int i) {
        this.d.stopNestedScroll(i);
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i) {
        ScrollDirection scrollDirection = this.a;
        if (scrollDirection != ScrollDirection.HORIZONTAL_RIGHT && scrollDirection != ScrollDirection.HORIZONTAL_LEFT) {
            return false;
        }
        return true;
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i) {
        ScrollDirection scrollDirection = this.a;
        if (scrollDirection != ScrollDirection.VERTICAL_TOP && scrollDirection != ScrollDirection.VERTICAL_BOTTOM) {
            return false;
        }
        return true;
    }

    public final void setMBounceView(View view) {
        View view2 = this.k;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, view2);
        }
        if (view != null) {
            addView(view);
        }
        this.k = view;
    }

    public final void setMContentView(View view) {
        View view2 = this.j;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, view2);
        }
        if (view != null) {
            addView(view, -1, -1);
        }
        this.j = view;
    }

    public BounceLayout(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        new LinkedHashMap();
        super(context, null, 0);
        this.a = ScrollDirection.HORIZONTAL_RIGHT;
        this.c = new NestedScrollingParentHelper(this);
        this.d = new NestedScrollingChildHelper(this);
        this.i = new OverScroller(context);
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
                CatcherTrace.reportThrowable(e, "c.b.ie.xe.BounceLayout", "com_bytedance_ies_xelement_BounceLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean dispatchNestedPreFling(float f, float f2) {
        return this.d.dispatchNestedPreFling(f, f2);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public final boolean startNestedScroll(int i, int i2) {
        return this.d.startNestedScroll(i, i2);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int measuredHeight;
        int i3;
        super.onMeasure(i, i2);
        View view = this.k;
        if (view != null) {
            measureChildWithMargins(view, i, 0, i2, 0);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                int i4 = C1EUD.LIZ[this.a.ordinal()];
                if (i4 != 1 && i4 != 2) {
                    if (i4 != 3 && i4 != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    measuredHeight = view.getMeasuredWidth() + marginLayoutParams.rightMargin;
                    i3 = marginLayoutParams.leftMargin;
                } else {
                    measuredHeight = view.getMeasuredHeight() + marginLayoutParams.topMargin;
                    i3 = marginLayoutParams.bottomMargin;
                }
                this.e = measuredHeight + i3;
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onStopNestedScroll(View target, int i) {
        C1EUF c1euf;
        C1EUF c1euf2;
        C1EUF c1euf3;
        C1EUF c1euf4;
        Intrinsics.checkNotNullParameter(target, "target");
        this.c.onStopNestedScroll(target, i);
        if (i == 1) {
            return;
        }
        int i2 = C1EUD.LIZ[this.a.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4 || getScrollX() <= 0) {
                        return;
                    }
                    if (getScrollX() > this.e * 0.88d && (c1euf4 = this.f7826m) != null) {
                        c1euf4.LJII();
                    }
                    LIZ(this, -getScrollX(), 0);
                    return;
                }
                if (getScrollX() >= 0) {
                    return;
                }
                if (Math.abs(getScrollX()) > this.e * 0.88d && (c1euf3 = this.f7826m) != null) {
                    c1euf3.LJII();
                }
                LIZ(this, -getScrollX(), 0);
                return;
            }
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) <= 0) {
                return;
            }
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) > this.e * 0.88d && (c1euf2 = this.f7826m) != null) {
                c1euf2.LJII();
            }
            LIZ(this, 0, -GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this));
            return;
        }
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) >= 0) {
            return;
        }
        if (Math.abs(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this)) > this.e * 0.88d && (c1euf = this.f7826m) != null) {
            c1euf.LJII();
        }
        LIZ(this, 0, -GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this));
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean dispatchNestedFling(float f, float f2, boolean z) {
        return this.d.dispatchNestedFling(f, f2, z);
    }

    public static void LIZ(BounceLayout bounceLayout, int i, int i2) {
        bounceLayout.i.startScroll(bounceLayout.getScrollX(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(bounceLayout), i, i2);
        bounceLayout.invalidate();
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedScrollAccepted(View child, View target, int i, int i2) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        this.c.onNestedScrollAccepted(child, target, i, i2);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final boolean onStartNestedScroll(View child, View target, int i, int i2) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        if (!this.b) {
            return false;
        }
        int i3 = C1EUD.LIZ[this.a.ordinal()];
        if (i3 != 1 && i3 != 2) {
            if (i3 != 3 && i3 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            if (i != 1) {
                return false;
            }
        } else if (i != 2) {
            return false;
        }
        return true;
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public final boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2, int i3) {
        return this.d.dispatchNestedPreScroll(i, i2, iArr, iArr2, i3);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredWidth;
        int measuredHeight;
        try {
            super.onLayout(z, getLeft(), getTop(), getRight(), getBottom());
            View view = this.k;
            if (view != null) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams != null) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    int i5 = C1EUD.LIZ[this.a.ordinal()];
                    if (i5 != 1) {
                        if (i5 != 2) {
                            if (i5 != 3) {
                                if (i5 != 4) {
                                    measuredWidth = 0;
                                    measuredHeight = 0;
                                } else {
                                    measuredWidth = getMeasuredWidth() + marginLayoutParams.leftMargin;
                                    measuredHeight = marginLayoutParams.topMargin;
                                }
                            } else {
                                measuredWidth = -(view.getMeasuredWidth() + marginLayoutParams.rightMargin);
                                measuredHeight = marginLayoutParams.topMargin;
                            }
                        } else {
                            measuredWidth = marginLayoutParams.leftMargin;
                            measuredHeight = marginLayoutParams.topMargin + getMeasuredHeight();
                        }
                    } else {
                        measuredWidth = marginLayoutParams.leftMargin;
                        measuredHeight = -(view.getMeasuredHeight() + marginLayoutParams.bottomMargin);
                    }
                    view.layout(measuredWidth, measuredHeight, view.getMeasuredWidth() + measuredWidth, view.getMeasuredHeight() + measuredHeight);
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.xe.BounceLayout", "olay", "java/lang/IllegalStateException", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Exception during layout: ");
            sb.append(e.getMessage());
            LLog.e("BounceLayout", StringBuilderCache.release(sb));
        }
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedPreScroll(View target, int i, int i2, int[] consumed, int i3) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(consumed, "consumed");
        if (i3 != 0) {
            return;
        }
        int i4 = C1EUD.LIZ[this.a.ordinal()];
        if (i4 != 1) {
            if (i4 != 2) {
                if (i4 != 3) {
                    if (i4 == 4) {
                        if (!target.canScrollHorizontally(1) && i > 0) {
                            int scrollX = getScrollX() + i;
                            int i5 = this.e;
                            if (scrollX > i5) {
                                C1EUE c1eue = this.l;
                                if (c1eue != null) {
                                    c1eue.LIZ(i5, 0, getScrollX(), 0);
                                }
                                scrollTo(this.e, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this));
                            } else {
                                requestDisallowInterceptTouchEvent(true);
                                C1EUE c1eue2 = this.l;
                                if (c1eue2 != null) {
                                    c1eue2.LIZ(getScrollX() + i, 0, getScrollX(), 0);
                                }
                                scrollBy(i, 0);
                            }
                            consumed[0] = i;
                            this.g = getScrollX();
                            return;
                        }
                        if (i < 0 && getScrollX() > 0) {
                            if (Math.abs(i) > getScrollX()) {
                                C1EUE c1eue3 = this.l;
                                if (c1eue3 != null) {
                                    c1eue3.LIZ(0, 0, getScrollX(), 0);
                                }
                                scrollBy(-getScrollX(), 0);
                            } else {
                                C1EUE c1eue4 = this.l;
                                if (c1eue4 != null) {
                                    c1eue4.LIZ(getScrollX() + i, 0, getScrollX(), 0);
                                }
                                scrollBy(i, 0);
                            }
                            consumed[0] = i;
                            this.g = getScrollX();
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (!target.canScrollHorizontally(-1) && i < 0) {
                    int iAbs = Math.abs(i) + Math.abs(getScrollX());
                    int i6 = this.e;
                    if (iAbs > i6) {
                        C1EUE c1eue5 = this.l;
                        if (c1eue5 != null) {
                            c1eue5.LIZ(-i6, 0, getScrollX(), 0);
                        }
                        scrollTo(-this.e, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this));
                    } else {
                        requestDisallowInterceptTouchEvent(true);
                        C1EUE c1eue6 = this.l;
                        if (c1eue6 != null) {
                            c1eue6.LIZ(getScrollX() + i, 0, getScrollX(), 0);
                        }
                        scrollBy(i, 0);
                    }
                    consumed[0] = i;
                    this.g = getScrollX();
                    return;
                }
                if (i > 0 && getScrollX() < 0) {
                    if (i > Math.abs(getScrollX())) {
                        C1EUE c1eue7 = this.l;
                        if (c1eue7 != null) {
                            c1eue7.LIZ(0, 0, -getScrollX(), 0);
                        }
                        scrollBy(-getScrollX(), 0);
                    } else {
                        C1EUE c1eue8 = this.l;
                        if (c1eue8 != null) {
                            c1eue8.LIZ(getScrollX() + i, 0, getScrollX(), 0);
                        }
                        scrollBy(i, 0);
                    }
                    consumed[0] = i;
                    this.g = getScrollX();
                    return;
                }
                return;
            }
            if (!target.canScrollVertically(1) && i2 > 0) {
                int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) + i2;
                int i7 = this.e;
                if (iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY > i7) {
                    C1EUE c1eue9 = this.l;
                    if (c1eue9 != null) {
                        c1eue9.LIZ(0, i7, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this));
                    }
                    scrollTo(getScrollX(), this.e);
                } else {
                    requestDisallowInterceptTouchEvent(true);
                    C1EUE c1eue10 = this.l;
                    if (c1eue10 != null) {
                        c1eue10.LIZ(0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) + i2, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this));
                    }
                    scrollBy(0, i2);
                }
                consumed[1] = i2;
                this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
                return;
            }
            if (i2 < 0 && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) > 0) {
                if (Math.abs(i2) > GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this)) {
                    C1EUE c1eue11 = this.l;
                    if (c1eue11 != null) {
                        c1eue11.LIZ(0, 0, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this));
                    }
                    scrollBy(0, -GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this));
                } else {
                    C1EUE c1eue12 = this.l;
                    if (c1eue12 != null) {
                        c1eue12.LIZ(0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) + i2, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this));
                    }
                    scrollBy(0, i2);
                }
                consumed[1] = i2;
                this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
                return;
            }
            return;
        }
        if (!target.canScrollVertically(-1) && i2 < 0) {
            int iAbs2 = Math.abs(i2) + Math.abs(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this));
            int i8 = this.e;
            if (iAbs2 > i8) {
                C1EUE c1eue13 = this.l;
                if (c1eue13 != null) {
                    c1eue13.LIZ(0, -i8, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this));
                }
                scrollTo(getScrollX(), -this.e);
            } else {
                requestDisallowInterceptTouchEvent(true);
                C1EUE c1eue14 = this.l;
                if (c1eue14 != null) {
                    c1eue14.LIZ(0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) + i2, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this));
                }
                scrollBy(0, i2);
            }
            consumed[1] = i2;
            this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
            return;
        }
        if (i2 > 0 && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) < 0) {
            if (i2 > Math.abs(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this))) {
                C1EUE c1eue15 = this.l;
                if (c1eue15 != null) {
                    c1eue15.LIZ(0, 0, 0, -GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this));
                }
                scrollBy(0, -GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this));
            } else {
                C1EUE c1eue16 = this.l;
                if (c1eue16 != null) {
                    c1eue16.LIZ(0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) + i2, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this));
                }
                scrollBy(0, i2);
            }
            consumed[1] = i2;
            this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
        }
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public final boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr, int i5) {
        return this.d.dispatchNestedScroll(i, i2, i3, i4, iArr, i5);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedScroll(View target, int i, int i2, int i3, int i4, int i5) {
        Intrinsics.checkNotNullParameter(target, "target");
        if (i5 != 1) {
            return;
        }
        int i6 = C1EUD.LIZ[this.a.ordinal()];
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 3) {
                    if (i6 == 4) {
                        if (this.f && Math.abs(getScrollX()) == this.e) {
                            LIZ(this, -getScrollX(), 0);
                            this.f = false;
                            return;
                        } else {
                            if (i <= 0 || i3 <= 0) {
                                return;
                            }
                            LIZ(this, this.e, 0);
                            this.f = true;
                            return;
                        }
                    }
                    return;
                }
                if (this.f && Math.abs(getScrollX()) == this.e) {
                    LIZ(this, -getScrollX(), 0);
                    this.f = false;
                    return;
                } else {
                    if (i >= 0 || i3 >= 0) {
                        return;
                    }
                    LIZ(this, -this.e, 0);
                    this.f = true;
                    return;
                }
            }
            if (this.f && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) == this.e) {
                LIZ(this, 0, -GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this));
                this.f = false;
                return;
            } else {
                if (i2 <= 0 || i4 <= 0) {
                    return;
                }
                LIZ(this, 0, this.e);
                this.f = true;
                return;
            }
        }
        if (this.f && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) == this.e) {
            LIZ(this, 0, -GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this));
            this.f = false;
        } else {
            if (i2 <= 0 || i4 <= 0) {
                return;
            }
            LIZ(this, 0, -this.e);
            this.f = true;
        }
    }
}
