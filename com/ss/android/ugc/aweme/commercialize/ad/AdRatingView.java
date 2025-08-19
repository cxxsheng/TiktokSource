package com.ss.android.ugc.aweme.commercialize.ad;

import X.C0XNL;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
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
public final class AdRatingView extends View {
    public Drawable a;
    public Drawable b;
    public float c;
    public int d;
    public int e;

    public final int getRatingDivide() {
        return this.e;
    }

    public final Drawable getRatingImage() {
        return this.b;
    }

    public final float getRatingProgress() {
        return this.c;
    }

    public final int getRatingStarNumber() {
        return this.d;
    }

    public final Drawable getRatingUnImage() {
        return this.a;
    }

    public final int getWrapContentWidth() {
        int intrinsicWidth = this.a.getIntrinsicWidth();
        int i = this.d;
        return (intrinsicWidth * i) + ((i - 1) * this.e);
    }

    public final void setRatingDivide(int i) {
        this.e = i;
        invalidate();
    }

    public final void setRatingProgress(float f) {
        this.c = f;
        invalidate();
    }

    public final void setRatingStarNumber(int i) {
        this.d = i;
        invalidate();
    }

    public final void setRatingImage(Drawable value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.b = value;
        invalidate();
    }

    public final void setRatingUnImage(Drawable value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.a = value;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.ad.AdRatingView", "com_ss_android_ugc_aweme_commercialize_ad_AdRatingView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.draw(canvas);
        int intrinsicHeight = ((int) this.c) * this.a.getIntrinsicHeight();
        float intrinsicWidth = intrinsicHeight + (((int) r2) * this.e) + ((this.c - ((int) r2)) * this.a.getIntrinsicWidth());
        canvas.save();
        canvas.clipRect(0.0f, 0.0f, intrinsicWidth, this.b.getIntrinsicHeight());
        int i = this.d;
        for (int i2 = 0; i2 < i; i2++) {
            int intrinsicWidth2 = (this.b.getIntrinsicWidth() * i2) + (this.e * i2);
            Drawable drawable = this.b;
            drawable.setBounds(intrinsicWidth2, 0, drawable.getIntrinsicWidth() + intrinsicWidth2, this.b.getIntrinsicHeight());
            this.b.draw(canvas);
        }
        canvas.restore();
        canvas.save();
        canvas.clipRect(intrinsicWidth, 0.0f, getWidth(), this.a.getIntrinsicHeight());
        int i3 = this.d;
        for (int i4 = 0; i4 < i3; i4++) {
            int intrinsicWidth3 = (this.a.getIntrinsicWidth() * i4) + (this.e * i4);
            Drawable drawable2 = this.a;
            drawable2.setBounds(intrinsicWidth3, 0, drawable2.getIntrinsicWidth() + intrinsicWidth3, this.a.getIntrinsicHeight());
            this.a.draw(canvas);
        }
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size;
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i);
        int intrinsicHeight = 0;
        if (mode != Integer.MIN_VALUE) {
            if (mode != 0 && mode != 1073741824) {
                size = 0;
            } else {
                size = View.MeasureSpec.getSize(i);
            }
        } else {
            int intrinsicWidth = this.a.getIntrinsicWidth();
            int i3 = this.d;
            size = (intrinsicWidth * i3) + ((i3 - 1) * this.e);
        }
        int mode2 = View.MeasureSpec.getMode(i2);
        if (mode2 != Integer.MIN_VALUE) {
            if (mode2 == 0 || mode2 == 1073741824) {
                intrinsicHeight = View.MeasureSpec.getSize(i2);
            }
        } else {
            intrinsicHeight = this.a.getIntrinsicHeight();
        }
        setMeasuredDimension(size, intrinsicHeight);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdRatingView(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Drawable drawable = context.getResources().getDrawable(R.drawable.__res_0x7f085c88, null);
        Intrinsics.checkNotNull(drawable);
        this.a = drawable;
        Drawable drawable2 = context.getResources().getDrawable(R.drawable.__res_0x7f085c87, null);
        Intrinsics.checkNotNull(drawable2);
        this.b = drawable2;
        this.d = 5;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040aa5, R.attr.__res_0x7f040aa9, R.attr.__res_0x7f040aaa, R.attr.__res_0x7f040aab, R.attr.__res_0x7f040aac, R.attr.__res_0x7f040aae});
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            Drawable drawable3 = typedArrayObtainStyledAttributes.getDrawable(2);
            if (drawable3 != null) {
                setRatingImage(drawable3);
            }
            Drawable drawable4 = typedArrayObtainStyledAttributes.getDrawable(5);
            if (drawable4 != null) {
                setRatingUnImage(drawable4);
            }
            setRatingProgress(typedArrayObtainStyledAttributes.getFloat(3, this.c));
            setRatingStarNumber(typedArrayObtainStyledAttributes.getInt(4, this.d));
            setRatingDivide(typedArrayObtainStyledAttributes.getDimensionPixelSize(1, this.e));
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
