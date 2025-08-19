package com.ss.android.ugc.tools.sticker.text.v2.ui;

import X.C05BW;
import X.C734270SkQ;
import X.C734290SkS;
import X.C734370Ska;
import X.C734650Sl2;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextPaint;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.android.ugc.tools.utils.UIUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes10.dex */
public class TextStickerDrawHandlerV2 {
    public final Context LIZ;
    public final Lazy LIZIZ;
    public float LIZJ;
    public final Lazy LIZLLL;
    public final float LJ;
    public float LJFF;
    public final Lazy LJI;
    public float LJII;
    public final Lazy LJIIIIZZ;
    public int LJIIIZ;
    public final float LJIIJ;
    public boolean LJIIJJI;
    public boolean LJIIL;
    public boolean LJIILIIL;
    public boolean LJIILJJIL;
    public boolean LJIILL;
    public boolean LJIILLIIL;
    public boolean LJIIZILJ;
    public boolean LJIJ;
    public float LJIJI;
    public float LJIJJ;
    public float LJIJJLI;
    public final Lazy LJIL;
    public RectF[] LJJ;
    public boolean LJJI;
    public final Rect LJJIFFI;
    public final Rect LJJII;
    public final RectF LJJIII;
    public final Rect LJJIIJ;
    public final Rect LJJIIJZLJL;
    public final RectF LJJIIZ;
    public final Rect LJJIIZI;
    public final Rect LJJIJ;
    public final RectF LJJIJIIJI;
    public final Rect LJJIJIIJIL;
    public final Rect LJJIJIL;
    public final RectF LJJIJL;
    public final Rect LJJIJLIJ;
    public final Lazy LJJIL;
    public int LJJIZ;
    public final Lazy LJJJ;
    public final Lazy LJJJI;
    public final Lazy LJJJIL;
    public final Lazy LJJJJ;
    public final Lazy LJJJJI;
    public final Lazy LJJJJIZL;
    public String LJJJJJ;
    public final Rect LJJJJJL;
    public final Lazy LJJJJL;

    public final Paint LIZLLL() {
        return (Paint) this.LJJJJI.getValue();
    }

    public final Paint LJFF() {
        return (Paint) this.LJJJJ.getValue();
    }

    public final RectF LJI() {
        return (RectF) this.LJJJIL.getValue();
    }

    public final TextPaint LJII() {
        return (TextPaint) this.LJJIL.getValue();
    }

    public final Pair<Float, Float> LJ() {
        int i = BaseSticker.H;
        float f = 2;
        return TuplesKt.to(Float.valueOf(BaseSticker.I + (this.LJIIJ * f)), Float.valueOf(BaseSticker.I + (this.LJIIJ * f)));
    }

