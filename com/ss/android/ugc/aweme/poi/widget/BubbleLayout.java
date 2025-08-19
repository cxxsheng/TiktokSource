package com.ss.android.ugc.aweme.poi.widget;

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
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* loaded from: classes12.dex */
public final class BubbleLayout extends LinearLayout {
    public static int A;

    /* renamed from: t, reason: collision with root package name */
    public static int f11770t;
    public static int u;
    public static int v;
    public static float w;
    public static float x;
    public static float y;
    public static int z;
    public Paint a;
    public final Path b;
    public final Path c;
    public RectF d;
    public float e;
    public float f;
    public final Path g;
    public RectF h;
    public int i;
    public Matrix j;
    public Bitmap k;
    public Canvas l;

    /* renamed from: m, reason: collision with root package name */
    public int f11771m;
    public int n;
    public float o;
    public int p;
    public boolean q;
    public boolean r;
    public final PorterDuffXfermode s;

    public final void LIZ() {
        clearAnimation();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "alpha", getAlpha(), 1.0f);
        objectAnimatorOfFloat.setDuration(100L);
        objectAnimatorOfFloat.start();
        objectAnimatorOfFloat.addUpdateListener(new AUListenerS294S0000000_1(2));
    }

    public float getBubbleOffset() {
        float fMax = Math.max(this.o, y);
        int i = this.p;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return 0.0f;
                    }
                    return Math.min(fMax, this.e - y);
                }
                return Math.min(fMax, this.f - y);
            }
            return Math.min(fMax, this.f - y);
        }
        return Math.min(fMax, this.e - y);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    public void setBgColor(int i) {
        this.f11771m = i;
    }

    public void setBorderColor(int i) {
        this.n = i;
    }

    public void setBubbleOrientation(int i) {
        this.p = i;
    }

    public void setNeedPath(boolean z2) {
        this.q = z2;
    }

    public void setNeedPressFade(boolean z2) {
        this.r = z2;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 3 && this.r) {
                    LIZ();
                }
            } else if (this.r) {
                LIZ();
            }
        } else if (this.r) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "alpha", 1.0f, 0.5f);
            objectAnimatorOfFloat.setDuration(100L);
            objectAnimatorOfFloat.start();
            objectAnimatorOfFloat.addUpdateListener(new AUListenerS294S0000000_1(2));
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.w.BubbleLayout", "com_ss_android_ugc_aweme_poi_widget_BubbleLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public BubbleLayout(Context context) {
        super(context, null, 0);
        this.b = new Path();
        Path path = new Path();
        this.c = path;
        Path path2 = new Path();
        this.g = path2;
        this.o = 0.75f;
        this.p = 1;
        this.q = true;
        this.s = new PorterDuffXfermode(PorterDuff.Mode.SRC);
        int iLIZIZ = (int) LIZIZ(context, 0.5f);
        this.i = iLIZIZ;
        if (iLIZIZ < 2) {
            this.i = 2;
        }
        f11770t = (int) LIZIZ(context, 7.0f);
        u = (int) LIZIZ(context, 10.0f);
        v = (int) LIZIZ(context, 6.0f);
        w = 2.0f;
        x = LIZIZ(context, 6.0f);
        y = f11770t + v;
        z = (int) LIZIZ(context, 50.0f);
        A = (int) LIZIZ(context, 46.0f);
        Paint paint = new Paint();
        this.a = paint;
        paint.setStyle(Paint.Style.FILL);
        this.a.setStrokeCap(Paint.Cap.BUTT);
        this.a.setAntiAlias(true);
        this.a.setStrokeWidth(w);
        this.a.setStrokeJoin(Paint.Join.MITER);
        this.f11771m = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f061779);
        this.n = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1DFFFFFF");
        this.a.setColor(this.f11771m);
        setLayerType(1, this.a);
        path.moveTo(0.0f, 0.0f);
        path.lineTo(f11770t, -r0);
        float f = f11770t;
        path.lineTo(f, f);
        path.close();
        path2.moveTo(0.0f, 0.0f);
        path2.lineTo((float) (f11770t + (this.i * Math.sqrt(2.0d))), (float) ((-f11770t) - (this.i * Math.sqrt(2.0d))));
        path2.lineTo((float) (f11770t + (this.i * Math.sqrt(2.0d))), (float) (f11770t + (this.i * Math.sqrt(2.0d))));
        path2.close();
        setBackgroundColor(0);
        setClipChildren(false);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.k == null) {
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(getMeasuredWidth(), getMeasuredHeight(), Bitmap.Config.ARGB_8888);
            this.k = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
            if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getDensity() != canvas.getDensity()) {
                this.k.setDensity(canvas.getDensity());
            }
            this.l = new Canvas(this.k);
        }
        float fMin = this.e;
        float fMin2 = this.f;
        float fMax = Math.max(this.o, y);
        float fMin3 = Math.min(fMax, fMin2 - y);
        Matrix matrix = new Matrix();
        this.j = new Matrix();
        int i = this.p;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        fMin2 = fMin3;
                    } else {
                        fMin = Math.min(fMax, fMin - y);
                        matrix.postRotate(270.0f);
                        this.j.postRotate(270.0f);
                        Matrix matrix2 = this.j;
                        int i2 = this.i;
                        matrix2.postTranslate(((i2 * 3) / 2) + fMin, (i2 * 2) + fMin2);
                        setPadding(0, 0, 0, f11770t);
                        setGravity(17);
                        this.d = new RectF(0.0f, 0.0f, this.e, this.f - f11770t);
                    }
                } else {
                    fMin2 = Math.min(fMax, fMin2 - y);
                    matrix.postRotate(180.0f);
                    this.j.postRotate(180.0f);
                    Matrix matrix3 = this.j;
                    int i3 = this.i;
                    matrix3.postTranslate((i3 * 2) + fMin, ((i3 * 3) / 2) + fMin2);
                    setPadding(0, 0, f11770t, 0);
                    setGravity(17);
                    this.d = new RectF(0.0f, 0.0f, this.e - f11770t, this.f);
                }
            } else {
                fMin2 = Math.min(fMax, fMin2 - y);
                setPadding(f11770t, 0, 0, 0);
                setGravity(17);
                this.j.postTranslate(this.i + 0.0f, ((r0 * 3) / 2) + fMin2);
                this.d = new RectF(f11770t, 0.0f, this.e, this.f);
            }
            fMin = 0.0f;
        } else {
            fMin = Math.min(fMax, fMin - y);
            matrix.postRotate(90.0f);
            this.j.postRotate(90.0f);
            this.j.postTranslate(((r2 * 3) / 2) + fMin, this.i + 0.0f);
            setPadding(0, f11770t, 0, 0);
            setGravity(17);
            this.d = new RectF(0.0f, f11770t, this.e, this.f);
            fMin2 = 0.0f;
        }
        RectF rectF = this.d;
        float f = rectF.left;
        float f2 = (this.i * 3) / 2;
        rectF.left = f + f2;
        rectF.top += f2;
        rectF.right += f2;
        rectF.bottom += f2;
        RectF rectF2 = new RectF();
        this.h = rectF2;
        RectF rectF3 = this.d;
        float f3 = rectF3.left;
        int i4 = this.i;
        float f4 = i4 / 2;
        rectF2.left = f3 - f4;
        rectF2.top = rectF3.top - f4;
        rectF2.right = rectF3.right + f4;
        rectF2.bottom = rectF3.bottom + f4;
        float f5 = (i4 * 3) / 2;
        matrix.postTranslate(fMin + f5, fMin2 + f5);
        this.a.setColor(this.n);
        this.a.setStyle(Paint.Style.STROKE);
        this.a.setStrokeWidth(this.i);
        if (this.q) {
            this.b.reset();
            Path path = this.b;
            RectF rectF4 = this.h;
            float f6 = x;
            int i5 = this.i;
            path.addRoundRect(rectF4, (i5 / 2) + f6, f6 + (i5 / 2), Path.Direction.CW);
            this.b.addPath(this.g, this.j);
            this.l.drawPath(this.b, this.a);
        }
        this.a.setXfermode(this.s);
        this.a.setColor(this.f11771m);
        this.a.setStyle(Paint.Style.FILL);
        this.b.reset();
        Path path2 = this.b;
        RectF rectF5 = this.d;
        float f7 = x;
        path2.addRoundRect(rectF5, f7, f7, Path.Direction.CW);
        this.b.addPath(this.c, matrix);
        this.l.drawPath(this.b, this.a);
        this.a.setXfermode(null);
        canvas.drawBitmap(this.k, 0.0f, 0.0f, (Paint) null);
    }

    public static float LIZIZ(Context context, float f) {
        return (f * context.getResources().getDisplayMetrics().density) + 0.5f;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x008b  */
    @Override // android.widget.LinearLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r9, int r10) {
        /*
            r8 = this;
            super.onMeasure(r9, r10)
            r1 = 0
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(r8, r1)
            boolean r0 = r0 instanceof android.widget.TextView
            if (r0 == 0) goto La3
            android.view.View r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(r8, r1)
            android.widget.TextView r3 = (android.widget.TextView) r3
        L12:
            int r5 = android.view.View.MeasureSpec.getMode(r9)
            int r6 = android.view.View.MeasureSpec.getSize(r9)
            int r4 = android.view.View.MeasureSpec.getMode(r10)
            int r7 = android.view.View.MeasureSpec.getSize(r10)
            if (r3 == 0) goto L9e
            android.text.TextPaint r1 = r3.getPaint()
            java.lang.CharSequence r0 = r3.getText()
            java.lang.String r0 = r0.toString()
            float r0 = r1.measureText(r0)
            int r2 = (int) r0
            int r0 = r3.getPaddingLeft()
            int r2 = r2 + r0
            int r0 = r3.getPaddingRight()
            int r2 = r2 + r0
        L3f:
            int r1 = r8.p
            r0 = 2
            if (r1 == r0) goto L8f
            r0 = 1
            if (r1 == r0) goto L8f
            int r3 = com.ss.android.ugc.aweme.poi.widget.BubbleLayout.z
            if (r2 <= r3) goto L50
            int r0 = com.ss.android.ugc.aweme.poi.widget.BubbleLayout.u
            int r3 = r0 * 2
            int r3 = r3 + r2
        L50:
            int r2 = com.ss.android.ugc.aweme.poi.widget.BubbleLayout.A
        L52:
            int r1 = r8.i
            int r0 = r1 * 3
            int r3 = r3 + r0
            int r0 = r1 * 3
            int r2 = r2 + r0
            boolean r0 = r8.q
            if (r0 == 0) goto L61
            int r0 = r1 * 2
            int r2 = r2 - r0
        L61:
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r5 != r0) goto L83
            if (r4 != r0) goto L8b
            r8.setMeasuredDimension(r3, r2)
        L6a:
            int r1 = r8.getMeasuredWidth()
            int r0 = r8.i
            int r0 = r0 * 3
            int r1 = r1 - r0
            float r0 = (float) r1
            r8.e = r0
            int r1 = r8.getMeasuredHeight()
            int r0 = r8.i
            int r0 = r0 * 3
            int r1 = r1 - r0
            float r0 = (float) r1
            r8.f = r0
            return
        L83:
            if (r5 == r0) goto L8b
            if (r4 != r0) goto L6a
            r8.setMeasuredDimension(r6, r2)
            goto L6a
        L8b:
            r8.setMeasuredDimension(r3, r7)
            goto L6a
        L8f:
            int r3 = com.ss.android.ugc.aweme.poi.widget.BubbleLayout.z
            if (r2 <= r3) goto L98
            int r0 = com.ss.android.ugc.aweme.poi.widget.BubbleLayout.u
            int r3 = r0 * 2
            int r3 = r3 + r2
        L98:
            int r0 = com.ss.android.ugc.aweme.poi.widget.BubbleLayout.f11770t
            int r3 = r3 + r0
            int r2 = com.ss.android.ugc.aweme.poi.widget.BubbleLayout.A
            goto L52
        L9e:
            int r2 = r8.getMeasuredWidth()
            goto L3f
        La3:
            r3 = 0
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.widget.BubbleLayout.onMeasure(int, int):void");
    }
}
