package com.bytedance.android.ui.ec.widget.popup;

import X.C0XNL;
import Y.AUListenerS294S0000000_1;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* loaded from: classes12.dex */
public final class BubbleLayout extends LinearLayout {
    public static int A;
    public static int B;
    public static float C;
    public static float D;
    public static float E;
    public static int F;
    public Paint a;
    public final Path b;
    public final Path c;
    public float d;
    public RectF e;
    public float f;
    public int g;
    public float h;
    public int i;
    public int j;
    public int k;
    public float l;

    /* renamed from: m, reason: collision with root package name */
    public Context f7312m;
    public final Path n;
    public RectF o;
    public int p;
    public Matrix q;
    public Bitmap r;
    public Canvas s;

    /* renamed from: t, reason: collision with root package name */
    public Boolean f7313t;
    public int u;
    public int v;
    public float w;
    public int x;
    public boolean y;
    public boolean z;

    public int getHorizontalPadding() {
        return this.i;
    }

    public int getHeightWithArrow() {
        return (int) (F + LIZ(this.f7312m, this.k + (this.l / 2.0f)));
    }

    public float getBubbleOffset() {
        float fMax = Math.max(this.w, E);
        int i = this.x;
        if (i != 0) {
            if (i != 1 && i != 2) {
                if (i != 3) {
                    return 0.0f;
                }
            } else {
                return Math.min(fMax, this.h - E);
            }
        }
        return Math.min(fMax, this.f - E);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    public void setArrowLongSize(int i) {
        this.j = i;
    }

    public void setArrowVerticalSize(int i) {
        this.k = i;
    }

    public void setBgColor(int i) {
        this.u = i;
    }

    public void setBorderColor(int i) {
        this.v = i;
    }

    public void setBubbleOrientation(int i) {
        this.x = i;
    }

    public void setHorizontalPadding(int i) {
        this.i = i;
    }

    public void setNeedPath(boolean z) {
        this.y = z;
    }

    public void setNeedPressFade(boolean z) {
        this.z = z;
    }

    public void setShadowLayerColor(int i) {
        this.g = i;
    }

    public void setShadowLayerYOffset(int i) {
        this.l = i;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if ((action == 1 || action == 3) && this.z) {
                clearAnimation();
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "alpha", getAlpha(), 1.0f);
                objectAnimatorOfFloat.setDuration(100L);
                objectAnimatorOfFloat.start();
                objectAnimatorOfFloat.addUpdateListener(new AUListenerS294S0000000_1(0));
            }
        } else if (this.z) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, "alpha", 1.0f, 0.5f);
            objectAnimatorOfFloat2.setDuration(100L);
            objectAnimatorOfFloat2.start();
            objectAnimatorOfFloat2.addUpdateListener(new AUListenerS294S0000000_1(0));
        }
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ui.e.w.po.BubbleLayout", "com_bytedance_android_ui_ec_widget_popup_BubbleLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.f7313t.booleanValue()) {
            Context context = this.f7312m;
            Float fValueOf = Float.valueOf(this.j / 2.0f);
            this.c.moveTo(LIZ(context, this.k), LIZ(context, fValueOf.floatValue()));
            this.c.cubicTo(LIZ(context, this.k), LIZ(context, fValueOf.floatValue() / 2.0f), 0.0f, LIZ(context, fValueOf.floatValue() / 4.0f), 0.0f, 0.0f);
            this.c.cubicTo(0.0f, -LIZ(context, fValueOf.floatValue() / 4.0f), LIZ(context, this.k), -LIZ(context, fValueOf.floatValue() / 2.0f), LIZ(context, this.k), -LIZ(context, fValueOf.floatValue()));
            this.c.close();
            this.n.moveTo(LIZ(context, this.k), LIZ(context, fValueOf.floatValue()));
            this.n.cubicTo(LIZ(context, this.k), LIZ(context, fValueOf.floatValue() / 2.0f), 0.0f, LIZ(context, (fValueOf.floatValue() * 5.0f) / 16.0f), 0.0f, 0.0f);
            this.n.cubicTo(0.0f, -LIZ(context, fValueOf.floatValue() / 4.0f), LIZ(context, this.k), -LIZ(context, fValueOf.floatValue() / 2.0f), LIZ(context, this.k), -LIZ(context, fValueOf.floatValue()));
            this.n.close();
        } else {
            Context context2 = this.f7312m;
            this.c.moveTo(0.0f, 0.0f);
            this.c.lineTo(LIZ(context2, this.k), -LIZ(context2, this.j / 2.0f));
            this.c.lineTo(LIZ(context2, this.k), LIZ(context2, this.j / 2.0f));
            this.c.close();
            this.n.moveTo(0.0f, 0.0f);
            this.n.lineTo((float) (LIZ(context2, this.k) + (this.p * Math.sqrt(2.0d))), (float) ((-LIZ(context2, this.j / 2.0f)) - (this.p * Math.sqrt(2.0d))));
            this.n.lineTo((float) (LIZ(context2, this.k) + (this.p * Math.sqrt(2.0d))), (float) (LIZ(context2, this.k) + (this.p * Math.sqrt(2.0d))));
            this.n.close();
        }
        if (this.r == null) {
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(getMeasuredWidth(), getMeasuredHeight(), Bitmap.Config.ARGB_8888);
            this.r = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
            if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getDensity() != canvas.getDensity()) {
                this.r.setDensity(canvas.getDensity());
            }
            this.s = new Canvas(this.r);
        }
        float fMin = this.f;
        float fMin2 = this.h;
        float fMax = Math.max(this.w, E);
        float fMin3 = Math.min(fMax, fMin2 - E);
        Matrix matrix = new Matrix();
        this.q = new Matrix();
        int i = this.x;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        fMin2 = fMin3;
                    } else {
                        fMin = Math.min(fMax, fMin - E);
                        matrix.postRotate(270.0f);
                        matrix.postTranslate(0.0f, -LIZ(this.f7312m, this.l / 2.0f));
                        this.q.postRotate(270.0f);
                        Matrix matrix2 = this.q;
                        int i2 = this.p;
                        matrix2.postTranslate(((i2 * 3) / 2) + fMin, (i2 * 2) + fMin2);
                        setPadding(0, 0, 0, (int) LIZ(this.f7312m, this.k + (this.l / 2.0f)));
                        setGravity(17);
                        this.e = new RectF(0.0f, 0.0f, this.f, this.h - ((int) LIZ(this.f7312m, this.k + (this.l / 2.0f))));
                        this.a.setShadowLayer(8.0f, 0.0f, this.l, this.g);
                    }
                } else {
                    fMin2 = Math.min(fMax, fMin2 - E);
                    matrix.postRotate(180.0f);
                    this.q.postRotate(180.0f);
                    Matrix matrix3 = this.q;
                    int i3 = this.p;
                    matrix3.postTranslate((i3 * 2) + fMin, ((i3 * 3) / 2) + fMin2);
                    setPadding(0, 0, A, 0);
                    setGravity(17);
                    this.e = new RectF(0.0f, 0.0f, this.f - A, this.h);
                }
            } else {
                fMin2 = Math.min(fMax, fMin2 - E);
                setPadding(A, 0, 0, 0);
                setGravity(17);
                this.q.postTranslate(this.p + 0.0f, ((r0 * 3) / 2) + fMin2);
                this.e = new RectF(A, 0.0f, this.f, this.h);
            }
            fMin = 0.0f;
        } else {
            fMin = Math.min(fMax, fMin - E);
            matrix.postRotate(90.0f);
            matrix.postTranslate(0.0f, LIZ(this.f7312m, this.l / 2.0f));
            this.q.postRotate(90.0f);
            this.q.postTranslate(((r4 * 3) / 2) + fMin, this.p + 0.0f);
            setPadding(0, (int) LIZ(this.f7312m, this.k + (this.l / 2.0f)), 0, 0);
            setGravity(17);
            this.e = new RectF(0.0f, (int) LIZ(this.f7312m, this.k + (this.l / 2.0f)), this.f, this.h);
            this.a.setShadowLayer(8.0f, 0.0f, -this.l, this.g);
            fMin2 = 0.0f;
        }
        RectF rectF = this.e;
        float f = rectF.left;
        float f2 = (this.p * 3) / 2;
        rectF.left = f + f2;
        rectF.top += f2;
        rectF.right += f2;
        rectF.bottom += f2;
        RectF rectF2 = new RectF();
        this.o = rectF2;
        RectF rectF3 = this.e;
        float f3 = rectF3.left;
        int i4 = this.p;
        float f4 = i4 / 2;
        rectF2.left = f3 - f4;
        rectF2.top = rectF3.top - f4;
        rectF2.right = rectF3.right + f4;
        rectF2.bottom = rectF3.bottom + f4;
        float f5 = (i4 * 3) / 2;
        matrix.postTranslate(fMin + f5, fMin2 + f5);
        this.a.setColor(this.v);
        this.a.setStyle(Paint.Style.STROKE);
        this.a.setStrokeWidth(this.p);
        if (this.y) {
            this.b.reset();
            Path path = this.b;
            RectF rectF4 = this.o;
            float f6 = D;
            int i5 = this.p;
            path.addRoundRect(rectF4, (i5 / 2) + f6, f6 + (i5 / 2), Path.Direction.CW);
            this.b.addPath(this.n, this.q);
            this.s.drawPath(this.b, this.a);
        }
        this.a.setColor(this.u);
        this.a.setStyle(Paint.Style.FILL);
        this.b.reset();
        Path path2 = this.b;
        RectF rectF5 = this.e;
        float f7 = D;
        path2.addRoundRect(rectF5, f7, f7, Path.Direction.CW);
        this.b.addPath(this.c, matrix);
        this.s.drawPath(this.b, this.a);
        canvas.drawBitmap(this.r, 0.0f, 0.0f, (Paint) null);
    }

    public static float LIZ(Context context, float f) {
        return (f * context.getResources().getDisplayMetrics().density) + 0.5f;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0077  */
    @Override // android.widget.LinearLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r10, int r11) {
        /*
            r9 = this;
            super.onMeasure(r10, r11)
            int r5 = android.view.View.MeasureSpec.getMode(r10)
            int r6 = android.view.View.MeasureSpec.getSize(r10)
            int r4 = android.view.View.MeasureSpec.getMode(r11)
            int r7 = android.view.View.MeasureSpec.getSize(r11)
            float r1 = r9.d
            r0 = 0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 != 0) goto L21
            int r0 = r9.getMeasuredHeight()
            float r0 = (float) r0
            r9.d = r0
        L21:
            float r3 = r9.d
            android.content.Context r2 = r9.f7312m
            int r0 = r9.k
            float r1 = (float) r0
            float r0 = r9.l
            r8 = 1073741824(0x40000000, float:2.0)
            float r0 = r0 / r8
            float r1 = r1 + r0
            float r0 = LIZ(r2, r1)
            float r3 = r3 + r0
            int r3 = (int) r3
            int r0 = r9.getMeasuredWidth()
            float r2 = (float) r0
            android.content.Context r1 = r9.f7312m
            int r0 = r9.i
            float r0 = (float) r0
            float r0 = LIZ(r1, r0)
            float r0 = r0 * r8
            float r2 = r2 + r0
            int r2 = (int) r2
            int r1 = r9.p
            int r0 = r1 * 3
            int r2 = r2 + r0
            int r0 = r1 * 3
            int r3 = r3 + r0
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r5 != r0) goto L6f
            if (r4 != r0) goto L77
            r9.setMeasuredDimension(r2, r3)
        L56:
            int r1 = r9.getMeasuredWidth()
            int r0 = r9.p
            int r0 = r0 * 3
            int r1 = r1 - r0
            float r0 = (float) r1
            r9.f = r0
            int r1 = r9.getMeasuredHeight()
            int r0 = r9.p
            int r0 = r0 * 3
            int r1 = r1 - r0
            float r0 = (float) r1
            r9.h = r0
            return
        L6f:
            if (r5 == r0) goto L77
            if (r4 != r0) goto L56
            r9.setMeasuredDimension(r6, r3)
            goto L56
        L77:
            r9.setMeasuredDimension(r2, r7)
            goto L56
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ui.ec.widget.popup.BubbleLayout.onMeasure(int, int):void");
    }

    public BubbleLayout(Context context, Boolean bool) {
        super(context, null, 0);
        this.b = new Path();
        this.c = new Path();
        this.i = 4;
        this.j = 14;
        this.k = 7;
        this.l = 8.0f;
        this.n = new Path();
        this.f7313t = Boolean.FALSE;
        this.w = 0.75f;
        this.x = 1;
        this.y = true;
        this.f7312m = context;
        int iLIZ = (int) LIZ(context, 0.5f);
        this.p = iLIZ;
        if (iLIZ < 2) {
            this.p = 2;
        }
        A = (int) LIZ(context, 7.0f);
        B = (int) LIZ(context, 6.0f);
        C = 8.0f;
        LIZ(context, 8.0f);
        D = LIZ(context, 8.0f);
        E = A + B;
        LIZ(context, 50.0f);
        F = (int) LIZ(context, 37.0f);
        Paint paint = new Paint();
        this.a = paint;
        paint.setStyle(Paint.Style.FILL);
        this.a.setStrokeCap(Paint.Cap.BUTT);
        this.a.setAntiAlias(true);
        this.a.setStrokeWidth(C);
        this.a.setStrokeJoin(Paint.Join.MITER);
        this.u = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#CC000000");
        this.v = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1DFFFFFF");
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#40C8C8C8");
        this.a.setColor(this.u);
        this.f7313t = bool;
        setLayerType(1, this.a);
        setBackgroundColor(0);
        setClipChildren(false);
    }
}
