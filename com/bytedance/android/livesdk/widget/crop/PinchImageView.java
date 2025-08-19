package com.bytedance.android.livesdk.widget.crop;

import X.C183U;
import X.C1APO;
import X.C1APQ;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import com.bytedance.android.livesdk.widget.crop.PinchImageView;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;

/* loaded from: classes42.dex */
public class PinchImageView extends AppCompatImageView {
    public boolean a;
    public Rect b;
    public boolean c;
    public boolean d;
    public View.OnClickListener e;
    public View.OnLongClickListener f;
    public final Matrix g;
    public int h;
    public int i;
    public final PointF j;
    public final PointF k;
    public float l;

    /* renamed from: m, reason: collision with root package name */
    public C1APQ f6953m;
    public C183U n;
    public final GestureDetector o;

    public final void LJ() {
    }

    public RectF getMask() {
        return null;
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
    }

    public int getPinchMode() {
        return this.h;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    public final void LIZJ() {
        C1APQ c1apq = this.f6953m;
        if (c1apq != null) {
            c1apq.cancel();
            this.f6953m = null;
        }
        C183U c183u = this.n;
        if (c183u != null) {
            c183u.cancel();
            this.n = null;
        }
    }

    public final boolean LJIIJJI() {
        if (getDrawable() != null && getDrawable().getIntrinsicWidth() > 0 && getDrawable().getIntrinsicHeight() > 0 && getWidth() > 0 && getHeight() > 0) {
            return true;
        }
        return false;
    }

    public final void LJIIL() {
        if (this.c) {
            LJIILLIIL();
        } else {
            this.g.reset();
            LJ();
        }
        this.h = 0;
        this.j.set(0.0f, 0.0f);
        this.k.set(0.0f, 0.0f);
        this.l = 0.0f;
        LIZJ();
        invalidate();
    }

    private float getMinScale() {
        if (LJIIJJI() && this.b != null) {
            float intrinsicWidth = getDrawable().getIntrinsicWidth() / getDrawable().getIntrinsicHeight();
            float width = getWidth() / getHeight();
            if (intrinsicWidth >= this.b.width() / this.b.height() && intrinsicWidth >= width) {
                return this.b.height() / (getWidth() / intrinsicWidth);
            }
            return (this.b.width() / getWidth()) * (getWidth() / (C1APO.LIZ(LJIIJ(null))[0] * getDrawable().getIntrinsicWidth()));
        }
        return 1.0f;
    }

    public float getMaxScale() {
        float f;
        float height;
        int intrinsicHeight;
        if (LJIIJJI()) {
            if (getDrawable().getIntrinsicWidth() / getDrawable().getIntrinsicHeight() < getWidth() / getHeight()) {
                height = getWidth();
                intrinsicHeight = getDrawable().getIntrinsicWidth();
            } else {
                height = getHeight();
                intrinsicHeight = getDrawable().getIntrinsicHeight();
            }
            f = height / intrinsicHeight;
        } else {
            f = 4.0f;
        }
        return Math.max(f, 4.0f);
    }

    public final void LJIILLIIL() {
        float f;
        int width;
        float f2;
        int height;
        if (!LJIIJJI()) {
            return;
        }
        Matrix matrixLIZJ = C1APO.LIZJ();
        LJIIJ(matrixLIZJ).postConcat(this.g);
        boolean z = false;
        float f3 = C1APO.LIZ(this.g)[0];
        if (this.a) {
            f = this.b.left;
            width = this.b.right;
        } else {
            f = 0.0f;
            width = getWidth();
        }
        float f4 = width;
        if (this.a) {
            f2 = this.b.top;
            height = this.b.bottom;
        } else {
            f2 = 0.0f;
            height = getHeight();
        }
        float f5 = height;
        float minScale = getMinScale() / f3;
        if (minScale != 1.0f) {
            z = true;
        }
        Matrix matrixLIZLLL = C1APO.LIZLLL(matrixLIZJ);
        PointF pointF = this.j;
        matrixLIZLLL.postScale(minScale, minScale, pointF.x, pointF.y);
        RectF rectFLJFF = C1APO.LJFF(getDrawable().getIntrinsicWidth(), getDrawable().getIntrinsicHeight());
        matrixLIZLLL.mapRect(rectFLJFF);
        float f6 = ((f + f4) / 2.0f) - ((rectFLJFF.left + rectFLJFF.right) / 2.0f);
        float f7 = ((f2 + f5) / 2.0f) - ((rectFLJFF.top + rectFLJFF.bottom) / 2.0f);
        if (f6 != 0.0f || f7 != 0.0f || z) {
            Matrix matrixLIZLLL2 = C1APO.LIZLLL(this.g);
            PointF pointF2 = this.j;
            matrixLIZLLL2.postScale(minScale, minScale, pointF2.x, pointF2.y);
            matrixLIZLLL2.postTranslate(f6, f7);
            this.g.set(matrixLIZLLL2);
            C1APO.LIZIZ(matrixLIZLLL2);
        }
        C1APO.LJ(rectFLJFF);
        C1APO.LIZIZ(matrixLIZLLL);
        C1APO.LIZIZ(matrixLIZJ);
    }

    public void setNeedScaleToMin(boolean z) {
        this.c = z;
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.e = onClickListener;
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f = onLongClickListener;
    }

    public void setDisplayWindowRect(Rect rect) {
        this.b = rect;
        if (rect != null) {
            this.a = true;
        }
    }

    public final RectF LJIIIIZZ(RectF rectF) {
        if (rectF == null) {
            rectF = new RectF();
        } else {
            rectF.setEmpty();
        }
        if (!LJIIJJI()) {
            return rectF;
        }
        Matrix matrixLIZJ = C1APO.LIZJ();
        LJIIJ(matrixLIZJ).postConcat(this.g);
        rectF.set(0.0f, 0.0f, getDrawable().getIntrinsicWidth(), getDrawable().getIntrinsicHeight());
        matrixLIZJ.mapRect(rectF);
        C1APO.LIZIZ(matrixLIZJ);
        return rectF;
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i) {
        if (this.h == 2) {
            return true;
        }
        RectF rectFLJIIIIZZ = LJIIIIZZ(null);
        if (rectFLJIIIIZZ.isEmpty()) {
            return false;
        }
        if (i > 0) {
            if (rectFLJIIIIZZ.right > getWidth()) {
                return true;
            }
            return false;
        }
        if (rectFLJIIIIZZ.left < 0.0f) {
            return true;
        }
        return false;
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i) {
        if (this.h == 2) {
            return true;
        }
        RectF rectFLJIIIIZZ = LJIIIIZZ(null);
        if (rectFLJIIIIZZ.isEmpty()) {
            return false;
        }
        if (i > 0) {
            if (rectFLJIIIIZZ.bottom > getHeight()) {
                return true;
            }
            return false;
        }
        if (rectFLJIIIIZZ.top < 0.0f) {
            return true;
        }
        return false;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        if (LJIIJJI()) {
            if (this.c && !this.d && this.b != null) {
                LJIILLIIL();
                this.d = true;
            }
            Matrix matrixLIZJ = C1APO.LIZJ();
            Matrix matrixLJIIJ = LJIIJ(matrixLIZJ);
            matrixLJIIJ.postConcat(this.g);
            setImageMatrix(matrixLJIIJ);
            C1APO.LIZIZ(matrixLIZJ);
        }
        super.onDraw(canvas);
    }

    public final Matrix LJIIJ(Matrix matrix) {
        if (matrix == null) {
            matrix = new Matrix();
        } else {
            matrix.reset();
        }
        if (LJIIJJI()) {
            RectF rectFLJFF = C1APO.LJFF(getDrawable().getIntrinsicWidth(), getDrawable().getIntrinsicHeight());
            RectF rectFLJFF2 = C1APO.LJFF(getWidth(), getHeight());
            matrix.setRectToRect(rectFLJFF, rectFLJFF2, Matrix.ScaleToFit.CENTER);
            C1APO.LJ(rectFLJFF2);
            C1APO.LJ(rectFLJFF);
        }
        return matrix;
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x020e  */
    @Override // androidx.appcompat.widget.AppCompatImageView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r18) {
        /*
            Method dump skipped, instructions count: 683
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.widget.crop.PinchImageView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public PinchImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.g = new Matrix();
        this.h = 0;
        this.j = new PointF();
        this.k = new PointF();
        this.l = 0.0f;
        this.o = new GestureDetector(getContext(), new GestureDetector.SimpleOnGestureListener() { // from class: X.1APP
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final void onLongPress(MotionEvent motionEvent) {
                PinchImageView pinchImageView = this.a;
                View.OnLongClickListener onLongClickListener = pinchImageView.f;
                if (onLongClickListener != null) {
                    onLongClickListener.onLongClick(pinchImageView);
                }
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
                PinchImageView pinchImageView = this.a;
                View.OnClickListener onClickListener = pinchImageView.e;
                if (onClickListener != null) {
                    onClickListener.onClick(pinchImageView);
                    return true;
                }
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public final boolean onDoubleTap(MotionEvent motionEvent) {
                float f;
                int width;
                float f2;
                int height;
                int width2;
                int height2;
                float maxScale;
                float f3;
                float f4;
                PinchImageView pinchImageView = this.a;
                if (pinchImageView.h == 1) {
                    C1APQ c1apq = pinchImageView.f6953m;
                    if (c1apq == null || !c1apq.isRunning()) {
                        PinchImageView pinchImageView2 = this.a;
                        float x = motionEvent.getX();
                        float y = motionEvent.getY();
                        if (pinchImageView2.LJIIJJI()) {
                            Matrix matrixLIZJ = C1APO.LIZJ();
                            pinchImageView2.LJIIJ(matrixLIZJ);
                            float f5 = C1APO.LIZ(matrixLIZJ)[0];
                            float f6 = C1APO.LIZ(pinchImageView2.g)[0] * f5;
                            if (pinchImageView2.a) {
                                f = pinchImageView2.b.left;
                                width = pinchImageView2.b.right;
                            } else {
                                f = 0.0f;
                                width = pinchImageView2.getWidth();
                            }
                            float f7 = width;
                            if (pinchImageView2.a) {
                                f2 = pinchImageView2.b.top;
                                height = pinchImageView2.b.bottom;
                            } else {
                                f2 = 0.0f;
                                height = pinchImageView2.getHeight();
                            }
                            float f8 = height;
                            if (pinchImageView2.a) {
                                width2 = pinchImageView2.b.width();
                            } else {
                                width2 = pinchImageView2.getWidth();
                            }
                            float f9 = width2;
                            if (pinchImageView2.a) {
                                height2 = pinchImageView2.b.height();
                            } else {
                                height2 = pinchImageView2.getHeight();
                            }
                            float f10 = height2;
                            float maxScale2 = pinchImageView2.getMaxScale();
                            if (f6 < pinchImageView2.getMaxScale()) {
                                maxScale = pinchImageView2.getMaxScale();
                            } else {
                                maxScale = f5;
                            }
                            if (maxScale <= maxScale2) {
                                maxScale2 = maxScale;
                            }
                            if (maxScale2 >= f5) {
                                f5 = maxScale2;
                            }
                            Matrix matrixLIZLLL = C1APO.LIZLLL(pinchImageView2.g);
                            float f11 = f5 / f6;
                            matrixLIZLLL.postScale(f11, f11, x, y);
                            float f12 = f9 / 2.0f;
                            float f13 = f10 / 2.0f;
                            matrixLIZLLL.postTranslate(f12 - x, f13 - y);
                            Matrix matrixLIZLLL2 = C1APO.LIZLLL(matrixLIZJ);
                            matrixLIZLLL2.postConcat(matrixLIZLLL);
                            RectF rectFLJFF = C1APO.LJFF(pinchImageView2.getDrawable().getIntrinsicWidth(), pinchImageView2.getDrawable().getIntrinsicHeight());
                            matrixLIZLLL2.mapRect(rectFLJFF);
                            float f14 = rectFLJFF.right;
                            float f15 = rectFLJFF.left;
                            if (f14 - f15 < f9) {
                                f3 = f12 - ((f14 + f15) / 2.0f);
                            } else if (f15 > f) {
                                f3 = f - f15;
                            } else if (f14 < f7) {
                                f3 = f7 - f14;
                            } else {
                                f3 = 0.0f;
                            }
                            float f16 = rectFLJFF.bottom;
                            float f17 = rectFLJFF.top;
                            if (f16 - f17 < f10) {
                                f4 = f13 - ((f16 + f17) / 2.0f);
                            } else if (f17 > f2) {
                                f4 = f2 - f17;
                            } else if (f16 < f8) {
                                f4 = f8 - f16;
                            } else {
                                f4 = 0.0f;
                            }
                            matrixLIZLLL.postTranslate(f3, f4);
                            pinchImageView2.LIZJ();
                            C1APQ c1apq2 = new C1APQ(pinchImageView2, pinchImageView2.g, matrixLIZLLL);
                            pinchImageView2.f6953m = c1apq2;
                            c1apq2.start();
                            C1APO.LJ(rectFLJFF);
                            C1APO.LIZIZ(matrixLIZLLL2);
                            C1APO.LIZIZ(matrixLIZLLL);
                            C1APO.LIZIZ(matrixLIZJ);
                            return true;
                        }
                        return true;
                    }
                    return true;
                }
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                PinchImageView pinchImageView = this.a;
                if (pinchImageView.h == 0) {
                    C1APQ c1apq = pinchImageView.f6953m;
                    if (c1apq == null || !c1apq.isRunning()) {
                        PinchImageView pinchImageView2 = this.a;
                        if (pinchImageView2.LJIIJJI()) {
                            pinchImageView2.LIZJ();
                            C183U c183u = new C183U(pinchImageView2, f / 60.0f, f2 / 60.0f);
                            pinchImageView2.n = c183u;
                            c183u.start();
                            return true;
                        }
                        return true;
                    }
                    return true;
                }
                return true;
            }
        });
        super.setScaleType(ImageView.ScaleType.MATRIX);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIZILJ(float r13, float r14) {
        /*
            r12 = this;
            boolean r0 = r12.LJIIJJI()
            r11 = 0
            if (r0 != 0) goto L8
            return r11
        L8:
            X.1APN r0 = X.C1APO.LIZIZ
            java.lang.Object r1 = r0.LIZJ()
            android.graphics.RectF r1 = (android.graphics.RectF) r1
            r12.LJIIIIZZ(r1)
            boolean r0 = r12.a
            r10 = 0
            if (r0 == 0) goto Lb9
            android.graphics.Rect r0 = r12.b
            int r0 = r0.left
            float r8 = (float) r0
            android.graphics.Rect r0 = r12.b
            int r0 = r0.right
        L21:
            float r5 = (float) r0
            boolean r0 = r12.a
            if (r0 == 0) goto Lb2
            android.graphics.Rect r0 = r12.b
            int r0 = r0.top
            float r3 = (float) r0
            android.graphics.Rect r0 = r12.b
            int r0 = r0.bottom
        L2f:
            float r2 = (float) r0
            boolean r0 = r12.a
            if (r0 == 0) goto Lad
            android.graphics.Rect r0 = r12.b
            int r0 = r0.width()
        L3a:
            float r9 = (float) r0
            boolean r0 = r12.a
            if (r0 == 0) goto La8
            android.graphics.Rect r0 = r12.b
            int r0 = r0.height()
        L45:
            float r6 = (float) r0
            float r4 = r1.right
            float r7 = r1.left
            float r0 = r4 - r7
            int r0 = (r0 > r9 ? 1 : (r0 == r9 ? 0 : -1))
            if (r0 < 0) goto La6
            float r0 = r7 + r13
            int r0 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
            if (r0 <= 0) goto L99
            int r0 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
            if (r0 >= 0) goto La6
            float r13 = r8 - r7
        L5c:
            float r5 = r1.bottom
            float r4 = r1.top
            float r0 = r5 - r4
            int r0 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r0 < 0) goto L97
            float r0 = r4 + r14
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 <= 0) goto L8a
            int r0 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r0 >= 0) goto L97
            float r14 = r3 - r4
        L72:
            X.C1APO.LJ(r1)
            android.graphics.Matrix r0 = r12.g
            r0.postTranslate(r13, r14)
            r12.LJ()
            r12.invalidate()
            int r0 = (r13 > r10 ? 1 : (r13 == r10 ? 0 : -1))
            if (r0 != 0) goto L88
            int r0 = (r14 > r10 ? 1 : (r14 == r10 ? 0 : -1))
            if (r0 == 0) goto L89
        L88:
            r11 = 1
        L89:
            return r11
        L8a:
            float r0 = r5 + r14
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 >= 0) goto L72
            int r0 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r0 <= 0) goto L97
            float r14 = r2 - r5
            goto L72
        L97:
            r14 = 0
            goto L72
        L99:
            float r0 = r4 + r13
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 >= 0) goto L5c
            int r0 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r0 <= 0) goto La6
            float r13 = r5 - r4
            goto L5c
        La6:
            r13 = 0
            goto L5c
        La8:
            int r0 = r12.getHeight()
            goto L45
        Lad:
            int r0 = r12.getWidth()
            goto L3a
        Lb2:
            r3 = 0
            int r0 = r12.getHeight()
            goto L2f
        Lb9:
            r8 = 0
            int r0 = r12.getWidth()
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.widget.crop.PinchImageView.LJIIZILJ(float, float):boolean");
    }

    public final void LJIILIIL(float f, float f2, float f3, float f4) {
        float[] fArr;
        float f5 = f - f3;
        float f6 = f2 - f4;
        this.l = C1APO.LIZ(this.g)[0] / ((float) Math.sqrt((f5 * f5) + (f6 * f6)));
        float[] fArr2 = {(f + f3) / 2.0f, (f2 + f4) / 2.0f};
        Matrix matrix = this.g;
        if (matrix != null) {
            fArr = new float[2];
            Matrix matrixLIZJ = C1APO.LIZJ();
            matrix.invert(matrixLIZJ);
            matrixLIZJ.mapPoints(fArr, fArr2);
            C1APO.LIZIZ(matrixLIZJ);
        } else {
            fArr = new float[2];
        }
        this.k.set(fArr[0], fArr[1]);
    }
}
