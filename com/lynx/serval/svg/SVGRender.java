package com.lynx.serval.svg;

import X.C2338561GZf;
import X.C2368761HhH;
import X.InterfaceC1904810zYi;
import X.InterfaceC2338571GZg;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Picture;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.text.TextUtils;
import androidx.core.util.Pair;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.serval.svg.SVGRenderEngine;
import com.lynx.serval.svg.model.FillPaintModel;
import com.lynx.serval.svg.model.GradientModel;
import com.lynx.serval.svg.model.LinearGradientModel;
import com.lynx.serval.svg.model.PaintRef;
import com.lynx.serval.svg.model.RadialGradientModel;
import com.lynx.serval.svg.model.StopModel;
import com.lynx.serval.svg.model.StrokePaintModel;
import java.util.HashMap;

/* loaded from: classes49.dex */
public class SVGRender {
    public InterfaceC2338571GZg LIZIZ;
    public Canvas mPictureCanvas;
    public SVGRenderEngine mSVGRenderEngineNG = SVGRenderEngine.getInstance();
    public final HashMap<String, Pair<String, GradientModel>> LIZ = new HashMap<>();

    public void setViewBox(float f, float f2, float f3, float f4) {
    }

    public void restore() {
        Canvas canvas = this.mPictureCanvas;
        if (canvas != null) {
            canvas.restore();
        }
    }

    public void save() {
        Canvas canvas = this.mPictureCanvas;
        if (canvas != null) {
            canvas.save();
        }
    }

    public void setResourceManager(InterfaceC2338571GZg interfaceC2338571GZg) {
        this.LIZIZ = interfaceC2338571GZg;
    }

    public static int clampOpacity(float f) {
        return Math.max(0, Math.min((int) (f * 256.0f), 255));
    }

    public static Paint LIZIZ(FillPaintModel fillPaintModel) {
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        paint.setTypeface(Typeface.DEFAULT);
        paint.setFlags(193);
        paint.setHinting(0);
        if (fillPaintModel != null) {
            paint.setColor(getColorWithOpacity(fillPaintModel.mColor, fillPaintModel.mOpacity));
        }
        return paint;
    }

    public static float[] calculatePathBoundsArray(Path path) {
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        return new float[]{rectF.left, rectF.top, rectF.width(), rectF.height()};
    }

    public void transform(float[] fArr) {
        if (this.mPictureCanvas != null && fArr != null && fArr.length == 6) {
            float[] fArr2 = {fArr[0], fArr[2], fArr[4], fArr[1], fArr[3], fArr[5], 0.0f, 0.0f, 1.0f};
            Matrix matrix = new Matrix();
            matrix.setValues(fArr2);
            this.mPictureCanvas.concat(matrix);
        }
    }

