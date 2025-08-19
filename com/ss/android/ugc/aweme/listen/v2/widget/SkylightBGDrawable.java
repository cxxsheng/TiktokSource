package com.ss.android.ugc.aweme.listen.v2.widget;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class SkylightBGDrawable extends ClipDrawable {
    public final Drawable a;
    public final int b;
    public float c;
    public final float d;
    public final RectF e;
    public final Lazy f;

    @Override // android.graphics.drawable.ClipDrawable, android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        int iSaveLayer = canvas.saveLayer(new RectF(canvas.getClipBounds()), (Paint) this.f.getValue(), 31);
        this.a.setAlpha((int) (this.c * 41));
        super.draw(canvas);
        float f = canvas.getClipBounds().bottom;
        float f2 = this.d * this.c;
        this.e.set(0.0f, f - this.b, canvas.getClipBounds().right, f + this.b);
        canvas.drawRoundRect(this.e, f2, f2, (Paint) this.f.getValue());
        canvas.restoreToCount(iSaveLayer);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SkylightBGDrawable(Drawable dr, int i) {
        super(dr, 48, 2);
        Intrinsics.checkNotNullParameter(dr, "dr");
        this.a = dr;
        this.b = i;
        setLevel(10000);
        this.d = i;
        this.e = new RectF();
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(644));
    }
}
