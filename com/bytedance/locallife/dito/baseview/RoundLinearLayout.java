package com.bytedance.locallife.dito.baseview;

import X.C0XNL;
import X.C1910520zhv;
import X.InterfaceC1910540zhx;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public class RoundLinearLayout extends LinearLayout implements InterfaceC1910540zhx {
    public final RoundHelper a;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoundLinearLayout(Context context, AttributeSet attributeSet) {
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
                CatcherTrace.reportThrowable(e, "c.b.lo.dit.baseview.RoundLinearLayout", "com_bytedance_locallife_dito_baseview_RoundLinearLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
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
    public RoundLinearLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        RoundHelper roundHelper = new RoundHelper();
        this.a = roundHelper;
        roundHelper.LIZLLL(this);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040837, R.attr.rounded_radius}, i, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "context.theme.obtainStyl…dedView, defStyleAttr, 0)");
        if (typedArrayObtainStyledAttributes.hasValue(1)) {
            roundHelper.LJI(typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public /* synthetic */ RoundLinearLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.a.LJ(i, i2);
    }

    @Override // X.InterfaceC1910540zhx
    public final void setRadius(int i, int i2, int i3, int i4) {
        this.a.LJII(i, i2, i3, i4);
    }
}
