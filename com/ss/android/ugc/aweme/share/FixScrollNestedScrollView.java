package com.ss.android.ugc.aweme.share;

import X.C1CWD;
import X.InterfaceC2145208Lv;
import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.FocusFinder;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.AnimationUtils;
import android.widget.EdgeEffect;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import android.widget.ScrollView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.NestedScrollingChild3;
import androidx.core.view.NestedScrollingChildHelper;
import androidx.core.view.NestedScrollingParent3;
import androidx.core.view.NestedScrollingParentHelper;
import androidx.core.view.ScrollingView;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityRecordCompat;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.share.FixScrollNestedScrollView;

/* loaded from: classes46.dex */
public class FixScrollNestedScrollView extends FrameLayout implements NestedScrollingParent3, NestedScrollingChild3, ScrollingView {
    public long a;
    public final Rect b;
    public OverScroller c;
    public EdgeEffect d;
    public EdgeEffect e;
    public int f;
    public boolean g;
    public boolean h;
    public View i;
    public boolean j;
    public VelocityTracker k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f12324m;
    public int n;
    public int o;
    public int p;
    public int q;
    public final int[] r;
    public final int[] s;

    /* renamed from: t, reason: collision with root package name */
    public int f12325t;
    public int u;
    public SavedState v;
    public final NestedScrollingParentHelper w;
    public final NestedScrollingChildHelper x;
    public float y;
    public static final C1CWD z = new AccessibilityDelegateCompat() { // from class: X.1CWD
        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            boolean z2;
            super.onInitializeAccessibilityEvent(view, accessibilityEvent);
            FixScrollNestedScrollView fixScrollNestedScrollView = (FixScrollNestedScrollView) view;
            accessibilityEvent.setClassName(ScrollView.class.getName());
            if (fixScrollNestedScrollView.getScrollRange() > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            accessibilityEvent.setScrollable(z2);
            accessibilityEvent.setScrollX(fixScrollNestedScrollView.getScrollX());
            accessibilityEvent.setScrollY(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(fixScrollNestedScrollView));
            AccessibilityRecordCompat.setMaxScrollX(accessibilityEvent, fixScrollNestedScrollView.getScrollX());
            AccessibilityRecordCompat.setMaxScrollY(accessibilityEvent, fixScrollNestedScrollView.getScrollRange());
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            int scrollRange;
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
            FixScrollNestedScrollView fixScrollNestedScrollView = (FixScrollNestedScrollView) view;
            accessibilityNodeInfoCompat.setClassName(ScrollView.class.getName());
            if (fixScrollNestedScrollView.isEnabled() && (scrollRange = fixScrollNestedScrollView.getScrollRange()) > 0) {
                accessibilityNodeInfoCompat.setScrollable(true);
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(fixScrollNestedScrollView) > 0) {
                    accessibilityNodeInfoCompat.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_BACKWARD);
                    accessibilityNodeInfoCompat.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_UP);
                }
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(fixScrollNestedScrollView) < scrollRange) {
                    accessibilityNodeInfoCompat.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_FORWARD);
                    accessibilityNodeInfoCompat.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_DOWN);
                }
            }
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            if (super.performAccessibilityAction(view, i, bundle)) {
                return true;
            }
            FixScrollNestedScrollView fixScrollNestedScrollView = (FixScrollNestedScrollView) view;
            if (!fixScrollNestedScrollView.isEnabled()) {
                return false;
            }
            if (i != 4096) {
                if (i != 8192 && i != 16908344) {
                    if (i != 16908346) {
                        return false;
                    }
                } else {
                    int iMax = Math.max(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(fixScrollNestedScrollView) - ((fixScrollNestedScrollView.getHeight() - fixScrollNestedScrollView.getPaddingBottom()) - fixScrollNestedScrollView.getPaddingTop()), 0);
                    if (iMax == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(fixScrollNestedScrollView)) {
                        return false;
                    }
                    fixScrollNestedScrollView.LJIIL(0 - fixScrollNestedScrollView.getScrollX(), iMax - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(fixScrollNestedScrollView), true);
                    return true;
                }
            }
            int iMin = Math.min(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(fixScrollNestedScrollView) + ((fixScrollNestedScrollView.getHeight() - fixScrollNestedScrollView.getPaddingBottom()) - fixScrollNestedScrollView.getPaddingTop()), fixScrollNestedScrollView.getScrollRange());
            if (iMin == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(fixScrollNestedScrollView)) {
                return false;
            }
            fixScrollNestedScrollView.LJIIL(0 - fixScrollNestedScrollView.getScrollX(), iMin - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(fixScrollNestedScrollView), true);
            return true;
        }
    };
    public static final int[] A = {R.attr.fillViewport};

    @Override // androidx.core.view.NestedScrollingParent2
    public final boolean onStartNestedScroll(View view, View view2, int i, int i2) {
        return (i & 2) != 0;
    }

    public void setOnScrollChangeListener(InterfaceC2145208Lv interfaceC2145208Lv) {
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return true;
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public final int computeHorizontalScrollExtent() {
        return super.computeHorizontalScrollExtent();
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public final int computeHorizontalScrollOffset() {
        return super.computeHorizontalScrollOffset();
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public final int computeHorizontalScrollRange() {
        return super.computeHorizontalScrollRange();
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public final int computeVerticalScrollExtent() {
        return super.computeVerticalScrollExtent();
    }

    @Override // android.view.ViewGroup, androidx.core.view.NestedScrollingParent
    public int getNestedScrollAxes() {
        return this.w.getNestedScrollAxes();
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean isNestedScrollingEnabled() {
        return this.x.isNestedScrollingEnabled();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.h = false;
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        this.g = true;
        super.requestLayout();
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final void stopNestedScroll() {
        stopNestedScroll(0);
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public final int computeVerticalScrollOffset() {
        return Math.max(0, super.computeVerticalScrollOffset());
    }

    public int getMaxScrollAmount() {
        return (int) (getHeight() * 0.5f);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean hasNestedScrollingParent() {
        return hasNestedScrollingParent(0);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
        return savedState;
    }

    @Override // android.view.View
    public float getTopFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
        if (iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY < verticalFadingEdgeLength) {
            return iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: X.1EEo
            @Override // android.os.Parcelable.Creator
            public final FixScrollNestedScrollView.SavedState[] newArray(int i) {
                return new FixScrollNestedScrollView.SavedState[i];
            }

            @Override // android.os.Parcelable.Creator
            public final FixScrollNestedScrollView.SavedState createFromParcel(Parcel parcel) {
                return new FixScrollNestedScrollView.SavedState(parcel);
            }
        };
        public int a;

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("HorizontalScrollView.SavedState{");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" scrollPosition=");
            sb.append(this.a);
            sb.append("}");
            return StringBuilderCache.release(sb);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public SavedState(Parcel parcel) {
            super(parcel);
            this.a = parcel.readInt();
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.a);
        }
    }

    private float getVerticalScrollFactorCompat() {
        if (this.y == 0.0f) {
            TypedValue typedValue = new TypedValue();
            Context context = getContext();
            if (context.getTheme().resolveAttribute(R.attr.listPreferredItemHeight, typedValue, true)) {
                this.y = typedValue.getDimension(context.getResources().getDisplayMetrics());
            } else {
                throw new IllegalStateException("Expected theme to define listPreferredItemHeight.");
            }
        }
        return this.y;
    }

    public final void LIZLLL() {
        if (getOverScrollMode() != 2) {
            if (this.d == null) {
                Context context = getContext();
                this.d = new EdgeEffect(context);
                this.e = new EdgeEffect(context);
                return;
            }
            return;
        }
        this.d = null;
        this.e = null;
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public final int computeVerticalScrollRange() {
        int childCount = getChildCount();
        int height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (childCount == 0) {
            return height;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0);
        int bottom = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getBottom() + ((FrameLayout.LayoutParams) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams()).bottomMargin;
        int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
        int iMax = Math.max(0, bottom - height);
        if (iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY < 0) {
            return bottom - iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
        }
        if (iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY <= iMax) {
            return bottom;
        }
        return bottom + (iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY - iMax);
    }

    @Override // android.view.View
    public float getBottomFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int bottom = ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getBottom() + layoutParams.bottomMargin) - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this)) - (getHeight() - getPaddingBottom());
        if (bottom < verticalFadingEdgeLength) {
            return bottom / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    public int getScrollRange() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
        return Math.max(0, ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin) - ((getHeight() - getPaddingTop()) - getPaddingBottom()));
    }

    @Override // android.view.View
    public final void computeScroll() {
        if (this.c.isFinished()) {
            return;
        }
        this.c.computeScrollOffset();
        int currY = this.c.getCurrY();
        int i = currY - this.u;
        this.u = currY;
        int[] iArr = this.s;
        iArr[1] = 0;
        dispatchNestedPreScroll(0, i, iArr, null, 1);
        int i2 = i - this.s[1];
        int scrollRange = getScrollRange();
        if (i2 != 0) {
            int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
            LJIIJ(0, i2, getScrollX(), iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY, 0, scrollRange, 0, 0, false);
            int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) - iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
            int i3 = i2 - iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY2;
            int[] iArr2 = this.s;
            iArr2[1] = 0;
            dispatchNestedScroll(0, iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY2, 0, i3, this.r, 1, iArr2);
            int i4 = i3 - this.s[1];
            if (i4 != 0) {
                int overScrollMode = getOverScrollMode();
                if (overScrollMode == 0 || (overScrollMode == 1 && scrollRange > 0)) {
                    LIZLLL();
                    if (i4 < 0) {
                        if (this.d.isFinished()) {
                            this.d.onAbsorb((int) this.c.getCurrVelocity());
                        }
                    } else if (this.e.isFinished()) {
                        this.e.onAbsorb((int) this.c.getCurrVelocity());
                    }
                }
                this.c.abortAnimation();
                stopNestedScroll(1);
            }
        }
        if (!this.c.isFinished()) {
            ViewCompat.postInvalidateOnAnimation(this);
        } else {
            stopNestedScroll(1);
        }
    }

    public void setSmoothScrollingEnabled(boolean z2) {
        this.f12324m = z2;
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public final boolean hasNestedScrollingParent(int i) {
        return this.x.hasNestedScrollingParent(i);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final void onStopNestedScroll(View view) {
        onStopNestedScroll(view, 0);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public void setNestedScrollingEnabled(boolean z2) {
        this.x.setNestedScrollingEnabled(z2);
    }

    public final void LIZJ(int i) {
        if (i != 0) {
            if (this.f12324m) {
                LJIIL(0, i, false);
            } else {
                scrollBy(0, i);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z2) {
        VelocityTracker velocityTracker;
        if (z2 && (velocityTracker = this.k) != null) {
            velocityTracker.recycle();
            this.k = null;
        }
        super.requestDisallowInterceptTouchEvent(z2);
    }

    public void setFillViewport(boolean z2) {
        if (z2 != this.l) {
            this.l = z2;
            requestLayout();
        }
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean startNestedScroll(int i) {
        return startNestedScroll(i, 0);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public final void stopNestedScroll(int i) {
        this.x.stopNestedScroll(i);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        if (getChildCount() <= 0) {
            super.addView(view);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.v = savedState;
        requestLayout();
    }

    public final void LJ(int i) {
        if (getChildCount() > 0) {
            this.c.fling(getScrollX(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this), 0, i, 0, 0, Integer.MIN_VALUE, UserPublishActiveness.INVALID_VALUE, 0, 0);
            startNestedScroll(2, 1);
            this.u = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
            ViewCompat.postInvalidateOnAnimation(this);
        }
    }

    public final void LJIIIZ(MotionEvent motionEvent) {
        int i;
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.q) {
            if (actionIndex == 0) {
                i = 1;
            } else {
                i = 0;
            }
            this.f = (int) motionEvent.getY(i);
            this.q = motionEvent.getPointerId(i);
            VelocityTracker velocityTracker = this.k;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    public final int LIZIZ(Rect rect) {
        int i;
        int i2;
        int i3;
        if (getChildCount() == 0) {
            return 0;
        }
        int height = getHeight();
        int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
        int i4 = iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY + height;
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        if (rect.top > 0) {
            iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY += verticalFadingEdgeLength;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
        if (rect.bottom < viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin) {
            i = i4 - verticalFadingEdgeLength;
        } else {
            i = i4;
        }
        int i5 = rect.bottom;
        if (i5 > i && rect.top > iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY) {
            if (rect.height() > height) {
                i3 = rect.top - iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
            } else {
                i3 = rect.bottom - i;
            }
            return Math.min(i3, (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getBottom() + layoutParams.bottomMargin) - i4);
        }
        if (rect.top >= iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY || i5 >= i) {
            return 0;
        }
        if (rect.height() > height) {
            i2 = 0 - (i - rect.bottom);
        } else {
            i2 = 0 - (iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY - rect.top);
        }
        return Math.max(i2, -GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this));
    }

    public final boolean LJFF(int i) {
        boolean z2;
        int childCount;
        if (i == 130) {
            z2 = true;
        } else {
            z2 = false;
        }
        int height = getHeight();
        Rect rect = this.b;
        rect.top = 0;
        rect.bottom = height;
        if (z2 && (childCount = getChildCount()) > 0) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, childCount - 1);
            this.b.bottom = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getBottom() + ((FrameLayout.LayoutParams) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams()).bottomMargin + getPaddingBottom();
            Rect rect2 = this.b;
            rect2.top = rect2.bottom - height;
        }
        Rect rect3 = this.b;
        return LJIIJJI(i, rect3.top, rect3.bottom);
    }

    @Override // android.view.View
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        if ((motionEvent.getSource() & 2) != 0 && motionEvent.getAction() == 8 && !this.j) {
            float axisValue = motionEvent.getAxisValue(9);
            if (axisValue != 0.0f) {
                int verticalScrollFactorCompat = (int) (axisValue * getVerticalScrollFactorCompat());
                int scrollRange = getScrollRange();
                int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
                int i = iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY - verticalScrollFactorCompat;
                if (i < 0) {
                    scrollRange = 0;
                } else if (i <= scrollRange) {
                    scrollRange = i;
                }
                if (scrollRange != iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY) {
                    super.scrollTo(getScrollX(), scrollRange);
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean LIZ(int i) {
        View viewFindFocus = findFocus();
        if (viewFindFocus == this) {
            viewFindFocus = null;
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, i);
        int maxScrollAmount = getMaxScrollAmount();
        if (viewFindNextFocus != null && LJII(viewFindNextFocus, maxScrollAmount, getHeight())) {
            viewFindNextFocus.getDrawingRect(this.b);
            offsetDescendantRectToMyCoords(viewFindNextFocus, this.b);
            LIZJ(LIZIZ(this.b));
            viewFindNextFocus.requestFocus(i);
        } else {
            if (i == 33) {
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) < maxScrollAmount) {
                    maxScrollAmount = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
                }
            } else if (i == 130 && getChildCount() > 0) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0);
                maxScrollAmount = Math.min((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getBottom() + ((FrameLayout.LayoutParams) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams()).bottomMargin) - ((GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) + getHeight()) - getPaddingBottom()), maxScrollAmount);
            }
            if (maxScrollAmount == 0) {
                return false;
            }
            if (i != 130) {
                maxScrollAmount = -maxScrollAmount;
            }
            LIZJ(maxScrollAmount);
        }
        if (viewFindFocus != null && viewFindFocus.isFocused() && (!LJII(viewFindFocus, 0, getHeight()))) {
            int descendantFocusability = getDescendantFocusability();
            setDescendantFocusability(131072);
            requestFocus();
            setDescendantFocusability(descendantFocusability);
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0063  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean dispatchKeyEvent(android.view.KeyEvent r7) {
        /*
            Method dump skipped, instructions count: 254
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.share.FixScrollNestedScrollView.dispatchKeyEvent(android.view.KeyEvent):boolean");
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int paddingLeft;
        super.draw(canvas);
        if (this.d != null) {
            int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
            int paddingLeft2 = 0;
            if (!this.d.isFinished()) {
                int iSave = canvas.save();
                int width = getWidth();
                int height = getHeight();
                int iMin = Math.min(0, iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY);
                if (getClipToPadding()) {
                    width -= getPaddingLeft() + getPaddingRight();
                    paddingLeft = getPaddingLeft();
                } else {
                    paddingLeft = 0;
                }
                if (getClipToPadding()) {
                    height -= getPaddingTop() + getPaddingBottom();
                    iMin += getPaddingTop();
                }
                canvas.translate(paddingLeft, iMin);
                this.d.setSize(width, height);
                if (this.d.draw(canvas)) {
                    ViewCompat.postInvalidateOnAnimation(this);
                }
                canvas.restoreToCount(iSave);
            }
            if (!this.e.isFinished()) {
                int iSave2 = canvas.save();
                int width2 = getWidth();
                int height2 = getHeight();
                int iMax = Math.max(getScrollRange(), iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY) + height2;
                if (getClipToPadding()) {
                    width2 -= getPaddingLeft() + getPaddingRight();
                    paddingLeft2 = 0 + getPaddingLeft();
                }
                if (getClipToPadding()) {
                    height2 -= getPaddingTop() + getPaddingBottom();
                    iMax -= getPaddingBottom();
                }
                canvas.translate(paddingLeft2 - width2, iMax);
                canvas.rotate(180.0f, width2, 0.0f);
                this.e.setSize(width2, height2);
                if (this.e.draw(canvas)) {
                    ViewCompat.postInvalidateOnAnimation(this);
                }
                canvas.restoreToCount(iSave2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f3  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r12) {
        /*
            Method dump skipped, instructions count: 295
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.share.FixScrollNestedScrollView.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0056  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r22) {
        /*
            Method dump skipped, instructions count: 667
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.share.FixScrollNestedScrollView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public FixScrollNestedScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean dispatchNestedPreFling(float f, float f2) {
        return this.x.dispatchNestedPreFling(f, f2);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public final boolean startNestedScroll(int i, int i2) {
        return this.x.startNestedScroll(i, i2);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onStopNestedScroll(View view, int i) {
        this.w.onStopNestedScroll(view, i);
        stopNestedScroll(i);
    }

    public static boolean LJI(View view, View view2) {
        if (view == view2) {
            return true;
        }
        Object parent = view.getParent();
        if ((parent instanceof ViewGroup) && LJI((View) parent, view2)) {
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i, Rect rect) {
        View viewFindNextFocusFromRect;
        if (i == 2) {
            i = 130;
        } else if (i == 1) {
            i = 33;
        }
        if (rect == null) {
            viewFindNextFocusFromRect = FocusFinder.getInstance().findNextFocus(this, null, i);
        } else {
            viewFindNextFocusFromRect = FocusFinder.getInstance().findNextFocusFromRect(this, rect, i);
        }
        if (viewFindNextFocusFromRect == null || (true ^ LJII(viewFindNextFocusFromRect, 0, getHeight()))) {
            return false;
        }
        return viewFindNextFocusFromRect.requestFocus(i, rect);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        if (!this.g) {
            view2.getDrawingRect(this.b);
            offsetDescendantRectToMyCoords(view2, this.b);
            int iLIZIZ = LIZIZ(this.b);
            if (iLIZIZ != 0) {
                scrollBy(0, iLIZIZ);
            }
        } else {
            this.i = view2;
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.l && View.MeasureSpec.getMode(i2) != 0 && getChildCount() > 0) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
            int measuredHeight = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredHeight();
            int measuredHeight2 = (((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom()) - layoutParams.topMargin) - layoutParams.bottomMargin;
            if (measuredHeight < measuredHeight2) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.measure(FrameLayout.getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight() + layoutParams.leftMargin + layoutParams.rightMargin, layoutParams.width), View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824));
            }
        }
    }

    @Override // android.view.View
    public final void scrollTo(int i, int i2) {
        if (getChildCount() > 0) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
            int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
            int width2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getWidth() + layoutParams.leftMargin + layoutParams.rightMargin;
            int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int height2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            if (width < width2 && i >= 0) {
                if (width + i > width2) {
                    i = width2 - width;
                }
            } else {
                i = 0;
            }
            if (height < height2 && i2 >= 0) {
                if (height + i2 > height2) {
                    i2 = height2 - height;
                }
            } else {
                i2 = 0;
            }
            if (i != getScrollX() || i2 != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this)) {
                super.scrollTo(i, i2);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i) {
        if (getChildCount() <= 0) {
            super.addView(view, i);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean dispatchNestedFling(float f, float f2, boolean z2) {
        return this.x.dispatchNestedFling(f, f2, z2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        return dispatchNestedPreFling(f, f2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        onNestedScrollAccepted(view, view2, i, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        return onStartNestedScroll(view, view2, i, 0);
    }

    @Override // android.view.ViewGroup
    public final void measureChild(View view, int i, int i2) {
        view.measure(FrameLayout.getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight(), view.getLayoutParams().width), View.MeasureSpec.makeMeasureSpec(0, 0));
    }

    public final boolean LJII(View view, int i, int i2) {
        view.getDrawingRect(this.b);
        offsetDescendantRectToMyCoords(view, this.b);
        if (this.b.bottom + i >= GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) && this.b.top - i <= GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) + i2) {
            return true;
        }
        return false;
    }

    public final void LJIIIIZZ(int i, int i2, int[] iArr) {
        int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
        scrollBy(0, i);
        int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) - iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
        if (iArr != null) {
            iArr[1] = iArr[1] + iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY2;
        }
        this.x.dispatchNestedScroll(0, iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY2, 0, i - iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY2, null, i2, iArr);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, i, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z2) {
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(view));
        int iLIZIZ = LIZIZ(rect);
        if (iLIZIZ != 0) {
            if (z2) {
                scrollBy(0, iLIZIZ);
                return true;
            }
            LJIIL(0, iLIZIZ, false);
            return true;
        }
        return false;
    }

    public FixScrollNestedScrollView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.b = new Rect();
        this.g = true;
        this.h = false;
        this.i = null;
        this.j = false;
        this.f12324m = true;
        this.q = -1;
        this.r = new int[2];
        this.s = new int[2];
        this.c = new OverScroller(getContext());
        setFocusable(true);
        setDescendantFocusability(262144);
        setWillNotDraw(false);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.n = viewConfiguration.getScaledTouchSlop();
        this.o = viewConfiguration.getScaledMinimumFlingVelocity();
        this.p = viewConfiguration.getScaledMaximumFlingVelocity();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, A, i, 0);
        setFillViewport(typedArrayObtainStyledAttributes.getBoolean(0, false));
        typedArrayObtainStyledAttributes.recycle();
        this.w = new NestedScrollingParentHelper(this);
        this.x = new NestedScrollingChildHelper(this);
        setNestedScrollingEnabled(true);
        ViewCompat.setAccessibilityDelegate(this, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIJJI(int r14, int r15, int r16) {
        /*
            r13 = this;
            int r10 = r13.getHeight()
            int r9 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(r13)
            int r10 = r10 + r9
            r0 = 33
            if (r14 != r0) goto L5f
            r12 = 1
        Le:
            r0 = 2
            java.util.ArrayList r8 = r13.getFocusables(r0)
            int r7 = r8.size()
            r6 = 0
            r5 = 0
            r11 = 0
        L1a:
            r0 = r16
            if (r5 >= r7) goto L61
            java.lang.Object r4 = r8.get(r5)
            android.view.View r4 = (android.view.View) r4
            int r3 = r4.getTop()
            int r2 = r4.getBottom()
            if (r15 >= r2) goto L39
            if (r3 >= r0) goto L39
            if (r15 >= r3) goto L5d
            if (r2 >= r0) goto L5d
            r1 = 1
        L35:
            if (r6 != 0) goto L3c
            r6 = r4
            r11 = r1
        L39:
            int r5 = r5 + 1
            goto L1a
        L3c:
            if (r12 == 0) goto L55
            int r0 = r6.getTop()
            if (r3 < r0) goto L5b
        L44:
            r0 = 0
        L45:
            if (r11 == 0) goto L4d
            if (r1 == 0) goto L39
            if (r0 == 0) goto L39
        L4b:
            r6 = r4
            goto L39
        L4d:
            if (r1 == 0) goto L52
            r6 = r4
            r11 = 1
            goto L39
        L52:
            if (r0 == 0) goto L39
            goto L4b
        L55:
            int r0 = r6.getBottom()
            if (r2 <= r0) goto L44
        L5b:
            r0 = 1
            goto L45
        L5d:
            r1 = 0
            goto L35
        L5f:
            r12 = 0
            goto Le
        L61:
            if (r6 != 0) goto L64
            r6 = r13
        L64:
            if (r15 < r9) goto L73
            if (r0 > r10) goto L73
            r1 = 0
        L69:
            android.view.View r0 = r13.findFocus()
            if (r6 == r0) goto L72
            r6.requestFocus(r14)
        L72:
            return r1
        L73:
            if (r12 == 0) goto L7b
            int r15 = r15 - r9
        L76:
            r13.LIZJ(r15)
            r1 = 1
            goto L69
        L7b:
            int r15 = r0 - r10
            goto L76
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.share.FixScrollNestedScrollView.LJIIJJI(int, int, int):boolean");
    }

    public final void LJIIL(int i, int i2, boolean z2) {
        if (getChildCount() == 0) {
            return;
        }
        if (AnimationUtils.currentAnimationTimeMillis() - this.a > 250) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
            int height = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
            this.c.startScroll(getScrollX(), iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY, 0, Math.max(0, Math.min(i2 + iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY, Math.max(0, height - height2))) - iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY, 250);
            if (z2) {
                startNestedScroll(2, 1);
            } else {
                stopNestedScroll(1);
            }
            this.u = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
            ViewCompat.postInvalidateOnAnimation(this);
        } else {
            if (!this.c.isFinished()) {
                this.c.abortAnimation();
                stopNestedScroll(1);
            }
            scrollBy(i, i2);
        }
        this.a = AnimationUtils.currentAnimationTimeMillis();
    }

    @Override // android.view.View
    public final void onOverScrolled(int i, int i2, boolean z2, boolean z3) {
        super.scrollTo(i, i2);
    }

    @Override // android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return dispatchNestedPreScroll(i, i2, iArr, iArr2, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z2) {
        if (!z2) {
            dispatchNestedFling(0.0f, f2, true);
            LJ((int) f2);
            return true;
        }
        return false;
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedScrollAccepted(View view, View view2, int i, int i2) {
        this.w.onNestedScrollAccepted(view, view2, i, i2);
        startNestedScroll(2, i2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        onNestedPreScroll(view, i, i2, iArr, 0);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        View viewFindFocus = findFocus();
        if (viewFindFocus != null && this != viewFindFocus && LJII(viewFindFocus, 0, i4)) {
            viewFindFocus.getDrawingRect(this.b);
            offsetDescendantRectToMyCoords(viewFindFocus, this.b);
            LIZJ(LIZIZ(this.b));
        }
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr, int i3) {
        dispatchNestedPreScroll(i, i2, iArr, null, i3);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        LJIIIIZZ(i4, 0, null);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public final boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2, int i3) {
        return this.x.dispatchNestedPreScroll(i, i2, iArr, iArr2, i3);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return this.x.dispatchNestedScroll(i, i2, i3, i4, iArr);
    }

    @Override // android.view.ViewGroup
    public final void measureChildWithMargins(View view, int i, int i2, int i3, int i4) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(FrameLayout.getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width), View.MeasureSpec.makeMeasureSpec(marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, 0));
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z2, int i, int i2, int i3, int i4) {
        int measuredHeight;
        super.onLayout(z2, i, i2, i3, i4);
        int i5 = 0;
        this.g = false;
        View view = this.i;
        if (view != null && LJI(view, this)) {
            View view2 = this.i;
            view2.getDrawingRect(this.b);
            offsetDescendantRectToMyCoords(view2, this.b);
            int iLIZIZ = LIZIZ(this.b);
            if (iLIZIZ != 0) {
                scrollBy(0, iLIZIZ);
            }
        }
        this.i = null;
        if (!this.h) {
            if (this.v != null) {
                scrollTo(getScrollX(), this.v.a);
                this.v = null;
            }
            if (getChildCount() > 0) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
                measuredHeight = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            } else {
                measuredHeight = 0;
            }
            int paddingTop = ((i4 - i2) - getPaddingTop()) - getPaddingBottom();
            int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
            if (paddingTop < measuredHeight) {
                if (iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY >= 0) {
                    if (paddingTop + iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY > measuredHeight) {
                        i5 = measuredHeight - paddingTop;
                    } else {
                        i5 = iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
                    }
                    if (i5 != iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY) {
                    }
                }
                scrollTo(getScrollX(), i5);
            } else if (i5 != iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY) {
                scrollTo(getScrollX(), i5);
            }
        }
        scrollTo(getScrollX(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this));
        this.h = true;
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4, int i5) {
        LJIIIIZZ(i4, i5, null);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public final boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr, int i5) {
        return this.x.dispatchNestedScroll(i, i2, i3, i4, iArr, i5);
    }

    @Override // androidx.core.view.NestedScrollingParent3
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        LJIIIIZZ(i4, i5, iArr);
    }

    @Override // androidx.core.view.NestedScrollingChild3
    public final void dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr, int i5, int[] iArr2) {
        this.x.dispatchNestedScroll(i, i2, i3, i4, iArr, i5, iArr2);
    }

    public final boolean LJIIJ(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z2) {
        boolean z3;
        boolean z4;
        int i9 = i3;
        getOverScrollMode();
        computeHorizontalScrollRange();
        computeHorizontalScrollExtent();
        computeVerticalScrollRange();
        computeVerticalScrollExtent();
        int i10 = i4 + i2;
        if (i9 <= 0 && i9 >= 0) {
            z3 = false;
        } else {
            i9 = 0;
            z3 = true;
        }
        if (i10 > i6) {
            i10 = i6;
        } else if (i10 < 0) {
            i10 = 0;
        } else {
            z4 = false;
            onOverScrolled(i9, i10, z3, z4);
            if (z3 && !z4) {
                return false;
            }
        }
        z4 = true;
        if (!hasNestedScrollingParent(1)) {
            this.c.springBack(i9, i10, 0, 0, 0, getScrollRange());
        }
        onOverScrolled(i9, i10, z3, z4);
        return z3 ? true : true;
    }
}