    public static Paint LIZJ(StrokePaintModel strokePaintModel) {
        int i;
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.STROKE);
        paint.setTypeface(Typeface.DEFAULT);
        paint.setFlags(193);
        paint.setHinting(0);
        if (strokePaintModel != null) {
            paint.setColor(getColorWithOpacity(strokePaintModel.mColor, strokePaintModel.mOpacity));
            paint.setStrokeWidth(strokePaintModel.mWith);
            int i2 = strokePaintModel.mStrokeLineCap;
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 == 2) {
                        paint.setStrokeCap(Paint.Cap.SQUARE);
                    }
                } else {
                    paint.setStrokeCap(Paint.Cap.ROUND);
                }
            } else {
                paint.setStrokeCap(Paint.Cap.BUTT);
            }
            int i3 = strokePaintModel.mStrokeLineJoin;
            if (i3 != 0) {
                if (i3 != 1) {
                    if (i3 == 2) {
                        paint.setStrokeJoin(Paint.Join.BEVEL);
                    }
                } else {
                    paint.setStrokeJoin(Paint.Join.ROUND);
                }
            } else {
                paint.setStrokeJoin(Paint.Join.MITER);
            }
            paint.setStrokeMiter(strokePaintModel.mStrokeMiterLimit);
            float[] fArr = strokePaintModel.mStrokeDashArray;
            if (fArr != null && fArr.length != 0) {
                int length = fArr.length;
                if (length % 2 == 0) {
                    i = length;
                } else {
                    i = length * 2;
                }
                float[] fArr2 = new float[i];
                float f = 0.0f;
                for (int i4 = 0; i4 < i; i4++) {
                    float f2 = fArr[i4 % length];
                    fArr2[i4] = f2;
                    f += f2;
                }
                if (f == 0.0f) {
                    paint.setPathEffect(null);
                    return paint;
                }
                float f3 = strokePaintModel.mStrokeDashOffset;
                if (f3 < 0.0f) {
                    f3 = (f3 % f) + f;
                }
                paint.setPathEffect(new DashPathEffect(fArr2, f3));
                return paint;
            }
            paint.setPathEffect(null);
        }
        return paint;
    }

    public void translate(float f, float f2) {
        Canvas canvas = this.mPictureCanvas;
        if (canvas != null) {
            canvas.translate(f, f2);
        }
    }

    public static int getColorWithOpacity(long j, float f) {
        int iMin;
        int iRound = Math.round(((int) ((j >> 24) & 255)) * f);
        if (iRound < 0) {
            iMin = 0;
        } else {
            iMin = Math.min(iRound, 255);
        }
        return ((int) (j & 16777215)) | (iMin << 24);
    }

    public void clipPath(Path path, int i) {
        if (this.mPictureCanvas != null && path != null) {
            if (i == 1) {
                path.setFillType(Path.FillType.EVEN_ODD);
            } else {
                path.setFillType(Path.FillType.WINDING);
            }
            this.mPictureCanvas.clipPath(path);
        }
    }

    public static void applyTransform(Path path, float[] fArr) {
        if (path != null) {
            float[] fArr2 = {fArr[0], fArr[2], fArr[4], fArr[1], fArr[3], fArr[5], 0.0f, 0.0f, 1.0f};
            Matrix matrix = new Matrix();
            matrix.setValues(fArr2);
            path.transform(matrix);
        }
    }

    public Picture renderPicture(String str, Rect rect) {
        Picture picture = new Picture();
        this.mPictureCanvas = picture.beginRecording(rect.width(), rect.height());
        SVGRenderEngine sVGRenderEngine = this.mSVGRenderEngineNG;
        if (sVGRenderEngine != null) {
            sVGRenderEngine.render(this, str, rect.left, rect.top, rect.width(), rect.height());
        }
        picture.endRecording();
        return picture;
    }

    public void addGradientModel(String str, String str2, GradientModel gradientModel) {
        HashMap<String, Pair<String, GradientModel>> map = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#");
        sb.append(str);
        map.put(StringBuilderCache.release(sb), new Pair<>(str2, gradientModel));
    }

    public void draw(Path path, FillPaintModel fillPaintModel, StrokePaintModel strokePaintModel) {
        Canvas canvas = this.mPictureCanvas;
        if (canvas != null && path != null) {
            if (fillPaintModel != null) {
                if (fillPaintModel.mFillRule == 1) {
                    path.setFillType(Path.FillType.EVEN_ODD);
                } else {
                    path.setFillType(Path.FillType.WINDING);
                }
                int i = fillPaintModel.mType;
                if (i == 2) {
                    LIZ(canvas, path, fillPaintModel);
                } else if (i == 1) {
                    canvas.drawPath(path, LIZIZ(fillPaintModel));
                }
            } else {
                Paint paint = new Paint();
                paint.setStyle(Paint.Style.FILL);
                paint.setTypeface(Typeface.DEFAULT);
                paint.setFlags(193);
                paint.setHinting(0);
                canvas.drawPath(path, paint);
            }
            Canvas canvas2 = this.mPictureCanvas;
            if (strokePaintModel != null) {
                int i2 = strokePaintModel.mType;
                if (i2 == 2) {
                    LIZ(canvas2, path, strokePaintModel);
                } else {
                    if (i2 != 1) {
                        return;
                    }
                    canvas2.drawPath(path, LIZJ(strokePaintModel));
                }
            }
        }
    }

    public final void LIZ(Canvas canvas, Path path, PaintRef paintRef) {
        float f;
        float f2;
        float f3;
        float f4;
        if (paintRef.mType == 2 && !TextUtils.isEmpty(paintRef.mIri)) {
            Pair<String, GradientModel> pair = this.LIZ.get(paintRef.mIri);
            int i = 0;
            float f5 = -1.0f;
            Paint paintLIZJ = null;
            if (pair != null) {
                GradientModel gradientModel = pair.second;
                if (gradientModel instanceof LinearGradientModel) {
                    LinearGradientModel linearGradientModel = (LinearGradientModel) gradientModel;
                    int length = linearGradientModel.mStopModels.length;
                    if (length != 0) {
                        if (paintRef instanceof FillPaintModel) {
                            paintLIZJ = LIZIZ((FillPaintModel) paintRef);
                        } else if (paintRef instanceof StrokePaintModel) {
                            paintLIZJ = LIZJ((StrokePaintModel) paintRef);
                        }
                        paintLIZJ.setAlpha(clampOpacity(paintRef.mOpacity));
                        float[] fArr = new float[length];
                        int[] iArr = new int[length];
                        do {
                            StopModel stopModel = linearGradientModel.mStopModels[i];
                            float f6 = stopModel.mOffset;
                            if (i != 0 && f6 < f5) {
                                fArr[i] = f5;
                            } else {
                                fArr[i] = f6;
                                f5 = f6;
                            }
                            iArr[i] = getColorWithOpacity(stopModel.mColor, stopModel.mStopOpacity);
                            i++;
                        } while (i < length);
                        float f7 = linearGradientModel.mX1;
                        float f8 = linearGradientModel.mY1;
                        float f9 = linearGradientModel.mX2;
                        float f10 = linearGradientModel.mY2;
                        RectF rectF = new RectF();
                        path.computeBounds(rectF, true);
                        if (linearGradientModel.mType == GradientModel.GRADIENT_TYPE_OBJECT_BOUNDING_BOX) {
                            float f11 = rectF.left;
                            float f12 = rectF.top;
                            float fWidth = rectF.width();
                            float fHeight = rectF.height();
                            f7 = (f7 * fWidth) + f11;
                            f8 = (f8 * fHeight) + f12;
                            f3 = f11 + (f9 * fWidth);
                            f4 = f12 + (f10 * fHeight);
                        } else {
                            f3 = f9;
                            f4 = f10;
                        }
                        if ((f7 != f3 || f8 != f4) && length != 1) {
                            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                            int i2 = linearGradientModel.mSpreadMode;
                            if (i2 == GradientModel.GRADIENT_SPREAD_REFLECT) {
                                tileMode = Shader.TileMode.MIRROR;
                            } else if (i2 == GradientModel.GRADIENT_SPREAD_REPEAT) {
                                tileMode = Shader.TileMode.REPEAT;
                            }
                            paintLIZJ.setShader(new LinearGradient(f7, f8, f3, f4, iArr, fArr, tileMode));
                        } else {
                            paintLIZJ.setColor(iArr[length - 1]);
                        }
                    } else {
                        return;
                    }
                } else {
                    GradientModel gradientModel2 = pair.second;
                    if (!(gradientModel2 instanceof RadialGradientModel)) {
                        return;
                    }
                    RadialGradientModel radialGradientModel = (RadialGradientModel) gradientModel2;
                    int length2 = radialGradientModel.mStopModels.length;
                    if (length2 == 0) {
                        return;
                    }
                    if (paintRef instanceof FillPaintModel) {
                        paintLIZJ = LIZIZ((FillPaintModel) paintRef);
                    } else if (paintRef instanceof StrokePaintModel) {
                        paintLIZJ = LIZJ((StrokePaintModel) paintRef);
                    }
                    paintLIZJ.setAlpha(clampOpacity(paintRef.mOpacity));
                    float[] fArr2 = new float[length2];
                    int[] iArr2 = new int[length2];
                    do {
                        StopModel stopModel2 = radialGradientModel.mStopModels[i];
                        float f13 = stopModel2.mOffset;
                        if (i != 0 && f13 < f5) {
                            fArr2[i] = f5;
                        } else {
                            fArr2[i] = f13;
                            f5 = f13;
                        }
                        iArr2[i] = getColorWithOpacity(stopModel2.mColor, stopModel2.mStopOpacity);
                        i++;
                    } while (i < length2);
                    RectF rectF2 = new RectF();
                    path.computeBounds(rectF2, true);
                    float f14 = radialGradientModel.mFr;
                    float f15 = radialGradientModel.mCx;
                    float f16 = radialGradientModel.mCy;
                    if (radialGradientModel.mType == GradientModel.GRADIENT_TYPE_OBJECT_BOUNDING_BOX) {
                        float fMax = Math.max(rectF2.width(), rectF2.height());
                        f14 *= fMax;
                        f = rectF2.left + (f15 * fMax);
                        f2 = rectF2.top + (f16 * fMax);
                    } else {
                        f = f15;
                        f2 = f16;
                    }
                    if (f14 != 0.0f && length2 != 1) {
                        Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
                        int i3 = radialGradientModel.mSpreadMode;
                        if (i3 == GradientModel.GRADIENT_SPREAD_REFLECT) {
                            tileMode2 = Shader.TileMode.MIRROR;
                        } else if (i3 == GradientModel.GRADIENT_SPREAD_REPEAT) {
                            tileMode2 = Shader.TileMode.REPEAT;
                        }
                        paintLIZJ.setShader(new RadialGradient(f, f2, f14, iArr2, fArr2, tileMode2));
                    } else {
                        paintLIZJ.setColor(iArr2[length2 - 1]);
                    }
                }
                canvas.drawPath(path, paintLIZJ);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void drawText(android.text.SpannableStringBuilder r16, int r17, float r18, float r19) {
        /*
            r15 = this;
            r1 = r19
            r2 = r18
            android.text.TextPaint r8 = new android.text.TextPaint
            r8.<init>()
            r3 = 1
            r8.setAntiAlias(r3)
            r7 = r16
            android.text.BoringLayout$Metrics r13 = android.text.BoringLayout.isBoring(r7, r8)
            r0 = 2
            r4 = r17
            if (r13 != 0) goto L4f
            android.text.StaticLayout r6 = new android.text.StaticLayout
            r9 = 2147483647(0x7fffffff, float:NaN)
            android.text.Layout$Alignment r10 = android.text.Layout.Alignment.ALIGN_NORMAL
            r11 = 1065353216(0x3f800000, float:1.0)
            r12 = 0
            r13 = 0
            r6.<init>(r7, r8, r9, r10, r11, r12, r13)
            int r5 = r6.getWidth()
            if (r4 != r3) goto L4c
            int r5 = r5 / r0
        L2d:
            float r3 = (float) r5
            float r2 = r2 - r3
        L2f:
            int r3 = r6.getLineCount()
            if (r3 <= 0) goto L46
            android.graphics.Canvas r5 = r15.mPictureCanvas
            int r4 = r6.getLineAscent(r13)
            int r3 = r6.getLineDescent(r13)
            int r4 = r4 - r3
            int r4 = r4 / r0
            float r0 = (float) r4
            float r1 = r1 + r0
            r5.translate(r2, r1)
        L46:
            android.graphics.Canvas r0 = r15.mPictureCanvas
            r6.draw(r0)
            return
        L4c:
            if (r4 != r0) goto L2f
            goto L2d
        L4f:
            android.text.Layout$Alignment r10 = android.text.Layout.Alignment.ALIGN_NORMAL
            r14 = 0
            r9 = 2147483647(0x7fffffff, float:NaN)
            r11 = 1065353216(0x3f800000, float:1.0)
            r12 = 0
            android.text.BoringLayout r6 = android.text.BoringLayout.make(r7, r8, r9, r10, r11, r12, r13, r14)
            if (r4 != r3) goto L76
            int r3 = r13.width
            int r3 = r3 / r0
        L61:
            float r3 = (float) r3
            float r2 = r2 - r3
        L63:
            android.graphics.Canvas r5 = r15.mPictureCanvas
            int r4 = r13.ascent
            int r3 = r13.descent
            int r4 = r4 - r3
            int r4 = r4 / r0
            float r0 = (float) r4
            float r1 = r1 + r0
            r5.translate(r2, r1)
            android.graphics.Canvas r0 = r15.mPictureCanvas
            r6.draw(r0)
            return
        L76:
            if (r4 != r0) goto L63
            int r3 = r13.width
            goto L61
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.serval.svg.SVGRender.drawText(android.text.SpannableStringBuilder, int, float, float):void");
    }

    public void drawImage(String str, float f, float f2, float f3, float f4, int i, int i2, int i3) {
        InterfaceC2338571GZg interfaceC2338571GZg;
        if (!TextUtils.isEmpty(str) && (interfaceC2338571GZg = this.LIZIZ) != null) {
            final C2368761HhH c2368761HhH = new C2368761HhH(this, f3, f4, f, f2, i, i2, i3);
            ((C2338561GZf) interfaceC2338571GZg).LIZ.a.mSvgResourceManager.LIZIZ(str, new InterfaceC1904810zYi() { // from class: X.1HhG
                @Override // X.InterfaceC1904810zYi
                public final void onFailed() {
                    c2368761HhH.getClass();
                }

                @Override // X.InterfaceC1904810zYi
                public final void onSuccess(Bitmap bitmap) {
                    SVGRenderEngine sVGRenderEngine;
                    float[] fArrCalculateViewBoxTransform;
                    C2368761HhH c2368761HhH2 = (C2368761HhH) c2368761HhH;
                    c2368761HhH2.getClass();
                    if (bitmap != null) {
                        float width = bitmap.getWidth();
                        float height = bitmap.getHeight();
                        float f5 = c2368761HhH2.LIZ;
                        if (f5 > 0.0f) {
                            float f6 = c2368761HhH2.LIZIZ;
                            if (f6 > 0.0f && width > 0.0f && height > 0.0f && (sVGRenderEngine = c2368761HhH2.LJII.mSVGRenderEngineNG) != null && (fArrCalculateViewBoxTransform = sVGRenderEngine.calculateViewBoxTransform(c2368761HhH2.LIZJ, c2368761HhH2.LIZLLL, f5, f6, 0.0f, 0.0f, width, height, c2368761HhH2.LJ, c2368761HhH2.LJFF, c2368761HhH2.LJI)) != null && fArrCalculateViewBoxTransform.length == 6 && c2368761HhH2.LJII.mPictureCanvas != null) {
                                float[] fArr = {fArrCalculateViewBoxTransform[0], fArrCalculateViewBoxTransform[2], fArrCalculateViewBoxTransform[4], fArrCalculateViewBoxTransform[1], fArrCalculateViewBoxTransform[3], fArrCalculateViewBoxTransform[5], 0.0f, 0.0f, 1.0f};
                                Matrix matrix = new Matrix();
                                matrix.setValues(fArr);
                                c2368761HhH2.LJII.mPictureCanvas.concat(matrix);
                                c2368761HhH2.LJII.mPictureCanvas.drawBitmap(bitmap, 0.0f, 0.0f, new Paint(2));
                            }
                        }
                    }
                }
            });
        }
    }
}
