package com.ss.ugc.android.editor.track.fuctiontrack.video;

import X.C0STW;
import X.C0SU6;
import X.C0SW1;
import X.InterfaceC726240STz;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class DividerPainter {
    public static final int LIZLLL = C0SW1.LIZ(1.0f);
    public final InterfaceC726240STz LIZ;
    public final Paint LIZIZ;
    public final Path LIZJ;

    public DividerPainter(InterfaceC726240STz view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = view;
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        this.LIZIZ = paint;
        this.LIZJ = new Path();
    }

    public final void LIZ(final Canvas canvas, Rect rect) {
        boolean z;
        float f;
        int i;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(rect, "rect");
        int iWidth = rect.width();
        int i2 = LIZLLL;
        if (iWidth - (i2 * 2) > 0) {
            z = true;
        } else {
            z = false;
        }
        if (this.LIZ.getDrawDivider() && z) {
            Paint paint = this.LIZIZ;
            C0STW.U1.getClass();
            paint.setColor(C0SU6.LIZIZ);
            int i3 = rect.right;
            int i4 = rect.top;
            int i5 = rect.bottom;
            Paint paint2 = this.LIZIZ;
            Intrinsics.checkNotNullParameter(paint2, "paint");
            canvas.drawRect(i3 - i2, i4, i3, i5, paint2);
            int i6 = rect.left;
            int i7 = rect.top;
            int i8 = rect.bottom;
            Paint paint3 = this.LIZIZ;
            Intrinsics.checkNotNullParameter(paint3, "paint");
            canvas.drawRect(i6, i7, i6 + i2, i8, paint3);
        }
        if (!this.LIZ.LIZIZ()) {
            Paint paint4 = this.LIZIZ;
            C0STW.U1.getClass();
            paint4.setColor(C0SU6.LIZIZ);
            float f2 = rect.top;
            float f3 = rect.bottom;
            if (this.LIZ.getDrawDivider() && z) {
                f = rect.left + i2;
                i = rect.right - i2;
            } else {
                f = rect.left;
                i = rect.right;
            }
            float f4 = i;
            Function4<Float, Float, Float, Float, Unit> function4 = new Function4<Float, Float, Float, Float, Unit>() { // from class: com.ss.ugc.android.editor.track.fuctiontrack.video.DividerPainter$draw$drawCorner$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(4);
                }

                @Override // kotlin.jvm.functions.Function4
                public /* bridge */ /* synthetic */ Unit invoke(Float f5, Float f6, Float f7, Float f8) {
                    float fFloatValue = f5.floatValue();
                    float fFloatValue2 = f6.floatValue();
                    float fFloatValue3 = f7.floatValue();
                    float fFloatValue4 = f8.floatValue();
                    this.this$0.LIZJ.reset();
                    this.this$0.LIZJ.moveTo(fFloatValue, fFloatValue2);
                    this.this$0.LIZJ.lineTo(fFloatValue3 + fFloatValue, fFloatValue2);
                    this.this$0.LIZJ.quadTo(fFloatValue, fFloatValue2, fFloatValue, fFloatValue4 + fFloatValue2);
                    this.this$0.LIZJ.close();
                    Canvas canvas2 = canvas;
                    DividerPainter dividerPainter = this.this$0;
                    canvas2.drawPath(dividerPainter.LIZJ, dividerPainter.LIZIZ);
                    return Unit.INSTANCE;
                }
            };
            Float fValueOf = Float.valueOf(f);
            Float fValueOf2 = Float.valueOf(f2);
            float f5 = C0SU6.LIZJ;
            function4.invoke(fValueOf, fValueOf2, Float.valueOf(f5), Float.valueOf(f5));
            float f6 = -f5;
            function4.invoke(Float.valueOf(f), Float.valueOf(f3), Float.valueOf(f5), Float.valueOf(f6));
            function4.invoke(Float.valueOf(f4), Float.valueOf(f2), Float.valueOf(f6), Float.valueOf(f5));
            function4.invoke(Float.valueOf(f4), Float.valueOf(f3), Float.valueOf(f6), Float.valueOf(f6));
            this.LIZJ.reset();
        }
    }
}
