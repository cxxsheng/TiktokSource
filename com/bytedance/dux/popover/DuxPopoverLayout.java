package com.bytedance.dux.popover;

import X.C0XNL;
import X.C1222040hnT;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes20.dex */
public final class DuxPopoverLayout extends LinearLayout {
    public static final int C = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 7, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static float D = TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
    public static final float E = TypedValue.applyDimension(1, 18, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
    public static int F = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 40, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static int G = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 42, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public final Path A;
    public final AtomicBoolean B;
    public float a;
    public boolean b;
    public final C1222040hnT c;
    public boolean d;
    public float e;
    public Paint f;
    public Path g;
    public Path h;
    public RectF i;
    public Paint j;
    public float k;
    public float l;

    /* renamed from: m, reason: collision with root package name */
    public float f7514m;
    public int n;
    public Bitmap o;
    public Canvas p;
    public int q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f7515t;
    public int u;
    public boolean v;
    public int w;
    public int x;
    public Paint y;
    public final Path z;

    public final int getArrowHeight() {
        return C;
    }

    public final int getMAdjustHeight() {
        return this.u;
    }

    public final int getMBgColor() {
        return this.q;
    }

    public final float getMHeight() {
        return this.l;
    }

    public final boolean getMNeedArrow() {
        return this.s;
    }

    public final boolean getMNeedShadow() {
        return this.r;
    }

    public final float getMPadding() {
        return this.e;
    }

    public final boolean getMSingleDrawSign() {
        return this.v;
    }

    public final float getMWidth() {
        return this.k;
    }

    public final C1222040hnT getShadowConfig() {
        return this.c;
    }

    public final boolean getUseDefaultView() {
        return this.f7515t;
    }

    public final int getPadding() {
        return C / 2;
    }

    public final Path getFullPath() {
        Path path = this.g;
        if (path == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPath");
            return null;
        }
        return path;
    }

    public final float getBubbleOffset() {
        float f = this.f7514m;
        float f2 = E;
        float fMax = Math.max(f, f2);
        int i = this.n;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return 0.0f;
                    }
                    return Math.min(fMax, (this.k - C) - f2);
                }
                return Math.min(fMax, (this.l - C) - f2);
            }
            return Math.min(fMax, (this.l - C) - f2);
        }
        return Math.min(fMax, (this.k - C) - f2);
    }

    public final void setBorderColor(int i) {
        this.x = i;
    }

    public final void setBubbleOrientation(int i) {
        this.n = i;
    }

    public final void setClearBitmapCacheEnabled(boolean z) {
        this.b = z;
    }

    public final void setClearCacheBitmapSizeChanged(boolean z) {
        this.d = z;
    }

    public final void setCornerRadius(float f) {
        this.a = f;
    }

    public final void setMAdjustHeight(int i) {
        this.u = i;
    }

    public final void setMBgColor(int i) {
        this.q = i;
    }

    public final void setMHeight(float f) {
        this.l = f;
    }

    public final void setMNeedArrow(boolean z) {
        this.s = z;
    }

    public final void setMNeedShadow(boolean z) {
        this.r = z;
    }

    public final void setMPadding(float f) {
        this.e = f;
    }

    public final void setMSingleDrawSign(boolean z) {
        this.v = z;
    }

    public final void setMWidth(float f) {
        this.k = f;
    }

    public final void setUseDefaultView(boolean z) {
        this.f7515t = z;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DuxPopoverLayout(Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void setTransparentBg(boolean z) {
        if (z) {
            this.q = 0;
            setLayerType(1, null);
        } else {
            setLayerType(1, null);
        }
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
                CatcherTrace.reportThrowable(e, "c.b.du.pop.DuxPopoverLayout", "com_bytedance_dux_popover_DuxPopoverLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setBorderWidth(int i) {
        if (i <= 0) {
            return;
        }
        this.w = i;
        if (this.y == null) {
            this.y = new Paint();
        }
        Paint paint = this.y;
        if (paint != null) {
            paint.setStyle(Paint.Style.STROKE);
        }
        Paint paint2 = this.y;
        if (paint2 != null) {
            paint2.setStrokeWidth(this.w);
        }
        Paint paint3 = this.y;
        if (paint3 != null) {
            paint3.setStrokeCap(Paint.Cap.BUTT);
        }
        Paint paint4 = this.y;
        if (paint4 != null) {
            paint4.setStrokeJoin(Paint.Join.MITER);
        }
        Paint paint5 = this.y;
        if (paint5 != null) {
            paint5.setAntiAlias(true);
        }
        Paint paint6 = this.y;
        if (paint6 != null) {
            paint6.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OVER));
        }
        Paint paint7 = this.y;
        if (paint7 != null) {
            paint7.setColor(this.x);
        }
        Paint paint8 = this.f;
        Paint paint9 = null;
        if (paint8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFillPaint");
            paint8 = null;
        }
        paint8.setStyle(Paint.Style.FILL_AND_STROKE);
        Paint paint10 = this.f;
        if (paint10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFillPaint");
        } else {
            paint9 = paint10;
        }
        paint9.setStrokeWidth(this.w);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        Bitmap bitmap;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.o == null) {
            this.o = Bitmap.createBitmap(getContext().getResources().getDisplayMetrics(), getMeasuredWidth(), getMeasuredHeight(), Bitmap.Config.ARGB_8888);
            Bitmap bitmap2 = this.o;
            Intrinsics.checkNotNull(bitmap2);
            this.p = new Canvas(bitmap2);
        }
        if (this.d && (bitmap = this.o) != null && (bitmap.getWidth() != getMeasuredWidth() || bitmap.getHeight() != getMeasuredHeight())) {
            this.o = Bitmap.createBitmap(getContext().getResources().getDisplayMetrics(), getMeasuredWidth(), getMeasuredHeight(), Bitmap.Config.ARGB_8888);
            Bitmap bitmap3 = this.o;
            Intrinsics.checkNotNull(bitmap3);
            this.p = new Canvas(bitmap3);
        }
        if (this.b) {
            Canvas canvas2 = this.p;
            if (canvas2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCanvas");
                canvas2 = null;
            }
            canvas2.drawColor(0, PorterDuff.Mode.CLEAR);
        }
        Paint paint = this.f;
        if (paint == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFillPaint");
            paint = null;
        }
        paint.setColor(getMBgColor());
        LIZ(this.k, this.l);
        if (this.r) {
            Paint paint2 = this.f;
            if (paint2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mFillPaint");
                paint2 = null;
            }
            C1222040hnT c1222040hnT = this.c;
            paint2.setShadowLayer(c1222040hnT.LIZ, c1222040hnT.LIZIZ, c1222040hnT.LIZJ, c1222040hnT.LIZLLL);
        }
        if (!this.v || !this.B.get()) {
            Canvas canvas3 = this.p;
            if (canvas3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCanvas");
                canvas3 = null;
            }
            Path path = this.g;
            if (path == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPath");
                path = null;
            }
            Paint paint3 = this.f;
            if (paint3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mFillPaint");
                paint3 = null;
            }
            canvas3.drawPath(path, paint3);
        }
        if (this.y != null && this.w > 0) {
            Canvas canvas4 = this.p;
            if (canvas4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCanvas");
                canvas4 = null;
            }
            Path path2 = this.g;
            if (path2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPath");
                path2 = null;
            }
            Paint paint4 = this.y;
            Intrinsics.checkNotNull(paint4);
            canvas4.drawPath(path2, paint4);
        }
        if (this.j != null) {
            Canvas canvas5 = this.p;
            if (canvas5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCanvas");
                canvas5 = null;
            }
            Path path3 = this.A;
            Paint paint5 = this.j;
            Intrinsics.checkNotNull(paint5);
            canvas5.drawPath(path3, paint5);
        }
        Bitmap bitmap4 = this.o;
        Intrinsics.checkNotNull(bitmap4);
        canvas.drawBitmap(bitmap4, 0.0f, 0.0f, (Paint) null);
        this.B.set(true);
    }

    public final void LIZ(float f, float f2) {
        float fMin;
        float fMin2;
        float f3 = this.f7514m;
        float f4 = E;
        float f5 = C;
        float fMax = Math.max(f3, f5 + f4);
        Matrix matrix = new Matrix();
        int i = this.w;
        int i2 = i / 2;
        int i3 = this.n;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        fMin = 0.0f;
                        fMin2 = 0.0f;
                    } else {
                        fMin = Math.min(fMax, (f - f5) - f4);
                        fMin2 = f2 - this.w;
                        matrix.postRotate(270.0f);
                        setPadding(0, 0, 0, i2);
                    }
                } else {
                    fMin = f - i;
                    fMin2 = Math.min(fMax, (f2 - f5) - f4);
                    matrix.postRotate(180.0f);
                    setPadding(0, 0, i2, 0);
                }
            } else {
                fMin = i;
                fMin2 = Math.min(fMax, (f2 - f5) - f4);
                setPadding(i2, 0, 0, 0);
            }
        } else {
            fMin = Math.min(fMax, (f - f5) - f4);
            fMin2 = this.w;
            matrix.postRotate(90.0f);
            setPadding(0, i2, 0, 0);
        }
        setGravity(17);
        float f6 = (r1 / 2) + f5;
        float f7 = this.w;
        this.i = new RectF(f6, f6, (this.k - f5) - f7, (this.l - f5) - f7);
        matrix.postTranslate(fMin, fMin2);
        Path path = this.g;
        Path path2 = null;
        if (path == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPath");
            path = null;
        }
        path.reset();
        this.z.reset();
        Path path3 = this.z;
        RectF rectF = this.i;
        if (rectF == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRoundRect");
            rectF = null;
        }
        float f8 = this.a;
        path3.addRoundRect(rectF, f8, f8, Path.Direction.CW);
        if (this.s) {
            this.A.reset();
            Path path4 = this.A;
            Path path5 = this.h;
            if (path5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBubbleArrowPath");
                path5 = null;
            }
            path4.addPath(path5, matrix);
            this.z.op(this.A, Path.Op.UNION);
        }
        Path path6 = this.g;
        if (path6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPath");
        } else {
            path2 = path6;
        }
        path2.addPath(this.z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DuxPopoverLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = D;
        this.c = new C1222040hnT(0);
        this.e = 10.0f;
        this.f7514m = 0.75f;
        this.n = 1;
        this.s = true;
        this.f7515t = true;
        this.z = new Path();
        this.A = new Path();
        this.B = new AtomicBoolean(false);
        this.f = new Paint();
        this.g = new Path();
        this.h = new Path();
        Paint paint = this.f;
        Path path = null;
        if (paint == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFillPaint");
            paint = null;
        }
        paint.setStyle(Paint.Style.FILL);
        Paint paint2 = this.f;
        if (paint2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFillPaint");
            paint2 = null;
        }
        paint2.setStrokeCap(Paint.Cap.BUTT);
        Paint paint3 = this.f;
        if (paint3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFillPaint");
            paint3 = null;
        }
        paint3.setAntiAlias(true);
        Paint paint4 = this.f;
        if (paint4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFillPaint");
            paint4 = null;
        }
        paint4.setStrokeJoin(Paint.Join.MITER);
        if (getMBgColor() == 0) {
            this.q = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060181);
        }
        Paint paint5 = this.f;
        if (paint5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFillPaint");
            paint5 = null;
        }
        paint5.setColor(getMBgColor());
        setLayerType(1, null);
        Path path2 = this.h;
        if (path2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBubbleArrowPath");
            path2 = null;
        }
        path2.moveTo(0.0f, 0.0f);
        float f = C / 7.0f;
        Path path3 = this.h;
        if (path3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBubbleArrowPath");
            path3 = null;
        }
        float f2 = f * 0.0f;
        float f3 = f * 7.0f;
        path3.cubicTo(f2, f * (-2.5f), f3, f * (-4.0f), f3, f * (-10.0f));
        Path path4 = this.h;
        if (path4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBubbleArrowPath");
            path4 = null;
        }
        path4.lineTo(f3, 10.0f * f);
        Path path5 = this.h;
        if (path5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBubbleArrowPath");
            path5 = null;
        }
        path5.cubicTo(f3, f * 4.0f, f2, f * 2.5f, f2, f2);
        Path path6 = this.h;
        if (path6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBubbleArrowPath");
        } else {
            path = path6;
        }
        path.close();
        setBackgroundColor(0);
        setClipChildren(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00e2  */
    @Override // android.widget.LinearLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r12, int r13) {
        /*
            Method dump skipped, instructions count: 300
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.dux.popover.DuxPopoverLayout.onMeasure(int, int):void");
    }
}
