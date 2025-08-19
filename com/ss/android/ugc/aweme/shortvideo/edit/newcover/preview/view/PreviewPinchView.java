package com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.view;

import X.C0U19;
import X.C0XNL;
import X.C1899130zPY;
import X.C1899140zPZ;
import X.C1APH;
import X.C1APJ;
import X.C1APK;
import X.InterfaceC769410U0a;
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
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.view.PreviewPinchView;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes42.dex */
public class PreviewPinchView extends AppCompatImageView {
    public final GestureDetector A;
    public boolean a;
    public Rect b;
    public boolean c;
    public boolean d;
    public float e;
    public boolean f;
    public boolean g;
    public boolean h;
    public int i;
    public RectF j;
    public View.OnClickListener k;
    public View.OnLongClickListener l;

    /* renamed from: m, reason: collision with root package name */
    public final Matrix f12466m;
    public int n;
    public float o;
    public boolean p;
    public final ArrayList<InterfaceC769410U0a> q;
    public List<C0U19> r;
    public List<C0U19> s;

    /* renamed from: t, reason: collision with root package name */
    public int f12467t;
    public final PointF u;
    public final PointF v;
    public float w;
    public C1899140zPZ x;
    public C1APJ y;
    public C1899130zPY z;

    public RectF getMask() {
        return null;
    }

    public void setMoveAnimListener(C1APK c1apk) {
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
    }

    public void setScrollRegion(Rect rect) {
    }

