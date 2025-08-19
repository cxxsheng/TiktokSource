package com.ss.android.ugc.aweme.homepage.tab.ui;

import X.C0XNL;
import X.C1CS3;
import X.C1CS4;
import X.C1CS5;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RemoteViews;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

@RemoteViews.RemoteView
/* loaded from: classes43.dex */
public class CustomRelativeLayout extends ViewGroup {
    public static final int[] o = {2, 3, 4, 6, 8};
    public static final int[] p = {0, 1, 5, 7, 16, 17, 18, 19};
    public View a;
    public int b;
    public final Rect c;
    public final Rect d;
    public int e;
    public boolean f;
    public View[] g;
    public View[] h;
    public final C1CS4 i;
    public boolean j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f10381m;
    public boolean n;

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public int getGravity() {
        return this.b;
    }

    public int getIgnoreGravity() {
        return this.e;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C1CS3(-2, -2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return CustomRelativeLayout.class.getName();
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        super.requestLayout();
        this.f = true;
    }

    @Override // android.view.View
    public int getBaseline() {
        View view = this.a;
        if (view != null) {
            return view.getBaseline();
        }
        return super.getBaseline();
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C1CS3;
    }

    public void setAllowChildHorizontalBeyond(boolean z) {
        this.l = z;
    }

    public void setAllowChildVerticalBeyond(boolean z) {
        this.f10381m = z;
    }

    public void setIgnoreAlignMarginForLeftRightOf(boolean z) {
        this.n = z;
    }

    public void setIgnoreGravity(int i) {
        this.e = i;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C1CS3(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof C1CS3) {
            return new C1CS3((C1CS3) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new C1CS3((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new C1CS3(layoutParams);
    }

    public void setGravity(int i) {
        if (this.b != i) {
            if ((8388615 & i) == 0) {
                i |= 8388611;
            }
            if ((i & 112) == 0) {
                i |= 48;
            }
            this.b = i;
            requestLayout();
        }
    }

    public void setHorizontalGravity(int i) {
        int i2 = i & 8388615;
        int i3 = this.b;
        if ((8388615 & i3) != i2) {
            this.b = i2 | ((-8388616) & i3);
            requestLayout();
        }
    }

    public void setVerticalGravity(int i) {
        int i2 = i & 112;
        int i3 = this.b;
        if ((i3 & 112) != i2) {
            this.b = i2 | (i3 & (-113));
            requestLayout();
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.tab.ui.CustomRelativeLayout", "com_ss_android_ugc_aweme_homepage_tab_ui_CustomRelativeLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public CustomRelativeLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public final C1CS3 LJIILLIIL(int i, int[] iArr) {
        View viewLJIILL = LJIILL(i, iArr);
        if (viewLJIILL != null && (viewLJIILL.getLayoutParams() instanceof C1CS3)) {
            return (C1CS3) viewLJIILL.getLayoutParams();
        }
        return null;
    }

    public final View LJIILL(int i, int[] iArr) {
        C1CS5 c1cs5;
        View view;
        int i2 = iArr[i];
        if (i2 == 0 || (c1cs5 = this.i.LIZIZ.get(i2)) == null) {
            return null;
        }
        View view2 = c1cs5.LIZ;
        while (view2.getVisibility() == 8) {
            C1CS3 c1cs3 = (C1CS3) view2.getLayoutParams();
            c1cs3.resolveLayoutDirection(view2.getLayoutDirection());
            C1CS5 c1cs52 = this.i.LIZIZ.get(c1cs3.LIZ[i]);
            if (c1cs52 == null || view2 == (view = c1cs52.LIZ)) {
                return null;
            }
            view2 = view;
        }
        return view2;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x03a6  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x03ac  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x03c6 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:191:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x03e2  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0420  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0544  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x01d3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01d1  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r54, int r55) {
        /*
            Method dump skipped, instructions count: 1705
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.tab.ui.CustomRelativeLayout.onMeasure(int, int):void");
    }

    public CustomRelativeLayout(Context context, AttributeSet attributeSet, int i) {
        boolean z;
        super(context, attributeSet, i, 0);
        this.b = 8388659;
        this.c = new Rect();
        this.d = new Rect();
        this.i = new C1CS4();
        this.j = false;
        this.k = false;
        this.l = false;
        this.f10381m = false;
        this.n = false;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f04061f, R.attr.__res_0x7f0406aa}, i, 0);
        if (Build.VERSION.SDK_INT >= 29) {
            saveAttributeDataForStyleable(context, new int[]{R.attr.__res_0x7f04061f, R.attr.__res_0x7f0406aa}, attributeSet, typedArrayObtainStyledAttributes, i, 0);
        }
        this.e = typedArrayObtainStyledAttributes.getResourceId(1, -1);
        this.b = typedArrayObtainStyledAttributes.getInt(0, this.b);
        typedArrayObtainStyledAttributes.recycle();
        int i2 = context.getApplicationInfo().targetSdkVersion;
        if (i2 <= 17) {
            z = true;
        } else {
            z = false;
        }
        this.j = z;
        this.k = i2 >= 18;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i5);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getVisibility() != 8) {
                C1CS3 c1cs3 = (C1CS3) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.layout(c1cs3.LIZJ, c1cs3.LIZLLL, c1cs3.LJ, c1cs3.LJFF);
            }
        }
    }

    public final int LJIILJJIL(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z) {
        boolean z2;
        int i9;
        int i10;
        int i11 = 0;
        if (i8 < 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        int i12 = 1073741824;
        if (z2 && !this.j) {
            if (i != Integer.MIN_VALUE && i2 != Integer.MIN_VALUE) {
                i3 = Math.max(0, i2 - i);
            } else {
                if (i3 < 0) {
                    i3 = 0;
                }
                return View.MeasureSpec.makeMeasureSpec(i3, i11);
            }
            i11 = 1073741824;
            return View.MeasureSpec.makeMeasureSpec(i3, i11);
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
        int i13 = i10 - i9;
        if (i != Integer.MIN_VALUE && i2 != Integer.MIN_VALUE) {
            if (z2) {
                i12 = 0;
            }
            i3 = Math.max(0, i13);
        } else if (i3 >= 0) {
            if (i13 >= 0) {
                if (z) {
                    i3 = Math.max(i13, i3);
                } else {
                    i3 = Math.min(i13, i3);
                }
            }
        } else if (i3 == -1) {
            if (z2) {
                i12 = 0;
            }
            i3 = Math.max(0, i13);
        } else {
            if (i3 == -2 && i13 >= 0 && !z) {
                i3 = i13;
                i11 = Integer.MIN_VALUE;
            } else {
                i3 = 0;
            }
            return View.MeasureSpec.makeMeasureSpec(i3, i11);
        }
        i11 = i12;
        return View.MeasureSpec.makeMeasureSpec(i3, i11);
    }
}
