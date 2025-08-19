package com.ss.android.ugc.aweme.minilunaplayer.views.base;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class FadingEdgeFrameLayout extends FrameLayout {
    public final Lazy a;
    public float b;
    public float c;
    public float d;
    public float e;
    public float f;
    public int g;
    public float h;
    public float i;
    public final int[] j;
    public final float[] k;
    public boolean l;

    public final boolean getEnableFadingEdge() {
        return this.l;
    }

    public final float getMBottomDrawSize() {
        return this.d;
    }

    public final int getMDrawPosition() {
        return this.g;
    }

    public final float getMDrawSize() {
        return this.b;
    }

    public final int[] getMGradientColors() {
        return this.j;
    }

    public final float[] getMGradientPosition() {
        return this.k;
    }

    public final float getMHeight() {
        return this.i;
    }

    public final float getMLeftDrawSize() {
        return this.e;
    }

    public final float getMRightDrawSize() {
        return this.f;
    }

    public final float getMTopDrawSize() {
        return this.c;
    }

    public final float getMWidth() {
        return this.h;
    }

    public final Paint getMPaint() {
        return (Paint) this.a.getValue();
    }

    public final void setMBottomDrawSize(float f) {
        this.d = f;
    }

    public final void setMDrawPosition(int i) {
        this.g = i;
    }

    public final void setMDrawSize(float f) {
        this.b = f;
    }

    public final void setMHeight(float f) {
        this.i = f;
    }

    public final void setMLeftDrawSize(float f) {
        this.e = f;
    }

    public final void setMRightDrawSize(float f) {
        this.f = f;
    }

    public final void setMTopDrawSize(float f) {
        this.c = f;
    }

    public final void setMWidth(float f) {
        this.h = f;
    }

    public final void setBottomEdgeWidth(float f) {
        this.d = f;
        invalidate();
    }

    public final void setDrawPosition(int i) {
        this.g = i;
        invalidate();
    }

    public final void setEdgeWidth(float f) {
        this.b = f;
        invalidate();
    }

    public final void setEnableFadingEdge(boolean z) {
        this.l = z;
        invalidate();
    }

    public final void setLeftEdgeWidth(float f) {
        this.e = f;
        invalidate();
    }

    public final void setRightEdgeWith(float f) {
        this.f = f;
        invalidate();
    }

    public final void setTopEdgeWidth(float f) {
        this.c = f;
        invalidate();
    }

    public final float LIZ(float f) {
        if (f == 0.0f) {
            return this.b;
        }
        return f;
    }

    public final void LIZIZ(float f) {
        getMPaint().setShader(new LinearGradient(0.0f, 0.0f, 0.0f, f, this.j, this.k, Shader.TileMode.CLAMP));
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min7.vie3.ba.FadingEdgeFrameLayout", "com_ss_android_ugc_aweme_minilunaplayer_views_base_FadingEdgeFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FadingEdgeFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(699));
        this.g = -1;
        this.j = new int[]{-1, 0};
        this.k = new float[]{0.0f, 1.0f};
        this.l = true;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (!this.l) {
            return super.drawChild(canvas, view, j);
        }
        if (this.e == 0.0f && this.c == 0.0f && this.f == 0.0f && this.d == 0.0f) {
            return super.drawChild(canvas, view, j);
        }
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null, 31);
        boolean zDrawChild = super.drawChild(canvas, view, j);
        int i = this.g;
        if (i != -1) {
            if (i == 0 || (i & 1) != 0) {
                float f = this.c;
                if (f > 0.0f) {
                    LIZIZ(LIZ(f));
                    canvas.drawRect(0.0f, 0.0f, this.h, LIZ(this.c), getMPaint());
                }
            }
            int i2 = this.g;
            if ((i2 == 0 || (i2 & 2) != 0) && this.d > 0.0f) {
                int iSave = canvas.save();
                float f2 = 2;
                canvas.rotate(180.0f, this.h / f2, this.i / f2);
                LIZIZ(LIZ(this.d));
                canvas.drawRect(0.0f, 0.0f, this.h, LIZ(this.d), getMPaint());
                canvas.restoreToCount(iSave);
            }
            float f3 = 2;
            float f4 = (this.i - this.h) / f3;
            int i3 = this.g;
            if ((i3 == 0 || (i3 & 4) != 0) && this.e > 0.0f) {
                int iSave2 = canvas.save();
                canvas.rotate(270.0f, this.h / f3, this.i / f3);
                canvas.translate(0.0f, f4);
                LIZIZ(LIZ(this.e));
                canvas.drawRect(0 - f4, 0.0f, this.h + f4, LIZ(this.e), getMPaint());
                canvas.restoreToCount(iSave2);
            }
            int i4 = this.g;
            if ((i4 == 0 || (i4 & 8) != 0) && this.f > 0.0f) {
                int iSave3 = canvas.save();
                canvas.rotate(90.0f, this.h / f3, this.i / f3);
                canvas.translate(0.0f, f4);
                LIZIZ(LIZ(this.f));
                canvas.drawRect(0 - f4, 0.0f, this.h + f4, LIZ(this.f), getMPaint());
                canvas.restoreToCount(iSave3);
            }
        }
        canvas.restoreToCount(iSaveLayer);
        return zDrawChild;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.h = getWidth();
        this.i = getHeight();
    }
}