    public int getPinchMode() {
        return this.n;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    public float getTopDistance() {
        RectF rectFLJI = C1APH.LJI();
        LJIIIIZZ(rectFLJI);
        float f = -rectFLJI.top;
        C1APH.LJFF(rectFLJI);
        return f;
    }

    private float getMinScale() {
        if (LJIIJJI() && this.b != null) {
            return C1APH.LIZ(LJIIJ(null))[0];
        }
        return 1.0f;
    }

    public final void LIZJ() {
        C1899140zPZ c1899140zPZ = this.x;
        if (c1899140zPZ != null) {
            c1899140zPZ.cancel();
            this.x = null;
        }
        C1APJ c1apj = this.y;
        if (c1apj != null) {
            c1apj.cancel();
            this.y = null;
        }
        C1899130zPY c1899130zPY = this.z;
        if (c1899130zPY != null) {
            c1899130zPY.cancel();
            this.z = null;
        }
    }

    public final void LJIILIIL() {
        this.f12466m.reset();
        LJ();
        this.n = 0;
        this.u.set(0.0f, 0.0f);
        this.v.set(0.0f, 0.0f);
        this.w = 0.0f;
        LIZJ();
        invalidate();
    }

    public float getBottomDistance() {
        RectF rectFLJI = C1APH.LJI();
        LJIIIIZZ(rectFLJI);
        float bottom = getBottom() - rectFLJI.bottom;
        C1APH.LJFF(rectFLJI);
        return bottom;
    }

    public final void LJ() {
        List<C0U19> list;
        if (this.r != null && LJIIJJI()) {
            this.f12467t++;
            Iterator<C0U19> it = this.r.iterator();
            while (it.hasNext()) {
                it.next().LIZ();
            }
            int i = this.f12467t - 1;
            this.f12467t = i;
            if (i == 0 && (list = this.s) != null) {
                this.r = list;
                this.s = null;
            }
        }
    }

    public final boolean LJIIJJI() {
        if (getDrawable() != null && getDrawable().getIntrinsicWidth() > 0 && getDrawable().getIntrinsicHeight() > 0 && getWidth() > 0 && getHeight() > 0) {
            return true;
        }
        return false;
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

    /* JADX WARN: Removed duplicated region for block: B:28:0x0066 A[PHI: r5 r6
      0x0066: PHI (r5v2 float) = (r5v1 float), (r5v3 float) binds: [B:40:0x00b0, B:27:0x0064] A[DONT_GENERATE, DONT_INLINE]
      0x0066: PHI (r6v5 float) = (r6v4 float), (r6v6 float) binds: [B:40:0x00b0, B:27:0x0064] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIZILJ() {
        /*
            r11 = this;
            boolean r0 = r11.LJIIJJI()
            if (r0 == 0) goto L14
            boolean r0 = r11.h
            if (r0 == 0) goto L14
            X.0zPY r0 = r11.z
            if (r0 == 0) goto L15
            boolean r0 = r0.isRunning()
            if (r0 == 0) goto L15
        L14:
            return
        L15:
            android.graphics.Matrix r0 = r11.f12466m
            float[] r0 = X.C1APH.LIZ(r0)
            r10 = 0
            r2 = r0[r10]
            android.graphics.RectF r4 = X.C1APH.LJI()
            r11.LJIIIIZZ(r4)
            boolean r1 = r11.a
            if (r1 == 0) goto Lbf
            android.graphics.Rect r0 = r11.b
            int r0 = r0.left
        L2d:
            float r5 = (float) r0
            if (r1 == 0) goto Lb9
            android.graphics.Rect r0 = r11.b
            int r0 = r0.right
        L34:
            float r7 = (float) r0
            boolean r0 = r11.a
            r9 = 0
            if (r0 == 0) goto Lb3
            android.graphics.Rect r0 = r11.b
            int r0 = r0.top
            float r8 = (float) r0
            android.graphics.Rect r0 = r11.b
            int r0 = r0.bottom
        L43:
            float r6 = (float) r0
            android.content.Context r1 = r11.getContext()
            r0 = 1084227584(0x40a00000, float:5.0)
            float r3 = com.bytedance.common.utility.UIUtils.dip2Px(r1, r0)
            r0 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 <= 0) goto La0
            float r1 = r4.left
            int r0 = r11.i
            float r2 = (float) r0
            float r0 = r2 + r5
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 < 0) goto L94
            float r5 = r5 - r1
            float r5 = r5 - r3
        L61:
            r6 = 0
        L62:
            int r0 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            if (r0 == 0) goto L90
        L66:
            boolean r0 = r11.h
            if (r0 == 0) goto L90
            r11.LIZJ()
            X.0zPY r0 = r11.z
            if (r0 != 0) goto L78
            X.0zPY r0 = new X.0zPY
            r0.<init>(r11)
            r11.z = r0
        L78:
            X.0zPY r3 = r11.z
            r3.getClass()
            r2 = 2
            float[] r1 = new float[r2]
            r1[r10] = r5
            r0 = 1
            r1[r0] = r6
            r3.a = r1
            float[] r0 = new float[r2]
            r3.b = r0
            X.0zPY r0 = r11.z
            r0.start()
        L90:
            X.C1APH.LJFF(r4)
            return
        L94:
            float r1 = r4.right
            float r0 = r7 - r2
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 > 0) goto L90
            float r7 = r7 - r1
            float r5 = r7 + r3
            goto L61
        La0:
            float r6 = r6 - r8
            r2 = 1073741824(0x40000000, float:2.0)
            float r6 = r6 / r2
            float r6 = r6 + r8
            float r1 = r4.top
            float r0 = r4.bottom
            float r0 = r0 - r1
            float r0 = r0 / r2
            float r1 = r1 + r0
            float r6 = r6 - r1
            r5 = 0
            int r0 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
            if (r0 != 0) goto L66
            goto L62
        Lb3:
            r8 = 0
            int r0 = r11.getHeight()
            goto L43
        Lb9:
            int r0 = r11.getWidth()
            goto L34
        Lbf:
            r0 = 0
            goto L2d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.view.PreviewPinchView.LJIIZILJ():void");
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

    public void setOutMatrix(Matrix matrix) {
        this.f12466m.reset();
        this.f12466m.set(matrix);
        invalidate();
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
        Matrix matrixLIZLLL = C1APH.LIZLLL();
        LJIIJ(matrixLIZLLL).postConcat(this.f12466m);
        rectF.set(0.0f, 0.0f, getDrawable().getIntrinsicWidth(), getDrawable().getIntrinsicHeight());
        matrixLIZLLL.mapRect(rectF);
        C1APH.LIZJ(matrixLIZLLL);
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
            RectF rectFLJII = C1APH.LJII(getDrawable().getIntrinsicWidth(), getDrawable().getIntrinsicHeight());
            RectF rectFLJII2 = C1APH.LJII(getWidth(), getHeight());
            Rect rect = this.b;
            if (rect != null && !rect.isEmpty()) {
                RectF rectFLJI = C1APH.LJI();
                rectFLJI.set(0.0f, 0.0f, this.b.width(), this.b.height());
                C1APH.LIZIZ(matrix, rectFLJII, rectFLJI);
                Rect rect2 = this.b;
                matrix.postTranslate(rect2.left, rect2.top);
                C1APH.LJFF(rectFLJI);
            } else {
                C1APH.LIZIZ(matrix, rectFLJII, rectFLJII2);
            }
            C1APH.LJFF(rectFLJII2);
            C1APH.LJFF(rectFLJII);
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
                    Matrix matrixLIZLLL = C1APH.LIZLLL();
                    LJIIJ(matrixLIZLLL).postConcat(this.f12466m);
                    boolean z = false;
                    float f3 = C1APH.LIZ(this.f12466m)[0];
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
                    Matrix matrixLJ = C1APH.LJ(matrixLIZLLL);
                    PointF pointF = this.u;
                    matrixLJ.postScale(minScale, minScale, pointF.x, pointF.y);
                    RectF rectFLJII = C1APH.LJII(getDrawable().getIntrinsicWidth(), getDrawable().getIntrinsicHeight());
                    matrixLJ.mapRect(rectFLJII);
                    float f6 = ((f + f4) / 2.0f) - ((rectFLJII.left + rectFLJII.right) / 2.0f);
                    float f7 = ((f2 + f5) / 2.0f) - ((rectFLJII.top + rectFLJII.bottom) / 2.0f);
                    if (f6 != 0.0f || f7 != 0.0f || z) {
                        Matrix matrixLJ2 = C1APH.LJ(this.f12466m);
                        PointF pointF2 = this.u;
                        matrixLJ2.postScale(minScale, minScale, pointF2.x, pointF2.y);
                        matrixLJ2.postTranslate(f6, f7);
                        this.f12466m.set(matrixLJ2);
                        C1APH.LIZJ(matrixLJ2);
                    }
                    C1APH.LJFF(rectFLJII);
                    C1APH.LIZJ(matrixLJ);
                    C1APH.LIZJ(matrixLIZLLL);
                }
                this.d = true;
            }
            if (this.j != null) {
                if (LJIIJJI()) {
                    int intrinsicWidth = getDrawable().getIntrinsicWidth();
                    int intrinsicHeight = getDrawable().getIntrinsicHeight();
                    RectF rectF = this.j;
                    float f8 = intrinsicWidth;
                    float f9 = rectF.left * f8;
                    float f10 = intrinsicHeight;
                    float f11 = rectF.top * f10;
                    float f12 = rectF.right * f8;
                    float f13 = rectF.bottom * f10;
                    RectF rectFLJI = C1APH.LJI();
                    rectFLJI.set(0.0f, 0.0f, getWidth(), getHeight());
                    Rect rect = this.b;
                    if (rect != null && !rect.isEmpty()) {
                        rectFLJI.set(this.b);
                    }
                    Matrix matrixLIZLLL2 = C1APH.LIZLLL();
                    matrixLIZLLL2.reset();
                    matrixLIZLLL2.postTranslate(rectFLJI.left - f9, rectFLJI.top - f11);
                    float fMax = Math.max(rectFLJI.width() / (f12 - f9), rectFLJI.height() / (f13 - f11));
                    if (fMax > getMaxScale() && Math.abs(fMax - getMaxScale()) < 0.01f) {
                        fMax = getMaxScale() - 0.01f;
                    }
                    if (fMax > getMaxScale()) {
                        C1APH.LJFF(rectFLJI);
                        C1APH.LIZJ(matrixLIZLLL2);
                    } else {
                        matrixLIZLLL2.postScale(fMax, fMax, rectFLJI.left, rectFLJI.top);
                        Matrix matrixLIZLLL3 = C1APH.LIZLLL();
                        Matrix matrixLIZLLL4 = C1APH.LIZLLL();
                        LJIIJ(matrixLIZLLL3);
                        if (!matrixLIZLLL3.invert(matrixLIZLLL4)) {
                            C1APH.LJFF(rectFLJI);
                            C1APH.LIZJ(matrixLIZLLL2);
                            C1APH.LIZJ(matrixLIZLLL3);
                            C1APH.LIZJ(matrixLIZLLL4);
                        } else {
                            this.f12466m.reset();
                            this.f12466m.setConcat(matrixLIZLLL2, matrixLIZLLL4);
                            C1APH.LJFF(rectFLJI);
                            C1APH.LIZJ(matrixLIZLLL2);
                            C1APH.LIZJ(matrixLIZLLL3);
                            C1APH.LIZJ(matrixLIZLLL4);
                        }
                    }
                }
                this.j = null;
            }
            Matrix matrixLIZLLL5 = C1APH.LIZLLL();
            Matrix matrixLJIIJ = LJIIJ(matrixLIZLLL5);
            matrixLJIIJ.postConcat(this.f12466m);
            setImageMatrix(matrixLJIIJ);
            C1APH.LIZJ(matrixLIZLLL5);
        }
        super.onDraw(canvas);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        float f;
        int width;
        float f2;
        int height;
        int width2;
        int height2;
        float f3;
        boolean z;
        float f4;
        float f5;
        C1899140zPZ c1899140zPZ;
        super.onTouchEvent(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action != 1 && action != 3) {
            if (action == 6) {
                if (this.n == 2 && motionEvent.getPointerCount() > 2) {
                    if ((motionEvent.getAction() >> 8) == 0) {
                        LJIILLIIL(motionEvent.getX(1), motionEvent.getY(1), motionEvent.getX(2), motionEvent.getY(2));
                    } else if ((motionEvent.getAction() >> 8) == 1) {
                        LJIILLIIL(motionEvent.getX(0), motionEvent.getY(0), motionEvent.getX(2), motionEvent.getY(2));
                    }
                }
            } else if (action == 0) {
                C1899140zPZ c1899140zPZ2 = this.x;
                if (c1899140zPZ2 == null || !c1899140zPZ2.isRunning()) {
                    LIZJ();
                    this.n = 1;
                    this.u.set(motionEvent.getX(), motionEvent.getY());
                }
            } else if (action == 5) {
                LIZJ();
                if (this.n == 1 && this.p) {
                    LJIIL("drag", true);
                }
                this.n = 2;
                LJIILLIIL(motionEvent.getX(0), motionEvent.getY(0), motionEvent.getX(1), motionEvent.getY(1));
            } else if (action == 2 && ((c1899140zPZ = this.x) == null || !c1899140zPZ.isRunning())) {
                int i2 = this.n;
                if (i2 == 1) {
                    this.p = LJIJ(motionEvent.getX() - this.u.x, motionEvent.getY() - this.u.y);
                    this.u.set(motionEvent.getX(), motionEvent.getY());
                } else if (i2 == 2 && motionEvent.getPointerCount() > 1) {
                    float x = motionEvent.getX(0);
                    float y = motionEvent.getY(0);
                    float x2 = x - motionEvent.getX(1);
                    float y2 = y - motionEvent.getY(1);
                    float fSqrt = (float) Math.sqrt((x2 * x2) + (y2 * y2));
                    float x3 = motionEvent.getX(0);
                    float y3 = motionEvent.getY(0);
                    this.u.set((x3 + motionEvent.getX(1)) / 2.0f, (y3 + motionEvent.getY(1)) / 2.0f);
                    PointF pointF = this.v;
                    float f6 = this.w;
                    PointF pointF2 = this.u;
                    if (LJIIJJI() && this.f) {
                        this.o = f6 * fSqrt;
                        Matrix matrixLIZLLL = C1APH.LIZLLL();
                        float f7 = this.o;
                        matrixLIZLLL.postScale(f7, f7, pointF.x, pointF.y);
                        matrixLIZLLL.postTranslate(pointF2.x - pointF.x, pointF2.y - pointF.y);
                        this.f12466m.set(matrixLIZLLL);
                        C1APH.LIZJ(matrixLIZLLL);
                        LJ();
                        invalidate();
                    }
                }
            }
        } else {
            if (this.n == 2 && LJIIJJI()) {
                Matrix matrixLIZLLL2 = C1APH.LIZLLL();
                LJIIJ(matrixLIZLLL2).postConcat(this.f12466m);
                float f8 = C1APH.LIZ(matrixLIZLLL2)[0];
                C1APH.LIZ(this.f12466m);
                if (this.a) {
                    f = this.b.left;
                    width = this.b.right;
                } else {
                    f = 0.0f;
                    width = getWidth();
                }
                float f9 = width;
                if (this.a) {
                    f2 = this.b.top;
                    height = this.b.bottom;
                } else {
                    f2 = 0.0f;
                    height = getHeight();
                }
                float f10 = height;
                if (this.a) {
                    width2 = this.b.width();
                } else {
                    width2 = getWidth();
                }
                float f11 = width2;
                if (this.a) {
                    height2 = this.b.height();
                } else {
                    height2 = getHeight();
                }
                float f12 = height2;
                float maxScale = getMaxScale();
                if (f8 > maxScale) {
                    f3 = maxScale / f8;
                } else {
                    f3 = 1.0f;
                }
                float minScale = getMinScale();
                if (f8 * f3 < minScale) {
                    f3 = minScale / f8;
                }
                if (f3 != 1.0f) {
                    z = true;
                } else {
                    z = false;
                }
                Matrix matrixLJ = C1APH.LJ(matrixLIZLLL2);
                PointF pointF3 = this.u;
                matrixLJ.postScale(f3, f3, pointF3.x, pointF3.y);
                RectF rectFLJII = C1APH.LJII(getDrawable().getIntrinsicWidth(), getDrawable().getIntrinsicHeight());
                matrixLJ.mapRect(rectFLJII);
                float f13 = rectFLJII.right;
                float f14 = rectFLJII.left;
                if (f13 - f14 < f11) {
                    f4 = ((f + f9) / 2.0f) - ((f13 + f14) / 2.0f);
                } else if (f14 > f) {
                    f4 = f - f14;
                } else if (f13 < f9) {
                    f4 = f9 - f13;
                } else {
                    f4 = 0.0f;
                }
                float f15 = rectFLJII.bottom;
                float f16 = rectFLJII.top;
                if (f15 - f16 < f12) {
                    f5 = ((f2 + f10) / 2.0f) - ((f15 + f16) / 2.0f);
                } else if (f16 > f2) {
                    f5 = f2 - f16;
                } else if (f15 < f10) {
                    f5 = f10 - f15;
                } else {
                    f5 = 0.0f;
                }
                if (f4 != 0.0f || f5 != 0.0f) {
                    z = true;
                }
                if (z) {
                    Matrix matrixLJ2 = C1APH.LJ(this.f12466m);
                    PointF pointF4 = this.u;
                    matrixLJ2.postScale(f3, f3, pointF4.x, pointF4.y);
                    matrixLJ2.postTranslate(f4, f5);
                    LIZJ();
                    C1899140zPZ c1899140zPZ3 = new C1899140zPZ(this, this.f12466m, matrixLJ2);
                    this.x = c1899140zPZ3;
                    c1899140zPZ3.start();
                    C1APH.LIZJ(matrixLJ2);
                    if (f3 > 1.0f) {
                        LJIIL("zoom_in", false);
                    } else {
                        LJIIL("zoom_out", false);
                    }
                    i = 1;
                } else {
                    float f17 = this.o;
                    if (f17 > 1.0f) {
                        i = 1;
                        LJIIL("zoom_out", true);
                    } else {
                        i = 1;
                        if (f17 < 1.0f) {
                            LJIIL("zoom_in", true);
                        }
                    }
                }
                C1APH.LJFF(rectFLJII);
                C1APH.LIZJ(matrixLJ);
                C1APH.LIZJ(matrixLIZLLL2);
            } else {
                i = 1;
            }
            if (this.n == i) {
                LJIIL("drag", this.p);
                LJIIZILJ();
            }
            this.n = 0;
        }
        this.A.onTouchEvent(motionEvent);
        if (Boolean.TRUE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(true, motionEvent, this);
                    return true;
                }
                return true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.new4.pre2.v.PreviewPinchView", "com_ss_android_ugc_aweme_shortvideo_edit_newcover_preview_view_PreviewPinchView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                return true;
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJIIL(String str, boolean z) {
        Iterator<InterfaceC769410U0a> it = this.q.iterator();
        while (it.hasNext()) {
            it.next().LIZ(str, z);
        }
    }

    public PreviewPinchView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.e = -1.0f;
        this.f = true;
        this.g = true;
        this.f12466m = new Matrix();
        this.n = 0;
        this.o = 1.0f;
        this.p = false;
        this.q = new ArrayList<>();
        this.u = new PointF();
        this.v = new PointF();
        this.w = 0.0f;
        this.A = new GestureDetector(getContext(), new GestureDetector.SimpleOnGestureListener() { // from class: X.1API
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final void onLongPress(MotionEvent motionEvent) {
                PreviewPinchView previewPinchView = this.a;
                View.OnLongClickListener onLongClickListener = previewPinchView.l;
                if (onLongClickListener != null) {
                    onLongClickListener.onLongClick(previewPinchView);
                }
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
                PreviewPinchView previewPinchView = this.a;
                View.OnClickListener onClickListener = previewPinchView.k;
                if (onClickListener != null) {
                    onClickListener.onClick(previewPinchView);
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
                PreviewPinchView previewPinchView = this.a;
                if (previewPinchView.n == 1) {
                    C1899140zPZ c1899140zPZ = previewPinchView.x;
                    if (c1899140zPZ == null || !c1899140zPZ.isRunning()) {
                        PreviewPinchView previewPinchView2 = this.a;
                        float x = motionEvent.getX();
                        float y = motionEvent.getY();
                        if (previewPinchView2.LJIIJJI() && previewPinchView2.g) {
                            Matrix matrixLIZLLL = C1APH.LIZLLL();
                            previewPinchView2.LJIIJ(matrixLIZLLL);
                            float f5 = C1APH.LIZ(matrixLIZLLL)[0];
                            float f6 = C1APH.LIZ(previewPinchView2.f12466m)[0] * f5;
                            if (previewPinchView2.a) {
                                f = previewPinchView2.b.left;
                                width = previewPinchView2.b.right;
                            } else {
                                f = 0.0f;
                                width = previewPinchView2.getWidth();
                            }
                            float f7 = width;
                            if (previewPinchView2.a) {
                                f2 = previewPinchView2.b.top;
                                height = previewPinchView2.b.bottom;
                            } else {
                                f2 = 0.0f;
                                height = previewPinchView2.getHeight();
                            }
                            float f8 = height;
                            if (previewPinchView2.a) {
                                width2 = previewPinchView2.b.width();
                            } else {
                                width2 = previewPinchView2.getWidth();
                            }
                            float f9 = width2;
                            if (previewPinchView2.a) {
                                height2 = previewPinchView2.b.height();
                            } else {
                                height2 = previewPinchView2.getHeight();
                            }
                            float f10 = height2;
                            float maxScale2 = previewPinchView2.getMaxScale();
                            if (f6 < previewPinchView2.getMaxScale()) {
                                maxScale = previewPinchView2.getMaxScale();
                            } else {
                                maxScale = f5;
                            }
                            if (maxScale <= maxScale2) {
                                maxScale2 = maxScale;
                            }
                            if (maxScale2 >= f5) {
                                f5 = maxScale2;
                            }
                            Matrix matrixLJ = C1APH.LJ(previewPinchView2.f12466m);
                            float f11 = f5 / f6;
                            matrixLJ.postScale(f11, f11, x, y);
                            float f12 = f9 / 2.0f;
                            float f13 = f10 / 2.0f;
                            matrixLJ.postTranslate(f12 - x, f13 - y);
                            Matrix matrixLJ2 = C1APH.LJ(matrixLIZLLL);
                            matrixLJ2.postConcat(matrixLJ);
                            RectF rectFLJII = C1APH.LJII(previewPinchView2.getDrawable().getIntrinsicWidth(), previewPinchView2.getDrawable().getIntrinsicHeight());
                            matrixLJ2.mapRect(rectFLJII);
                            float f14 = rectFLJII.right;
                            float f15 = rectFLJII.left;
                            if (f14 - f15 < f9) {
                                f3 = f12 - ((f14 + f15) / 2.0f);
                            } else if (f15 > f) {
                                f3 = f - f15;
                            } else if (f14 < f7) {
                                f3 = f7 - f14;
                            } else {
                                f3 = 0.0f;
                            }
                            float f16 = rectFLJII.bottom;
                            float f17 = rectFLJII.top;
                            if (f16 - f17 < f10) {
                                f4 = f13 - ((f16 + f17) / 2.0f);
                            } else if (f17 > f2) {
                                f4 = f2 - f17;
                            } else if (f16 < f8) {
                                f4 = f8 - f16;
                            } else {
                                f4 = 0.0f;
                            }
                            matrixLJ.postTranslate(f3, f4);
                            previewPinchView2.LIZJ();
                            C1899140zPZ c1899140zPZ2 = new C1899140zPZ(previewPinchView2, previewPinchView2.f12466m, matrixLJ);
                            previewPinchView2.x = c1899140zPZ2;
                            c1899140zPZ2.start();
                            C1APH.LJFF(rectFLJII);
                            C1APH.LIZJ(matrixLJ2);
                            C1APH.LIZJ(matrixLJ);
                            C1APH.LIZJ(matrixLIZLLL);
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
                C1899140zPZ c1899140zPZ;
                C1899130zPY c1899130zPY;
                float f3 = C1APH.LIZ(this.a.f12466m)[0];
                PreviewPinchView previewPinchView = this.a;
                if (previewPinchView.n == 0 && previewPinchView.h && Math.abs(f2) > 0.0f && f3 == 1.0f) {
                    int i = (Math.abs(f) > 500.0f ? 1 : (Math.abs(f) == 500.0f ? 0 : -1));
                    this.a.getClass();
                    if (0 == 0) {
                        this.a.LJIIZILJ();
                        return true;
                    }
                    this.a.LIZJ();
                    this.a.getClass();
                    throw null;
                }
                PreviewPinchView previewPinchView2 = this.a;
                if (previewPinchView2.n == 0 && (((c1899140zPZ = previewPinchView2.x) == null || !c1899140zPZ.isRunning()) && ((c1899130zPY = this.a.z) == null || !c1899130zPY.isRunning()))) {
                    PreviewPinchView previewPinchView3 = this.a;
                    if (previewPinchView3.LJIIJJI()) {
                        previewPinchView3.LIZJ();
                        C1APJ c1apj = new C1APJ(previewPinchView3, f / 60.0f, f2 / 60.0f);
                        previewPinchView3.y = c1apj;
                        c1apj.start();
                    }
                }
                return true;
            }
        });
        super.setScaleType(ImageView.ScaleType.MATRIX);
        this.i = (int) UIUtils.dip2Px(getContext(), 30.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00e7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIJ(float r14, float r15) {
        /*
            Method dump skipped, instructions count: 233
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.view.PreviewPinchView.LJIJ(float, float):boolean");
    }

    public final void LJIILLIIL(float f, float f2, float f3, float f4) {
        float[] fArr;
        float f5 = f - f3;
        float f6 = f2 - f4;
        this.w = C1APH.LIZ(this.f12466m)[0] / ((float) Math.sqrt((f5 * f5) + (f6 * f6)));
        float[] fArr2 = {(f + f3) / 2.0f, (f2 + f4) / 2.0f};
        Matrix matrix = this.f12466m;
        if (matrix != null) {
            fArr = new float[2];
            Matrix matrixLIZLLL = C1APH.LIZLLL();
            matrix.invert(matrixLIZLLL);
            matrixLIZLLL.mapPoints(fArr, fArr2);
            C1APH.LIZJ(matrixLIZLLL);
        } else {
            fArr = new float[2];
        }
        this.v.set(fArr[0], fArr[1]);
    }
}
