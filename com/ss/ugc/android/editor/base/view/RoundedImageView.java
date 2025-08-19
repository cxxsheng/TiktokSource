package com.ss.ugc.android.editor.base.view;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatImageView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class RoundedImageView extends AppCompatImageView {
    public int a;
    public int b;
    public int c;
    public boolean d;
    public int e;
    public int f;
    public final RectF g;
    public final RectF h;
    public final Path i;
    public final Paint j;
    public final float[] k;
    public final float[] l;

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    public final void calculateRadius() {
        float[] fArr = this.k;
        Intrinsics.checkNotNull(fArr);
        int length = fArr.length;
        for (int i = 0; i < length; i++) {
            float[] fArr2 = this.k;
            Intrinsics.checkNotNull(fArr2);
            fArr2[i] = this.a;
            float[] fArr3 = this.l;
            Intrinsics.checkNotNull(fArr3);
            fArr3[i] = this.a - (this.f / 2.0f);
        }
    }

    public final void setBorderColor(int i) {
        this.e = i;
    }

    public final void setBorderWidth(float f) {
        this.f = (int) f;
    }

    public final void setIsOval(boolean z) {
        this.d = z;
    }

    public final void setCornerRadius(int i) {
        this.a = i;
        calculateRadius();
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.u.a.ed.ba.v.RoundedImageView", "com_ss_ugc_android_editor_base_view_RoundedImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        float[] fArr;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        canvas.saveLayer(this.g, null, 31);
        int i = this.b;
        int i2 = this.f;
        int i3 = this.c;
        canvas.scale(((i - (i2 * 2)) * 1.0f) / i, ((i3 - (i2 * 2)) * 1.0f) / i3, i / 2.0f, i3 / 2.0f);
        if (this.d) {
            this.i.addCircle(this.b * 0.5f, this.c * 0.5f, Math.min(r1, r0) * 0.5f, Path.Direction.CCW);
        } else {
            RectF rectF = this.g;
            if (rectF != null && (fArr = this.l) != null) {
                this.i.addRoundRect(rectF, fArr, Path.Direction.CCW);
            }
        }
        canvas.clipPath(this.i);
        super.onDraw(canvas);
        canvas.restore();
        int i4 = this.f;
        if (i4 > 0) {
            int i5 = this.e;
            RectF rectF2 = this.h;
            Intrinsics.checkNotNull(rectF2);
            float[] fArr2 = this.k;
            Intrinsics.checkNotNull(fArr2);
            this.i.reset();
            this.j.reset();
            this.j.setAntiAlias(true);
            this.j.setStyle(Paint.Style.FILL);
            this.j.setStrokeWidth(i4);
            this.j.setColor(i5);
            this.j.setStyle(Paint.Style.STROKE);
            if (this.d) {
                this.i.addCircle(this.b * 0.5f, this.c * 0.5f, (Math.min(r1, r0) - this.f) * 0.5f, Path.Direction.CCW);
            } else {
                this.i.addRoundRect(rectF2, fArr2, Path.Direction.CCW);
            }
            canvas.drawPath(this.i, this.j);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoundedImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoundedImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = -1;
        this.i = new Path();
        this.j = new Paint();
        this.g = new RectF();
        this.h = new RectF();
        this.k = new float[8];
        this.l = new float[8];
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.b = i;
        this.c = i2;
        RectF rectF = this.g;
        Intrinsics.checkNotNull(rectF);
        float f = i;
        float f2 = i2;
        rectF.set(0.0f, 0.0f, f, f2);
        RectF rectF2 = this.h;
        Intrinsics.checkNotNull(rectF2);
        int i5 = this.f;
        rectF2.set(i5 / 2.0f, i5 / 2.0f, f - (i5 / 2.0f), f2 - (i5 / 2.0f));
        calculateRadius();
    }
}
