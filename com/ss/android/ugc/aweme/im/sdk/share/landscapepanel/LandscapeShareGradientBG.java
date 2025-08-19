package com.ss.android.ugc.aweme.im.sdk.share.landscapepanel;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class LandscapeShareGradientBG extends FrameLayout {
    public final Paint a;
    public float b;
    public float c;
    public float d;
    public float e;
    public float f;
    public final Float[] g;
    public GradientDrawable.Orientation h;

    public final GradientDrawable.Orientation getOrientation() {
        return this.h;
    }

    public final Float[] getPositions() {
        return this.g;
    }

    public final float getRadius() {
        return this.b;
    }

    public final float getX1() {
        return this.c;
    }

    public final float getY1() {
        return this.d;
    }

    public final void setRadius(float f) {
        this.b = f;
    }

    public final void setX1(float f) {
        this.c = f;
    }

    public final void setY1(float f) {
        this.d = f;
    }

    public final void setOrientation(GradientDrawable.Orientation orientation) {
        Intrinsics.checkNotNullParameter(orientation, "<set-?>");
        this.h = orientation;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        canvas.drawPaint(this.a);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.sha.lan46.LandscapeShareGradientBG", "com_ss_android_ugc_aweme_im_sdk_share_landscapepanel_LandscapeShareGradientBG_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LandscapeShareGradientBG(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint(1);
        this.a = paint;
        this.g = new Float[]{Float.valueOf(0.0f), Float.valueOf(0.16f), Float.valueOf(0.29f), Float.valueOf(0.42f), Float.valueOf(0.73f), Float.valueOf(1.0f)};
        this.h = GradientDrawable.Orientation.LEFT_RIGHT;
        paint.setAntiAlias(true);
        paint.setDither(true);
        paint.setStyle(Paint.Style.FILL);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        float size = View.MeasureSpec.getSize(i);
        float size2 = View.MeasureSpec.getSize(i2);
        if (this.e == size && this.f == size2) {
            return;
        }
        this.e = size;
        this.f = size2;
        GradientDrawable.Orientation orientation = this.h;
        if (orientation == GradientDrawable.Orientation.TOP_BOTTOM) {
            this.d = size2;
        }
        if (orientation == GradientDrawable.Orientation.LEFT_RIGHT) {
            this.c = size;
        }
        if (size <= 0.0f || size2 <= 0.0f) {
            return;
        }
        this.a.setShader(new LinearGradient(0.0f, 0.0f, this.c, this.d, ArraysKt___ArraysKt.toIntArray(new Integer[]{Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00000000")), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80000000")), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#BF000000")), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#D9000000")), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#F2000000")), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#F2000000"))}), ArraysKt___ArraysKt.toFloatArray(new Float[]{Float.valueOf(0.0f), Float.valueOf(0.174f), Float.valueOf(0.299f), Float.valueOf(0.481f), Float.valueOf(0.761f), Float.valueOf(1.0f)}), Shader.TileMode.CLAMP));
    }
}
