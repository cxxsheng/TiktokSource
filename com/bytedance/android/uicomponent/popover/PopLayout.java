package com.bytedance.android.uicomponent.popover;

import X.C06SV;
import X.C0XNL;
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
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class PopLayout extends LinearLayout {
    public static int A;
    public static float B;
    public static float C;
    public static int D;
    public static int E;
    public static int z;
    public float a;
    public Paint b;
    public Path c;
    public Path d;
    public RectF e;
    public float f;
    public float g;
    public Path h;
    public RectF i;
    public int j;
    public Matrix k;
    public Bitmap l;

    /* renamed from: m, reason: collision with root package name */
    public Canvas f7318m;
    public int n;
    public int o;
    public float p;
    public int q;
    public boolean r;
    public float s;

    /* renamed from: t, reason: collision with root package name */
    public int f7319t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public boolean y;

    public final int getMBgColor() {
        return this.n;
    }

    public final int getMBorderColor() {
        return this.o;
    }

    public final int getMBorderWidth() {
        return this.j;
    }

    public final float getMCornerRadius() {
        return this.p;
    }

    public final float getMHeight() {
        return this.g;
    }

    public final boolean getMNeedAddColor() {
        return this.x;
    }

    public final boolean getMNeedArrow() {
        return this.w;
    }

    public final boolean getMNeedPath() {
        return this.u;
    }

    public final boolean getMNeedPressFade() {
        return this.v;
    }

    public final boolean getMNeedShadow() {
        return this.r;
    }

    public final float getMPadding() {
        return this.a;
    }

    public final int getMShadowColor() {
        return this.q;
    }

    public final float getMWidth() {
        return this.f;
    }

    public final boolean getUseDefaultView() {
        return this.y;
    }

    public final int getPADDING() {
        return z / 2;
    }

    public final Path getMBorderBubbleArrowPath() {
        Path path = this.h;
        if (path != null) {
            return path;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mBorderBubbleArrowPath");
        return null;
    }

    public final Matrix getMBorderMatrix() {
        Matrix matrix = this.k;
        if (matrix != null) {
            return matrix;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mBorderMatrix");
        return null;
    }

    public final RectF getMBorderRoundRect() {
        RectF rectF = this.i;
        if (rectF != null) {
            return rectF;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mBorderRoundRect");
        return null;
    }

    public final Path getMBubbleArrowPath() {
        Path path = this.d;
        if (path != null) {
            return path;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mBubbleArrowPath");
        return null;
    }

    public final Paint getMFillPaint() {
        Paint paint = this.b;
        if (paint != null) {
            return paint;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mFillPaint");
        return null;
    }

    public final Path getMPath() {
        Path path = this.c;
        if (path != null) {
            return path;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mPath");
        return null;
    }

    public final float getBubbleOffset() {
        float fMax = Math.max(this.s, C);
        int i = this.f7319t;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return 0.0f;
                    }
                    return Math.min(fMax, this.f - C);
                }
                return Math.min(fMax, this.g - C);
            }
            return Math.min(fMax, this.g - C);
        }
        return Math.min(fMax, this.f - C);
    }

    public final void setBubbleOrientation(int i) {
        this.f7319t = i;
    }

    public final void setMBgColor(int i) {
        this.n = i;
    }

    public final void setMBorderColor(int i) {
        this.o = i;
    }

    public final void setMBorderWidth(int i) {
        this.j = i;
    }

    public final void setMCornerRadius(float f) {
        this.p = f;
    }

    public final void setMHeight(float f) {
        this.g = f;
    }

    public final void setMNeedAddColor(boolean z2) {
        this.x = z2;
    }

    public final void setMNeedArrow(boolean z2) {
        this.w = z2;
    }

    public final void setMNeedPath(boolean z2) {
        this.u = z2;
    }

    public final void setMNeedPressFade(boolean z2) {
        this.v = z2;
    }

    public final void setMNeedShadow(boolean z2) {
        this.r = z2;
    }

    public final void setMPadding(float f) {
        this.a = f;
    }

    public final void setMShadowColor(int i) {
        this.q = i;
    }

    public final void setMWidth(float f) {
        this.f = f;
    }

    public final void setNeedAddColor(boolean z2) {
        this.x = z2;
    }

    public final void setUseDefaultView(boolean z2) {
        this.y = z2;
    }

    public final void setMBorderBubbleArrowPath(Path path) {
        Intrinsics.checkNotNullParameter(path, "<set-?>");
        this.h = path;
    }

    public final void setMBorderMatrix(Matrix matrix) {
        Intrinsics.checkNotNullParameter(matrix, "<set-?>");
        this.k = matrix;
    }

    public final void setMBorderRoundRect(RectF rectF) {
        Intrinsics.checkNotNullParameter(rectF, "<set-?>");
        this.i = rectF;
    }

    public final void setMBubbleArrowPath(Path path) {
        Intrinsics.checkNotNullParameter(path, "<set-?>");
        this.d = path;
    }

    public final void setMFillPaint(Paint paint) {
        Intrinsics.checkNotNullParameter(paint, "<set-?>");
        this.b = paint;
    }

    public final void setMPath(Path path) {
        Intrinsics.checkNotNullParameter(path, "<set-?>");
        this.c = path;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.uic.pop.PopLayout", "com_bytedance_android_uicomponent_popover_PopLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.l == null) {
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(getMeasuredWidth(), getMeasuredHeight(), Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
            this.l = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
            this.f7318m = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        }
        float f = this.f;
        float f2 = this.g;
        float fMax = Math.max(this.s, C);
        Matrix matrix = new Matrix();
        setMBorderMatrix(new Matrix());
        int i = this.f7319t;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        float fMin = Math.min(fMax, f - C);
                        matrix.postRotate(270.0f);
                        getMBorderMatrix().postRotate(270.0f);
                        Matrix mBorderMatrix = getMBorderMatrix();
                        int i2 = this.j;
                        mBorderMatrix.postTranslate((((i2 * 3) / 2) + fMin) - ((z * 3) / 2), (i2 * 2) + f2);
                        setPadding(0, 0, 0, z);
                        setGravity(17);
                        this.e = new RectF(0.0f, 0.0f, this.f, this.g - z);
                        float f3 = (this.j * 3) / 2;
                        matrix.postTranslate((fMin + f3) - ((z * 3) / 2), f2 + f3);
                    }
                } else {
                    float fMin2 = Math.min(fMax, f2 - C);
                    matrix.postRotate(180.0f);
                    getMBorderMatrix().postRotate(180.0f);
                    Matrix mBorderMatrix2 = getMBorderMatrix();
                    float f4 = this.j * 2;
                    mBorderMatrix2.postTranslate(f4 + f, (f4 + fMin2) - ((z * 3) / 2));
                    setPadding(0, 0, z, 0);
                    setGravity(17);
                    this.e = new RectF(0.0f, 0.0f, this.f - z, this.g);
                    int i3 = this.j;
                    matrix.postTranslate(f + ((i3 * 3) / 2), (fMin2 + (i3 * 2)) - ((z * 3) / 2));
                }
            } else {
                float fMin3 = Math.min(fMax, f2 - C);
                setPadding(z, 0, 0, 0);
                setGravity(17);
                getMBorderMatrix().postTranslate(this.j + 0.0f, ((r0 * 2) + fMin3) - ((z * 3) / 2));
                this.e = new RectF(z, 0.0f, this.f, this.g);
                int i4 = this.j;
                matrix.postTranslate(((i4 * 3) / 2) + 0.0f, (fMin3 + (i4 * 2)) - ((z * 3) / 2));
            }
        } else {
            float fMin4 = Math.min(fMax, f - C);
            matrix.postRotate(90.0f);
            getMBorderMatrix().postRotate(90.0f);
            getMBorderMatrix().postTranslate((((r2 * 3) / 2) + fMin4) - ((z * 3) / 2), this.j + 0.0f);
            setPadding(0, z, 0, 0);
            setGravity(17);
            this.e = new RectF(0.0f, z, this.f, this.g);
            float f5 = (this.j * 3) / 2;
            matrix.postTranslate((fMin4 + f5) - ((z * 3) / 2), f5 + 0.0f);
        }
        RectF rectF = this.e;
        if (rectF == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRoundRect");
            rectF = null;
        }
        rectF.left += (this.j * 3) / 2;
        RectF rectF2 = this.e;
        if (rectF2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRoundRect");
            rectF2 = null;
        }
        rectF2.top += (this.j * 3) / 2;
        RectF rectF3 = this.e;
        if (rectF3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRoundRect");
            rectF3 = null;
        }
        rectF3.right += (this.j * 3) / 2;
        RectF rectF4 = this.e;
        if (rectF4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRoundRect");
            rectF4 = null;
        }
        rectF4.bottom += (this.j * 3) / 2;
        float fLIZ = z - C06SV.LIZ(getContext(), 1.4f);
        float fLIZ2 = z - C06SV.LIZ(getContext(), 1.3f);
        RectF rectF5 = this.e;
        if (rectF5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRoundRect");
            rectF5 = null;
        }
        rectF5.left += fLIZ;
        RectF rectF6 = this.e;
        if (rectF6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRoundRect");
            rectF6 = null;
        }
        rectF6.top += fLIZ2;
        RectF rectF7 = this.e;
        if (rectF7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRoundRect");
            rectF7 = null;
        }
        rectF7.right += fLIZ;
        RectF rectF8 = this.e;
        if (rectF8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRoundRect");
            rectF8 = null;
        }
        rectF8.bottom += fLIZ2;
        matrix.postTranslate(fLIZ, fLIZ2);
        getMBorderMatrix().postTranslate(fLIZ, fLIZ2);
        setMBorderRoundRect(new RectF());
        RectF mBorderRoundRect = getMBorderRoundRect();
        RectF rectF9 = this.e;
        if (rectF9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRoundRect");
            rectF9 = null;
        }
        mBorderRoundRect.left = rectF9.left - (this.j / 2);
        RectF mBorderRoundRect2 = getMBorderRoundRect();
        RectF rectF10 = this.e;
        if (rectF10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRoundRect");
            rectF10 = null;
        }
        mBorderRoundRect2.top = rectF10.top - (this.j / 2);
        RectF mBorderRoundRect3 = getMBorderRoundRect();
        RectF rectF11 = this.e;
        if (rectF11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRoundRect");
            rectF11 = null;
        }
        mBorderRoundRect3.right = rectF11.right + (this.j / 2);
        RectF mBorderRoundRect4 = getMBorderRoundRect();
        RectF rectF12 = this.e;
        if (rectF12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRoundRect");
            rectF12 = null;
        }
        mBorderRoundRect4.bottom = rectF12.bottom + (this.j / 2);
        if (this.r) {
            getMFillPaint().setShadowLayer(16.0f, 0.0f, 0.0f, this.q);
        }
        if (this.u) {
            getMFillPaint().setColor(this.o);
            getMFillPaint().setStyle(Paint.Style.STROKE);
            getMFillPaint().setStrokeWidth(this.j);
            getMPath().reset();
            Path mPath = getMPath();
            RectF mBorderRoundRect5 = getMBorderRoundRect();
            float f6 = this.p;
            int i5 = this.j;
            mPath.addRoundRect(mBorderRoundRect5, (i5 / 2) + f6, f6 + (i5 / 2), Path.Direction.CW);
            if (this.w) {
                getMPath().addPath(getMBorderBubbleArrowPath(), getMBorderMatrix());
            }
            Canvas canvas2 = this.f7318m;
            if (canvas2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCanvas");
                canvas2 = null;
            }
            canvas2.drawPath(getMPath(), getMFillPaint());
            if (this.x) {
                getMFillPaint().setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f0622cd));
                getMFillPaint().setStyle(Paint.Style.STROKE);
                getMPath().reset();
                if (this.w) {
                    getMPath().addPath(getMBorderBubbleArrowPath(), getMBorderMatrix());
                }
                Path mPath2 = getMPath();
                RectF mBorderRoundRect6 = getMBorderRoundRect();
                float f7 = this.p;
                int i6 = this.j;
                mPath2.addRoundRect(mBorderRoundRect6, (i6 / 2) + f7, f7 + (i6 / 2), Path.Direction.CW);
                Canvas canvas3 = this.f7318m;
                if (canvas3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mCanvas");
                    canvas3 = null;
                }
                canvas3.drawPath(getMPath(), getMFillPaint());
            }
        }
        getMFillPaint().setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        getMFillPaint().setColor(this.n);
        getMFillPaint().setStyle(Paint.Style.FILL);
        getMPath().reset();
        Path mPath3 = getMPath();
        RectF rectF13 = this.e;
        if (rectF13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRoundRect");
            rectF13 = null;
        }
        float f8 = this.p;
        mPath3.addRoundRect(rectF13, f8, f8, Path.Direction.CW);
        if (this.w) {
            getMPath().addPath(getMBubbleArrowPath(), matrix);
        }
        Canvas canvas4 = this.f7318m;
        if (canvas4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCanvas");
            canvas4 = null;
        }
        canvas4.drawPath(getMPath(), getMFillPaint());
        getMFillPaint().setXfermode(null);
        Bitmap bitmap = this.l;
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PopLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = 12.0f;
        this.q = ViewCompat.MEASURED_STATE_MASK;
        this.s = 0.75f;
        this.f7319t = 1;
        this.u = true;
        this.w = true;
        this.y = true;
        this.j = (int) C06SV.LIZ(context, 1.0f);
        z = (int) C06SV.LIZ(context, 7.0f);
        B = 2.0f;
        this.p = C06SV.LIZ(context, 8.0f);
        C = C06SV.LIZ(context, 3.0f);
        D = (int) C06SV.LIZ(context, 40.0f);
        E = (int) C06SV.LIZ(context, 56.0f);
        setMFillPaint(new Paint());
        setMPath(new Path());
        setMBorderBubbleArrowPath(new Path());
        setMBubbleArrowPath(new Path());
        getMFillPaint().setStyle(Paint.Style.FILL);
        getMFillPaint().setStrokeCap(Paint.Cap.BUTT);
        getMFillPaint().setAntiAlias(true);
        getMFillPaint().setStrokeWidth(B);
        getMFillPaint().setStrokeJoin(Paint.Join.MITER);
        this.n = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f0622c9);
        this.o = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f0622c9);
        getMFillPaint().setColor(this.n);
        setLayerType(1, getMFillPaint());
        if (this.r) {
            getMFillPaint().setShadowLayer(16.0f, 0.0f, 0.0f, this.q);
        }
        float fLIZ = C06SV.LIZ(getContext(), 2.0f);
        double d = 2.0f;
        float fSqrt = fLIZ / ((float) Math.sqrt(d));
        getMBubbleArrowPath().moveTo(fSqrt, -fSqrt);
        getMBubbleArrowPath().lineTo(z, -r2);
        Path mBubbleArrowPath = getMBubbleArrowPath();
        float f = z;
        mBubbleArrowPath.lineTo(f, f);
        getMBubbleArrowPath().lineTo(fSqrt, fSqrt);
        float f2 = 2;
        float f3 = fSqrt * f2;
        getMBubbleArrowPath().arcTo(new RectF(f3 - fLIZ, -fLIZ, f3 + fLIZ, fLIZ), 135.0f, 90.0f, true);
        getMBubbleArrowPath().close();
        float fLIZ2 = C06SV.LIZ(getContext(), 2.0f) + this.j;
        float fSqrt2 = fLIZ2 / ((float) Math.sqrt(d));
        getMBorderBubbleArrowPath().moveTo(fSqrt2, -fSqrt2);
        getMBorderBubbleArrowPath().lineTo((float) (z + (this.j * Math.sqrt(2.0d))), (float) ((-z) - (this.j * Math.sqrt(2.0d))));
        getMBorderBubbleArrowPath().lineTo((float) (z + (this.j * Math.sqrt(2.0d))), (float) (z + (this.j * Math.sqrt(2.0d))));
        getMBorderBubbleArrowPath().lineTo(fSqrt2, fSqrt2);
        float f4 = f2 * fSqrt2;
        getMBorderBubbleArrowPath().arcTo(new RectF(f4 - fLIZ2, -fLIZ2, f4 + fLIZ2, fLIZ2), 135.0f, 90.0f, true);
        getMBorderBubbleArrowPath().close();
        setBackgroundColor(0);
        setClipChildren(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0123  */
    @Override // android.widget.LinearLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r18, int r19) {
        /*
            Method dump skipped, instructions count: 393
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.uicomponent.popover.PopLayout.onMeasure(int, int):void");
    }
}
