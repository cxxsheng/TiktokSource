package com.bytedance.android.livesdk.livecommerce.cutprice.component;

import X.C0XNL;
import X.InterfaceC10941049o;
import android.content.Context;
import android.graphics.LinearGradient;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatTextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class GradientAndItalicTextView extends AppCompatTextView {
    public boolean a;
    public int b;
    public int c;
    public InterfaceC10941049o d;
    public float e;

    public final InterfaceC10941049o getLinearGradientCreator() {
        return this.d;
    }

    public final float getTextSkewXValue() {
        return this.e;
    }

    public final void setLinearGradientCreator(InterfaceC10941049o interfaceC10941049o) {
        this.d = interfaceC10941049o;
        this.a = true;
        invalidate();
    }

    public final void setTextSkewXValue(float f) {
        if (this.e != f) {
            this.e = f;
            getPaint().setTextSkewX(this.e);
            invalidate();
        }
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.cutprice.com3.GradientAndItalicTextView", "com_bytedance_android_livesdk_livecommerce_cutprice_component_GradientAndItalicTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GradientAndItalicTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GradientAndItalicTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = true;
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        LinearGradient linearGradientLIZ;
        super.onLayout(z, i, i2, i3, i4);
        if (this.a || this.b != getWidth() || this.c != getHeight()) {
            TextPaint paint = getPaint();
            InterfaceC10941049o interfaceC10941049o = this.d;
            if (interfaceC10941049o != null) {
                linearGradientLIZ = interfaceC10941049o.LIZ(getWidth(), getHeight());
            } else {
                linearGradientLIZ = null;
            }
            paint.setShader(linearGradientLIZ);
            this.b = getWidth();
            this.c = getHeight();
            this.a = false;
        }
    }
}
