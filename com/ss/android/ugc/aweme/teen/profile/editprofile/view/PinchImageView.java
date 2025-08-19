package com.ss.android.ugc.aweme.teen.profile.editprofile.view;

import X.C0XNL;
import X.C183W;
import X.C1AP9;
import X.C1APA;
import X.C1APC;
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
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import com.ss.android.ugc.aweme.teen.profile.editprofile.view.PinchImageView;
import defpackage.v2;
import java.util.LinkedList;

/* loaded from: classes42.dex */
public class PinchImageView extends AppCompatImageView {
    public boolean a;
    public Rect b;
    public View.OnClickListener c;
    public View.OnLongClickListener d;
    public final Matrix e;
    public int f;
    public int g;
    public final PointF h;
    public final PointF i;
    public float j;
    public C1APA k;
    public C183W l;

    /* renamed from: m, reason: collision with root package name */
    public final GestureDetector f12993m;

    public final void LJ() {
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
    }

    public int getPinchMode() {
        return this.f;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    public final void LIZJ() {
        C1APA c1apa = this.k;
        if (c1apa != null) {
            c1apa.cancel();
            this.k = null;
        }
        C183W c183w = this.l;
        if (c183w != null) {
            c183w.cancel();
            this.l = null;
        }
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
            return (this.b.width() / getWidth()) * (getWidth() / (C1AP9.LIZ(LJIIJ(null))[0] * getDrawable().getIntrinsicWidth()));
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

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.c = onClickListener;
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.d = onLongClickListener;
    }

    public void setDisplayWindowRect(Rect rect) {
        this.b = rect;
        if (rect != null) {
            this.a = true;
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        if (LJIIJJI()) {
            Matrix matrixLIZJ = C1AP9.LIZJ();
            Matrix matrixLJIIJ = LJIIJ(matrixLIZJ);
            matrixLJIIJ.postConcat(this.e);
            setImageMatrix(matrixLJIIJ);
            C1AP9.LIZIZ(matrixLIZJ);
        }
        super.onDraw(canvas);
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
        Matrix matrixLIZJ = C1AP9.LIZJ();
        LJIIJ(matrixLIZJ).postConcat(this.e);
        rectF.set(0.0f, 0.0f, getDrawable().getIntrinsicWidth(), getDrawable().getIntrinsicHeight());
        matrixLIZJ.mapRect(rectF);
        C1AP9.LIZIZ(matrixLIZJ);
        return rectF;
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i) {
        if (this.f == 2) {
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
        if (this.f == 2) {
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
            float intrinsicWidth = getDrawable().getIntrinsicWidth();
            float intrinsicHeight = getDrawable().getIntrinsicHeight();
            C1APC c1apc = C1AP9.LIZIZ;
            RectF rectFLIZJ = c1apc.LIZJ();
            rectFLIZJ.set(0.0f, 0.0f, intrinsicWidth, intrinsicHeight);
            float width = getWidth();
            float height = getHeight();
            RectF rectFLIZJ2 = c1apc.LIZJ();
            rectFLIZJ2.set(0.0f, 0.0f, width, height);
            matrix.setRectToRect(rectFLIZJ, rectFLIZJ2, Matrix.ScaleToFit.CENTER);
            if (((LinkedList) c1apc.LIZIZ).size() < c1apc.LIZ) {
                ((LinkedList) c1apc.LIZIZ).offer(rectFLIZJ2);
            }
            if (((LinkedList) c1apc.LIZIZ).size() < c1apc.LIZ) {
                ((LinkedList) c1apc.LIZIZ).offer(rectFLIZJ);
            }
        }
        return matrix;
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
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
        C1APA c1apa;
        super.onTouchEvent(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action != 1 && action != 3) {
            if (action == 6) {
                if (this.f == 2 && motionEvent.getPointerCount() > 2) {
                    if ((motionEvent.getAction() >> 8) == 0) {
                        LJIIL(motionEvent.getX(1), motionEvent.getY(1), motionEvent.getX(2), motionEvent.getY(2));
                    } else if ((motionEvent.getAction() >> 8) == 1) {
                        LJIIL(motionEvent.getX(0), motionEvent.getY(0), motionEvent.getX(2), motionEvent.getY(2));
                    }
                }
            } else if (action == 0) {
                C1APA c1apa2 = this.k;
                if (c1apa2 == null || !c1apa2.isRunning()) {
                    LIZJ();
                    this.f = 1;
                    this.h.set(motionEvent.getX(), motionEvent.getY());
                }
            } else if (action == 5) {
                LIZJ();
                this.f = 2;
                LJIIL(motionEvent.getX(0), motionEvent.getY(0), motionEvent.getX(1), motionEvent.getY(1));
            } else if (action == 2 && ((c1apa = this.k) == null || !c1apa.isRunning())) {
                int i = this.f;
                if (i == 1) {
                    LJIILIIL(motionEvent.getX() - this.h.x, motionEvent.getY() - this.h.y);
                    this.h.set(motionEvent.getX(), motionEvent.getY());
                } else if (i == 2 && motionEvent.getPointerCount() > 1) {
                    float x = motionEvent.getX(0);
                    float y = motionEvent.getY(0);
                    float x2 = x - motionEvent.getX(1);
                    float y2 = y - motionEvent.getY(1);
                    float fSqrt = (float) Math.sqrt((x2 * x2) + (y2 * y2));
                    float x3 = motionEvent.getX(0);
                    float y3 = motionEvent.getY(0);
                    this.h.set((x3 + motionEvent.getX(1)) / 2.0f, (y3 + motionEvent.getY(1)) / 2.0f);
                    PointF pointF = this.i;
                    float f6 = this.j;
                    PointF pointF2 = this.h;
                    if (LJIIJJI()) {
                        float f7 = f6 * fSqrt;
                        Matrix matrixLIZJ = C1AP9.LIZJ();
                        matrixLIZJ.postScale(f7, f7, pointF.x, pointF.y);
                        matrixLIZJ.postTranslate(pointF2.x - pointF.x, pointF2.y - pointF.y);
                        this.e.set(matrixLIZJ);
                        C1AP9.LIZIZ(matrixLIZJ);
                        LJ();
                        invalidate();
                    }
                }
            }
        } else {
            if (this.f == 2 && LJIIJJI()) {
                Matrix matrixLIZJ2 = C1AP9.LIZJ();
                LJIIJ(matrixLIZJ2).postConcat(this.e);
                float f8 = C1AP9.LIZ(matrixLIZJ2)[0];
                float f9 = C1AP9.LIZ(this.e)[0];
                if (this.a) {
                    f = this.b.left;
                    width = this.b.right;
                } else {
                    f = 0.0f;
                    width = getWidth();
                }
                float f10 = width;
                if (this.a) {
                    f2 = this.b.top;
                    height = this.b.bottom;
                } else {
                    f2 = 0.0f;
                    height = getHeight();
                }
                float f11 = height;
                if (this.a) {
                    width2 = this.b.width();
                } else {
                    width2 = getWidth();
                }
                float f12 = width2;
                if (this.a) {
                    height2 = this.b.height();
                } else {
                    height2 = getHeight();
                }
                float f13 = height2;
                float maxScale = getMaxScale();
                if (f8 > maxScale) {
                    f3 = maxScale / f8;
                } else {
                    f3 = 1.0f;
                }
                float minScale = getMinScale();
                if (f9 * f3 < minScale) {
                    f3 = minScale / f9;
                }
                if (f3 != 1.0f) {
                    z = true;
                } else {
                    z = false;
                }
                Matrix matrixLIZLLL = C1AP9.LIZLLL(matrixLIZJ2);
                PointF pointF3 = this.h;
                matrixLIZLLL.postScale(f3, f3, pointF3.x, pointF3.y);
                float intrinsicWidth = getDrawable().getIntrinsicWidth();
                float intrinsicHeight = getDrawable().getIntrinsicHeight();
                C1APC c1apc = C1AP9.LIZIZ;
                RectF rectFLIZJ = c1apc.LIZJ();
                rectFLIZJ.set(0.0f, 0.0f, intrinsicWidth, intrinsicHeight);
                matrixLIZLLL.mapRect(rectFLIZJ);
                float f14 = rectFLIZJ.right;
                float f15 = rectFLIZJ.left;
                if (f14 - f15 < f12) {
                    f4 = ((f + f10) / 2.0f) - ((f14 + f15) / 2.0f);
                } else if (f15 > f) {
                    f4 = f - f15;
                } else if (f14 < f10) {
                    f4 = f10 - f14;
                } else {
                    f4 = 0.0f;
                }
                float f16 = rectFLIZJ.bottom;
                float f17 = rectFLIZJ.top;
                if (f16 - f17 < f13) {
                    f5 = ((f2 + f11) / 2.0f) - ((f16 + f17) / 2.0f);
                } else if (f17 > f2) {
                    f5 = f2 - f17;
                } else if (f16 < f11) {
                    f5 = f11 - f16;
                } else {
                    f5 = 0.0f;
                }
                if (f4 != 0.0f || f5 != 0.0f || z) {
                    Matrix matrixLIZLLL2 = C1AP9.LIZLLL(this.e);
                    PointF pointF4 = this.h;
                    matrixLIZLLL2.postScale(f3, f3, pointF4.x, pointF4.y);
                    matrixLIZLLL2.postTranslate(f4, f5);
                    LIZJ();
                    C1APA c1apa3 = new C1APA(this, this.e, matrixLIZLLL2);
                    this.k = c1apa3;
                    c1apa3.start();
                    C1AP9.LIZIZ(matrixLIZLLL2);
                }
                if (((LinkedList) c1apc.LIZIZ).size() < c1apc.LIZ) {
                    ((LinkedList) c1apc.LIZIZ).offer(rectFLIZJ);
                }
                C1AP9.LIZIZ(matrixLIZLLL);
                C1AP9.LIZIZ(matrixLIZJ2);
            }
            int i2 = 0;
            this.f = i2;
        }
        this.f12993m.onTouchEvent(motionEvent);
        if (Boolean.TRUE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(true, motionEvent, this);
                    return true;
                }
                return true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.pr.edi2.v.PinchImageView", "com_ss_android_ugc_aweme_teen_profile_editprofile_view_PinchImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                return true;
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public PinchImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.e = new Matrix();
        this.f = 0;
        this.h = new PointF();
        this.i = new PointF();
        this.j = 0.0f;
        this.f12993m = new GestureDetector(getContext(), new GestureDetector.SimpleOnGestureListener() { // from class: X.1AP7
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final void onLongPress(MotionEvent motionEvent) {
                PinchImageView pinchImageView = this.a;
                View.OnLongClickListener onLongClickListener = pinchImageView.d;
                if (onLongClickListener != null) {
                    onLongClickListener.onLongClick(pinchImageView);
                }
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
                PinchImageView pinchImageView = this.a;
                View.OnClickListener onClickListener = pinchImageView.c;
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
                PinchImageView pinchImageView = this.a;
                if (pinchImageView.f == 1) {
                    C1APA c1apa = pinchImageView.k;
                    if (c1apa == null || !c1apa.isRunning()) {
                        PinchImageView pinchImageView2 = this.a;
                        float x = motionEvent.getX();
                        float y = motionEvent.getY();
                        if (pinchImageView2.LJIIJJI()) {
                            Matrix matrixLIZJ = C1AP9.LIZJ();
                            pinchImageView2.LJIIJ(matrixLIZJ);
                            float f4 = C1AP9.LIZ(matrixLIZJ)[0];
                            float f5 = C1AP9.LIZ(pinchImageView2.e)[0] * f4;
                            float f6 = 0.0f;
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
                            if (f5 < pinchImageView2.getMaxScale()) {
                                maxScale = pinchImageView2.getMaxScale();
                            } else {
                                maxScale = f4;
                            }
                            if (maxScale <= maxScale2) {
                                maxScale2 = maxScale;
                            }
                            if (maxScale2 >= f4) {
                                f4 = maxScale2;
                            }
                            Matrix matrixLIZLLL = C1AP9.LIZLLL(pinchImageView2.e);
                            float f11 = f4 / f5;
                            matrixLIZLLL.postScale(f11, f11, x, y);
                            float f12 = f9 / 2.0f;
                            float f13 = f10 / 2.0f;
                            matrixLIZLLL.postTranslate(f12 - x, f13 - y);
                            Matrix matrixLIZLLL2 = C1AP9.LIZLLL(matrixLIZJ);
                            matrixLIZLLL2.postConcat(matrixLIZLLL);
                            float intrinsicWidth = pinchImageView2.getDrawable().getIntrinsicWidth();
                            float intrinsicHeight = pinchImageView2.getDrawable().getIntrinsicHeight();
                            C1APC c1apc = C1AP9.LIZIZ;
                            RectF rectFLIZJ = c1apc.LIZJ();
                            rectFLIZJ.set(0.0f, 0.0f, intrinsicWidth, intrinsicHeight);
                            matrixLIZLLL2.mapRect(rectFLIZJ);
                            float f14 = rectFLIZJ.right;
                            float f15 = rectFLIZJ.left;
                            if (f14 - f15 < f9) {
                                f3 = f12 - ((f14 + f15) / 2.0f);
                            } else if (f15 > f) {
                                f3 = f - f15;
                            } else if (f14 < f7) {
                                f3 = f7 - f14;
                            } else {
                                f3 = 0.0f;
                            }
                            float f16 = rectFLIZJ.bottom;
                            float f17 = rectFLIZJ.top;
                            if (f16 - f17 < f10) {
                                f6 = f13 - ((f16 + f17) / 2.0f);
                            } else if (f17 > f2) {
                                f6 = f2 - f17;
                            } else if (f16 < f8) {
                                f6 = f8 - f16;
                            }
                            matrixLIZLLL.postTranslate(f3, f6);
                            pinchImageView2.LIZJ();
                            C1APA c1apa2 = new C1APA(pinchImageView2, pinchImageView2.e, matrixLIZLLL);
                            pinchImageView2.k = c1apa2;
                            c1apa2.start();
                            if (((LinkedList) c1apc.LIZIZ).size() < c1apc.LIZ) {
                                ((LinkedList) c1apc.LIZIZ).offer(rectFLIZJ);
                            }
                            C1AP9.LIZIZ(matrixLIZLLL2);
                            C1AP9.LIZIZ(matrixLIZLLL);
                            C1AP9.LIZIZ(matrixLIZJ);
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
                if (pinchImageView.f == 0) {
                    C1APA c1apa = pinchImageView.k;
                    if (c1apa == null || !c1apa.isRunning()) {
                        PinchImageView pinchImageView2 = this.a;
                        if (pinchImageView2.LJIIJJI()) {
                            pinchImageView2.LIZJ();
                            C183W c183w = new C183W(pinchImageView2, f / 60.0f, f2 / 60.0f);
                            pinchImageView2.l = c183w;
                            c183w.start();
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

    /* JADX WARN: Removed duplicated region for block: B:45:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIILIIL(float r14, float r15) {
        /*
            Method dump skipped, instructions count: 209
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.teen.profile.editprofile.view.PinchImageView.LJIILIIL(float, float):boolean");
    }

    public final void LJIIL(float f, float f2, float f3, float f4) {
        float[] fArr;
        float f5 = f - f3;
        float f6 = f2 - f4;
        this.j = C1AP9.LIZ(this.e)[0] / ((float) Math.sqrt((f5 * f5) + (f6 * f6)));
        float[] fArr2 = {(f + f3) / 2.0f, (f2 + f4) / 2.0f};
        Matrix matrix = this.e;
        if (matrix != null) {
            fArr = new float[2];
            Matrix matrixLIZJ = C1AP9.LIZJ();
            matrix.invert(matrixLIZJ);
            matrixLIZJ.mapPoints(fArr, fArr2);
            C1AP9.LIZIZ(matrixLIZJ);
        } else {
            fArr = new float[2];
        }
        this.i.set(fArr[0], fArr[1]);
    }
}
