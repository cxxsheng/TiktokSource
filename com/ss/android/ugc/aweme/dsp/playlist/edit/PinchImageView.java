package com.ss.android.ugc.aweme.dsp.playlist.edit;

import X.C1804640wx9;
import X.C1804650wxA;
import X.C1804680wxD;
import X.InterfaceC1804720wxH;
import android.content.Context;
import android.content.res.Configuration;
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
import com.ss.android.ugc.aweme.dsp.playlist.edit.PinchImageView;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class PinchImageView extends AppCompatImageView {
    public Rect a;
    public int b;
    public boolean c;
    public boolean d;
    public View.OnClickListener e;
    public View.OnLongClickListener f;
    public final Matrix g;
    public int h;
    public final Lazy i;
    public int j;
    public final PointF k;
    public final PointF l;

    /* renamed from: m, reason: collision with root package name */
    public float f9625m;
    public C1804640wx9 n;
    public C1804650wxA o;
    public final GestureDetector p;

    public final RectF getMask() {
        return null;
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        Intrinsics.checkNotNullParameter(scaleType, "scaleType");
    }

    public final int getPinchMode() {
        return this.h;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    private final List<InterfaceC1804720wxH> getMOuterMatrixChangedListeners() {
        return (List) this.i.getValue();
    }

    public final void LIZJ() {
        C1804640wx9 c1804640wx9 = this.n;
        if (c1804640wx9 != null) {
            c1804640wx9.cancel();
        }
        this.n = null;
        C1804650wxA c1804650wxA = this.o;
        if (c1804650wxA != null) {
            c1804650wxA.cancel();
        }
        this.o = null;
    }

    public final void LJIILIIL() {
        this.g.reset();
        LJ();
        this.h = 0;
        this.k.set(0.0f, 0.0f);
        this.l.set(0.0f, 0.0f);
        this.f9625m = 0.0f;
        LIZJ();
        invalidate();
    }

    public final void LJ() {
        this.j++;
        Iterator<InterfaceC1804720wxH> it = getMOuterMatrixChangedListeners().iterator();
        while (it.hasNext()) {
            it.next().LIZ();
        }
        this.j--;
    }

    public final boolean LJIIL() {
        if (getDrawable() != null && getDrawable().getIntrinsicWidth() > 0 && getDrawable().getIntrinsicHeight() > 0 && getWidth() > 0 && getHeight() > 0) {
            return true;
        }
        return false;
    }

    public final float getMaxScale() {
        float f;
        float height;
        int intrinsicHeight;
        if (LJIIL()) {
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

    private final float getMinScale() {
        RectF rectF;
        float height;
        float fHeight;
        int height2;
        float fWidth;
        int height3;
        if (this.a != null) {
            rectF = new RectF(r5.left, r5.top, r5.right, r5.bottom);
        } else {
            rectF = null;
        }
        if (LJIIL() && rectF != null) {
            float intrinsicWidth = getDrawable().getIntrinsicWidth() / getDrawable().getIntrinsicHeight();
            float width = getWidth() / getHeight();
            if (intrinsicWidth >= rectF.width() / rectF.height() && intrinsicWidth >= width) {
                if (this.b == 1) {
                    fWidth = rectF.height();
                    height3 = getWidth();
                } else {
                    fWidth = rectF.width();
                    height3 = getHeight();
                }
                return fWidth / (height3 / intrinsicWidth);
            }
            float f = C1804680wxD.LIZ(LJIIJJI(null))[0];
            if (this.b == 1) {
                height = getWidth() / (f * getDrawable().getIntrinsicWidth());
                fHeight = rectF.width();
                height2 = getWidth();
            } else {
                height = getHeight() / (f * getDrawable().getIntrinsicHeight());
                fHeight = rectF.height();
                height2 = getHeight();
            }
            return height * (fHeight / height2);
        }
        return 1.0f;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0111 A[PHI: r1 r5
      0x0111: PHI (r1v9 float) = (r1v8 float), (r1v10 float) binds: [B:42:0x0105, B:44:0x010d] A[DONT_GENERATE, DONT_INLINE]
      0x0111: PHI (r5v2 float) = (r5v1 float), (r5v4 float) binds: [B:42:0x0105, B:44:0x010d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIZILJ() {
        /*
            Method dump skipped, instructions count: 296
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.dsp.playlist.edit.PinchImageView.LJIIZILJ():void");
    }

    public final void setDisplayWindowRect(Rect rect) {
        this.a = rect;
    }

    public final void setNeedScaleToMin(boolean z) {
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

    public final Matrix LJIIIIZZ(Matrix matrix) {
        Intrinsics.checkNotNullParameter(matrix, "matrix");
        Matrix matrixLJIIJJI = LJIIJJI(matrix);
        matrixLJIIJJI.postConcat(this.g);
        return matrixLJIIJJI;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        int i = this.b;
        int i2 = newConfig.orientation;
        if (i != i2) {
            this.b = i2;
        }
    }

    public final RectF LJIIJ(RectF rectF) {
        if (rectF != null) {
            rectF.setEmpty();
        } else {
            rectF = new RectF();
        }
        if (LJIIL()) {
            Matrix matrixLJIIIIZZ = LJIIIIZZ(C1804680wxD.LIZJ());
            rectF.set(0.0f, 0.0f, getDrawable().getIntrinsicWidth(), getDrawable().getIntrinsicHeight());
            matrixLJIIIIZZ.mapRect(rectF);
            C1804680wxD.LIZIZ(matrixLJIIIIZZ);
        }
        return rectF;
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i) {
        if (this.h == 2) {
            return true;
        }
        RectF rectFLJIIJ = LJIIJ(null);
        if (rectFLJIIJ.isEmpty()) {
            return false;
        }
        if (i > 0) {
            if (rectFLJIIJ.right > getWidth()) {
                return true;
            }
            return false;
        }
        if (rectFLJIIJ.left < 0.0f) {
            return true;
        }
        return false;
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i) {
        if (this.h == 2) {
            return true;
        }
        RectF rectFLJIIJ = LJIIJ(null);
        if (rectFLJIIJ.isEmpty()) {
            return false;
        }
        if (i > 0) {
            if (rectFLJIIJ.bottom > getHeight()) {
                return true;
            }
            return false;
        }
        if (rectFLJIIJ.top < 0.0f) {
            return true;
        }
        return false;
    }

    public final Matrix LJIIJJI(Matrix matrix) {
        if (matrix != null) {
            matrix.reset();
        } else {
            matrix = new Matrix();
        }
        if (LJIIL()) {
            RectF rectFLJFF = C1804680wxD.LJFF(getDrawable().getIntrinsicWidth(), getDrawable().getIntrinsicHeight());
            RectF rectFLJFF2 = C1804680wxD.LJFF(getWidth(), getHeight());
            matrix.setRectToRect(rectFLJFF, rectFLJFF2, Matrix.ScaleToFit.CENTER);
            C1804680wxD.LJ(rectFLJFF2);
            C1804680wxD.LJ(rectFLJFF);
        }
        return matrix;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        int width;
        int height;
        boolean z;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (LJIIL()) {
            if (this.c && !this.d && this.a != null) {
                if (LJIIL()) {
                    Matrix matrixLIZJ = C1804680wxD.LIZJ();
                    LJIIIIZZ(matrixLIZJ);
                    float f3 = C1804680wxD.LIZ(this.g)[0];
                    Rect rect = this.a;
                    if (rect != null) {
                        f = rect.left;
                        f2 = rect.top;
                        width = rect.right;
                    } else {
                        f = 0.0f;
                        f2 = 0.0f;
                        width = getWidth();
                    }
                    float f4 = width;
                    Rect rect2 = this.a;
                    if (rect2 != null) {
                        height = rect2.bottom;
                    } else {
                        height = getHeight();
                    }
                    RectF rectF = new RectF(f, f2, f4, height);
                    float minScale = getMinScale() / f3;
                    if (minScale == 1.0f) {
                        z = true;
                    } else {
                        z = false;
                    }
                    boolean z2 = !z;
                    Matrix matrixLIZLLL = C1804680wxD.LIZLLL(matrixLIZJ);
                    PointF pointF = this.k;
                    matrixLIZLLL.postScale(minScale, minScale, pointF.x, pointF.y);
                    RectF rectFLJFF = C1804680wxD.LJFF(getDrawable().getIntrinsicWidth(), getDrawable().getIntrinsicHeight());
                    matrixLIZLLL.mapRect(rectFLJFF);
                    float f5 = 2;
                    float f6 = ((rectF.left + rectF.right) / f5) - ((rectFLJFF.left + rectFLJFF.right) / f5);
                    float f7 = ((rectF.top + rectF.bottom) / f5) - ((rectFLJFF.top + rectFLJFF.bottom) / f5);
                    if (f6 != 0.0f || f7 != 0.0f || z2) {
                        Matrix matrixLIZLLL2 = C1804680wxD.LIZLLL(this.g);
                        PointF pointF2 = this.k;
                        matrixLIZLLL2.postScale(minScale, minScale, pointF2.x, pointF2.y);
                        matrixLIZLLL2.postTranslate(f6, f7);
                        this.g.set(matrixLIZLLL2);
                        C1804680wxD.LIZIZ(matrixLIZLLL2);
                    }
                    C1804680wxD.LJ(rectFLJFF);
                    C1804680wxD.LIZIZ(matrixLIZLLL);
                    C1804680wxD.LIZIZ(matrixLIZJ);
                }
                this.d = true;
            }
            Matrix matrixLIZJ2 = C1804680wxD.LIZJ();
            setImageMatrix(LJIIIIZZ(matrixLIZJ2));
            C1804680wxD.LIZIZ(matrixLIZJ2);
        }
        super.onDraw(canvas);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x012a  */
    @Override // androidx.appcompat.widget.AppCompatImageView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r9) {
        /*
            Method dump skipped, instructions count: 380
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.dsp.playlist.edit.PinchImageView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PinchImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = getContext().getResources().getConfiguration().orientation;
        this.g = new Matrix();
        this.i = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(141));
        this.k = new PointF();
        this.l = new PointF();
        this.p = new GestureDetector(getContext(), new GestureDetector.SimpleOnGestureListener() { // from class: X.0wxC
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final void onLongPress(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                PinchImageView pinchImageView = this.a;
                View.OnLongClickListener onLongClickListener = pinchImageView.f;
                if (onLongClickListener != null) {
                    onLongClickListener.onLongClick(pinchImageView);
                }
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public final boolean onSingleTapConfirmed(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                PinchImageView pinchImageView = this.a;
                View.OnClickListener onClickListener = pinchImageView.e;
                if (onClickListener != null) {
                    onClickListener.onClick(pinchImageView);
                    return true;
                }
                return true;
            }

            /* JADX WARN: Removed duplicated region for block: B:38:0x010e A[PHI: r1 r2
              0x010e: PHI (r1v18 float) = (r1v17 float), (r1v19 float) binds: [B:35:0x0104, B:37:0x010c] A[DONT_GENERATE, DONT_INLINE]
              0x010e: PHI (r2v5 float) = (r2v4 float), (r2v6 float) binds: [B:35:0x0104, B:37:0x010c] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:44:0x0123 A[PHI: r1 r10
              0x0123: PHI (r1v13 float) = (r1v12 float), (r1v14 float) binds: [B:40:0x0117, B:42:0x011f] A[DONT_GENERATE, DONT_INLINE]
              0x0123: PHI (r10v3 float) = (r10v2 float), (r10v5 float) binds: [B:40:0x0117, B:42:0x011f] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean onDoubleTap(android.view.MotionEvent r14) {
                /*
                    Method dump skipped, instructions count: 310
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1804670wxC.onDoubleTap(android.view.MotionEvent):boolean");
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onFling(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                C1804640wx9 c1804640wx9;
                Intrinsics.checkNotNullParameter(e2, "e2");
                PinchImageView pinchImageView = this.a;
                if (pinchImageView.h == 0 && ((c1804640wx9 = pinchImageView.n) == null || !c1804640wx9.isRunning())) {
                    PinchImageView pinchImageView2 = this.a;
                    if (pinchImageView2.LJIIL()) {
                        pinchImageView2.LIZJ();
                        C1804650wxA c1804650wxA = new C1804650wxA(pinchImageView2, f / 60.0f, f2 / 60.0f);
                        pinchImageView2.o = c1804650wxA;
                        c1804650wxA.start();
                        return true;
                    }
                }
                return true;
            }
        });
        super.setScaleType(ImageView.ScaleType.MATRIX);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004b A[PHI: r1 r2
      0x004b: PHI (r1v10 float) = (r1v9 float), (r1v8 float) binds: [B:39:0x00a0, B:16:0x0049] A[DONT_GENERATE, DONT_INLINE]
      0x004b: PHI (r2v6 float) = (r2v5 float), (r2v4 float) binds: [B:39:0x00a0, B:16:0x0049] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIJ(float r9, float r10) {
        /*
            r8 = this;
            boolean r0 = r8.LJIIL()
            r7 = 0
            if (r0 != 0) goto L8
            return r7
        L8:
            X.0wxG r0 = X.C1804680wxD.LIZIZ
            java.lang.Object r3 = r0.LIZJ()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            android.graphics.RectF r3 = (android.graphics.RectF) r3
            r8.LJIIJ(r3)
            android.graphics.RectF r4 = new android.graphics.RectF
            android.graphics.Rect r1 = r8.a
            r6 = 0
            if (r1 == 0) goto Laa
            int r0 = r1.left
            float r5 = (float) r0
            int r0 = r1.top
            float r2 = (float) r0
            int r0 = r1.right
        L25:
            float r1 = (float) r0
            android.graphics.Rect r0 = r8.a
            if (r0 == 0) goto La5
            int r0 = r0.bottom
        L2c:
            float r0 = (float) r0
            r4.<init>(r5, r2, r1, r0)
            float r1 = r3.right
            float r0 = r3.left
            float r1 = r1 - r0
            float r0 = r4.width()
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 < 0) goto La3
            float r2 = r3.left
            float r0 = r2 + r9
            float r1 = r4.left
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 <= 0) goto L94
            int r0 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r0 >= 0) goto La3
        L4b:
            float r9 = r1 - r2
        L4d:
            float r1 = r3.bottom
            float r0 = r3.top
            float r1 = r1 - r0
            float r0 = r4.height()
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 < 0) goto L92
            float r2 = r3.top
            float r0 = r2 + r10
            float r1 = r4.top
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 <= 0) goto L81
            int r0 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r0 >= 0) goto L92
            float r10 = r1 - r2
        L6a:
            X.C1804680wxD.LJ(r3)
            android.graphics.Matrix r0 = r8.g
            r0.postTranslate(r9, r10)
            r8.LJ()
            r8.invalidate()
            int r0 = (r9 > r6 ? 1 : (r9 == r6 ? 0 : -1))
            if (r0 != 0) goto Lb2
            int r0 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1))
            if (r0 != 0) goto Lb2
            return r7
        L81:
            float r2 = r3.bottom
            float r0 = r2 + r10
            float r1 = r4.bottom
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 >= 0) goto L6a
            int r0 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r0 <= 0) goto L92
            float r10 = r1 - r2
            goto L6a
        L92:
            r10 = 0
            goto L6a
        L94:
            float r2 = r3.right
            float r0 = r2 + r9
            float r1 = r4.right
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 >= 0) goto L4d
            int r0 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r0 <= 0) goto La3
            goto L4b
        La3:
            r9 = 0
            goto L4d
        La5:
            int r0 = r8.getHeight()
            goto L2c
        Laa:
            r5 = 0
            r2 = 0
            int r0 = r8.getWidth()
            goto L25
        Lb2:
            r7 = 1
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.dsp.playlist.edit.PinchImageView.LJIJ(float, float):boolean");
    }

    public final void LJIILLIIL(float f, float f2, float f3, float f4) {
        float[] fArr;
        float f5 = f - f3;
        float f6 = f2 - f4;
        this.f9625m = C1804680wxD.LIZ(this.g)[0] / ((float) Math.sqrt((f5 * f5) + (f6 * f6)));
        float[] fArr2 = {(f + f3) / 2.0f, (f2 + f4) / 2.0f};
        Matrix matrix = this.g;
        if (matrix != null) {
            fArr = new float[2];
            Matrix matrixLIZJ = C1804680wxD.LIZJ();
            matrix.invert(matrixLIZJ);
            matrixLIZJ.mapPoints(fArr, fArr2);
            C1804680wxD.LIZIZ(matrixLIZJ);
        } else {
            fArr = new float[2];
        }
        this.l.set(fArr[0], fArr[1]);
    }
}
