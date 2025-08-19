package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.widget;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.experiment.ClickDescLayerMaskRelatedCommendExp;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class LayerMaskLinearLayout extends LinearLayout {
    public int a;
    public int b;
    public int c;
    public int d;
    public View e;
    public ViewGroup f;
    public ViewGroup g;
    public int h;
    public boolean i;

    public final boolean getShowShadow() {
        return this.i;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.con6.des6.w.LayerMaskLinearLayout", "com_ss_android_ugc_aweme_feed_plato_business_contentconsumption_desclayermaskv2_widget_LayerMaskLinearLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LayerMaskLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        View view;
        int measuredHeight;
        boolean z;
        int i3;
        int i4;
        LinearLayout.LayoutParams layoutParams;
        FrameLayout.LayoutParams layoutParams2;
        float fFloatValue;
        super.onMeasure(i, i2);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = this.e;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0);
            if (!(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof View)) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = null;
            }
        }
        this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        ViewGroup viewGroup = this.f;
        if (viewGroup == null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 1);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 instanceof ViewGroup) {
                viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2;
            } else {
                viewGroup = null;
            }
        }
        this.f = viewGroup;
        ViewGroup viewGroup2 = this.g;
        if (viewGroup2 == null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 2);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3 instanceof ViewGroup) {
                viewGroup2 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3;
            } else {
                viewGroup2 = null;
            }
        }
        this.g = viewGroup2;
        Object parent = getParent();
        if ((parent instanceof ViewGroup) && (view = (View) parent) != null && (measuredHeight = view.getMeasuredHeight()) != 0) {
            this.h = measuredHeight;
            ViewGroup viewGroup3 = this.f;
            if (viewGroup3 != null) {
                this.a = viewGroup3.getMeasuredHeight();
            }
            ViewGroup viewGroup4 = this.g;
            if (viewGroup4 != null) {
                if (viewGroup4.getVisibility() == 0) {
                    viewGroup4.measure(i, View.MeasureSpec.makeMeasureSpec(this.h, Integer.MIN_VALUE));
                    this.b = viewGroup4.getMeasuredHeight();
                } else {
                    viewGroup4.measure(i, View.MeasureSpec.makeMeasureSpec(0, 1073741824));
                    this.b = 0;
                }
            }
            int i5 = this.a;
            if (1 <= i5 && i5 < ((int) (this.h * 0.33d))) {
                Float fLJIIZILJ = ClickDescLayerMaskRelatedCommendExp.LIZJ().LJIIZILJ();
                if (fLJIIZILJ != null) {
                    fFloatValue = fLJIIZILJ.floatValue();
                } else {
                    fFloatValue = 0.08f;
                }
                this.c = ((int) (this.h * (1 - fFloatValue))) - this.a;
                this.i = false;
            } else {
                double d = this.h;
                int i6 = (int) (0.33d * d);
                int i7 = (int) (0.38d * d);
                if (i5 < i7 && i6 <= i5) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    this.c = (int) (d * 0.59d);
                    this.i = false;
                } else if (i7 <= i5 && i5 < Integer.MAX_VALUE) {
                    this.i = true;
                    this.c = (int) (0.59d * d);
                    int i8 = ((int) (d * 0.05d)) - this.b;
                    if (i8 > 0) {
                        this.d = i8;
                    }
                } else {
                    this.i = false;
                }
            }
            View view2 = this.e;
            if (view2 != null && this.c != view2.getMeasuredHeight()) {
                view2.measure(i, View.MeasureSpec.makeMeasureSpec(this.c, 1073741824));
            }
            ViewGroup.LayoutParams layoutParams3 = getLayoutParams();
            if ((layoutParams3 instanceof FrameLayout.LayoutParams) && (layoutParams2 = (FrameLayout.LayoutParams) layoutParams3) != null) {
                int i9 = layoutParams2.bottomMargin;
                int i10 = this.d;
                if (i9 != i10) {
                    layoutParams2.bottomMargin = i10;
                }
            }
            int childCount = getChildCount();
            int i11 = 0;
            for (int i12 = 0; i12 < childCount; i12++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i12);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt4.getMeasuredHeight();
                boolean z2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt4.getLayoutParams() instanceof LinearLayout.LayoutParams;
                int measuredHeight2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt4.getMeasuredHeight();
                ViewGroup.LayoutParams layoutParams4 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt4.getLayoutParams();
                if ((layoutParams4 instanceof LinearLayout.LayoutParams) && (layoutParams = (LinearLayout.LayoutParams) layoutParams4) != null) {
                    i3 = layoutParams.topMargin;
                    i4 = layoutParams.bottomMargin;
                } else {
                    i3 = 0;
                    i4 = 0;
                }
                i11 += measuredHeight2 + i3 + i4;
            }
            if (i11 != getMeasuredHeight()) {
                setMeasuredDimension(getMeasuredWidth(), Math.max(i11, this.h));
            }
        }
    }
}
