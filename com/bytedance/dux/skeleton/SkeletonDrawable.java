package com.bytedance.dux.skeleton;

import X.C2233371CMq;
import X.InterfaceC2233381CMr;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RectShape;
import android.graphics.drawable.shapes.Shape;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS345S0000000_47;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class SkeletonDrawable extends ShapeDrawable implements InterfaceC2233381CMr {
    public Shader a;
    public Integer b;
    public RectF c;
    public float[] d;
    public final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS345S0000000_47.get$arr$(36));

    public SkeletonDrawable() {
        setShape(new RectShape());
    }

    @Override // android.graphics.drawable.ShapeDrawable, android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect bounds) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        super.onBoundsChange(bounds);
        this.c = new RectF(bounds);
    }

    @Override // X.InterfaceC2233381CMr
    public final void LIZ(C2233371CMq props) {
        Intrinsics.checkNotNullParameter(props, "props");
        this.a = props.LIZIZ;
        this.b = Integer.valueOf(props.LIZLLL);
        this.d = props.LJ;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.ShapeDrawable
    public final void onDraw(Shape shape, Canvas canvas, Paint paint) {
        float[] fArr;
        if (shape == null || canvas == null || paint == null) {
            return;
        }
        Shader shader = this.a;
        if (shader != null) {
            paint.setShader(shader);
        }
        RectF rectF = this.c;
        if (rectF != null && (fArr = this.d) != null) {
            ((Path) this.e.getValue()).reset();
            ((Path) this.e.getValue()).addRoundRect(rectF, fArr[0], fArr[1], Path.Direction.CW);
            canvas.clipPath((Path) this.e.getValue());
        }
        Integer num = this.b;
        if (num != null) {
            canvas.drawColor(num.intValue());
        }
        shape.draw(canvas, paint);
    }
}
