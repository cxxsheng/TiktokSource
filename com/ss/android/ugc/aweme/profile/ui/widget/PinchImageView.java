package com.ss.android.ugc.aweme.profile.ui.widget;

import X.C10MU;
import X.C1APV;
import X.C1APX;
import X.C1APY;
import X.C1APZ;
import android.animation.ValueAnimator;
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
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.ui.ProfileCoverPreviewActivity;
import com.ss.android.ugc.aweme.profile.ui.widget.PinchImageView;

/* loaded from: classes42.dex */
public class PinchImageView extends AppCompatImageView {
    public boolean a;
    public Rect b;
    public boolean c;
    public boolean d;
    public float e;
    public boolean f;
    public boolean g;
    public boolean h;
    public final int i;
    public C10MU j;
    public View.OnClickListener k;
    public View.OnLongClickListener l;

    /* renamed from: m, reason: collision with root package name */
    public final Matrix f11919m;
    public int n;
    public int o;
    public final PointF p;
    public final PointF q;
    public float r;
    public C1APY s;

    /* renamed from: t, reason: collision with root package name */
    public C1APZ f11920t;
    public C1APX u;
    public final GestureDetector v;

    public final void LJ() {
    }

    public RectF getMask() {
        return null;
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
    }

    public int getPinchMode() {
        return this.n;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    public final void LIZJ() {
        C1APY c1apy = this.s;
        if (c1apy != null) {
            c1apy.cancel();
            this.s = null;
        }
        C1APZ c1apz = this.f11920t;
        if (c1apz != null) {
            c1apz.cancel();
            this.f11920t = null;
        }
        C1APX c1apx = this.u;
        if (c1apx != null) {
            c1apx.cancel();
            this.u = null;
        }
    }

    public final void LJIIL() {
        this.f11919m.reset();
        LJ();
        this.n = 0;
        this.p.set(0.0f, 0.0f);
        this.q.set(0.0f, 0.0f);
        this.r = 0.0f;
        LIZJ();
        invalidate();
    }

    public float getBottomDistance() {
        RectF rectFLIZJ = C1APV.LIZIZ.LIZJ();
        LJIIIIZZ(rectFLIZJ);
        float bottom = getBottom() - rectFLIZJ.bottom;
        C1APV.LJ(rectFLIZJ);
        return bottom;
    }

    public float getTopDistance() {
        RectF rectFLIZJ = C1APV.LIZIZ.LIZJ();
        LJIIIIZZ(rectFLIZJ);
        float f = -rectFLIZJ.top;
        C1APV.LJ(rectFLIZJ);
        return f;
    }

    public final boolean LJIIJJI() {
        if (getDrawable() != null && getDrawable().getIntrinsicWidth() > 0 && getDrawable().getIntrinsicHeight() > 0 && getWidth() > 0 && getHeight() > 0) {
            return true;
        }
        return false;
    }

    private float getMinScale() {
        if (LJIIJJI() && this.b != null) {
            float intrinsicWidth = getDrawable().getIntrinsicWidth() / getDrawable().getIntrinsicHeight();
            float width = getWidth() / getHeight();
            if (intrinsicWidth >= this.b.width() / this.b.height() && intrinsicWidth >= width) {
                return this.b.height() / (getWidth() / intrinsicWidth);
            }
            return (this.b.width() / getWidth()) * (getWidth() / (C1APV.LIZ(LJIIJ(null))[0] * getDrawable().getIntrinsicWidth()));
        }
        return 1.0f;
    }

    public float getMaxScale() {
        float f;
        float height;
        int intrinsicHeight;
        float f2 = this.e;
        if (f2 != -1.0f) {
            return f2 * getMinScale();
        }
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

    /* JADX WARN: Removed duplicated region for block: B:28:0x0067 A[PHI: r5 r6
      0x0067: PHI (r5v2 float) = (r5v1 float), (r5v3 float) binds: [B:40:0x00b1, B:27:0x0065] A[DONT_GENERATE, DONT_INLINE]
      0x0067: PHI (r6v5 float) = (r6v4 float), (r6v6 float) binds: [B:40:0x00b1, B:27:0x0065] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILLIIL() {
        /*
            Method dump skipped, instructions count: 195
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.ui.widget.PinchImageView.LJIILLIIL():void");
    }

    public void setCanDoubleTap(boolean z) {
        this.g = z;
    }

    public void setCanScale(boolean z) {
        this.f = z;
    }

    public void setMaxScale(float f) {
        this.e = f;
    }

    public void setMoveAnimListener(C10MU c10mu) {
        this.j = c10mu;
    }

    public void setNeedScaleToMin(boolean z) {
        this.c = z;
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.k = onClickListener;
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.l = onLongClickListener;
    }

    public void setmEnableOverMoveAnim(boolean z) {
        this.h = z;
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
        Matrix matrixLIZJ = C1APV.LIZJ();
        LJIIJ(matrixLIZJ).postConcat(this.f11919m);
        rectF.set(0.0f, 0.0f, getDrawable().getIntrinsicWidth(), getDrawable().getIntrinsicHeight());
        matrixLIZJ.mapRect(rectF);
        C1APV.LIZIZ(matrixLIZJ);
        return rectF;
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i) {
        if (this.n == 2) {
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
        if (this.n == 2) {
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

    public final Matrix LJIIJ(Matrix matrix) {
        if (matrix == null) {
            matrix = new Matrix();
        } else {
            matrix.reset();
        }
        if (LJIIJJI()) {
            RectF rectFLJFF = C1APV.LJFF(getDrawable().getIntrinsicWidth(), getDrawable().getIntrinsicHeight());
            RectF rectFLJFF2 = C1APV.LJFF(getWidth(), getHeight());
            matrix.setRectToRect(rectFLJFF, rectFLJFF2, Matrix.ScaleToFit.CENTER);
            C1APV.LJ(rectFLJFF2);
            C1APV.LJ(rectFLJFF);
        }
        return matrix;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        int width;
        float f2;
        int height;
        if (LJIIJJI()) {
            if (this.c && !this.d && this.b != null) {
                if (LJIIJJI()) {
                    Matrix matrixLIZJ = C1APV.LIZJ();
                    LJIIJ(matrixLIZJ).postConcat(this.f11919m);
                    boolean z = false;
                    float f3 = C1APV.LIZ(this.f11919m)[0];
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
                    Matrix matrixLIZLLL = C1APV.LIZLLL(matrixLIZJ);
                    PointF pointF = this.p;
                    matrixLIZLLL.postScale(minScale, minScale, pointF.x, pointF.y);
                    RectF rectFLJFF = C1APV.LJFF(getDrawable().getIntrinsicWidth(), getDrawable().getIntrinsicHeight());
                    matrixLIZLLL.mapRect(rectFLJFF);
                    float f6 = ((f + f4) / 2.0f) - ((rectFLJFF.left + rectFLJFF.right) / 2.0f);
                    float f7 = ((f2 + f5) / 2.0f) - ((rectFLJFF.top + rectFLJFF.bottom) / 2.0f);
                    if (f6 != 0.0f || f7 != 0.0f || z) {
                        Matrix matrixLIZLLL2 = C1APV.LIZLLL(this.f11919m);
                        PointF pointF2 = this.p;
                        matrixLIZLLL2.postScale(minScale, minScale, pointF2.x, pointF2.y);
                        matrixLIZLLL2.postTranslate(f6, f7);
                        this.f11919m.set(matrixLIZLLL2);
                        C1APV.LIZIZ(matrixLIZLLL2);
                    }
                    C1APV.LJ(rectFLJFF);
                    C1APV.LIZIZ(matrixLIZLLL);
                    C1APV.LIZIZ(matrixLIZJ);
                }
                this.d = true;
            }
            Matrix matrixLIZJ2 = C1APV.LIZJ();
            Matrix matrixLJIIJ = LJIIJ(matrixLIZJ2);
            matrixLJIIJ.postConcat(this.f11919m);
            setImageMatrix(matrixLJIIJ);
            C1APV.LIZIZ(matrixLIZJ2);
        }
        super.onDraw(canvas);
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x0212  */
    @Override // androidx.appcompat.widget.AppCompatImageView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r18) {
        /*
            Method dump skipped, instructions count: 694
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.ui.widget.PinchImageView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public PinchImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.e = -1.0f;
        this.f = true;
        this.g = true;
        this.i = PandaViewUtils.LJIIL(30.0f);
        this.f11919m = new Matrix();
        this.n = 0;
        this.p = new PointF();
        this.q = new PointF();
        this.r = 0.0f;
        this.v = new GestureDetector(getContext(), new GestureDetector.SimpleOnGestureListener() { // from class: X.1APW
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final void onLongPress(MotionEvent motionEvent) {
                PinchImageView pinchImageView = this.a;
                View.OnLongClickListener onLongClickListener = pinchImageView.l;
                if (onLongClickListener != null) {
                    onLongClickListener.onLongClick(pinchImageView);
                }
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
                PinchImageView pinchImageView = this.a;
                View.OnClickListener onClickListener = pinchImageView.k;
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
                if (pinchImageView.n == 1) {
                    C1APY c1apy = pinchImageView.s;
                    if (c1apy == null || !c1apy.isRunning()) {
                        PinchImageView pinchImageView2 = this.a;
                        float x = motionEvent.getX();
                        float y = motionEvent.getY();
                        if (pinchImageView2.LJIIJJI() && pinchImageView2.g) {
                            Matrix matrixLIZJ = C1APV.LIZJ();
                            pinchImageView2.LJIIJ(matrixLIZJ);
                            float f5 = C1APV.LIZ(matrixLIZJ)[0];
                            float f6 = C1APV.LIZ(pinchImageView2.f11919m)[0] * f5;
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
                            Matrix matrixLIZLLL = C1APV.LIZLLL(pinchImageView2.f11919m);
                            float f11 = f5 / f6;
                            matrixLIZLLL.postScale(f11, f11, x, y);
                            float f12 = f9 / 2.0f;
                            float f13 = f10 / 2.0f;
                            matrixLIZLLL.postTranslate(f12 - x, f13 - y);
                            Matrix matrixLIZLLL2 = C1APV.LIZLLL(matrixLIZJ);
                            matrixLIZLLL2.postConcat(matrixLIZLLL);
                            RectF rectFLJFF = C1APV.LJFF(pinchImageView2.getDrawable().getIntrinsicWidth(), pinchImageView2.getDrawable().getIntrinsicHeight());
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
                            C1APY c1apy2 = new C1APY(pinchImageView2, pinchImageView2.f11919m, matrixLIZLLL, 0);
                            pinchImageView2.s = c1apy2;
                            c1apy2.start();
                            C1APV.LJ(rectFLJFF);
                            C1APV.LIZIZ(matrixLIZLLL2);
                            C1APV.LIZIZ(matrixLIZLLL);
                            C1APV.LIZIZ(matrixLIZJ);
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
                C1APY c1apy;
                C1APX c1apx;
                boolean z;
                boolean z2;
                boolean z3 = false;
                float f3 = C1APV.LIZ(this.a.f11919m)[0];
                PinchImageView pinchImageView = this.a;
                if (pinchImageView.n == 0 && pinchImageView.h && Math.abs(f2) > 0.0f && f3 == 1.0f) {
                    if (Math.abs(f) > 500.0f) {
                        z = true;
                    } else {
                        z = false;
                    }
                    PinchImageView pinchImageView2 = this.a;
                    if (pinchImageView2.j != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z & z2) {
                        pinchImageView2.LIZJ();
                        C10MT c10mt = (C10MT) this.a.j;
                        ValueAnimator valueAnimator = c10mt.LIZ.v;
                        if (valueAnimator == null || !valueAnimator.isRunning()) {
                            ProfileCoverPreviewActivity profileCoverPreviewActivity = c10mt.LIZ;
                            if (f2 <= 0.0f) {
                                z3 = true;
                            }
                            profileCoverPreviewActivity.X3(z3);
                        }
                        return true;
                    }
                    pinchImageView2.LJIILLIIL();
                    return true;
                }
                PinchImageView pinchImageView3 = this.a;
                if (pinchImageView3.n == 0 && (((c1apy = pinchImageView3.s) == null || !c1apy.isRunning()) && ((c1apx = this.a.u) == null || !c1apx.isRunning()))) {
                    PinchImageView pinchImageView4 = this.a;
                    if (pinchImageView4.LJIIJJI()) {
                        pinchImageView4.LIZJ();
                        C1APZ c1apz = new C1APZ(pinchImageView4, f / 60.0f, f2 / 60.0f);
                        pinchImageView4.f11920t = c1apz;
                        c1apz.start();
                    }
                }
                return true;
            }
        });
        super.setScaleType(ImageView.ScaleType.MATRIX);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00ee  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIZILJ(float r14, float r15) {
        /*
            Method dump skipped, instructions count: 271
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.ui.widget.PinchImageView.LJIIZILJ(float, float):boolean");
    }

    public final void LJIILIIL(float f, float f2, float f3, float f4) {
        float[] fArr;
        float f5 = f - f3;
        float f6 = f2 - f4;
        this.r = C1APV.LIZ(this.f11919m)[0] / ((float) Math.sqrt((f5 * f5) + (f6 * f6)));
        float[] fArr2 = {(f + f3) / 2.0f, (f2 + f4) / 2.0f};
        Matrix matrix = this.f11919m;
        if (matrix != null) {
            fArr = new float[2];
            Matrix matrixLIZJ = C1APV.LIZJ();
            matrix.invert(matrixLIZJ);
            matrixLIZJ.mapPoints(fArr, fArr2);
            C1APV.LIZIZ(matrixLIZJ);
        } else {
            fArr = new float[2];
        }
        this.q.set(fArr[0], fArr[1]);
    }
}
