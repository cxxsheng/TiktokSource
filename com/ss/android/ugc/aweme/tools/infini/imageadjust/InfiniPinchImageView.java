package com.ss.android.ugc.aweme.tools.infini.imageadjust;

import X.C1AP3;
import X.C1AP6;
import X.C2182931AOq;
import X.C2182961AOt;
import X.C2182991AOw;
import X.InterfaceC2182861AOj;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import com.ss.android.ugc.aweme.tools.infini.imageadjust.InfiniPinchImageView;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class InfiniPinchImageView extends AppCompatImageView {
    public boolean a;
    public Rect b;
    public boolean c;
    public boolean d;
    public float e;
    public InterfaceC2182861AOj f;
    public boolean g;
    public RectF h;
    public final Matrix i;
    public int j;
    public boolean k;
    public final PointF l;

    /* renamed from: m, reason: collision with root package name */
    public final PointF f13391m;
    public float n;
    public C2182961AOt o;
    public C2182931AOq p;
    public final GestureDetector q;

    public final RectF getMask() {
        return null;
    }

    public final void setImageFirstInitFinishedListener(C1AP6 imageFirstInitFinishedListener) {
        Intrinsics.checkNotNullParameter(imageFirstInitFinishedListener, "imageFirstInitFinishedListener");
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        Intrinsics.checkNotNullParameter(scaleType, "scaleType");
    }

    public final boolean getFirstInit() {
        return this.g;
    }

    public final RectF getFirstInitRect() {
        return this.h;
    }

    public final boolean getNeedClear() {
        return this.k;
    }

    public final int getPinchMode() {
        return this.j;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    public final float getCurrentScale() {
        Matrix matrixLIZJ = C2182991AOw.LIZJ();
        LJ(matrixLIZJ);
        return C2182991AOw.LIZ(matrixLIZJ)[0];
    }

    public final void LIZJ() {
        C2182961AOt c2182961AOt = this.o;
        if (c2182961AOt != null) {
            Intrinsics.checkNotNull(c2182961AOt);
            c2182961AOt.cancel();
            this.o = null;
        }
        C2182931AOq c2182931AOq = this.p;
        if (c2182931AOq != null) {
            Intrinsics.checkNotNull(c2182931AOq);
            c2182931AOq.cancel();
            this.p = null;
        }
    }

    private final float getMaxScale() {
        if (!LJIIJ()) {
            return 4.0f;
        }
        Rect rect = this.b;
        Intrinsics.checkNotNull(rect);
        int iWidth = rect.width() / getDrawable().getIntrinsicWidth();
        Intrinsics.checkNotNull(this.b);
        return Math.max(iWidth, r0.height() / getDrawable().getIntrinsicHeight()) + 4.0f;
    }

    private final float getMinScale() {
        if (!LJIIJ()) {
            return 1.0f;
        }
        Intrinsics.checkNotNull(this.b);
        float fWidth = r0.width() / getDrawable().getIntrinsicWidth();
        Intrinsics.checkNotNull(this.b);
        return Math.max(fWidth, r0.height() / getDrawable().getIntrinsicHeight());
    }

    public final boolean LJIIJ() {
        if (getDrawable() != null && getDrawable().getIntrinsicWidth() > 0 && getDrawable().getIntrinsicHeight() > 0 && getWidth() > 0 && getHeight() > 0 && this.b != null) {
            return true;
        }
        return false;
    }

    public final void LJIIJJI() {
        float f;
        int width;
        float f2;
        int height;
        int width2;
        int height2;
        float minScale;
        boolean z;
        float f3;
        float f4;
        LIZJ();
        if (this.b != null) {
            Matrix matrixLIZJ = C2182991AOw.LIZJ();
            LJ(matrixLIZJ);
            float f5 = C2182991AOw.LIZ(matrixLIZJ)[0];
            C2182991AOw.LIZ(this.i);
            if (this.a) {
                Rect rect = this.b;
                Intrinsics.checkNotNull(rect);
                f = rect.left;
            } else {
                f = 0.0f;
            }
            if (this.a) {
                Rect rect2 = this.b;
                Intrinsics.checkNotNull(rect2);
                width = rect2.right;
            } else {
                width = getWidth();
            }
            float f6 = width;
            if (this.a) {
                Rect rect3 = this.b;
                Intrinsics.checkNotNull(rect3);
                f2 = rect3.top;
            } else {
                f2 = 0.0f;
            }
            if (this.a) {
                Rect rect4 = this.b;
                Intrinsics.checkNotNull(rect4);
                height = rect4.bottom;
            } else {
                height = getHeight();
            }
            float f7 = height;
            if (this.a) {
                Rect rect5 = this.b;
                Intrinsics.checkNotNull(rect5);
                width2 = rect5.width();
            } else {
                width2 = getWidth();
            }
            float f8 = width2;
            if (this.a) {
                Rect rect6 = this.b;
                Intrinsics.checkNotNull(rect6);
                height2 = rect6.height();
            } else {
                height2 = getHeight();
            }
            float f9 = height2;
            if (f5 > getMaxScale()) {
                minScale = getMaxScale() / f5;
            } else {
                minScale = 1.0f;
            }
            if (f5 < getMinScale()) {
                minScale = getMinScale() / f5;
            }
            if (minScale == 1.0f) {
                z = true;
            } else {
                z = false;
            }
            boolean z2 = !z;
            Matrix matrixLIZLLL = C2182991AOw.LIZLLL(matrixLIZJ);
            PointF pointF = this.l;
            float f10 = pointF.x;
            if (f10 == 0.0f && pointF.y == 0.0f) {
                Rect rect7 = this.b;
                Intrinsics.checkNotNull(rect7);
                float fCenterX = rect7.centerX();
                Intrinsics.checkNotNull(this.b);
                matrixLIZLLL.postScale(minScale, minScale, fCenterX, r0.centerY());
            } else {
                matrixLIZLLL.postScale(minScale, minScale, f10, pointF.y);
            }
            RectF rectFLJ = C2182991AOw.LJ(getDrawable().getIntrinsicWidth(), getDrawable().getIntrinsicHeight());
            matrixLIZLLL.mapRect(rectFLJ);
            float f11 = rectFLJ.right;
            float f12 = rectFLJ.left;
            if (f11 - f12 < f8) {
                f3 = ((f + f6) / 2.0f) - ((f11 + f12) / 2.0f);
            } else if (f12 > f) {
                f3 = f - f12;
            } else if (f11 < f6) {
                f3 = f6 - f11;
            } else {
                f3 = 0.0f;
            }
            float f13 = rectFLJ.bottom;
            float f14 = rectFLJ.top;
            if (f13 - f14 < f9) {
                f4 = ((f2 + f7) / 2.0f) - ((f13 + f14) / 2.0f);
            } else if (f14 > f2) {
                f4 = f2 - f14;
            } else if (f13 < f7) {
                f4 = f7 - f13;
            } else {
                f4 = 0.0f;
            }
            if (f3 == 0.0f && f4 == 0.0f && !z2) {
                invalidate();
            } else {
                Matrix matrixLIZLLL2 = C2182991AOw.LIZLLL(this.i);
                PointF pointF2 = this.l;
                float f15 = pointF2.x;
                if (f15 == 0.0f && pointF2.y == 0.0f) {
                    Rect rect8 = this.b;
                    Intrinsics.checkNotNull(rect8);
                    float fCenterX2 = rect8.centerX();
                    Intrinsics.checkNotNull(this.b);
                    matrixLIZLLL2.postScale(minScale, minScale, fCenterX2, r0.centerY());
                } else {
                    matrixLIZLLL2.postScale(minScale, minScale, f15, pointF2.y);
                }
                matrixLIZLLL2.postTranslate(f3, f4);
                this.i.set(matrixLIZLLL2);
                invalidate();
            }
            C1AP3 c1ap3 = C2182991AOw.LIZIZ;
            if (((LinkedList) c1ap3.LIZIZ).size() < c1ap3.LIZ) {
                ((LinkedList) c1ap3.LIZIZ).offer(rectFLJ);
            }
            C2182991AOw.LIZIZ(matrixLIZLLL);
            C2182991AOw.LIZIZ(matrixLIZJ);
        }
    }

    public final void setFirstInit(boolean z) {
        this.g = z;
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
    }

    public final void setNeedClear(boolean z) {
        this.k = z;
    }

    public final void setNeedScaleToMin(boolean z) {
        this.c = z;
    }

    private final void setOuterMatrix(Matrix matrix) {
        this.i.set(matrix);
    }

    public final void setFirstInitRect(RectF rectF) {
        Intrinsics.checkNotNullParameter(rectF, "<set-?>");
        this.h = rectF;
    }

    public final void setScaleListener(InterfaceC2182861AOj scaleListener) {
        Intrinsics.checkNotNullParameter(scaleListener, "scaleListener");
        this.f = scaleListener;
    }

    public final void setDisplayWindowRect(Rect rect) {
        boolean z;
        this.b = rect;
        if (rect != null) {
            z = true;
        } else {
            z = false;
        }
        this.a = z;
    }

    public final RectF LJIIIIZZ(RectF rectF) {
        if (rectF == null) {
            rectF = new RectF();
        } else {
            rectF.setEmpty();
        }
        if (LJIIJ()) {
            Matrix matrixLIZJ = C2182991AOw.LIZJ();
            LJ(matrixLIZJ);
            rectF.set(0.0f, 0.0f, getDrawable().getIntrinsicWidth(), getDrawable().getIntrinsicHeight());
            matrixLIZJ.mapRect(rectF);
            C2182991AOw.LIZIZ(matrixLIZJ);
        }
        return rectF;
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i) {
        if (this.j == 2) {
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
        if (this.j == 2) {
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

    public final Matrix LJ(Matrix matrix) {
        Rect rect;
        float f;
        float fHeight;
        float fHeight2;
        Intrinsics.checkNotNullParameter(matrix, "matrix");
        matrix.reset();
        if (LJIIJ() && (rect = this.b) != null) {
            RectF rectFLJ = C2182991AOw.LJ(getDrawable().getIntrinsicWidth(), getDrawable().getIntrinsicHeight());
            matrix.setRectToRect(rectFLJ, new RectF(this.b), Matrix.ScaleToFit.CENTER);
            matrix.mapRect(rectFLJ);
            if (rectFLJ.width() < rect.width()) {
                fHeight = rect.width();
                fHeight2 = rectFLJ.width();
            } else if (rectFLJ.height() < rect.height()) {
                fHeight = rect.height();
                fHeight2 = rectFLJ.height();
            } else {
                f = 1.0f;
                matrix.postScale(f, f, rect.centerX(), rect.centerY());
            }
            f = fHeight / fHeight2;
            matrix.postScale(f, f, rect.centerX(), rect.centerY());
        }
        matrix.postConcat(this.i);
        return matrix;
    }

    public final void LJIILIIL(boolean z) {
        float f;
        int width;
        float f2;
        int height;
        int width2;
        int height2;
        float minScale;
        boolean z2;
        float f3;
        float f4;
        boolean z3;
        if (!LJIIJ()) {
            return;
        }
        Matrix matrixLIZJ = C2182991AOw.LIZJ();
        LJ(matrixLIZJ);
        float f5 = C2182991AOw.LIZ(matrixLIZJ)[0];
        float f6 = C2182991AOw.LIZ(this.i)[0];
        if (this.a) {
            Rect rect = this.b;
            Intrinsics.checkNotNull(rect);
            f = rect.left;
        } else {
            f = 0.0f;
        }
        if (this.a) {
            Rect rect2 = this.b;
            Intrinsics.checkNotNull(rect2);
            width = rect2.right;
        } else {
            width = getWidth();
        }
        float f7 = width;
        if (this.a) {
            Rect rect3 = this.b;
            Intrinsics.checkNotNull(rect3);
            f2 = rect3.top;
        } else {
            f2 = 0.0f;
        }
        if (this.a) {
            Rect rect4 = this.b;
            Intrinsics.checkNotNull(rect4);
            height = rect4.bottom;
        } else {
            height = getHeight();
        }
        float f8 = height;
        if (this.a) {
            Rect rect5 = this.b;
            Intrinsics.checkNotNull(rect5);
            width2 = rect5.width();
        } else {
            width2 = getWidth();
        }
        float f9 = width2;
        if (this.a) {
            Rect rect6 = this.b;
            Intrinsics.checkNotNull(rect6);
            height2 = rect6.height();
        } else {
            height2 = getHeight();
        }
        float f10 = height2;
        if (f5 > getMaxScale()) {
            minScale = getMaxScale() / f5;
        } else {
            minScale = 1.0f;
        }
        if (f5 < getMinScale()) {
            minScale = getMinScale() / f5;
        }
        if (minScale == 1.0f) {
            z2 = true;
        } else {
            z2 = false;
        }
        boolean z4 = !z2;
        Matrix matrixLIZLLL = C2182991AOw.LIZLLL(matrixLIZJ);
        PointF pointF = this.l;
        float f11 = pointF.x;
        if (f11 == 0.0f && pointF.y == 0.0f) {
            Rect rect7 = this.b;
            Intrinsics.checkNotNull(rect7);
            float fCenterX = rect7.centerX();
            Intrinsics.checkNotNull(this.b);
            matrixLIZLLL.postScale(minScale, minScale, fCenterX, r0.centerY());
        } else {
            matrixLIZLLL.postScale(minScale, minScale, f11, pointF.y);
        }
        RectF rectFLJ = C2182991AOw.LJ(getDrawable().getIntrinsicWidth(), getDrawable().getIntrinsicHeight());
        matrixLIZLLL.mapRect(rectFLJ);
        float f12 = rectFLJ.right;
        float f13 = rectFLJ.left;
        if (f12 - f13 < f9) {
            f3 = ((f + f7) / 2.0f) - ((f12 + f13) / 2.0f);
        } else if (f13 > f) {
            f3 = f - f13;
        } else if (f12 < f7) {
            f3 = f7 - f12;
        } else {
            f3 = 0.0f;
        }
        float f14 = rectFLJ.bottom;
        float f15 = rectFLJ.top;
        if (f14 - f15 < f10) {
            f4 = ((f2 + f8) / 2.0f) - ((f14 + f15) / 2.0f);
        } else if (f15 > f2) {
            f4 = f2 - f15;
        } else if (f14 < f8) {
            f4 = f8 - f14;
        } else {
            f4 = 0.0f;
        }
        if (f3 == 0.0f && f4 == 0.0f && !z4) {
            invalidate();
            if (z) {
                InterfaceC2182861AOj interfaceC2182861AOj = this.f;
                if (interfaceC2182861AOj != null) {
                    if (this.e > f6) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    interfaceC2182861AOj.LIZ(z3);
                }
                this.e = f6;
            }
            if (this.g) {
                this.g = false;
            }
        } else {
            Matrix matrixLIZLLL2 = C2182991AOw.LIZLLL(this.i);
            PointF pointF2 = this.l;
            float f16 = pointF2.x;
            if (f16 == 0.0f && pointF2.y == 0.0f) {
                Rect rect8 = this.b;
                Intrinsics.checkNotNull(rect8);
                float fCenterX2 = rect8.centerX();
                Intrinsics.checkNotNull(this.b);
                matrixLIZLLL2.postScale(minScale, minScale, fCenterX2, r0.centerY());
            } else {
                matrixLIZLLL2.postScale(minScale, minScale, f16, pointF2.y);
            }
            matrixLIZLLL2.postTranslate(f3, f4);
            LIZJ();
            C2182961AOt c2182961AOt = new C2182961AOt(this, this.i, matrixLIZLLL2, z);
            this.o = c2182961AOt;
            Intrinsics.checkNotNull(c2182961AOt);
            c2182961AOt.start();
            C2182991AOw.LIZIZ(matrixLIZLLL2);
        }
        C1AP3 c1ap3 = C2182991AOw.LIZIZ;
        if (((LinkedList) c1ap3.LIZIZ).size() < c1ap3.LIZ) {
            ((LinkedList) c1ap3.LIZIZ).offer(rectFLJ);
        }
        C2182991AOw.LIZIZ(matrixLIZLLL);
        C2182991AOw.LIZIZ(matrixLIZJ);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        int width;
        float f2;
        int height;
        boolean z;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.k) {
            canvas.drawColor(0, PorterDuff.Mode.CLEAR);
            this.k = false;
            return;
        }
        if (LJIIJ()) {
            if (this.c && !this.d && this.b != null) {
                if (LJIIJ()) {
                    Matrix matrixLIZJ = C2182991AOw.LIZJ();
                    LJ(matrixLIZJ);
                    float f3 = C2182991AOw.LIZ(this.i)[0];
                    if (this.a) {
                        Rect rect = this.b;
                        Intrinsics.checkNotNull(rect);
                        f = rect.left;
                    } else {
                        f = 0.0f;
                    }
                    if (this.a) {
                        Rect rect2 = this.b;
                        Intrinsics.checkNotNull(rect2);
                        width = rect2.right;
                    } else {
                        width = getWidth();
                    }
                    float f4 = width;
                    if (this.a) {
                        Rect rect3 = this.b;
                        Intrinsics.checkNotNull(rect3);
                        f2 = rect3.top;
                    } else {
                        f2 = 0.0f;
                    }
                    if (this.a) {
                        Rect rect4 = this.b;
                        Intrinsics.checkNotNull(rect4);
                        height = rect4.bottom;
                    } else {
                        height = getHeight();
                    }
                    float f5 = height;
                    float minScale = getMinScale() / f3;
                    if (minScale == 1.0f) {
                        z = true;
                    } else {
                        z = false;
                    }
                    boolean z2 = !z;
                    Matrix matrixLIZLLL = C2182991AOw.LIZLLL(matrixLIZJ);
                    PointF pointF = this.l;
                    matrixLIZLLL.postScale(minScale, minScale, pointF.x, pointF.y);
                    RectF rectFLJ = C2182991AOw.LJ(getDrawable().getIntrinsicWidth(), getDrawable().getIntrinsicHeight());
                    matrixLIZLLL.mapRect(rectFLJ);
                    float f6 = f + f4;
                    float f7 = 2;
                    float f8 = (f6 / f7) - ((rectFLJ.left + rectFLJ.right) / f7);
                    float f9 = ((f2 + f5) / f7) - ((rectFLJ.top + rectFLJ.bottom) / f7);
                    if (f8 != 0.0f || f9 != 0.0f || z2) {
                        Matrix matrixLIZLLL2 = C2182991AOw.LIZLLL(this.i);
                        PointF pointF2 = this.l;
                        matrixLIZLLL2.postScale(minScale, minScale, pointF2.x, pointF2.y);
                        matrixLIZLLL2.postTranslate(f8, f9);
                        this.i.set(matrixLIZLLL2);
                        C2182991AOw.LIZIZ(matrixLIZLLL2);
                    }
                    C1AP3 c1ap3 = C2182991AOw.LIZIZ;
                    if (((LinkedList) c1ap3.LIZIZ).size() < c1ap3.LIZ) {
                        ((LinkedList) c1ap3.LIZIZ).offer(rectFLJ);
                    }
                    C2182991AOw.LIZIZ(matrixLIZLLL);
                    C2182991AOw.LIZIZ(matrixLIZJ);
                }
                this.d = true;
            }
            Matrix matrixLIZJ2 = C2182991AOw.LIZJ();
            setImageMatrix(LJ(matrixLIZJ2));
            C2182991AOw.LIZIZ(matrixLIZJ2);
        }
        super.onDraw(canvas);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0162  */
    @Override // androidx.appcompat.widget.AppCompatImageView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r9) {
        /*
            Method dump skipped, instructions count: 413
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.imageadjust.InfiniPinchImageView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final boolean LJIILLIIL(float f, float f2) {
        this.i.postTranslate(f, f2);
        invalidate();
        if (f != 0.0f || f2 != 0.0f) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniPinchImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        RectF rectFLIZJ = C2182991AOw.LIZIZ.LIZJ();
        Intrinsics.checkNotNull(rectFLIZJ);
        this.h = rectFLIZJ;
        this.i = new Matrix();
        this.l = new PointF();
        this.f13391m = new PointF();
        this.q = new GestureDetector(getContext(), new GestureDetector.SimpleOnGestureListener() { // from class: X.1AOx
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onFling(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                Intrinsics.checkNotNullParameter(e2, "e2");
                if (this.a.getPinchMode() == 0) {
                    C2182961AOt c2182961AOt = this.a.o;
                    if (c2182961AOt != null) {
                        Intrinsics.checkNotNull(c2182961AOt);
                        if (c2182961AOt.isRunning()) {
                            return true;
                        }
                    }
                    InfiniPinchImageView infiniPinchImageView = this.a;
                    if (infiniPinchImageView.LJIIJ()) {
                        infiniPinchImageView.LIZJ();
                        C2182931AOq c2182931AOq = new C2182931AOq(infiniPinchImageView, f / 60.0f, f2 / 60.0f);
                        infiniPinchImageView.p = c2182931AOq;
                        Intrinsics.checkNotNull(c2182931AOq);
                        c2182931AOq.start();
                        return true;
                    }
                    return true;
                }
                return true;
            }
        });
        super.setScaleType(ImageView.ScaleType.MATRIX);
    }

    public final void LJIIL(float f, float f2, float f3, float f4) {
        float[] fArr;
        float f5 = f - f3;
        float f6 = f2 - f4;
        this.n = C2182991AOw.LIZ(this.i)[0] / ((float) Math.sqrt((f5 * f5) + (f6 * f6)));
        this.e = C2182991AOw.LIZ(this.i)[0];
        float[] fArr2 = {(f + f3) / 2.0f, (f2 + f4) / 2.0f};
        Matrix matrix = this.i;
        if (matrix != null) {
            fArr = new float[2];
            Matrix matrixLIZJ = C2182991AOw.LIZJ();
            matrix.invert(matrixLIZJ);
            matrixLIZJ.mapPoints(fArr, fArr2);
            C2182991AOw.LIZIZ(matrixLIZJ);
        } else {
            fArr = new float[2];
        }
        this.f13391m.set(fArr[0], fArr[1]);
    }
}
