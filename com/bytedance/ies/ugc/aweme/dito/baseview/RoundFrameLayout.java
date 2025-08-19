package com.bytedance.ies.ugc.aweme.dito.baseview;

import X.C0XNL;
import X.C1910510zhu;
import X.C2220701Bp3;
import X.InterfaceC1910530zhw;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public class RoundFrameLayout extends FrameLayout implements InterfaceC1910530zhw {
    public final RoundHelper a;
    public final C2220701Bp3 b;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoundFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final RoundHelper getRoundHelper() {
        return this.a;
    }

    public final C2220701Bp3 getSizeHelper() {
        return this.b;
    }

    @Override // X.InterfaceC1910530zhw
    public final void LJIIJJI() {
        this.a.LJIIL = false;
    }

    @Override // X.InterfaceC1910530zhw
    public void setRadius(List<Float> list) {
        C1910510zhu.LIZ(this, list);
    }

    public void setRadius(int i) {
        this.a.LIZLLL(i);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        RoundHelper roundHelper = this.a;
        roundHelper.getClass();
        if (roundHelper.LJI || roundHelper.LJIIL) {
            canvas.saveLayer((RectF) roundHelper.LIZIZ.getValue(), null, 31);
        }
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
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.dit.baseview.RoundFrameLayout", "com_bytedance_ies_ugc_aweme_dito_baseview_RoundFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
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
        C2220701Bp3 c2220701Bp3 = this.b;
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
        c2220701Bp3.getClass();
        C2220701Bp3.LIZ(baseDitoModel, top, bottom, paddingTop, paddingBottom, i2, i3);
    }

    @Override // X.InterfaceC1910530zhw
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
        this.b = new C2220701Bp3();
        if (getBackground() == null) {
            setBackgroundColor(RoundHelper.LJIILIIL);
        }
        roundHelper.LJII = this;
    }

    public /* synthetic */ RoundFrameLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    @Override // X.InterfaceC1910530zhw
    public void setRadius(int i, int i2, int i3, int i4) {
        this.a.LJ(i, i2, i4, i3);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        BaseDitoModel baseDitoModel;
        int i5;
        int i6;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        super.onSizeChanged(i, i2, i3, i4);
        RoundHelper roundHelper = this.a;
        float f = i;
        float f2 = i2;
        ((RectF) roundHelper.LIZIZ.getValue()).set(0.0f, 0.0f, f, f2);
        float f3 = roundHelper.LJIIJJI / 2.0f;
        roundHelper.LJIIIZ.set(f3, f3, f - f3, f2 - f3);
        C2220701Bp3 c2220701Bp3 = this.b;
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
        c2220701Bp3.getClass();
        C2220701Bp3.LIZ(baseDitoModel, top, bottom, paddingTop, paddingBottom, i5, i6);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        BaseDitoModel baseDitoModel;
        int i5;
        int i6;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        super.onLayout(z, i, i2, i3, i4);
        C2220701Bp3 c2220701Bp3 = this.b;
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
        c2220701Bp3.getClass();
        C2220701Bp3.LIZ(baseDitoModel, i2, i4, paddingTop, paddingBottom, i5, i6);
    }
}
