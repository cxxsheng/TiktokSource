package com.edu.onetex.latex.graphic;

import X.C2214111BeQ;
import X.C2220331BoS;
import X.C2397961InH;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.TextPaint;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import com.edu.onetex.latex.view.ILaTeXView;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class Graphics2D {
    public static final C2220331BoS Companion = new Object() { // from class: X.1BoS
    };
    public static boolean isTextContrastMode;
    public WeakReference<Canvas> canvas;
    public final Context context;
    public LinkedList<ILaTeXView> customViewList;
    public Font font;
    public Paint.Style mOldDrawPaintStyle;
    public final TextPaint paint;

    /* loaded from: classes50.dex */
    public enum ACT {
        ACT_SETFONT((byte) 1),
        ACT_SETCOLOR((byte) 2),
        ACT_SETSTROKE((byte) 3),
        ACT_TRANSLATE((byte) 4),
        ACT_SCALE((byte) 5),
        ACT_ROTATE((byte) 6),
        ACT_DRAWCHAR((byte) 7),
        ACT_DRAWTEXT((byte) 8),
        ACT_DRAWLINE((byte) 9),
        ACT_DRAWRECT((byte) 10),
        ACT_FILLRECT((byte) 11),
        ACT_DRAWROUNDRECT((byte) 12),
        ACT_DRAWARC((byte) 13),
        ACT_FILLARC((byte) 14),
        ACT_DRAWPATH((byte) 15),
        ACT_SAVETRANSFORM((byte) 16),
        ACT_RESTORETRANSFORM((byte) 17),
        ACT_GETTRANSFORM((byte) 18),
        ACT_DRAWIMAGE((byte) 19),
        ACT_DRAWVIEW((byte) 20),
        ACT_DRAWCIRCLE((byte) 21);

        public byte action;

        public final byte getAction() {
            return this.action;
        }

        public final void setAction(byte b) {
            this.action = b;
        }

        ACT(byte b) {
            this.action = b;
        }
    }

    private final void afterFill() {
        restoreDrawPaintStyle();
    }

    private final void beforeFill() {
        saveDrawPaintStyle();
        setDrawPaintFillStyle();
    }

    private final void restoreDrawPaintStyle() {
        this.paint.setStyle(this.mOldDrawPaintStyle);
    }

    private final void setDrawPaintFillStyle() {
        this.paint.setStyle(Paint.Style.FILL);
    }

    public final int getColor() {
        return this.paint.getColor();
    }

    private final Canvas getCanvas() {
        WeakReference<Canvas> weakReference = this.canvas;
        if (weakReference == null) {
            return null;
        }
        Intrinsics.checkNotNull(weakReference);
        return weakReference.get();
    }

    private final void restoreTransform() {
        Canvas canvas = getCanvas();
        if (canvas != null) {
            canvas.restore();
        }
    }

    private final void saveDrawPaintStyle() {
        this.mOldDrawPaintStyle = this.paint.getStyle();
    }

    private final void saveTransform() {
        Canvas canvas = getCanvas();
        if (canvas != null) {
            canvas.save();
        }
    }

    private final void init() {
        this.paint.setColor(ViewCompat.MEASURED_STATE_MASK);
        this.paint.setAntiAlias(true);
        this.paint.setStyle(Paint.Style.STROKE);
        this.paint.setSubpixelText(true);
        this.paint.setLinearText(true);
    }

    public Graphics2D(Context context) {
        this(context, null);
    }

    public final void setColor(int i) {
        this.paint.setColor(i);
    }

    private final float[] toFloatArray(double[] dArr) {
        int length = dArr.length;
        float[] fArr = new float[length];
        for (int i = 0; i < length; i++) {
            fArr[i] = (float) dArr[i];
        }
        return fArr;
    }

    public final void setCanvas(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        this.canvas = new WeakReference<>(canvas);
    }

    public final void setCustomViewList(List<? extends ILaTeXView> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.customViewList.clear();
        this.customViewList.addAll(list);
    }

    private final void drawPath(Path path) {
        beforeFill();
        Canvas canvas = getCanvas();
        if (canvas != null) {
            canvas.drawPath(path.getPath(), this.paint);
            afterFill();
        }
    }

    private final void rotate(float f) {
        float f2 = (float) ((f / 3.141592653589793d) * 180);
        Canvas canvas = getCanvas();
        if (canvas != null) {
            canvas.rotate(f2);
        }
    }

    private final void setFont(Font font) {
        float f;
        if (font != null) {
            this.font = font;
        }
        this.paint.setTypeface(this.font.getTypeface());
        this.paint.setTextSize(this.font.getSize());
        TextPaint textPaint = this.paint;
        if (this.font.isItalic()) {
            f = -0.25f;
        } else {
            f = 0.0f;
        }
        textPaint.setTextSkewX(f);
    }

    private final void play(C2214111BeQ c2214111BeQ) {
        if (c2214111BeQ == null) {
            return;
        }
        Object obj = null;
        switch (C2397961InH.LIZ[ACT.values()[c2214111BeQ.LIZ].ordinal()]) {
            case 1:
                Object obj2 = c2214111BeQ.LIZIZ;
                if (obj2 instanceof Font) {
                    obj = obj2;
                }
                setFont((Font) obj);
                return;
            case 2:
                float[] fArr = c2214111BeQ.LIZJ;
                Intrinsics.checkNotNull(fArr);
                setColor((int) fArr[0]);
                return;
            case 3:
                float[] fArr2 = c2214111BeQ.LIZJ;
                Intrinsics.checkNotNull(fArr2);
                float f = fArr2[0];
                float[] fArr3 = c2214111BeQ.LIZJ;
                Intrinsics.checkNotNull(fArr3);
                float f2 = fArr3[1];
                float[] fArr4 = c2214111BeQ.LIZJ;
                Intrinsics.checkNotNull(fArr4);
                int i = (int) fArr4[2];
                float[] fArr5 = c2214111BeQ.LIZJ;
                Intrinsics.checkNotNull(fArr5);
                int i2 = (int) fArr5[3];
                Object obj3 = c2214111BeQ.LIZIZ;
                if (obj3 instanceof double[]) {
                    obj = obj3;
                }
                setStroke(f, f2, i, i2, (double[]) obj);
                return;
            case 4:
                float[] fArr6 = c2214111BeQ.LIZJ;
                Intrinsics.checkNotNull(fArr6);
                float f3 = fArr6[0];
                float[] fArr7 = c2214111BeQ.LIZJ;
                Intrinsics.checkNotNull(fArr7);
                translate(f3, fArr7[1]);
                return;
            case 5:
                float[] fArr8 = c2214111BeQ.LIZJ;
                Intrinsics.checkNotNull(fArr8);
                float f4 = fArr8[0];
                float[] fArr9 = c2214111BeQ.LIZJ;
                Intrinsics.checkNotNull(fArr9);
                scale(f4, fArr9[1]);
                return;
            case 6:
                float[] fArr10 = c2214111BeQ.LIZJ;
                Intrinsics.checkNotNull(fArr10);
                rotate(fArr10[0]);
                return;
            case 7:
                Intrinsics.checkNotNull(c2214111BeQ.LIZJ);
                char c = (char) r0[0];
                float[] fArr11 = c2214111BeQ.LIZJ;
                Intrinsics.checkNotNull(fArr11);
                float f5 = fArr11[1];
                float[] fArr12 = c2214111BeQ.LIZJ;
                Intrinsics.checkNotNull(fArr12);
                drawChar(c, f5, fArr12[2]);
                return;
            case 8:
                String str = (String) c2214111BeQ.LIZIZ;
                float[] fArr13 = c2214111BeQ.LIZJ;
                Intrinsics.checkNotNull(fArr13);
                float f6 = fArr13[0];
                float[] fArr14 = c2214111BeQ.LIZJ;
                Intrinsics.checkNotNull(fArr14);
                drawText(str, f6, fArr14[1]);
                return;
            case 9:
                float[] fArr15 = c2214111BeQ.LIZJ;
                Intrinsics.checkNotNull(fArr15);
                float f7 = fArr15[0];
                float[] fArr16 = c2214111BeQ.LIZJ;
                Intrinsics.checkNotNull(fArr16);
                float f8 = fArr16[1];
                float[] fArr17 = c2214111BeQ.LIZJ;
                Intrinsics.checkNotNull(fArr17);
                float f9 = fArr17[2];
                float[] fArr18 = c2214111BeQ.LIZJ;
                Intrinsics.checkNotNull(fArr18);
                drawLine(f7, f8, f9, fArr18[3]);
                return;
            case 10:
                float[] fArr19 = c2214111BeQ.LIZJ;
                Intrinsics.checkNotNull(fArr19);
                float f10 = fArr19[0];
                float[] fArr20 = c2214111BeQ.LIZJ;
                Intrinsics.checkNotNull(fArr20);
                float f11 = fArr20[1];
                float[] fArr21 = c2214111BeQ.LIZJ;
                Intrinsics.checkNotNull(fArr21);
                float f12 = fArr21[2];
                float[] fArr22 = c2214111BeQ.LIZJ;
                Intrinsics.checkNotNull(fArr22);
                drawRect(f10, f11, f12, fArr22[3]);
                return;
            case 11:
                float[] fArr23 = c2214111BeQ.LIZJ;
                Intrinsics.checkNotNull(fArr23);
                float f13 = fArr23[0];
                float[] fArr24 = c2214111BeQ.LIZJ;
                Intrinsics.checkNotNull(fArr24);
                float f14 = fArr24[1];
                float[] fArr25 = c2214111BeQ.LIZJ;
                Intrinsics.checkNotNull(fArr25);
                float f15 = fArr25[2];
                float[] fArr26 = c2214111BeQ.LIZJ;
                Intrinsics.checkNotNull(fArr26);
                fillRect(f13, f14, f15, fArr26[3]);
                return;
            case 12:
                float[] fArr27 = c2214111BeQ.LIZJ;
                Intrinsics.checkNotNull(fArr27);
                float f16 = fArr27[0];
                float[] fArr28 = c2214111BeQ.LIZJ;
                Intrinsics.checkNotNull(fArr28);
                float f17 = fArr28[1];
                float[] fArr29 = c2214111BeQ.LIZJ;
                Intrinsics.checkNotNull(fArr29);
                float f18 = fArr29[2];
                float[] fArr30 = c2214111BeQ.LIZJ;
                Intrinsics.checkNotNull(fArr30);
                float f19 = fArr30[3];
                float[] fArr31 = c2214111BeQ.LIZJ;
                Intrinsics.checkNotNull(fArr31);
                float f20 = fArr31[4];
                float[] fArr32 = c2214111BeQ.LIZJ;
                Intrinsics.checkNotNull(fArr32);
                drawRoundRect(f16, f17, f18, f19, f20, fArr32[5]);
                return;
            case 13:
                float[] fArr33 = c2214111BeQ.LIZJ;
                Intrinsics.checkNotNull(fArr33);
                float f21 = fArr33[0];
                float[] fArr34 = c2214111BeQ.LIZJ;
                Intrinsics.checkNotNull(fArr34);
                float f22 = fArr34[1];
                float[] fArr35 = c2214111BeQ.LIZJ;
                Intrinsics.checkNotNull(fArr35);
                drawCircle(f21, f22, fArr35[2]);
                return;
            case 14:
                float[] fArr36 = c2214111BeQ.LIZJ;
                Intrinsics.checkNotNull(fArr36);
                float f23 = fArr36[0];
                float[] fArr37 = c2214111BeQ.LIZJ;
                Intrinsics.checkNotNull(fArr37);
                float f24 = fArr37[1];
                float[] fArr38 = c2214111BeQ.LIZJ;
                Intrinsics.checkNotNull(fArr38);
                float f25 = fArr38[2];
                float[] fArr39 = c2214111BeQ.LIZJ;
                Intrinsics.checkNotNull(fArr39);
                float f26 = fArr39[3];
                float[] fArr40 = c2214111BeQ.LIZJ;
                Intrinsics.checkNotNull(fArr40);
                float f27 = fArr40[4];
                float[] fArr41 = c2214111BeQ.LIZJ;
                Intrinsics.checkNotNull(fArr41);
                drawArc(f23, f24, f25, f26, f27, fArr41[5]);
                return;
            case 15:
                float[] fArr42 = c2214111BeQ.LIZJ;
                Intrinsics.checkNotNull(fArr42);
                float f28 = fArr42[0];
                float[] fArr43 = c2214111BeQ.LIZJ;
                Intrinsics.checkNotNull(fArr43);
                float f29 = fArr43[1];
                float[] fArr44 = c2214111BeQ.LIZJ;
                Intrinsics.checkNotNull(fArr44);
                float f30 = fArr44[2];
                float[] fArr45 = c2214111BeQ.LIZJ;
                Intrinsics.checkNotNull(fArr45);
                float f31 = fArr45[3];
                float[] fArr46 = c2214111BeQ.LIZJ;
                Intrinsics.checkNotNull(fArr46);
                float f32 = fArr46[4];
                float[] fArr47 = c2214111BeQ.LIZJ;
                Intrinsics.checkNotNull(fArr47);
                fillArc(f28, f29, f30, f31, f32, fArr47[5]);
                return;
            case 16:
                saveTransform();
                return;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                restoreTransform();
                return;
            case 18:
                Object obj4 = c2214111BeQ.LIZIZ;
                if (obj4 != null) {
                    drawPath((Path) obj4);
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type com.edu.onetex.latex.graphic.Path");
            case 19:
                Iterator<ILaTeXView> it = this.customViewList.iterator();
                while (it.hasNext()) {
                    it.next().paintAndroidView(this);
                }
                return;
            default:
                return;
        }
    }

    public final void scale(float f, float f2) {
        Canvas canvas = getCanvas();
        if (canvas != null) {
            canvas.scale(f, f2);
        }
    }

    public final void translate(float f, float f2) {
        Canvas canvas = getCanvas();
        if (canvas != null) {
            canvas.translate(f, f2);
        }
    }

    public Graphics2D(Context context, Canvas canvas) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.paint = new TextPaint(1);
        Typeface typeface = Typeface.DEFAULT;
        Intrinsics.checkNotNullExpressionValue(typeface, "Typeface.DEFAULT");
        this.font = new Font(typeface, 46.0f, false);
        this.customViewList = new LinkedList<>();
        if (canvas != null) {
            this.canvas = new WeakReference<>(canvas);
        }
        init();
    }

    private final void drawChar(char c, float f, float f2) {
        drawText(String.valueOf(c), f, f2);
    }

    public final void record(int i, Object obj, float[] fArr) {
        play(new C2214111BeQ((byte) i, obj, fArr));
    }

    private final void drawCircle(float f, float f2, float f3) {
        Canvas canvas = getCanvas();
        if (canvas != null) {
            this.paint.setColor(ViewCompat.MEASURED_STATE_MASK);
            canvas.drawCircle(f, f2, f3, this.paint);
        }
    }

    private final void drawText(String str, float f, float f2) {
        Canvas canvas = getCanvas();
        if (canvas != null && str != null) {
            beforeFill();
            if (isTextContrastMode) {
                android.graphics.Path path = new android.graphics.Path();
                this.paint.getTextPath(str, 0, str.length(), f, f2, path);
                canvas.drawPath(path, this.paint);
            } else {
                canvas.drawText(str, 0, str.length(), f, f2, (Paint) this.paint);
            }
            afterFill();
        }
    }

    private final void fillRect(float f, float f2, float f3, float f4) {
        beforeFill();
        drawRect(f, f2, f3, f4);
        afterFill();
    }

    private final void drawLine(float f, float f2, float f3, float f4) {
        Canvas canvas = getCanvas();
        if (canvas != null) {
            canvas.drawLine(f, f2, f + (f3 - f), f4, this.paint);
        }
    }

    private final void drawRect(float f, float f2, float f3, float f4) {
        Canvas canvas = getCanvas();
        if (canvas != null) {
            canvas.drawRect(f, f2, f + f3, f2 + f4, this.paint);
        }
    }

    public final void setStroke(float f, float f2, int i, int i2, double[] dArr) {
        this.paint.setStrokeWidth(f);
        this.paint.setStrokeMiter(f2);
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    this.paint.setStrokeCap(Paint.Cap.SQUARE);
                }
            } else {
                this.paint.setStrokeCap(Paint.Cap.ROUND);
            }
        } else {
            this.paint.setStrokeCap(Paint.Cap.BUTT);
        }
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    this.paint.setStrokeJoin(Paint.Join.BEVEL);
                }
            } else {
                this.paint.setStrokeJoin(Paint.Join.ROUND);
            }
        } else {
            this.paint.setStrokeJoin(Paint.Join.MITER);
        }
        if (dArr != null) {
            this.paint.setPathEffect(new DashPathEffect(toFloatArray(dArr), 0.0f));
        } else {
            this.paint.setPathEffect(null);
        }
    }

    private final void fillArc(float f, float f2, float f3, float f4, float f5, float f6) {
        beforeFill();
        drawArc(f, f2, f3, f4, f5, f6);
        afterFill();
    }

    private final void fillRoundRect(float f, float f2, float f3, float f4, float f5, float f6) {
        beforeFill();
        drawRoundRect(f, f2, f3, f4, f5, f6);
        afterFill();
    }

    private final void drawRoundRect(float f, float f2, float f3, float f4, float f5, float f6) {
        Canvas canvas = getCanvas();
        if (canvas != null) {
            canvas.drawRoundRect(f, f2, f + f3, f2 + f4, f5, f6, this.paint);
        }
    }

    private final void drawArc(float f, float f2, float f3, float f4, float f5, float f6) {
        Canvas canvas = getCanvas();
        if (canvas != null) {
            double d = 180.0f;
            canvas.drawArc(f, f2, f + f3, f2 + f4, (float) ((f5 * 3.141592653589793d) / d), (float) ((f6 * 3.141592653589793d) / d), false, this.paint);
        }
    }
}
