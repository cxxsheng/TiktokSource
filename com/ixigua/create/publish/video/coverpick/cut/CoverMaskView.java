package com.ixigua.create.publish.video.coverpick.cut;

import X.C0XNL;
import X.C1777770wFo;
import X.GestureDetectorOnGestureListenerC1777750wFm;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.ixigua.create.publish.video.coverpick.cut.CoverDisplayPresenter;
import com.ss.android.ttve.nativePort.TEImageInterface;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.vesdk.VEImage;
import defpackage.v2;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes30.dex */
public final class CoverMaskView extends View {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final float e;
    public final Paint f;
    public final RectF g;
    public final RectF h;
    public LinearGradient i;
    public LinearGradient j;
    public CoverDisplayPresenter k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final C1777770wFo f8205m;
    public final C1777770wFo n;

    public final void setPresenter(CoverDisplayPresenter coverDisplayPresenter) {
        this.k = coverDisplayPresenter;
    }

    public final void setIsCropMode(boolean z) {
        if (this.l == z) {
            return;
        }
        this.l = z;
        invalidate();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        if (motionEvent != null && ((this.l && this.f8205m.LIZ(motionEvent)) || (!this.l && this.n.LIZ(motionEvent)))) {
            z = true;
        } else {
            z = false;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        RectF rectF;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (this.l) {
            rectF = this.g;
            canvas.drawColor(this.a);
            this.f.reset();
            Paint paint = this.f;
            LinearGradient linearGradient = this.i;
            if (linearGradient == null) {
                linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, rectF.top, this.b, this.c, Shader.TileMode.CLAMP);
                this.i = linearGradient;
            }
            paint.setShader(linearGradient);
            canvas.drawRect(0.0f, 0.0f, getWidth(), rectF.top, this.f);
            this.f.reset();
            Paint paint2 = this.f;
            LinearGradient linearGradient2 = this.j;
            if (linearGradient2 == null) {
                linearGradient2 = new LinearGradient(0.0f, getHeight(), 0.0f, rectF.bottom, this.b, this.c, Shader.TileMode.CLAMP);
                this.j = linearGradient2;
            }
            paint2.setShader(linearGradient2);
            canvas.drawRect(0.0f, rectF.bottom, getWidth(), getHeight(), this.f);
            this.f.reset();
            this.f.setColor(this.d);
            float f = rectF.left;
            float f2 = this.e;
            canvas.drawRect(f - f2, rectF.top - f2, rectF.right + f2, rectF.bottom + f2, this.f);
        } else {
            rectF = this.h;
            canvas.drawColor(ViewCompat.MEASURED_STATE_MASK);
        }
        this.f.reset();
        this.f.setColor(0);
        this.f.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        canvas.drawRect(rectF, this.f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoverMaskView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#82000000");
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF000000");
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00000000");
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E5FFFFFF");
        this.e = UnitUtils.dp2px(1.0d);
        this.f = new Paint();
        this.g = new RectF();
        this.h = new RectF();
        this.f8205m = new C1777770wFo(context, new GestureDetectorOnGestureListenerC1777750wFm() { // from class: X.0wEz
            @Override // X.GestureDetectorOnGestureListenerC1777750wFm, android.view.GestureDetector.OnGestureListener
            public final boolean onDown(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                this.a.getParent().requestDisallowInterceptTouchEvent(true);
                return true;
            }

            @Override // X.GestureDetectorOnGestureListenerC1777750wFm, android.view.GestureDetector.OnGestureListener
            public final boolean onSingleTapUp(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                CoverDisplayPresenter coverDisplayPresenter = this.a.k;
                return false;
            }

            @Override // X.GestureDetectorOnGestureListenerC1777750wFm, android.view.ScaleGestureDetector.OnScaleGestureListener
            public final boolean onScale(ScaleGestureDetector detector) {
                boolean z;
                Intrinsics.checkNotNullParameter(detector, "detector");
                CoverDisplayPresenter coverDisplayPresenter = this.a.k;
                if (coverDisplayPresenter != null) {
                    float scaleFactor = detector.getScaleFactor();
                    detector.getFocusX();
                    detector.getFocusY();
                    final C1777290wF2 c1777290wF2 = coverDisplayPresenter.LIZLLL;
                    if (c1777290wF2 != null) {
                        synchronized (c1777290wF2) {
                            boolean z2 = c1777290wF2.LIZLLL;
                            c1777290wF2.LIZ *= scaleFactor;
                            c1777290wF2.LIZLLL = true;
                            z = !z2;
                        }
                        if (z) {
                            coverDisplayPresenter.LIZ.LIZIZ(new AbstractC972770bJQ(c1777290wF2) { // from class: X.0wFB
                                public final C1777290wF2 LIZ;
                                public final boolean LIZIZ;

                                {
                                    Intrinsics.checkNotNullParameter(c1777290wF2, "scaleCache");
                                    this.LIZ = c1777290wF2;
                                    this.LIZIZ = false;
                                }

                                @Override // X.AbstractC972770bJQ
                                public final Object LIZ(C1777330wF6 c1777330wF6, Continuation continuation) {
                                    Float fValueOf;
                                    VEImage vEImage;
                                    TEImageInterface tEImageInterface;
                                    C1777350wF8 c1777350wF8LIZ = c1777330wF6.LIZ.LIZ();
                                    C1777180wEr c1777180wEr = c1777350wF8LIZ.LJFF;
                                    C1777440wFH c1777440wFHLIZJ = c1777330wF6.LIZIZ.LIZJ(false, true);
                                    if (c1777440wFHLIZJ != null) {
                                        float f = c1777440wFHLIZJ.LJI;
                                        if (f > 0.0f) {
                                            float f2 = c1777440wFHLIZJ.LIZJ;
                                            if (f2 > 0.0f) {
                                                C1777290wF2 c1777290wF22 = this.LIZ;
                                                boolean z3 = this.LIZIZ;
                                                float fMax = 1.0f / Math.max(f, f2);
                                                synchronized (c1777290wF22) {
                                                    c1777290wF22.LIZLLL = false;
                                                    if (z3 || Math.abs(1.0f - c1777290wF22.LIZ) >= fMax) {
                                                        float f3 = c1777290wF22.LIZ;
                                                        c1777290wF22.LIZ = 1.0f;
                                                        fValueOf = Float.valueOf(f3);
                                                    } else {
                                                        fValueOf = null;
                                                    }
                                                }
                                                if (fValueOf != null) {
                                                    float fFloatValue = fValueOf.floatValue();
                                                    float f4 = c1777440wFHLIZJ.LJI;
                                                    float f5 = f4 * fFloatValue;
                                                    float f6 = c1777440wFHLIZJ.LIZJ;
                                                    float f7 = f6 * fFloatValue;
                                                    float f8 = c1777180wEr.LIZLLL;
                                                    if (f5 < f8) {
                                                        fFloatValue = f8 / f4;
                                                    } else {
                                                        float f9 = c1777180wEr.LJ;
                                                        if (f7 >= f9) {
                                                            int iRoundToInt = MathKt__MathJVMKt.roundToInt(MathKt__MathJVMKt.roundToInt(c1777350wF8LIZ.LJFF.LIZLLL * c1777350wF8LIZ.LJIIJ) / (c1777440wFHLIZJ.LJ * fFloatValue));
                                                            int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(MathKt__MathJVMKt.roundToInt(c1777350wF8LIZ.LJFF.LJ * c1777350wF8LIZ.LJIIJ) / (c1777440wFHLIZJ.LJFF * fFloatValue));
                                                            if (iRoundToInt >= iRoundToInt2 && iRoundToInt2 < 480) {
                                                                float fRoundToInt = MathKt__MathJVMKt.roundToInt(c1777350wF8LIZ.LJFF.LJ * c1777350wF8LIZ.LJIIJ);
                                                                float f10 = c1777440wFHLIZJ.LJFF;
                                                                fFloatValue = fRoundToInt / (480 * f10);
                                                                if (f10 * fFloatValue > c1777350wF8LIZ.LJII.LJFF) {
                                                                }
                                                            } else if (iRoundToInt <= iRoundToInt2 && iRoundToInt < 412) {
                                                                float fRoundToInt2 = MathKt__MathJVMKt.roundToInt(c1777350wF8LIZ.LJFF.LIZLLL * c1777350wF8LIZ.LJIIJ);
                                                                float f11 = c1777440wFHLIZJ.LJ;
                                                                fFloatValue = fRoundToInt2 / (412 * f11);
                                                                if (f11 * fFloatValue > c1777350wF8LIZ.LJII.LJ) {
                                                                }
                                                            }
                                                        } else {
                                                            fFloatValue = f9 / f6;
                                                        }
                                                    }
                                                    if (fFloatValue != 1.0f) {
                                                        C1777550wFS c1777550wFS = c1777330wF6.LIZIZ;
                                                        C1777290wF2 c1777290wF23 = this.LIZ;
                                                        float f12 = c1777290wF23.LIZIZ;
                                                        float f13 = c1777290wF23.LIZJ;
                                                        C1777560wFT c1777560wFT = c1777550wFS.LIZ;
                                                        if (c1777560wFT != null && (vEImage = c1777560wFT.LIZIZ) != null && (tEImageInterface = vEImage.LJIIIZ) != null) {
                                                            tEImageInterface.scale("scale", fFloatValue, fFloatValue, f12, f13);
                                                        }
                                                        c1777330wF6.LIZIZ.LIZIZ();
                                                        C1777420wFF c1777420wFF = c1777350wF8LIZ.LJII;
                                                        c1777420wFF.LIZJ *= fFloatValue;
                                                        c1777420wFF.LIZLLL *= fFloatValue;
                                                        return new C1777240wEx() { // from class: X.0wFM
                                                        };
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    return new C1777500wFN();
                                }
                            }, null);
                            return true;
                        }
                        return true;
                    }
                }
                return false;
            }

            @Override // X.GestureDetectorOnGestureListenerC1777750wFm, android.view.ScaleGestureDetector.OnScaleGestureListener
            public final boolean onScaleBegin(ScaleGestureDetector detector) {
                Intrinsics.checkNotNullParameter(detector, "detector");
                CoverDisplayPresenter coverDisplayPresenter = this.a.k;
                if (coverDisplayPresenter != null) {
                    detector.getScaleFactor();
                    float focusX = detector.getFocusX();
                    float focusY = detector.getFocusY();
                    coverDisplayPresenter.LIZJ = true;
                    coverDisplayPresenter.LIZLLL = new C1777290wF2(focusX, coverDisplayPresenter.LIZ.c.LIZ().LJFF.LIZIZ - focusY);
                    return true;
                }
                return false;
            }

            @Override // X.GestureDetectorOnGestureListenerC1777750wFm, android.view.ScaleGestureDetector.OnScaleGestureListener
            public final void onScaleEnd(ScaleGestureDetector detector) {
                Intrinsics.checkNotNullParameter(detector, "detector");
                CoverDisplayPresenter coverDisplayPresenter = this.a.k;
                if (coverDisplayPresenter != null) {
                    detector.getScaleFactor();
                    C1777150wEo.LJ = 1;
                    coverDisplayPresenter.LIZJ = false;
                    coverDisplayPresenter.LIZLLL = null;
                    coverDisplayPresenter.LIZ.LIZIZ(new C1777360wF9(coverDisplayPresenter.LJ, true), null);
                }
            }

            @Override // X.GestureDetectorOnGestureListenerC1777750wFm, android.view.GestureDetector.OnGestureListener
            public final boolean onScroll(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                boolean z;
                Intrinsics.checkNotNullParameter(e2, "e2");
                CoverDisplayPresenter coverDisplayPresenter = this.a.k;
                if (coverDisplayPresenter == null || coverDisplayPresenter.LIZJ) {
                    return false;
                }
                C1777280wF1 c1777280wF1 = coverDisplayPresenter.LJ;
                synchronized (c1777280wF1) {
                    boolean z2 = c1777280wF1.LIZJ;
                    c1777280wF1.LIZ += f;
                    c1777280wF1.LIZIZ += f2;
                    c1777280wF1.LIZJ = true;
                    z = !z2;
                }
                if (z) {
                    coverDisplayPresenter.LIZ.LIZIZ(new C1777360wF9(coverDisplayPresenter.LJ, false), null);
                    return true;
                }
                return true;
            }
        });
        this.n = new C1777770wFo(context, new GestureDetectorOnGestureListenerC1777750wFm() { // from class: X.0wF0
            @Override // X.GestureDetectorOnGestureListenerC1777750wFm, android.view.GestureDetector.OnGestureListener
            public final boolean onDown(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                this.a.getParent().requestDisallowInterceptTouchEvent(true);
                return true;
            }

            @Override // X.GestureDetectorOnGestureListenerC1777750wFm, android.view.GestureDetector.OnGestureListener
            public final boolean onSingleTapUp(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                CoverDisplayPresenter coverDisplayPresenter = this.a.k;
                return false;
            }
        });
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.i = null;
        this.j = null;
    }
}
