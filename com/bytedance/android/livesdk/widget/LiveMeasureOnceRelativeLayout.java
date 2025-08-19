package com.bytedance.android.livesdk.widget;

import X.C0XNL;
import X.C2234681CRr;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.RemoteViews;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

@RemoteViews.RemoteView
/* loaded from: classes43.dex */
public class LiveMeasureOnceRelativeLayout extends RelativeLayout {
    public View a;
    public boolean b;
    public View[] c;
    public View[] d;
    public boolean e;

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return LiveMeasureOnceRelativeLayout.class.getName();
    }

    @Override // android.widget.RelativeLayout, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        super.requestLayout();
        this.b = true;
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        if (this.e) {
            return new C2234681CRr();
        }
        return super.generateDefaultLayoutParams();
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public int getBaseline() {
        if (this.e) {
            View view = this.a;
            if (view != null) {
                return view.getBaseline();
            }
            return super.getBaseline();
        }
        return super.getBaseline();
    }

    public void setEnableOptimize(boolean z) {
        this.e = z;
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (this.e) {
            return layoutParams instanceof C2234681CRr;
        }
        return super.checkLayoutParams(layoutParams);
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup
    public final RelativeLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        if (this.e) {
            return new C2234681CRr(getContext(), attributeSet);
        }
        return super.generateLayoutParams(attributeSet);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        if (this.e && view != null && view.getLayoutParams() != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (!(layoutParams instanceof C2234681CRr) && (layoutParams instanceof RelativeLayout.LayoutParams)) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new C2234681CRr((RelativeLayout.LayoutParams) layoutParams));
            }
        }
        super.addView(view);
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (this.e) {
            if (layoutParams instanceof C2234681CRr) {
                return new C2234681CRr((C2234681CRr) layoutParams);
            }
            if (layoutParams instanceof RelativeLayout.LayoutParams) {
                return new C2234681CRr((RelativeLayout.LayoutParams) layoutParams);
            }
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                return new C2234681CRr((ViewGroup.MarginLayoutParams) layoutParams);
            }
            return new C2234681CRr(layoutParams);
        }
        return super.generateLayoutParams(layoutParams);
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.w.LiveMeasureOnceRelativeLayout", "com_bytedance_android_livesdk_widget_LiveMeasureOnceRelativeLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (this.e && view != null && layoutParams != null && !(layoutParams instanceof C2234681CRr) && (layoutParams instanceof RelativeLayout.LayoutParams)) {
            layoutParams = new C2234681CRr((RelativeLayout.LayoutParams) layoutParams);
        }
        super.addView(view, layoutParams);
    }

    public void onSetLayoutParams(View view, ViewGroup.LayoutParams layoutParams) {
        if (this.e && !(layoutParams instanceof C2234681CRr)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, generateLayoutParams(layoutParams));
        } else {
            requestLayout();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:153:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x02e4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x03ac  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0148 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x015d  */
    @Override // android.widget.RelativeLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r50, int r51) {
        /*
            Method dump skipped, instructions count: 1197
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.widget.LiveMeasureOnceRelativeLayout.onMeasure(int, int):void");
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (this.e && view != null && layoutParams != null && !(layoutParams instanceof C2234681CRr) && (layoutParams instanceof RelativeLayout.LayoutParams)) {
            layoutParams = new C2234681CRr((RelativeLayout.LayoutParams) layoutParams);
        }
        super.addView(view, i, layoutParams);
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (!this.e) {
            super.onLayout(z, i, i2, i3, i4);
            return;
        }
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                C2234681CRr c2234681CRr = (C2234681CRr) childAt.getLayoutParams();
                childAt.layout(c2234681CRr.LIZ, c2234681CRr.LIZIZ, c2234681CRr.LIZJ, c2234681CRr.LIZLLL);
            }
        }
    }

    public static int LIZ(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        boolean z;
        int i9;
        int i10;
        int i11 = 0;
        if (i8 < 0) {
            z = true;
        } else {
            z = false;
        }
        int i12 = 1073741824;
        int i13 = Integer.MIN_VALUE;
        if (z) {
            if (i != Integer.MIN_VALUE && i2 != Integer.MIN_VALUE) {
                i3 = Math.max(0, i2 - i);
            } else {
                if (i3 < 0) {
                    i12 = 0;
                }
                return View.MeasureSpec.makeMeasureSpec(i11, i12);
            }
            i11 = i3;
            return View.MeasureSpec.makeMeasureSpec(i11, i12);
        }
        if (i == Integer.MIN_VALUE) {
            i9 = i6 + i4;
        } else {
            i9 = i;
        }
        if (i2 == Integer.MIN_VALUE) {
            i10 = (i8 - i7) - i5;
        } else {
            i10 = i2;
        }
        int i14 = i10 - i9;
        if (i != Integer.MIN_VALUE && i2 != Integer.MIN_VALUE) {
            i3 = Math.max(0, i14);
        } else if (i3 >= 0) {
            if (i14 >= 0) {
                i3 = Math.min(i14, i3);
            }
        } else if (i3 == -1) {
            i3 = Math.max(0, i14);
        } else {
            if (i3 == -2 && i14 >= 0) {
                i11 = i14;
            } else {
                i13 = 0;
            }
            return View.MeasureSpec.makeMeasureSpec(i11, i13);
        }
        i13 = 1073741824;
        i11 = i3;
        return View.MeasureSpec.makeMeasureSpec(i11, i13);
    }
}
