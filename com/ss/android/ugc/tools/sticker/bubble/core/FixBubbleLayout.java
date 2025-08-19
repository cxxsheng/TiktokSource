package com.ss.android.ugc.tools.sticker.bubble.core;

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
public final class FixBubbleLayout extends LinearLayout {

    /* renamed from: t, reason: collision with root package name */
    public static int f14089t;
    public static int u;
    public static float v;
    public static float w;
    public static float x;
    public static int y;
    public static int z;
    public final PorterDuffXfermode a;
    public Paint b;
    public final Path c;
    public final Path d;
    public RectF e;
    public float f;
    public float g;
    public final Path h;
    public RectF i;
    public int j;
    public Matrix k;
    public Bitmap l;

    /* renamed from: m, reason: collision with root package name */
    public Canvas f14090m;
    public int n;
    public int o;
    public float p;
    public int q;
    public boolean r;
    public boolean s;

    public final void LIZ() {
        clearAnimation();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "alpha", getAlpha(), 1.0f);
        objectAnimatorOfFloat.setDuration(100L);
        objectAnimatorOfFloat.start();
        objectAnimatorOfFloat.addUpdateListener(new AUListenerS294S0000000_1(5));
    }

    public float getBubbleOffset() {
        float fMax = Math.max(this.p, x);
        int i = this.q;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return 0.0f;
                    }
                    return Math.min(fMax, this.f - x);
                }
                return Math.min(fMax, this.g - x);
            }
            return Math.min(fMax, this.g - x);
        }
        return Math.min(fMax, this.f - x);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    public void setAnimOffset(int i) {
        z = i;
    }

    public void setBgColor(int i) {
        this.n = i;
    }

    public void setBorderColor(int i) {
        this.o = i;
    }

    public void setBubbleOrientation(int i) {
        this.q = i;
    }

    public void setNeedPath(boolean z2) {
        this.r = z2;
    }

    public void setNeedPressFade(boolean z2) {
        this.s = z2;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 3 && this.s) {
                    LIZ();
                }
            } else if (this.s) {
                LIZ();
            }
        } else if (this.s) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "alpha", 1.0f, 0.5f);
            objectAnimatorOfFloat.setDuration(100L);
            objectAnimatorOfFloat.start();
            objectAnimatorOfFloat.addUpdateListener(new AUListenerS294S0000000_1(5));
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.t.st.bub.co.FixBubbleLayout", "com_ss_android_ugc_tools_sticker_bubble_core_FixBubbleLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public FixBubbleLayout(Context context) {
        super(context, null, 0);
        this.a = new PorterDuffXfermode(PorterDuff.Mode.SRC);
        this.b = null;
        this.c = new Path();
        Path path = new Path();
        this.d = path;
        Path path2 = new Path();
        this.h = path2;
        this.p = 0.75f;
        this.q = 1;
        this.r = true;
        this.j = (int) LIZIZ(context, 1.0f);
        f14089t = (int) LIZIZ(context, 7.0f);
        u = (int) LIZIZ(context, 6.0f);
        v = 2.0f;
        w = LIZIZ(context, 6.0f);
        x = f14089t + u;
        y = (int) LIZIZ(context, 50.0f);
        LIZIZ(context, 46.0f);
        Paint paint = new Paint();
        this.b = paint;
        paint.setStyle(Paint.Style.FILL);
        this.b.setStrokeCap(Paint.Cap.BUTT);
        this.b.setAntiAlias(true);
        this.b.setStrokeWidth(v);
        this.b.setStrokeJoin(Paint.Join.MITER);
        this.n = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f061b71);
        this.o = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1DFFFFFF");
        this.b.setColor(this.n);
        setLayerType(1, this.b);
        path.moveTo(0.0f, 0.0f);
        path.lineTo(f14089t, -r0);
        float f = f14089t;
        path.lineTo(f, f);
        path.close();
        path2.moveTo(0.0f, 0.0f);
        path2.lineTo((float) (f14089t + (this.j * Math.sqrt(2.0d))), (float) ((-f14089t) - (this.j * Math.sqrt(2.0d))));
        path2.lineTo((float) (f14089t + (this.j * Math.sqrt(2.0d))), (float) (f14089t + (this.j * Math.sqrt(2.0d))));
        path2.close();
        setBackgroundColor(0);
        setClipChildren(false);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        float fMin;
        if (this.l == null) {
            this.l = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(getMeasuredWidth(), getMeasuredHeight(), Bitmap.Config.ARGB_8888);
            this.f14090m = new Canvas(this.l);
        }
        float f = this.f;
        float f2 = this.g;
        float fMax = Math.max(this.p, x);
        float fMin2 = Math.min(fMax, f2 - x);
        Matrix matrix = new Matrix();
        this.k = new Matrix();
        int i = f14089t;
        int i2 = z;
        int i3 = i + i2;
        int i4 = this.q;
        if (i4 != 0) {
            if (i4 != 1) {
                if (i4 != 2) {
                    if (i4 != 3) {
                        fMin = 0.0f;
                    } else {
                        fMin = Math.min(fMax, f - x);
                        fMin2 = (f2 - z) - (this.j * 2);
                        matrix.postRotate(270.0f);
                        this.k.postRotate(270.0f);
                        Matrix matrix2 = this.k;
                        int i5 = this.j;
                        matrix2.postTranslate(((i5 * 3) / 2) + fMin, (i5 * 2) + fMin2);
                    }
                } else {
                    fMin = (f - i2) - (this.j * 2);
                    fMin2 = Math.min(fMax, f2 - x);
                    matrix.postRotate(180.0f);
                    this.k.postRotate(180.0f);
                    Matrix matrix3 = this.k;
                    int i6 = this.j;
                    matrix3.postTranslate((i6 * 2) + fMin, ((i6 * 3) / 2) + fMin2);
                }
            } else {
                fMin = i2 + (this.j * 2);
                fMin2 = Math.min(fMax, f2 - x);
                setGravity(17);
                this.k.postTranslate(this.j + fMin, ((r0 * 3) / 2) + fMin2);
            }
        } else {
            fMin = Math.min(fMax, f - x);
            fMin2 = z + (this.j * 2);
            matrix.postRotate(90.0f);
            this.k.postRotate(90.0f);
            this.k.postTranslate(((r2 * 3) / 2) + fMin, this.j + fMin2);
        }
        setGravity(17);
        float f3 = i3;
        RectF rectF = new RectF(f3, f3, this.f - f3, this.g - f3);
        this.e = rectF;
        float f4 = rectF.left;
        float f5 = (this.j * 3) / 2;
        rectF.left = f4 + f5;
        rectF.top += f5;
        rectF.right += f5;
        rectF.bottom += f5;
        RectF rectF2 = new RectF();
        this.i = rectF2;
        RectF rectF3 = this.e;
        float f6 = rectF3.left;
        float f7 = this.j;
        float f8 = f7 / 2.0f;
        rectF2.left = f6 - f8;
        rectF2.top = rectF3.top - f8;
        rectF2.right = rectF3.right + f8;
        rectF2.bottom = rectF3.bottom + f8;
        float f9 = (f7 * 3.0f) / 2.0f;
        matrix.postTranslate(fMin + f9, fMin2 + f9);
        this.b.setColor(this.o);
        this.b.setStyle(Paint.Style.STROKE);
        this.b.setStrokeWidth(this.j);
        if (this.r) {
            this.c.reset();
            Path path = this.c;
            RectF rectF4 = this.i;
            float f10 = w;
            int i7 = this.j;
            path.addRoundRect(rectF4, (i7 / 2) + f10, f10 + (i7 / 2), Path.Direction.CW);
            this.c.addPath(this.h, this.k);
            this.f14090m.drawPath(this.c, this.b);
        }
        this.b.setXfermode(this.a);
        this.b.setColor(this.n);
        this.b.setStyle(Paint.Style.FILL);
        this.c.reset();
        Path path2 = this.c;
        RectF rectF5 = this.e;
        float f11 = w;
        path2.addRoundRect(rectF5, f11, f11, Path.Direction.CW);
        this.c.addPath(this.d, matrix);
        this.f14090m.drawPath(this.c, this.b);
        this.b.setXfermode(null);
        canvas.drawBitmap(this.l, 0.0f, 0.0f, (Paint) null);
    }

    public static float LIZIZ(Context context, float f) {
        return (f * context.getResources().getDisplayMetrics().density) + 0.5f;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0092  */
    @Override // android.widget.LinearLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r10, int r11) {
        /*
            r9 = this;
            super.onMeasure(r10, r11)
            r1 = 0
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(r9, r1)
            boolean r0 = r0 instanceof android.widget.TextView
            if (r0 == 0) goto La8
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(r9, r1)
            android.widget.TextView r2 = (android.widget.TextView) r2
        L12:
            int r5 = android.view.View.MeasureSpec.getMode(r10)
            int r6 = android.view.View.MeasureSpec.getSize(r10)
            int r4 = android.view.View.MeasureSpec.getMode(r11)
            int r7 = android.view.View.MeasureSpec.getSize(r11)
            if (r2 == 0) goto La3
            android.text.TextPaint r1 = r2.getPaint()
            java.lang.CharSequence r0 = r2.getText()
            java.lang.String r0 = r0.toString()
            float r0 = r1.measureText(r0)
            int r3 = (int) r0
            int r0 = r2.getPaddingLeft()
            int r3 = r3 + r0
            int r0 = r2.getPaddingRight()
            int r3 = r3 + r0
        L3f:
            int r1 = r9.q
            r0 = 2
            if (r1 == r0) goto L96
            r0 = 1
            if (r1 == r0) goto L96
            int r0 = com.ss.android.ugc.tools.sticker.bubble.core.FixBubbleLayout.y
            if (r3 > r0) goto L4c
            r3 = r0
        L4c:
            int r8 = r9.getMeasuredHeight()
        L50:
            int r1 = r9.j
            int r0 = r1 * 3
            int r3 = r3 + r0
            int r0 = r1 * 3
            int r8 = r8 + r0
            int r2 = com.ss.android.ugc.tools.sticker.bubble.core.FixBubbleLayout.f14089t
            int r0 = r2 * 2
            int r8 = r8 + r0
            int r1 = com.ss.android.ugc.tools.sticker.bubble.core.FixBubbleLayout.z
            int r0 = r1 * 2
            int r8 = r8 + r0
            int r0 = r2 * 2
            int r3 = r3 + r0
            int r0 = r1 * 2
            int r3 = r3 + r0
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r5 != r0) goto L8a
            if (r4 != r0) goto L92
            r9.setMeasuredDimension(r3, r8)
        L71:
            int r1 = r9.getMeasuredWidth()
            int r0 = r9.j
            int r0 = r0 * 3
            int r1 = r1 - r0
            float r0 = (float) r1
            r9.f = r0
            int r1 = r9.getMeasuredHeight()
            int r0 = r9.j
            int r0 = r0 * 3
            int r1 = r1 - r0
            float r0 = (float) r1
            r9.g = r0
            return
        L8a:
            if (r5 == r0) goto L92
            if (r4 != r0) goto L71
            r9.setMeasuredDimension(r6, r8)
            goto L71
        L92:
            r9.setMeasuredDimension(r3, r7)
            goto L71
        L96:
            int r0 = com.ss.android.ugc.tools.sticker.bubble.core.FixBubbleLayout.y
            if (r3 > r0) goto L9b
            r3 = r0
        L9b:
            int r0 = com.ss.android.ugc.tools.sticker.bubble.core.FixBubbleLayout.f14089t
            int r3 = r3 + r0
            int r8 = r9.getMeasuredHeight()
            goto L50
        La3:
            int r3 = r9.getMeasuredWidth()
            goto L3f
        La8:
            r2 = 0
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.tools.sticker.bubble.core.FixBubbleLayout.onMeasure(int, int):void");
    }
}
