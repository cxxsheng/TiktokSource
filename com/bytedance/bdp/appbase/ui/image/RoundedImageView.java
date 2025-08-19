package com.bytedance.bdp.appbase.ui.image;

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

/* loaded from: classes14.dex */
public class RoundedImageView extends AppCompatImageView {
    public int a;
    public int b;
    public int c;
    public boolean d;
    public boolean e;
    public int f;
    public int g;
    public RectF h;
    public RectF i;
    public final Path j;
    public final Paint k;
    public float[] l;

    /* renamed from: m, reason: collision with root package name */
    public float[] f7434m;

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    public final void init() {
        this.h = new RectF();
        this.i = new RectF();
        this.l = new float[8];
        this.f7434m = new float[8];
    }

    public void setBorderColor(int i) {
        this.f = i;
    }

    public void setBorderWidth(float f) {
        this.g = (int) f;
    }

    public void setIsInnerStrokes(boolean z) {
        this.e = z;
    }

    public void setIsOval(boolean z) {
        this.d = z;
    }

    public void setCornerRadius(int i) {
        this.a = i;
        int i2 = 0;
        while (true) {
            float[] fArr = this.l;
            if (i2 < fArr.length) {
                float f = this.a;
                fArr[i2] = f;
                this.f7434m[i2] = f - (this.g / 2.0f);
                i2++;
            } else {
                return;
            }
        }
    }

    public RoundedImageView(Context context) {
        super(context);
        this.f = -1;
        this.j = new Path();
        this.k = new Paint();
        init();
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
                CatcherTrace.reportThrowable(e, "c.b.bd.app.ui.ima.RoundedImageView", "com_bytedance_bdp_appbase_ui_image_RoundedImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.saveLayer(this.h, null, 31);
        if (!this.e) {
            int i = this.b;
            int i2 = this.g;
            int i3 = this.c;
            canvas.scale(((i - (i2 * 2)) * 1.0f) / i, ((i3 - (i2 * 2)) * 1.0f) / i3, i / 2.0f, i3 / 2.0f);
        }
        if (this.d) {
            this.j.addCircle(this.b * 0.5f, this.c * 0.5f, Math.min(r1, r0) * 0.5f, Path.Direction.CCW);
        } else {
            this.j.addRoundRect(this.h, this.f7434m, Path.Direction.CCW);
        }
        canvas.clipPath(this.j);
        super.onDraw(canvas);
        canvas.restore();
        int i4 = this.g;
        if (i4 > 0) {
            int i5 = this.f;
            RectF rectF = this.i;
            float[] fArr = this.l;
            this.j.reset();
            this.k.reset();
            this.k.setAntiAlias(true);
            this.k.setStyle(Paint.Style.FILL);
            this.k.setStrokeWidth(i4);
            this.k.setColor(i5);
            this.k.setStyle(Paint.Style.STROKE);
            if (this.d) {
                this.j.addCircle(this.b * 0.5f, this.c * 0.5f, (Math.min(r1, r0) - this.g) * 0.5f, Path.Direction.CCW);
            } else {
                this.j.addRoundRect(rectF, fArr, Path.Direction.CCW);
            }
            canvas.drawPath(this.j, this.k);
        }
    }

    public RoundedImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f = -1;
        this.j = new Path();
        this.k = new Paint();
        init();
    }

    public RoundedImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f = -1;
        this.j = new Path();
        this.k = new Paint();
        init();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.b = i;
        this.c = i2;
        float f = i;
        float f2 = i2;
        this.h.set(0.0f, 0.0f, f, f2);
        float f3 = this.g / 2.0f;
        this.i.set(f3, f3, f - f3, f2 - f3);
        int i5 = 0;
        while (true) {
            float[] fArr = this.l;
            if (i5 < fArr.length) {
                float f4 = this.a;
                fArr[i5] = f4;
                this.f7434m[i5] = f4 - (this.g / 2.0f);
                i5++;
            } else {
                return;
            }
        }
    }
}
