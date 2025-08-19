package com.bytedance.dux.drawable;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CircleProgressDrawable extends Drawable {
    public RectF LIZ;
    public int LIZIZ;
    public final float LIZJ;
    public final Paint LIZLLL;
    public final Paint LJ;

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }

    public final int getProgress() {
        return this.LIZIZ;
    }

    public final void setProgress(int i) {
        this.LIZIZ = i;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect bounds) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        super.onBoundsChange(bounds);
        this.LIZ = new RectF(bounds);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.LIZLLL.setAlpha(i);
        this.LJ.setAlpha(i);
    }

    public CircleProgressDrawable(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = new RectF();
        float fApplyDimension = TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        this.LIZJ = fApplyDimension;
        Paint paint = new Paint(1);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(fApplyDimension);
        paint.setColor(-1);
        paint.setStyle(Paint.Style.STROKE);
        this.LIZLLL = paint;
        Paint paint2 = new Paint(1);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeWidth(fApplyDimension);
        paint2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f06008e));
        paint2.setStyle(Paint.Style.STROKE);
        this.LJ = paint2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        float f = this.LIZJ / 2;
        RectF rectF = this.LIZ;
        canvas.drawOval(rectF.left + f, rectF.top + f, rectF.right - f, rectF.bottom - f, this.LJ);
        RectF rectF2 = this.LIZ;
        canvas.drawArc(rectF2.left + f, rectF2.top + f, rectF2.right - f, rectF2.bottom - f, -90.0f, (getProgress() / 100.0f) * 360, false, this.LIZLLL);
    }
}
