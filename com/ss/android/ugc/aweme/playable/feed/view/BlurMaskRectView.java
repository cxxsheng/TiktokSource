package com.ss.android.ugc.aweme.playable.feed.view;

import X.C085A;
import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Paint;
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

/* loaded from: classes45.dex */
public final class BlurMaskRectView extends View {
    public int a;
    public int b;
    public String c;
    public float d;
    public float e;
    public Paint f;

    public final float getBlurRadius() {
        return this.e;
    }

    public final String getColor() {
        return this.c;
    }

    public final int getMHeight() {
        return this.b;
    }

    public final int getMWidth() {
        return this.a;
    }

    public final Paint getPaint() {
        return this.f;
    }

    public final float getRadius() {
        return this.d;
    }

    public final void setBlurRadius(float f) {
        this.e = f;
    }

    public final void setMHeight(int i) {
        this.b = i;
    }

    public final void setMWidth(int i) {
        this.a = i;
    }

    public final void setPaint(Paint paint) {
        this.f = paint;
    }

    public final void setRadius(float f) {
        this.d = f;
    }

    public final void setColor(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.c = str;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        Paint paint = this.f;
        if (paint != null) {
            float f = this.e;
            float f2 = this.d;
            canvas.drawRoundRect(f, f, this.a - f, this.b - f, f2, f2, paint);
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla5.f.v.BlurMaskRectView", "com_ss_android_ugc_aweme_playable_feed_view_BlurMaskRectView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        this.b = getMeasuredHeight();
        this.a = getMeasuredWidth();
        super.onMeasure(i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BlurMaskRectView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = "";
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0402a0, R.attr.__res_0x7f0402a1, R.attr.__res_0x7f040449});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        String string = typedArrayObtainStyledAttributes.getString(0);
        this.c = string != null ? string : "";
        this.d = typedArrayObtainStyledAttributes.getDimension(2, 0.0f);
        this.e = typedArrayObtainStyledAttributes.getDimension(1, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        Paint paint = new Paint(1);
        this.f = paint;
        paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(this.c));
        setLayerType(1, this.f);
        Paint paint2 = this.f;
        if (paint2 != null) {
            paint2.setMaskFilter(new BlurMaskFilter(this.e - C085A.LIZIZ(1), BlurMaskFilter.Blur.SOLID));
        }
    }
}
