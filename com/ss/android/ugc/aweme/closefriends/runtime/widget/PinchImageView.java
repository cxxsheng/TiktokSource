package com.ss.android.ugc.aweme.closefriends.runtime.widget;

import X.C1771850w6G;
import X.C1804470wws;
import X.C1804480wwt;
import X.C1804510www;
import X.InterfaceC1804520wwx;
import X.InterfaceC1804540wwz;
import Y.ACallableS128S0200000_35;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.view.GestureDetectorCompat;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import java.util.LinkedList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS559S0200000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class PinchImageView extends AppCompatImageView {
    public boolean a;
    public Rect b;
    public boolean c;
    public boolean d;
    public InterfaceC1804520wwx e;
    public Function1<? super MotionEvent, Boolean> f;
    public boolean g;
    public final Lazy h;
    public boolean i;
    public final RectF j;
    public final Matrix k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public final PointF f8936m;
    public final PointF n;
    public float o;
    public C1804470wws p;

    public final RectF getMask() {
        return null;
    }

    public final void setImageFirstInitFinishedListener(InterfaceC1804540wwz imageFirstInitFinishedListener) {
        Intrinsics.checkNotNullParameter(imageFirstInitFinishedListener, "imageFirstInitFinishedListener");
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        Intrinsics.checkNotNullParameter(scaleType, "scaleType");
    }

    public final boolean getFirstInit() {
        return this.i;
    }

    public final Function1<MotionEvent, Boolean> getOnSingleTap() {
        return this.f;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    private final GestureDetectorCompat getGestureDetector() {
        return (GestureDetectorCompat) this.h.getValue();
    }

    private final float getMinScale() {
        Rect rect = this.b;
        if (rect == null) {
            rect = new Rect();
        }
        return LIZJ(rect);
    }

    private final int getSafeIntrinsicHeight() {
        Drawable drawable = getDrawable();
        if (drawable != null) {
            return drawable.getIntrinsicHeight();
        }
        return 0;
    }

    private final int getSafeIntrinsicWidth() {
        Drawable drawable = getDrawable();
        if (drawable != null) {
            return drawable.getIntrinsicWidth();
        }
        return 0;
    }

    public final void LJ() {
        C1804470wws c1804470wws = this.p;
        if (c1804470wws != null) {
            Intrinsics.checkNotNull(c1804470wws);
            c1804470wws.cancel();
            this.p = null;
        }
    }

    public final float getCurrentScale() {
        Matrix matrixLIZJ = C1804480wwt.LIZJ();
        matrixLIZJ.set(this.k);
        return C1804480wwt.LIZ(matrixLIZJ)[0];
    }

    private final float getMaxScale() {
        Rect rect = this.b;
        if (rect == null) {
            rect = new Rect();
        }
        if (!LJIIJJI()) {
            return 4.0f;
        }
        return 4.0f + Math.max(rect.width() / getDrawable().getIntrinsicWidth(), rect.height() / getDrawable().getIntrinsicHeight());
    }

    public final boolean LJIIJJI() {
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

    public final void setOnSingleTap(Function1<? super MotionEvent, Boolean> function1) {
        this.f = function1;
    }

    private final void setOuterMatrix(Matrix matrix) {
        this.k.set(matrix);
    }

    public final void setScaleListener(InterfaceC1804520wwx scaleListener) {
        Intrinsics.checkNotNullParameter(scaleListener, "scaleListener");
        this.e = scaleListener;
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap bm) {
        Intrinsics.checkNotNullParameter(bm, "bm");
        super.setImageBitmap(bm);
    }

    public final void setInitRect(Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        this.j.set(rect);
        this.i = true;
    }

    public final void LJIILLIIL(Bitmap bm) {
        Intrinsics.checkNotNullParameter(bm, "bm");
        LJIILIIL(false);
        if (!bm.isRecycled()) {
            setImageBitmap(bm);
        }
    }

    public final void setDisplayWindowRect(Rect displayRect) {
        Intrinsics.checkNotNullParameter(displayRect, "displayRect");
        if (this.b == null) {
            this.b = new Rect();
        }
        Rect rect = this.b;
        if (rect != null) {
            rect.set(displayRect);
        }
        this.a = true;
    }

    public final float LIZJ(Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        if (!LJIIJJI()) {
            return 1.0f;
        }
        return Math.max(rect.width() / getDrawable().getIntrinsicWidth(), rect.height() / getDrawable().getIntrinsicHeight());
    }

    public final RectF LJIIJ(RectF rectF) {
        if (rectF == null) {
            rectF = new RectF();
        } else {
            rectF.setEmpty();
        }
        if (LJIIJJI()) {
            Matrix matrixLIZJ = C1804480wwt.LIZJ();
            matrixLIZJ.set(this.k);
            rectF.set(0.0f, 0.0f, getDrawable().getIntrinsicWidth(), getDrawable().getIntrinsicHeight());
            matrixLIZJ.mapRect(rectF);
            C1804480wwt.LIZIZ(matrixLIZJ);
        }
        return rectF;
    }

    public final void LJIILIIL(boolean z) {
        this.k.reset();
        this.l = 0;
        this.f8936m.set(0.0f, 0.0f);
        this.n.set(0.0f, 0.0f);
        this.o = 0.0f;
        LJ();
        LJIJI(false);
        if (z) {
            invalidate();
        }
    }

    public final void LJIIZILJ(Matrix matrix) {
        if (matrix == null) {
            return;
        }
        this.k.set(matrix);
        this.l = 0;
        this.f8936m.set(0.0f, 0.0f);
        this.n.set(0.0f, 0.0f);
        this.o = 0.0f;
        LJ();
        LJIJI(false);
        invalidate();
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i) {
        if (this.l == 2) {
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
        if (this.l == 2) {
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

    public final void LJIJI(boolean z) {
        float f;
        int width;
        float f2;
        int height;
        int width2;
        int height2;
        float minScale;
        float f3;
        float f4;
        InterfaceC1804520wwx interfaceC1804520wwx;
        if (!LJIIJJI()) {
            return;
        }
        Matrix matrixLIZJ = C1804480wwt.LIZJ();
        matrixLIZJ.set(this.k);
        boolean z2 = false;
        float f5 = C1804480wwt.LIZ(matrixLIZJ)[0];
        C1804480wwt.LIZ(this.k);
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
            z2 = true;
        }
        boolean z3 = !z2;
        Matrix matrixLIZLLL = C1804480wwt.LIZLLL(matrixLIZJ);
        PointF pointF = this.f8936m;
        float f10 = pointF.x;
        if (f10 == 0.0f && pointF.y == 0.0f) {
            matrixLIZLLL.postScale(minScale, minScale, this.j.centerX(), this.j.centerY());
        } else {
            matrixLIZLLL.postScale(minScale, minScale, f10, pointF.y);
        }
        float intrinsicWidth = getDrawable().getIntrinsicWidth();
        float intrinsicHeight = getDrawable().getIntrinsicHeight();
        C1804510www c1804510www = C1804480wwt.LIZIZ;
        RectF rectFLIZJ = c1804510www.LIZJ();
        Intrinsics.checkNotNull(rectFLIZJ);
        RectF rectF = rectFLIZJ;
        rectF.set(0.0f, 0.0f, intrinsicWidth, intrinsicHeight);
        matrixLIZLLL.mapRect(rectF);
        float f11 = rectF.right;
        float f12 = rectF.left;
        if (f11 - f12 < f8) {
            f3 = ((f + f6) / 2.0f) - ((f11 + f12) / 2.0f);
        } else if (f12 > f) {
            f3 = f - f12;
        } else if (f11 < f6) {
            f3 = f6 - f11;
        } else {
            f3 = 0.0f;
        }
        float f13 = rectF.bottom;
        float f14 = rectF.top;
        if (f13 - f14 < f9) {
            f4 = ((f2 + f7) / 2.0f) - ((f13 + f14) / 2.0f);
        } else if (f14 > f2) {
            f4 = f2 - f14;
        } else if (f13 < f7) {
            f4 = f7 - f13;
        } else {
            f4 = 0.0f;
        }
        if (f3 == 0.0f && f4 == 0.0f && !z3) {
            invalidate();
            if (z && (interfaceC1804520wwx = this.e) != null) {
                interfaceC1804520wwx.LLILIL();
            }
            if (this.i) {
                this.i = false;
            }
        } else {
            Matrix matrixLIZLLL2 = C1804480wwt.LIZLLL(this.k);
            PointF pointF2 = this.f8936m;
            float f15 = pointF2.x;
            if (f15 == 0.0f && pointF2.y == 0.0f) {
                matrixLIZLLL2.postScale(minScale, minScale, this.j.centerX(), this.j.centerY());
            } else {
                matrixLIZLLL2.postScale(minScale, minScale, f15, pointF2.y);
            }
            matrixLIZLLL2.postTranslate(f3, f4);
            LJ();
            C1804470wws c1804470wws = new C1804470wws(this, this.k, matrixLIZLLL2, z);
            this.p = c1804470wws;
            Intrinsics.checkNotNull(c1804470wws);
            c1804470wws.start();
            C1804480wwt.LIZIZ(matrixLIZLLL2);
        }
        if (((LinkedList) c1804510www.LIZIZ).size() < c1804510www.LIZ) {
            ((LinkedList) c1804510www.LIZIZ).offer(rectF);
        }
        C1804480wwt.LIZIZ(matrixLIZLLL);
        C1804480wwt.LIZIZ(matrixLIZJ);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        int width;
        float f2;
        int height;
        boolean z;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (LJIIJJI()) {
            if (this.c && !this.d && this.b != null) {
                if (LJIIJJI()) {
                    Matrix matrixLIZJ = C1804480wwt.LIZJ();
                    matrixLIZJ.set(this.k);
                    float f3 = C1804480wwt.LIZ(this.k)[0];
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
                    Matrix matrixLIZLLL = C1804480wwt.LIZLLL(matrixLIZJ);
                    PointF pointF = this.f8936m;
                    matrixLIZLLL.postScale(minScale, minScale, pointF.x, pointF.y);
                    float intrinsicWidth = getDrawable().getIntrinsicWidth();
                    float intrinsicHeight = getDrawable().getIntrinsicHeight();
                    C1804510www c1804510www = C1804480wwt.LIZIZ;
                    RectF rectFLIZJ = c1804510www.LIZJ();
                    Intrinsics.checkNotNull(rectFLIZJ);
                    RectF rectF = rectFLIZJ;
                    rectF.set(0.0f, 0.0f, intrinsicWidth, intrinsicHeight);
                    matrixLIZLLL.mapRect(rectF);
                    float f6 = f + f4;
                    float f7 = 2;
                    float f8 = (f6 / f7) - ((rectF.left + rectF.right) / f7);
                    float f9 = ((f2 + f5) / f7) - ((rectF.top + rectF.bottom) / f7);
                    if (f8 != 0.0f || f9 != 0.0f || z2) {
                        Matrix matrixLIZLLL2 = C1804480wwt.LIZLLL(this.k);
                        PointF pointF2 = this.f8936m;
                        matrixLIZLLL2.postScale(minScale, minScale, pointF2.x, pointF2.y);
                        matrixLIZLLL2.postTranslate(f8, f9);
                        this.k.set(matrixLIZLLL2);
                        C1804480wwt.LIZIZ(matrixLIZLLL2);
                    }
                    if (((LinkedList) c1804510www.LIZIZ).size() < c1804510www.LIZ) {
                        ((LinkedList) c1804510www.LIZIZ).offer(rectF);
                    }
                    C1804480wwt.LIZIZ(matrixLIZLLL);
                    C1804480wwt.LIZIZ(matrixLIZJ);
                }
                this.d = true;
            }
            Matrix matrixLIZJ2 = C1804480wwt.LIZJ();
            matrixLIZJ2.set(this.k);
            setImageMatrix(matrixLIZJ2);
            C1804480wwt.LIZIZ(matrixLIZJ2);
        }
        try {
            super.onDraw(canvas);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.ru.w.PinchImageView", "odra", "java/lang/Exception", ProfileManager.VERSION);
            C1771850w6G.LJFF(e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0167  */
    @Override // androidx.appcompat.widget.AppCompatImageView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r15) {
        /*
            Method dump skipped, instructions count: 420
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.closefriends.runtime.widget.PinchImageView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PinchImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void LJIIIIZZ(Function1<? super Bitmap, Boolean> exportBitmapSuccess, final Function1<? super Boolean, Unit> finished) {
        Intrinsics.checkNotNullParameter(exportBitmapSuccess, "exportBitmapSuccess");
        Intrinsics.checkNotNullParameter(finished, "finished");
        if (!LJIIJJI()) {
            return;
        }
        Task.callInBackground(new ACallableS128S0200000_35(this, exportBitmapSuccess, 8)).continueWith(new Continuation() { // from class: X.02hS
            /* JADX WARN: Multi-variable type inference failed */
            @Override // bolts.Continuation
            public final Object then(Task task) {
                if (task.getError() != null) {
                    finished.invoke(Boolean.FALSE);
                } else {
                    Function1<Boolean, Unit> function1 = finished;
                    Object result = task.getResult();
                    Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
                    function1.invoke(result);
                }
                return Unit.INSTANCE;
            }
        }, Task.UI_THREAD_EXECUTOR);
    }

    public final void LJIJJ(Rect initRect, Rect displayRect) {
        float f;
        float f2;
        Intrinsics.checkNotNullParameter(initRect, "initRect");
        Intrinsics.checkNotNullParameter(displayRect, "displayRect");
        setDisplayWindowRect(displayRect);
        setInitRect(initRect);
        Matrix matrix = new Matrix();
        if (LJIIJJI()) {
            float intrinsicWidth = getDrawable().getIntrinsicWidth();
            float intrinsicHeight = getDrawable().getIntrinsicHeight();
            int width = getWidth();
            float height = getHeight();
            float f3 = width;
            float f4 = 0.0f;
            if (intrinsicWidth * height > f3 * intrinsicHeight) {
                f2 = height / intrinsicHeight;
                f = 0.0f;
                f4 = (f3 - (intrinsicWidth * f2)) * 0.5f;
            } else {
                float f5 = f3 / intrinsicWidth;
                f = (height - (intrinsicHeight * f5)) * 0.5f;
                f2 = f5;
            }
            matrix.setScale(f2, f2);
            matrix.postTranslate(f4, f);
        }
        this.k.set(matrix);
        LJ();
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00f5 A[PHI: r1 r4
      0x00f5: PHI (r1v7 float) = (r1v6 float), (r1v8 float) binds: [B:25:0x00e9, B:27:0x00f1] A[DONT_GENERATE, DONT_INLINE]
      0x00f5: PHI (r4v1 float) = (r4v0 float), (r4v3 float) binds: [B:25:0x00e9, B:27:0x00f1] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIL(android.graphics.Rect r11, float r12) {
        /*
            Method dump skipped, instructions count: 247
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.closefriends.runtime.widget.PinchImageView.LJIIL(android.graphics.Rect, float):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PinchImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS559S0200000_34(context, this, 1));
        RectF rectFLIZJ = C1804480wwt.LIZIZ.LIZJ();
        Intrinsics.checkNotNull(rectFLIZJ);
        this.j = rectFLIZJ;
        this.k = new Matrix();
        super.setScaleType(ImageView.ScaleType.MATRIX);
        this.f8936m = new PointF();
        this.n = new PointF();
    }

    public final void LJIJ(float f, float f2, float f3, float f4) {
        float[] fArr;
        float f5 = f - f3;
        float f6 = f2 - f4;
        this.o = C1804480wwt.LIZ(this.k)[0] / ((float) Math.sqrt((f5 * f5) + (f6 * f6)));
        C1804480wwt.LIZ(this.k);
        float[] fArr2 = {(f + f3) / 2.0f, (f2 + f4) / 2.0f};
        Matrix matrix = this.k;
        if (matrix != null) {
            fArr = new float[2];
            Matrix matrixLIZJ = C1804480wwt.LIZJ();
            matrix.invert(matrixLIZJ);
            matrixLIZJ.mapPoints(fArr, fArr2);
            C1804480wwt.LIZIZ(matrixLIZJ);
        } else {
            fArr = new float[2];
        }
        this.n.set(fArr[0], fArr[1]);
    }
}
