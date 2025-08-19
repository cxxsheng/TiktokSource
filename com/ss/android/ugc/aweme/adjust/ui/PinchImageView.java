package com.ss.android.ugc.aweme.adjust.ui;

import X.C1AP1;
import X.C2182941AOr;
import X.C2182951AOs;
import X.C2182981AOv;
import X.InterfaceC2182781AOb;
import X.InterfaceC2182851AOi;
import X.InterfaceC2182921AOp;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.view.ViewCompat;
import com.ss.android.SimpleOnGestureListenerProxy;
import com.ss.android.ugc.aweme.adjust.ui.PinchImageView;
import com.ss.android.ugc.aweme.adjust.utils.ImgResizer;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class PinchImageView extends AppCompatImageView {
    public static final /* synthetic */ int u = 0;
    public boolean a;
    public Rect b;
    public boolean c;
    public boolean d;
    public float e;
    public InterfaceC2182851AOi f;
    public InterfaceC2182921AOp g;
    public InterfaceC2182781AOb h;
    public boolean i;
    public RectF j;
    public boolean k;
    public ImgResizer l;

    /* renamed from: m, reason: collision with root package name */
    public final Matrix f8528m;
    public int n;
    public final PointF o;
    public final PointF p;
    public float q;
    public C2182951AOs r;
    public C2182941AOr s;

    /* renamed from: t, reason: collision with root package name */
    public final GestureDetector f8529t;

    public final RectF getMask() {
        return null;
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        Intrinsics.checkNotNullParameter(scaleType, "scaleType");
    }

    public final boolean getFirstInit() {
        return this.i;
    }

    public final RectF getFirstInitRect() {
        return this.j;
    }

    public final int getPinchMode() {
        return this.n;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    public final float getCurrentScale() {
        Matrix matrixLIZJ = C2182981AOv.LIZJ();
        LJ(matrixLIZJ);
        return C2182981AOv.LIZ(matrixLIZJ)[0];
    }

    public final void LIZJ() {
        C2182951AOs c2182951AOs = this.r;
        if (c2182951AOs != null) {
            Intrinsics.checkNotNull(c2182951AOs);
            c2182951AOs.cancel();
            this.r = null;
        }
        C2182941AOr c2182941AOr = this.s;
        if (c2182941AOr != null) {
            Intrinsics.checkNotNull(c2182941AOr);
            c2182941AOr.cancel();
            this.s = null;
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

    public final void setFirstInit(boolean z) {
        this.i = z;
    }

    public final void setNeedScaleToMin(boolean z) {
        this.c = z;
    }

    private final void setOuterMatrix(Matrix matrix) {
        this.f8528m.set(matrix);
    }

    public final void setFirstInitRect(RectF rectF) {
        Intrinsics.checkNotNullParameter(rectF, "<set-?>");
        this.j = rectF;
    }

    public final void setImageFirstInitFinishedListener(InterfaceC2182781AOb imageFirstInitFinishedListener) {
        Intrinsics.checkNotNullParameter(imageFirstInitFinishedListener, "imageFirstInitFinishedListener");
        this.h = imageFirstInitFinishedListener;
    }

    public final void setScaleListener(InterfaceC2182851AOi scaleListener) {
        Intrinsics.checkNotNullParameter(scaleListener, "scaleListener");
        this.f = scaleListener;
    }

    public final void setTouchListener(InterfaceC2182921AOp touchListener) {
        Intrinsics.checkNotNullParameter(touchListener, "touchListener");
        this.g = touchListener;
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

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap bm) {
        Intrinsics.checkNotNullParameter(bm, "bm");
        super.setImageBitmap(bm);
    }

    public final RectF LJIIIIZZ(RectF rectF) {
        if (rectF == null) {
            rectF = new RectF();
        } else {
            rectF.setEmpty();
        }
        if (LJIIJ()) {
            Matrix matrixLIZJ = C2182981AOv.LIZJ();
            LJ(matrixLIZJ);
            rectF.set(0.0f, 0.0f, getDrawable().getIntrinsicWidth(), getDrawable().getIntrinsicHeight());
            matrixLIZJ.mapRect(rectF);
            C2182981AOv.LIZIZ(matrixLIZJ);
        }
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

    public final Matrix LJ(Matrix matrix) {
        Intrinsics.checkNotNullParameter(matrix, "matrix");
        matrix.reset();
        if (LJIIJ()) {
            RectF rectFLJ = C2182981AOv.LJ(getDrawable().getIntrinsicWidth(), getDrawable().getIntrinsicHeight());
            RectF rectF = C2182981AOv.LJ(getWidth(), getHeight());
            float fWidth = this.j.width() / rectFLJ.width();
            matrix.postScale(fWidth, fWidth);
            matrix.mapRect(rectFLJ);
            matrix.postTranslate(this.j.centerX() - rectFLJ.centerX(), this.j.centerY() - rectFLJ.centerY());
            Intrinsics.checkNotNullParameter(rectF, "rectF");
            C1AP1 c1ap1 = C2182981AOv.LIZIZ;
            if (((LinkedList) c1ap1.LIZIZ).size() < c1ap1.LIZ) {
                ((LinkedList) c1ap1.LIZIZ).offer(rectF);
            }
            if (((LinkedList) c1ap1.LIZIZ).size() < c1ap1.LIZ) {
                ((LinkedList) c1ap1.LIZIZ).offer(rectFLJ);
            }
        }
        matrix.postConcat(this.f8528m);
        return matrix;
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
            canvas.drawColor(ViewCompat.MEASURED_STATE_MASK);
            this.k = false;
            return;
        }
        if (LJIIJ()) {
            if (this.c && !this.d && this.b != null) {
                if (LJIIJ()) {
                    Matrix matrixLIZJ = C2182981AOv.LIZJ();
                    LJ(matrixLIZJ);
                    float f3 = C2182981AOv.LIZ(this.f8528m)[0];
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
                    Matrix matrixLIZLLL = C2182981AOv.LIZLLL(matrixLIZJ);
                    PointF pointF = this.o;
                    matrixLIZLLL.postScale(minScale, minScale, pointF.x, pointF.y);
                    RectF rectFLJ = C2182981AOv.LJ(getDrawable().getIntrinsicWidth(), getDrawable().getIntrinsicHeight());
                    matrixLIZLLL.mapRect(rectFLJ);
                    float f6 = f + f4;
                    float f7 = 2;
                    float f8 = (f6 / f7) - ((rectFLJ.left + rectFLJ.right) / f7);
                    float f9 = ((f2 + f5) / f7) - ((rectFLJ.top + rectFLJ.bottom) / f7);
                    if (f8 != 0.0f || f9 != 0.0f || z2) {
                        Matrix matrixLIZLLL2 = C2182981AOv.LIZLLL(this.f8528m);
                        PointF pointF2 = this.o;
                        matrixLIZLLL2.postScale(minScale, minScale, pointF2.x, pointF2.y);
                        matrixLIZLLL2.postTranslate(f8, f9);
                        this.f8528m.set(matrixLIZLLL2);
                        C2182981AOv.LIZIZ(matrixLIZLLL2);
                    }
                    C1AP1 c1ap1 = C2182981AOv.LIZIZ;
                    if (((LinkedList) c1ap1.LIZIZ).size() < c1ap1.LIZ) {
                        ((LinkedList) c1ap1.LIZIZ).offer(rectFLJ);
                    }
                    C2182981AOv.LIZIZ(matrixLIZLLL);
                    C2182981AOv.LIZIZ(matrixLIZJ);
                }
                this.d = true;
            }
            Matrix matrixLIZJ2 = C2182981AOv.LIZJ();
            setImageMatrix(LJ(matrixLIZJ2));
            C2182981AOv.LIZIZ(matrixLIZJ2);
        }
        super.onDraw(canvas);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0169  */
    @Override // androidx.appcompat.widget.AppCompatImageView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r9) {
        /*
            Method dump skipped, instructions count: 427
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.adjust.ui.PinchImageView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final boolean LJIILIIL(float f, float f2) {
        this.f8528m.postTranslate(f, f2);
        invalidate();
        if (f != 0.0f || f2 != 0.0f) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PinchImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        RectF rectFLIZJ = C2182981AOv.LIZIZ.LIZJ();
        Intrinsics.checkNotNull(rectFLIZJ);
        this.j = rectFLIZJ;
        this.f8528m = new Matrix();
        this.o = new PointF();
        this.p = new PointF();
        this.f8529t = new GestureDetector(getContext(), new SimpleOnGestureListenerProxy() { // from class: X.1AOu
            @Override // com.ss.android.SimpleOnGestureListenerProxy, android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onFling(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                Intrinsics.checkNotNullParameter(e2, "e2");
                if (this.a.getPinchMode() == 0) {
                    C2182951AOs c2182951AOs = this.a.r;
                    if (c2182951AOs != null) {
                        Intrinsics.checkNotNull(c2182951AOs);
                        if (c2182951AOs.isRunning()) {
                            return true;
                        }
                    }
                    PinchImageView pinchImageView = this.a;
                    if (pinchImageView.LJIIJ()) {
                        pinchImageView.LIZJ();
                        C2182941AOr c2182941AOr = new C2182941AOr(pinchImageView, f / 60.0f, f2 / 60.0f);
                        pinchImageView.s = c2182941AOr;
                        Intrinsics.checkNotNull(c2182941AOr);
                        c2182941AOr.start();
                        return true;
                    }
                    return true;
                }
                return true;
            }
        });
        super.setScaleType(ImageView.ScaleType.MATRIX);
    }

    public final void LJIIJJI(float f, float f2, float f3, float f4) {
        float[] fArr;
        float f5 = f - f3;
        float f6 = f2 - f4;
        this.q = C2182981AOv.LIZ(this.f8528m)[0] / ((float) Math.sqrt((f5 * f5) + (f6 * f6)));
        this.e = C2182981AOv.LIZ(this.f8528m)[0];
        float[] fArr2 = {(f + f3) / 2.0f, (f2 + f4) / 2.0f};
        Matrix matrix = this.f8528m;
        if (matrix != null) {
            fArr = new float[2];
            Matrix matrixLIZJ = C2182981AOv.LIZJ();
            matrix.invert(matrixLIZJ);
            matrixLIZJ.mapPoints(fArr, fArr2);
            C2182981AOv.LIZIZ(matrixLIZJ);
        } else {
            fArr = new float[2];
        }
        this.p.set(fArr[0], fArr[1]);
    }

    public static void LJIIL(PinchImageView pinchImageView, boolean z, boolean z2, int i) {
        float f;
        int width;
        float f2;
        int height;
        int width2;
        int height2;
        float maxScale;
        boolean z3;
        float f3;
        float f4;
        boolean z4;
        boolean z5 = z;
        if ((i & 1) != 0) {
            z5 = false;
        }
        if ((i & 2) != 0) {
            z2 = false;
        }
        if (pinchImageView.LJIIJ()) {
            Matrix matrixLIZJ = C2182981AOv.LIZJ();
            pinchImageView.LJ(matrixLIZJ);
            float f5 = C2182981AOv.LIZ(matrixLIZJ)[0];
            float f6 = C2182981AOv.LIZ(pinchImageView.f8528m)[0];
            if (pinchImageView.a) {
                Rect rect = pinchImageView.b;
                Intrinsics.checkNotNull(rect);
                f = rect.left;
            } else {
                f = 0.0f;
            }
            if (pinchImageView.a) {
                Rect rect2 = pinchImageView.b;
                Intrinsics.checkNotNull(rect2);
                width = rect2.right;
            } else {
                width = pinchImageView.getWidth();
            }
            float f7 = width;
            if (pinchImageView.a) {
                Rect rect3 = pinchImageView.b;
                Intrinsics.checkNotNull(rect3);
                f2 = rect3.top;
            } else {
                f2 = 0.0f;
            }
            if (pinchImageView.a) {
                Rect rect4 = pinchImageView.b;
                Intrinsics.checkNotNull(rect4);
                height = rect4.bottom;
            } else {
                height = pinchImageView.getHeight();
            }
            float f8 = height;
            if (pinchImageView.a) {
                Rect rect5 = pinchImageView.b;
                Intrinsics.checkNotNull(rect5);
                width2 = rect5.width();
            } else {
                width2 = pinchImageView.getWidth();
            }
            float f9 = width2;
            if (pinchImageView.a) {
                Rect rect6 = pinchImageView.b;
                Intrinsics.checkNotNull(rect6);
                height2 = rect6.height();
            } else {
                height2 = pinchImageView.getHeight();
            }
            float f10 = height2;
            if (f5 > pinchImageView.getMaxScale()) {
                maxScale = pinchImageView.getMaxScale() / f5;
            } else {
                maxScale = 1.0f;
            }
            if (z2 || f5 < pinchImageView.getMinScale()) {
                float minScale = pinchImageView.getMinScale();
                maxScale = minScale / f5;
            }
            if (maxScale == 1.0f) {
                z3 = true;
            } else {
                z3 = false;
            }
            boolean z6 = !z3;
            Matrix matrixLIZLLL = C2182981AOv.LIZLLL(matrixLIZJ);
            PointF pointF = pinchImageView.o;
            float f11 = pointF.x;
            if (f11 == 0.0f && pointF.y == 0.0f) {
                matrixLIZLLL.postScale(maxScale, maxScale, pinchImageView.j.centerX(), pinchImageView.j.centerY());
            } else {
                matrixLIZLLL.postScale(maxScale, maxScale, f11, pointF.y);
            }
            RectF rectFLJ = C2182981AOv.LJ(pinchImageView.getDrawable().getIntrinsicWidth(), pinchImageView.getDrawable().getIntrinsicHeight());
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
            if (f3 == 0.0f && f4 == 0.0f && !z6) {
                pinchImageView.invalidate();
                if (z5) {
                    InterfaceC2182851AOi interfaceC2182851AOi = pinchImageView.f;
                    if (interfaceC2182851AOi != null) {
                        if (pinchImageView.e > f6) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        interfaceC2182851AOi.LIZ(z4);
                    }
                    pinchImageView.e = f6;
                }
                if (pinchImageView.i) {
                    InterfaceC2182781AOb interfaceC2182781AOb = pinchImageView.h;
                    if (interfaceC2182781AOb != null) {
                        interfaceC2182781AOb.LIZ(pinchImageView.f8528m);
                    }
                    pinchImageView.i = false;
                }
            } else {
                Matrix matrixLIZLLL2 = C2182981AOv.LIZLLL(pinchImageView.f8528m);
                PointF pointF2 = pinchImageView.o;
                float f16 = pointF2.x;
                if (f16 == 0.0f && pointF2.y == 0.0f) {
                    matrixLIZLLL2.postScale(maxScale, maxScale, pinchImageView.j.centerX(), pinchImageView.j.centerY());
                } else {
                    matrixLIZLLL2.postScale(maxScale, maxScale, f16, pointF2.y);
                }
                matrixLIZLLL2.postTranslate(f3, f4);
                pinchImageView.LIZJ();
                C2182951AOs c2182951AOs = new C2182951AOs(pinchImageView, pinchImageView.f8528m, matrixLIZLLL2, z5);
                pinchImageView.r = c2182951AOs;
                Intrinsics.checkNotNull(c2182951AOs);
                c2182951AOs.start();
                C2182981AOv.LIZIZ(matrixLIZLLL2);
            }
            C1AP1 c1ap1 = C2182981AOv.LIZIZ;
            if (((LinkedList) c1ap1.LIZIZ).size() < c1ap1.LIZ) {
                ((LinkedList) c1ap1.LIZIZ).offer(rectFLJ);
            }
            C2182981AOv.LIZIZ(matrixLIZLLL);
            C2182981AOv.LIZIZ(matrixLIZJ);
        }
    }
}
