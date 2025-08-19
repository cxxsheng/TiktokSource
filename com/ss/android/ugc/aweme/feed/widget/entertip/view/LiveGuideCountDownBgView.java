package com.ss.android.ugc.aweme.feed.widget.entertip.view;

import X.C0ODN;
import X.C0XNL;
import X.C915890Zpg;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class LiveGuideCountDownBgView extends View {
    public static final /* synthetic */ int i = 0;
    public final float a;
    public final int b;
    public final int c;
    public float d;
    public int e;
    public int f;
    public C0ODN g;
    public C0ODN h;

    public final int getStrokeColor() {
        return this.e;
    }

    public final float getStrokeWidth() {
        return this.d;
    }

    public final void LIZ() {
        this.d = this.a;
        this.e = this.b;
        this.f = this.c;
        LIZJ(getWidth(), getHeight());
        getLayoutParams().width = C915890Zpg.LIZIZ(175);
        invalidate();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.ent84.v.LiveGuideCountDownBgView", "com_ss_android_ugc_aweme_feed_widget_entertip_view_LiveGuideCountDownBgView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        C0ODN c0odn = this.g;
        C0ODN c0odn2 = null;
        if (c0odn == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentPaintInfo");
            c0odn = null;
        }
        RectF rectF = c0odn.LIZIZ;
        C0ODN c0odn3 = this.g;
        if (c0odn3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentPaintInfo");
            c0odn3 = null;
        }
        float f = c0odn3.LIZJ;
        C0ODN c0odn4 = this.g;
        if (c0odn4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentPaintInfo");
            c0odn4 = null;
        }
        float f2 = c0odn4.LIZJ;
        C0ODN c0odn5 = this.g;
        if (c0odn5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentPaintInfo");
            c0odn5 = null;
        }
        canvas.drawRoundRect(rectF, f, f2, c0odn5.LIZ);
        C0ODN c0odn6 = this.h;
        if (c0odn6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("strokePaintInfo");
            c0odn6 = null;
        }
        RectF rectF2 = c0odn6.LIZIZ;
        C0ODN c0odn7 = this.h;
        if (c0odn7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("strokePaintInfo");
            c0odn7 = null;
        }
        float f3 = c0odn7.LIZJ;
        C0ODN c0odn8 = this.h;
        if (c0odn8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("strokePaintInfo");
            c0odn8 = null;
        }
        float f4 = c0odn8.LIZJ;
        C0ODN c0odn9 = this.h;
        if (c0odn9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("strokePaintInfo");
        } else {
            c0odn2 = c0odn9;
        }
        canvas.drawRoundRect(rectF2, f3, f4, c0odn2.LIZ);
    }

    public final void LIZJ(float f, float f2) {
        C0ODN c0odn = this.g;
        C0ODN c0odn2 = null;
        if (c0odn == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentPaintInfo");
            c0odn = null;
        }
        c0odn.LIZ.setColor(this.f);
        RectF rectF = c0odn.LIZIZ;
        float f3 = this.d;
        rectF.set(f3, f3, f - f3, f2 - f3);
        c0odn.LIZJ = (f2 / 2.0f) - this.d;
        C0ODN c0odn3 = this.h;
        if (c0odn3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("strokePaintInfo");
        } else {
            c0odn2 = c0odn3;
        }
        c0odn2.LIZ.setColor(this.e);
        c0odn2.LIZ.setStrokeWidth(this.d);
        RectF rectF2 = c0odn2.LIZIZ;
        float f4 = this.d;
        float f5 = 2;
        rectF2.set(f4 / f5, f4 / f5, f - (f4 / f5), f2 - (f4 / f5));
        c0odn2.LIZJ = (f2 - this.d) / 2.0f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveGuideCountDownBgView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040879, R.attr.__res_0x7f04087c, R.attr.__res_0x7f040886, R.attr.__res_0x7f040887});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        float dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, 0);
        this.a = dimensionPixelSize;
        int color = typedArrayObtainStyledAttributes.getColor(2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00000000"));
        this.b = color;
        int color2 = typedArrayObtainStyledAttributes.getColor(0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00000000"));
        this.c = color2;
        typedArrayObtainStyledAttributes.recycle();
        this.d = dimensionPixelSize;
        this.e = color;
        this.f = color2;
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(this.f);
        paint.setStyle(Paint.Style.FILL);
        float f = this.d;
        float f2 = 0.0f - f;
        this.g = new C0ODN(paint, new RectF(f, f, f2, f2), 0.0f - this.d);
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setColor(this.e);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(this.d);
        float f3 = this.d / 2;
        float f4 = 0.0f - f3;
        this.h = new C0ODN(paint2, new RectF(f3, f3, f4, f4), (0.0f - this.d) / 2.0f);
    }

    public final void LIZIZ(Float f, Integer num, Integer num2) {
        boolean z;
        if (num != null && num.intValue() != this.e) {
            this.e = num.intValue();
            z = true;
        } else {
            z = false;
        }
        if (f != null && f.floatValue() != this.d) {
            this.d = f.floatValue();
            z = true;
        }
        if (num2 != null && num2.intValue() != this.f) {
            this.f = num2.intValue();
        } else if (!z || this == null) {
            return;
        }
        LIZJ(getWidth(), getHeight());
        invalidate();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        LIZJ(i2, i3);
    }
}
