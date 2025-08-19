package com.ss.android.ugc.aweme.commercialize.feed.photo.slide;

import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class AdSlidesPhotoIndicator extends View {
    public int a;
    public final float b;
    public final float c;
    public final int d;
    public final Paint e;
    public final Paint f;
    public final Paint g;
    public int h;

    public final void setIndicatorNumber(int i) {
        this.a = i;
        invalidate();
    }

    public final void setPosition(int i) {
        int i2 = this.a;
        if (i >= i2) {
            this.h = 0;
        } else if (i < 0) {
            this.h = i2 - 1;
        } else {
            this.h = i;
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.f.pho.sli9.AdSlidesPhotoIndicator", "com_ss_android_ugc_aweme_commercialize_feed_photo_slide_AdSlidesPhotoIndicator_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        float paddingLeft = getPaddingLeft() + this.c;
        float paddingTop = getPaddingTop() + this.c;
        int i = this.a;
        if (i >= 0) {
            int i2 = 0;
            while (true) {
                canvas.drawCircle(paddingLeft, paddingTop, this.c, this.g);
                if (i2 == this.h) {
                    canvas.drawCircle(paddingLeft, paddingTop, this.b, this.e);
                } else {
                    canvas.drawCircle(paddingLeft, paddingTop, this.b, this.f);
                }
                paddingLeft += (this.c * 2) + this.d;
                if (i2 != i) {
                    i2++;
                } else {
                    return;
                }
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int i3 = this.a;
        if (i3 > 0) {
            paddingLeft += (int) ((this.c * 2 * i3) + (this.d * (i3 - 1)));
        }
        setMeasuredDimension(paddingLeft, (int) ((this.c * 2) + getPaddingTop() + getPaddingBottom()));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdSlidesPhotoIndicator(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint();
        this.e = paint;
        Paint paint2 = new Paint();
        this.f = paint2;
        Paint paint3 = new Paint();
        this.g = paint3;
        float f = context.getResources().getDisplayMetrics().density;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040166, R.attr.__res_0x7f040207, R.attr.__res_0x7f040511, R.attr.__res_0x7f04070c, R.attr.__res_0x7f040714, R.attr.selected_color, R.attr.__res_0x7f040ed4}, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.a = typedArrayObtainStyledAttributes.getInteger(3, 0);
        int color = typedArrayObtainStyledAttributes.getColor(0, 521541667);
        int color2 = typedArrayObtainStyledAttributes.getColor(5, -1073741825);
        int color3 = typedArrayObtainStyledAttributes.getColor(6, 872415231);
        this.c = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, (int) ((3.5f * f) + 0.5f));
        this.b = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, (int) ((3.0f * f) + 0.5f));
        this.d = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, (int) ((f * 6.0f) + 0.5f));
        typedArrayObtainStyledAttributes.recycle();
        paint.setColor(color2);
        paint.setStyle(Paint.Style.FILL);
        paint.setDither(true);
        paint.setAntiAlias(true);
        paint2.setColor(color3);
        paint2.setStyle(Paint.Style.FILL);
        paint2.setDither(true);
        paint2.setAntiAlias(true);
        paint3.setColor(color);
        paint3.setStyle(Paint.Style.FILL);
        paint3.setDither(true);
        paint3.setAntiAlias(true);
    }
}
