package com.bytedance.ies.ugc.aweme.commercialize.splash.view;

import X.C0XNL;
import X.InterfaceC1096004Ah;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class WipeView extends View {
    public Paint a;
    public Path b;
    public RectF c;
    public Canvas d;
    public Bitmap e;
    public Bitmap f;
    public final Paint g;
    public Matrix h;
    public RectF i;
    public final int j;
    public final float[] k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f7651m;
    public int n;
    public boolean o;
    public boolean p;
    public boolean q;

    public void setCallBack(InterfaceC1096004Ah interfaceC1096004Ah) {
    }

    public void setGuideView(ImageView imageView) {
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Bitmap bitmap = this.f;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.f.recycle();
        }
        Bitmap bitmap2 = this.f;
        if (bitmap2 != null && !bitmap2.isRecycled()) {
            this.f.recycle();
        }
    }

    public void setThreshold(int i) {
        this.l = (int) UIUtils.dip2Px(getContext(), i);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        this.d.drawPath(this.b, this.a);
        RectF rectF = this.i;
        int i = this.j;
        canvas.drawRoundRect(rectF, i, i, this.g);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int action = motionEvent.getAction();
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        if (action != 0) {
            int i = 0;
            if (action != 1) {
                if (action == 2) {
                    int iAbs = Math.abs(x - this.f7651m);
                    int iAbs2 = Math.abs(y - this.n);
                    int i2 = this.l;
                    if (iAbs > i2 || iAbs2 > i2 || (iAbs * iAbs) + (iAbs2 * iAbs2) > i2 * i2) {
                        this.q = true;
                        if (!this.p) {
                            int i3 = this.f7651m;
                            if (x - i3 < 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            this.o = z;
                            if (z) {
                                int measuredWidth = i3 + this.j;
                                if (measuredWidth > getMeasuredWidth()) {
                                    measuredWidth = getMeasuredWidth();
                                }
                                RectF rectF = this.c;
                                float f = measuredWidth;
                                rectF.right = f;
                                rectF.left = f;
                            } else {
                                int i4 = i3 - this.j;
                                if (i4 >= 0) {
                                    i = i4;
                                }
                                RectF rectF2 = this.c;
                                float f2 = i;
                                rectF2.left = f2;
                                rectF2.right = f2;
                            }
                            this.p = true;
                        }
                    }
                    if (this.q) {
                        float f3 = x;
                        RectF rectF3 = this.c;
                        if (f3 > rectF3.right && !this.o) {
                            rectF3.right = f3;
                            this.b.reset();
                            this.b.addRoundRect(this.c, this.k, Path.Direction.CW);
                            invalidate();
                        } else if (this.o && f3 < rectF3.left) {
                            rectF3.left = f3;
                            this.b.reset();
                            this.b.addRoundRect(this.c, this.k, Path.Direction.CW);
                            invalidate();
                        }
                    }
                }
            } else {
                this.q = false;
                this.p = false;
            }
        } else {
            this.f7651m = x;
            this.n = y;
        }
        if (Boolean.TRUE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZJ(true, motionEvent, this);
                    return true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.com1.spl.v.wip", "com_bytedance_ies_ugc_aweme_commercialize_splash_view_WipeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return true;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WipeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        int i = 0;
        this.g = new Paint();
        this.h = new Matrix();
        this.i = new RectF();
        this.j = (int) UIUtils.dip2Px(getContext(), 40.0f);
        this.k = new float[8];
        this.l = (int) UIUtils.dip2Px(getContext(), 20.0f);
        this.o = false;
        this.p = false;
        this.q = false;
        this.b = new Path();
        this.c = new RectF(0.0f, 0.0f, 0.0f, 0.0f);
        do {
            this.k[i] = this.j;
            i++;
        } while (i < 8);
        this.b.addRoundRect(this.c, this.k, Path.Direction.CW);
        Paint paint = new Paint();
        this.a = paint;
        paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57000000"));
        this.a.setAntiAlias(true);
        this.a.setDither(true);
        this.a.setStyle(Paint.Style.FILL_AND_STROKE);
        this.a.setStrokeJoin(Paint.Join.ROUND);
        this.a.setStrokeCap(Paint.Cap.ROUND);
        this.a.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.XOR));
        try {
            this.f = BitmapFactory.decodeResource(getResources(), R.drawable.__res_0x7f085c7a);
        } catch (OutOfMemoryError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.com1.spl.v.wip", "inbit", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        Bitmap bitmap;
        super.onMeasure(i, i2);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (this.i == null) {
            this.i = new RectF();
        }
        RectF rectF = this.i;
        rectF.left = 0.0f;
        float f = measuredWidth;
        rectF.right = f;
        float f2 = measuredHeight;
        rectF.bottom = f2;
        this.c.top = UIUtils.dip2Px(getContext(), 10.0f);
        this.c.bottom = f2 - UIUtils.dip2Px(getContext(), 16.0f);
        if (this.e == null && (bitmap = this.f) != null) {
            int width = bitmap.getWidth();
            int height = this.f.getHeight();
            float f3 = f / width;
            float f4 = f2 / height;
            Bitmap bitmap2 = this.e;
            if (bitmap2 != null && !bitmap2.isRecycled()) {
                this.e.recycle();
            }
            if (this.h == null) {
                this.h = new Matrix();
            }
            this.h.reset();
            this.h.postScale(f3, f4);
            try {
                this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(this.f, 0, 0, width, height, this.h, true);
            } catch (OutOfMemoryError e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.com1.spl.v.wip", "bubit", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            Bitmap bitmap3 = this.e;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            this.g.setShader(new BitmapShader(bitmap3, tileMode, tileMode));
            this.d = new Canvas(this.e);
        }
    }
}
