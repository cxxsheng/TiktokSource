package com.ss.android.ugc.aweme.storytab.ui;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class StorySpinnerProgressDrawable extends Drawable {
    public int LIZIZ;
    public int LJ;
    public RectF LIZ = new RectF();
    public float LIZJ = TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 447));
    public int LJFF = -1;

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect bounds) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        super.onBoundsChange(bounds);
        this.LIZ = new RectF(bounds);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        ((Paint) this.LIZLLL.getValue()).setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        float f = this.LIZJ / 2;
        ((Paint) this.LIZLLL.getValue()).setColor(this.LJ);
        RectF rectF = this.LIZ;
        canvas.drawArc(rectF.left + f, rectF.top + f, rectF.right - f, rectF.bottom - f, -90.0f, 360.0f, false, (Paint) this.LIZLLL.getValue());
        ((Paint) this.LIZLLL.getValue()).setColor(this.LJFF);
        RectF rectF2 = this.LIZ;
        canvas.drawArc(rectF2.left + f, rectF2.top + f, rectF2.right - f, rectF2.bottom - f, -90.0f, (this.LIZIZ / 100.0f) * 360, false, (Paint) this.LIZLLL.getValue());
    }
}
