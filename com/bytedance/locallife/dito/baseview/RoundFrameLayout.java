package com.bytedance.locallife.dito.baseview;

import X.C0XNL;
import X.C1910520zhv;
import X.C2220711Bp4;
import X.InterfaceC1910540zhx;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.dito.model.BaseDitoModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public class RoundFrameLayout extends FrameLayout implements InterfaceC1910540zhx {
    public final RoundHelper a;
    public final C2220711Bp4 b;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoundFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC1910540zhx
    public final void LJIIJJI() {
        this.a.LJIIL = false;
    }

    @Override // X.InterfaceC1910540zhx
    public void setRadius(List<Float> list) {
        C1910520zhv.LIZ(this, list);
    }

    public void setRadius(int i) {
        this.a.LJI(i);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        this.a.LJFF(canvas);
        super.draw(canvas);
        this.a.LIZ(canvas);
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
                CatcherTrace.reportThrowable(e, "c.b.lo.dit.baseview.RoundFrameLayout", "com_bytedance_locallife_dito_baseview_RoundFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void offsetTopAndBottom(int i) {
        BaseDitoModel baseDitoModel;
        int i2;
        int i3;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        super.offsetTopAndBottom(i);
        C2220711Bp4 c2220711Bp4 = this.b;
        Object tag = getTag();
        if (tag instanceof BaseDitoModel) {
            baseDitoModel = (BaseDitoModel) tag;
        } else {
            baseDitoModel = null;
        }
        int top = getTop();
        int bottom = getBottom();
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            i2 = marginLayoutParams2.topMargin;
        } else {
            i2 = 0;
        }
        ViewGroup.LayoutParams layoutParams2 = getLayoutParams();
        if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
            i3 = marginLayoutParams.bottomMargin;
        } else {
            i3 = 0;
        }
        c2220711Bp4.getClass();
        C2220711Bp4.LIZ(baseDitoModel, top, bottom, paddingTop, paddingBottom, i2, i3);
    }

    @Override // X.InterfaceC1910540zhx
    public final void LJIJJ(Integer num, Float f) {
        if (num != null && f != null) {
            RoundHelper roundHelper = this.a;
            int iIntValue = num.intValue();
            float fFloatValue = f.floatValue();
            roundHelper.LJIIIIZZ.setColor(iIntValue);
            roundHelper.LJIIIIZZ.setStrokeWidth(fFloatValue);
            roundHelper.LJIIJJI = fFloatValue;
            roundHelper.LJIIL = true;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoundFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        RoundHelper roundHelper = new RoundHelper();
        this.a = roundHelper;
        this.b = new C2220711Bp4();
        roundHelper.LIZLLL(this);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040837, R.attr.rounded_radius}, i, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "context.theme.obtainStyl…dedView, defStyleAttr, 0)");
        if (typedArrayObtainStyledAttributes.hasValue(1)) {
            roundHelper.LJI(typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public /* synthetic */ RoundFrameLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    @Override // X.InterfaceC1910540zhx
    public final void setRadius(int i, int i2, int i3, int i4) {
        this.a.LJII(i, i2, i4, i3);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        BaseDitoModel baseDitoModel;
        int i5;
        int i6;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        super.onSizeChanged(i, i2, i3, i4);
        this.a.LJ(i, i2);
        C2220711Bp4 c2220711Bp4 = this.b;
        Object tag = getTag();
        if (tag instanceof BaseDitoModel) {
            baseDitoModel = (BaseDitoModel) tag;
        } else {
            baseDitoModel = null;
        }
        int top = getTop();
        int bottom = getBottom();
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            i5 = marginLayoutParams2.topMargin;
        } else {
            i5 = 0;
        }
        ViewGroup.LayoutParams layoutParams2 = getLayoutParams();
        if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
            i6 = marginLayoutParams.bottomMargin;
        } else {
            i6 = 0;
        }
        c2220711Bp4.getClass();
        C2220711Bp4.LIZ(baseDitoModel, top, bottom, paddingTop, paddingBottom, i5, i6);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        BaseDitoModel baseDitoModel;
        int i5;
        int i6;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        super.onLayout(z, i, i2, i3, i4);
        C2220711Bp4 c2220711Bp4 = this.b;
        Object tag = getTag();
        if (tag instanceof BaseDitoModel) {
            baseDitoModel = (BaseDitoModel) tag;
        } else {
            baseDitoModel = null;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            i5 = marginLayoutParams2.topMargin;
        } else {
            i5 = 0;
        }
        ViewGroup.LayoutParams layoutParams2 = getLayoutParams();
        if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
            i6 = marginLayoutParams.bottomMargin;
        } else {
            i6 = 0;
        }
        c2220711Bp4.getClass();
        C2220711Bp4.LIZ(baseDitoModel, i2, i4, paddingTop, paddingBottom, i5, i6);
    }
}