    public TextStickerDrawHandlerV2(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1336));
        this.LIZIZ = lazy;
        this.LIZJ = C05BW.LIZIZ(context, 3.0f);
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1337));
        float fLIZIZ = C05BW.LIZIZ(context, 7.0f);
        this.LJ = fLIZIZ;
        this.LJFF = fLIZIZ;
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1339));
        this.LJII = C05BW.LIZIZ(context, 4.0f);
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1335));
        this.LJIIJ = UIUtils.dip2Px(context, 2.0f);
        this.LJIJ = true;
        this.LJIJI = ((Number) lazy.getValue()).floatValue();
        float f = this.LIZJ;
        this.LJIJJ = f;
        this.LJIJJLI = f;
        this.LJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1338));
        this.LJJI = true;
        this.LJJIFFI = new Rect();
        this.LJJII = new Rect();
        this.LJJIII = new RectF();
        this.LJJIIJ = new Rect();
        this.LJJIIJZLJL = new Rect();
        this.LJJIIZ = new RectF();
        this.LJJIIZI = new Rect();
        this.LJJIJ = new Rect();
        this.LJJIJIIJI = new RectF();
        this.LJJIJIIJIL = new Rect();
        this.LJJIJIL = new Rect();
        this.LJJIJL = new RectF();
        this.LJJIJLIJ = new Rect();
        this.LJJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(425));
        this.LJJIZ = 255;
        this.LJJJ = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(421));
        this.LJJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(422));
        this.LJJJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(424));
        this.LJJJJ = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(423));
        this.LJJJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(451));
        this.LJJJJIZL = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(950));
        this.LJJJJJL = new Rect();
        this.LJJJJL = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(420));
    }

    public final void LJIIJ(Rect rect, RectF rectF) {
        float f = rect.left;
        float f2 = this.LJIIJ;
        rectF.set(f - f2, rect.top - f2, rect.right + f2, rect.bottom + f2);
    }

    public static Bitmap LJIIIIZZ(Bitmap source, float f) {
        Intrinsics.checkNotNullParameter(source, "source");
        Matrix matrix = new Matrix();
        matrix.postRotate(f);
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(source, 0, 0, source.getWidth(), source.getHeight(), matrix, true);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }

    public void LIZJ(Canvas canvas, C734270SkQ model) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(model, "model");
        int size = model.LIZJ.size();
        RectF[] rectFArr = this.LJJ;
        if (size != 0 && rectFArr != null && size == rectFArr.length) {
            float f = LJII().getFontMetrics().descent;
            canvas.save();
            canvas.rotate(model.LIZ, LJI().centerX(), LJI().centerY());
            int i = 0;
            for (Object obj : model.LIZJ) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                String text = (String) obj;
                RectF rectF = rectFArr[i];
                float f2 = rectF.left;
                float f3 = (rectF.bottom - f) + this.LJIIIZ;
                TextPaint paint = LJII();
                Intrinsics.checkNotNullParameter(text, "text");
                Intrinsics.checkNotNullParameter(paint, "paint");
                if (this.LJIIL && text.length() != 0) {
                    int color = paint.getColor();
                    paint.setColor(C734370Ska.LIZ(color));
                    Paint.Style style = paint.getStyle();
                    paint.setStyle(Paint.Style.FILL_AND_STROKE);
                    Paint.Cap strokeCap = paint.getStrokeCap();
                    paint.setStrokeCap(Paint.Cap.ROUND);
                    Paint.Join strokeJoin = paint.getStrokeJoin();
                    paint.setStrokeJoin(Paint.Join.ROUND);
                    float strokeWidth = paint.getStrokeWidth();
                    paint.setStrokeWidth(this.LJII);
                    canvas.drawText(text, 0, text.length(), f2, f3, (Paint) paint);
                    paint.setColor(color);
                    paint.setStyle(style);
                    paint.setStrokeCap(strokeCap);
                    paint.setStrokeJoin(strokeJoin);
                    paint.setStrokeWidth(strokeWidth);
                }
                canvas.drawText(text, f2, f3, LJII());
                i = i2;
            }
            canvas.restore();
        }
    }

    public final void LJIIL(TextPaint textPaint, C734270SkQ c734270SkQ, float f) {
        boolean z;
        if (c734270SkQ.LIZLLL == 4 && !c734270SkQ.LJFF) {
            z = true;
        } else {
            z = false;
        }
        this.LJIIL = z;
        textPaint.setTypeface(c734270SkQ.LJII);
        textPaint.setTextSize(TypedValue.applyDimension(2, c734270SkQ.LJIIIIZZ, this.LIZ.getResources().getDisplayMetrics()) * f);
        if (c734270SkQ.LJFF) {
            textPaint.setShadowLayer(((Number) this.LJI.getValue()).floatValue(), 0.0f, 0.0f, c734270SkQ.LJ);
            textPaint.setColor(-1);
            return;
        }
        if (c734270SkQ.LIZLLL == 1) {
            textPaint.setShadowLayer(C05BW.LIZIZ(this.LIZ, 2.0f), 0.0f, C05BW.LIZIZ(this.LIZ, 1.0f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#33000000"));
        } else {
            textPaint.setShadowLayer(0.0f, 0.0f, 0.0f, c734270SkQ.LJ);
        }
        float f2 = 255;
        int iLIZ = C734290SkS.LIZ(C734650Sl2.LIZLLL(c734270SkQ.LJ), MathKt__MathJVMKt.roundToInt(c734270SkQ.LJIIJJI * f2));
        int i = c734270SkQ.LIZLLL;
        if (i != 2 && i != 3) {
            if (i != 4) {
                if (i != 5) {
                    iLIZ = C734290SkS.LIZ(c734270SkQ.LJ, MathKt__MathJVMKt.roundToInt(c734270SkQ.LJIIJJI * f2));
                }
            } else if (ABManager.getInstance().getBooleanValue(true, "fix_text_sticker_with_stoke_color_bug", 31744, true)) {
                iLIZ = C734290SkS.LIZ(c734270SkQ.LJ, MathKt__MathJVMKt.roundToInt(c734270SkQ.LJIIJJI * f2));
            }
        }
        textPaint.setColor(iLIZ);
        this.LJII = C05BW.LIZIZ(this.LIZ, c734270SkQ.LJIIIZ) * f;
        this.LJJIZ = textPaint.getAlpha();
    }

    public void LJIIJJI(float f, float f2, C734270SkQ model) {
        boolean z;
        float f3;
        int iLIZ;
        int i;
        Intrinsics.checkNotNullParameter(model, "model");
        LJIIL(LJII(), model, model.LIZIZ);
        Paint paint = (Paint) this.LJJJ.getValue();
        boolean z2 = true;
        if (!model.LJFF && (i = model.LIZLLL) != 1 && i != 4) {
            z = true;
        } else {
            z = false;
        }
        this.LJIIJJI = z;
        if (z) {
            int i2 = model.LIZLLL;
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 5) {
                        iLIZ = 0;
                    } else {
                        iLIZ = C734290SkS.LIZ(model.LJ, MathKt__MathJVMKt.roundToInt(model.LJIIJJI * 255));
                    }
                } else {
                    iLIZ = C734290SkS.LIZ(model.LJ, MathKt__MathJVMKt.roundToInt(model.LJIIJJI * 153));
                }
            } else {
                iLIZ = C734290SkS.LIZ(model.LJ, MathKt__MathJVMKt.roundToInt(model.LJIIJJI * 255));
            }
            paint.setColor(iLIZ);
            int i3 = model.LIZLLL;
            if (i3 != 2 && i3 != 3) {
                paint.setPathEffect(null);
            } else {
                paint.setPathEffect(new CornerPathEffect(((model.LJIIIIZZ * model.LIZIZ) / 24.0f) * ((Number) this.LJIIIIZZ.getValue()).intValue()));
            }
        }
        LIZIZ(f, f2, model, model.LIZIZ, this.LJFF, true);
        PointF pointFLJIIIZ = LJIIIZ(LJI().left, LJI().top, model.LIZ, LJI().centerX(), LJI().centerY());
        float f4 = 2;
        float f5 = BaseSticker.I / f4;
        Rect rect = this.LJJIFFI;
        float f6 = pointFLJIIIZ.x;
        float f7 = pointFLJIIIZ.y;
        rect.set((int) (f6 - f5), (int) (f7 - f5), (int) (f6 + f5), (int) (f7 + f5));
        LJIIJ(this.LJJIFFI, this.LJJIII);
        PointF pointFLJIIIZ2 = LJIIIZ(LJI().right, LJI().top, model.LIZ, LJI().centerX(), LJI().centerY());
        float f8 = BaseSticker.I / f4;
        Rect rect2 = this.LJJIIJ;
        float f9 = pointFLJIIIZ2.x;
        float f10 = pointFLJIIIZ2.y;
        rect2.set((int) (f9 - f8), (int) (f10 - f8), (int) (f9 + f8), (int) (f10 + f8));
        LJIIJ(this.LJJIIJ, this.LJJIIZ);
        PointF pointFLJIIIZ3 = LJIIIZ(LJI().left, LJI().bottom, model.LIZ, LJI().centerX(), LJI().centerY());
        float f11 = BaseSticker.I / f4;
        Rect rect3 = this.LJJIJIIJIL;
        float f12 = pointFLJIIIZ3.x;
        float f13 = pointFLJIIIZ3.y;
        rect3.set((int) (f12 - f11), (int) (f13 - f11), (int) (f12 + f11), (int) (f13 + f11));
        LJIIJ(this.LJJIJIIJIL, this.LJJIJL);
        PointF pointFLJIIIZ4 = LJIIIZ(LJI().right, LJI().bottom, model.LIZ, LJI().centerX(), LJI().centerY());
        float f14 = BaseSticker.I / f4;
        Rect rect4 = this.LJJIIZI;
        float f15 = pointFLJIIIZ4.x;
        float f16 = pointFLJIIIZ4.y;
        rect4.set((int) (f15 - f14), (int) (f16 - f14), (int) (f15 + f14), (int) (f16 + f14));
        LJIIJ(this.LJJIIZI, this.LJJIJIIJI);
        PointF pointFLJIIIZ5 = LJIIIZ(LJI().left, LJI().bottom, model.LIZ, LJI().centerX(), LJI().centerY());
        float f17 = BaseSticker.I / f4;
        Rect rect5 = this.LJJIJLIJ;
        float f18 = pointFLJIIIZ5.x;
        float f19 = pointFLJIIIZ5.y;
        rect5.set((int) (f18 - f17), (int) (f19 - f17), (int) (f18 + f17), (int) (f19 + f17));
        RectF[] rectFArr = this.LJJ;
        if (rectFArr != null && rectFArr.length != 0 && this.LJIIJJI) {
            int length = rectFArr.length;
            RectF[] rectFArr2 = new RectF[length];
            for (int i4 = 0; i4 < length; i4++) {
                rectFArr2[i4] = new RectF();
            }
            float textSize = LJII().getTextSize() / 4;
            int length2 = rectFArr.length;
            float f20 = 0.0f;
            float f21 = 0.0f;
            int i5 = 0;
            int i6 = 0;
            while (i5 < length2) {
                RectF rectF = rectFArr[i5];
                int i7 = i6 + 1;
                float fWidth = rectF.width();
                if (fWidth == f20) {
                    f3 = 0.0f;
                } else {
                    float f22 = rectF.left;
                    float f23 = this.LJIJI;
                    f20 = f22 - f23;
                    f3 = rectF.right + f23;
                    if (i6 > 0 && Math.abs(fWidth - f21) < textSize) {
                        RectF rectF2 = rectFArr2[i6 - 1];
                        f20 = rectF2.left;
                        f3 = rectF2.right;
                    }
                }
                RectF rectF3 = rectFArr2[i6];
                rectF3.left = f20;
                rectF3.right = f3;
                rectF3.top = rectF.top - this.LJIJJ;
                rectF3.bottom = rectF.bottom + this.LJIJJLI;
                i5++;
                i6 = i7;
                f21 = fWidth;
                f20 = 0.0f;
                z2 = true;
            }
            ((Path) this.LJJJI.getValue()).reset();
            Path path = (Path) this.LJJJI.getValue();
            if (model.LIZLLL != 5) {
                z2 = false;
            }
            C734650Sl2.LIZ(path, rectFArr2, z2);
        }
        LJFF().setStrokeWidth(BaseSticker.f14093J);
    }

    public final Pair<RectF[], RectF> LIZ(float f, float f2, float f3, C734270SkQ model) {
        float fFloatValue;
        Intrinsics.checkNotNullParameter(model, "model");
        float fCoerceAtMost = (this.LIZJ * (model.LJIIIIZZ / 24.0f) * RangesKt___RangesKt.coerceAtMost(1.0f, f3)) + (C05BW.LIZIZ(this.LIZ, model.LJIIL) / 2);
        if (model.LIZLLL == 5) {
            fFloatValue = ((Number) this.LJIL.getValue()).floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        return C734650Sl2.LIZJ(model.LIZJ, fCoerceAtMost + fCoerceAtMost + fFloatValue, f, f2, model.LJIILJJIL, model.LJI, LJII());
    }

    public static PointF LJIIIZ(float f, float f2, float f3, float f4, float f5) {
        double radians = Math.toRadians(f3);
        double dCos = Math.cos(radians);
        double dSin = Math.sin(radians);
        double d = f - f4;
        double d2 = f2 - f5;
        return new PointF((float) (((dCos * d) - (dSin * d2)) + f4), (float) ((dSin * d) + (dCos * d2) + f5));
    }

    public final RectF LIZIZ(float f, float f2, C734270SkQ model, float f3, float f4, boolean z) {
        Intrinsics.checkNotNullParameter(model, "model");
        float f5 = model.LJIIIIZZ / 24.0f;
        int iLIZIZ = (int) (C05BW.LIZIZ(this.LIZ, model.LJIILIIL) * f5 * f3);
        float fCoerceAtMost = (this.LIZJ * f5 * RangesKt___RangesKt.coerceAtMost(1.0f, f3)) + (C05BW.LIZIZ(this.LIZ, model.LJIIL) / 2);
        LJIIL(LJII(), model, f3);
        Pair<RectF[], RectF> pairLIZ = LIZ(f, f2, f3, model);
        RectF[] first = pairLIZ.getFirst();
        RectF second = pairLIZ.getSecond();
        float fFloatValue = ((Number) this.LIZIZ.getValue()).floatValue() * f5 * RangesKt___RangesKt.coerceAtMost(1.0f, f3);
        float f6 = second.left - fFloatValue;
        float f7 = second.right + fFloatValue;
        float f8 = second.top - fCoerceAtMost;
        float f9 = second.bottom + fCoerceAtMost;
        int i = model.LJIIZILJ;
        if (i <= 0) {
            i = 0;
        }
        RectF rectF = new RectF();
        rectF.set(f6 - f4, (f8 - f4) - i, f7 + f4, f9 + f4);
        if (z) {
            this.LJIIIZ = iLIZIZ;
            this.LJIJJ = fCoerceAtMost;
            this.LJIJJLI = fCoerceAtMost;
            this.LJJ = first;
            this.LJIJI = fFloatValue;
            LJI().set(rectF);
        }
        return rectF;
    }
}
