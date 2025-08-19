package com.bytedance.highperformanceview.layout;

import X.C0XNL;
import X.InterfaceC831300WcX;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.highperformanceview.fps.FpsControlFrameLayout;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes14.dex */
public class MeasureOnceFrameLayout extends FpsControlFrameLayout {
    public static InterfaceC831300WcX n;
    public final ArrayList<View> f;
    public boolean g;
    public int h;
    public int i;
    public int j;
    public int k;
    public final Map<Integer, Long> l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f7559m;

    public MeasureOnceFrameLayout() {
        throw null;
    }

    private int getPaddingBottomWithForeground() {
        return Math.max(getPaddingBottom(), this.k);
    }

    private int getPaddingLeftWithForeground() {
        return Math.max(getPaddingLeft(), this.h);
    }

    private int getPaddingRightWithForeground() {
        return Math.max(getPaddingRight(), this.i);
    }

    private int getPaddingTopWithForeground() {
        return Math.max(getPaddingTop(), this.j);
    }

    public static void setOptimizeConfig(InterfaceC831300WcX interfaceC831300WcX) {
        n = interfaceC831300WcX;
    }

    public void setEnableOptimize(boolean z) {
        this.f7559m = z;
    }

    @Override // android.widget.FrameLayout
    public void setMeasureAllChildren(boolean z) {
        super.setMeasureAllChildren(z);
        this.g = z;
    }

    @Override // com.bytedance.highperformanceview.fps.FpsControlFrameLayout, com.bytedance.highperformanceview.hpview.HPFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.highperformanceview.lay.MeasureOnceFrameLayout", "com_bytedance_highperformanceview_layout_MeasureOnceFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void setForegroundGravity(int i) {
        super.setForegroundGravity(i);
        if (this.f7559m && getForegroundGravity() != i) {
            Drawable foreground = getForeground();
            if (getForegroundGravity() == 119 && foreground != null) {
                Rect rect = new Rect();
                if (foreground.getPadding(rect)) {
                    this.h = rect.left;
                    this.j = rect.top;
                    this.i = rect.right;
                    this.k = rect.bottom;
                    return;
                }
                return;
            }
            this.h = 0;
            this.j = 0;
            this.i = 0;
            this.k = 0;
        }
    }

    public MeasureOnceFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z;
        int childMeasureSpec;
        int childMeasureSpec2;
        if (!this.f7559m) {
            super.onMeasure(i, i2);
            return;
        }
        int childCount = getChildCount();
        if (View.MeasureSpec.getMode(i) == 1073741824 && View.MeasureSpec.getMode(i2) == 1073741824) {
            z = false;
        } else {
            z = true;
        }
        this.f.clear();
        int iCombineMeasuredStates = 0;
        int iMax = 0;
        int iMax2 = 0;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (this.g || childAt.getVisibility() != 8) {
                measureChildWithMargins(childAt, i, 0, i2, 0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                ((HashMap) this.l).put(Integer.valueOf(childAt.hashCode()), Long.valueOf((FrameLayout.getChildMeasureSpec(i2, getPaddingTop() + getPaddingBottom() + layoutParams.topMargin + layoutParams.bottomMargin, layoutParams.height) & 4294967295L) | (FrameLayout.getChildMeasureSpec(i, ((getPaddingLeft() + getPaddingRight()) + layoutParams.leftMargin) + layoutParams.rightMargin, layoutParams.width) << 32)));
                iMax2 = Math.max(iMax2, childAt.getMeasuredWidth() + layoutParams.leftMargin + layoutParams.rightMargin);
                iMax = Math.max(iMax, childAt.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin);
                iCombineMeasuredStates = FrameLayout.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState());
                if (z && (layoutParams.width == -1 || layoutParams.height == -1)) {
                    this.f.add(childAt);
                }
            }
        }
        int paddingLeftWithForeground = iMax2 + getPaddingLeftWithForeground() + getPaddingRightWithForeground();
        int iMax3 = Math.max(iMax + getPaddingTopWithForeground() + getPaddingBottomWithForeground(), getSuggestedMinimumHeight());
        int iMax4 = Math.max(paddingLeftWithForeground, getSuggestedMinimumWidth());
        Drawable foreground = getForeground();
        if (foreground != null) {
            iMax3 = Math.max(iMax3, foreground.getMinimumHeight());
            iMax4 = Math.max(iMax4, foreground.getMinimumWidth());
        }
        setMeasuredDimension(FrameLayout.resolveSizeAndState(iMax4, i, iCombineMeasuredStates), FrameLayout.resolveSizeAndState(iMax3, i2, iCombineMeasuredStates << 16));
        int size = this.f.size();
        if (size > 1) {
            int i4 = 0;
            do {
                View view = this.f.get(i4);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                if (marginLayoutParams.width == -1) {
                    childMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, (((getMeasuredWidth() - getPaddingLeftWithForeground()) - getPaddingRightWithForeground()) - marginLayoutParams.leftMargin) - marginLayoutParams.rightMargin), 1073741824);
                } else {
                    childMeasureSpec = FrameLayout.getChildMeasureSpec(i, getPaddingLeftWithForeground() + getPaddingRightWithForeground() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin, marginLayoutParams.width);
                }
                if (marginLayoutParams.height == -1) {
                    childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(Math.max(0, (((getMeasuredHeight() - getPaddingTopWithForeground()) - getPaddingBottomWithForeground()) - marginLayoutParams.topMargin) - marginLayoutParams.bottomMargin), 1073741824);
                } else {
                    childMeasureSpec2 = FrameLayout.getChildMeasureSpec(i2, getPaddingTopWithForeground() + getPaddingBottomWithForeground() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height);
                }
                long j = (childMeasureSpec << 32) | (childMeasureSpec2 & 4294967295L);
                Long l = (Long) ((HashMap) this.l).get(Integer.valueOf(view.hashCode()));
                if (l == null || l.longValue() != j) {
                    view.measure(childMeasureSpec, childMeasureSpec2);
                }
                i4++;
            } while (i4 < size);
        }
    }

    public MeasureOnceFrameLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.f = new ArrayList<>(1);
        this.g = false;
        this.h = 0;
        this.i = 0;
        this.j = 0;
        this.k = 0;
        this.l = new HashMap(32);
        this.f7559m = false;
        InterfaceC831300WcX interfaceC831300WcX = n;
        if (interfaceC831300WcX != null) {
            this.f7559m = interfaceC831300WcX.enableOptimize();
        }
    }
}
