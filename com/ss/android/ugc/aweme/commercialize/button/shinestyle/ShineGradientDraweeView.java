package com.ss.android.ugc.aweme.commercialize.button.shinestyle;

import X.C0XNL;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.commercialize.button.shinestyle.ShineGradientDraweeView;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public final class ShineGradientDraweeView extends SimpleDraweeView {
    public boolean a;
    public boolean b;
    public final float c;
    public ValueAnimator d;
    public Path e;
    public RectF f;
    public float g;
    public int h;
    public final Paint i;
    public Canvas j;
    public Bitmap k;
    public Bitmap l;

    public final int getMainColor() {
        return this.h;
    }

    public final boolean getOnlyDrawImage() {
        return this.b;
    }

    public final float getRadius() {
        return this.g;
    }

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    public final void setOnlyDrawImage(boolean z) {
        this.b = z;
    }

    @Override // com.facebook.drawee.view.DraweeView
    public void setController(DraweeController draweeController) {
        super.setController(draweeController);
        this.a = false;
    }

    public final void setMainColor(int i) {
        this.h = i;
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0XdD
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ShineGradientDraweeView shineGradientDraweeView = this.a;
                shineGradientDraweeView.l = shineGradientDraweeView.LJIIL(shineGradientDraweeView.getMainColor());
            }
        });
    }

    public final void setRadius(float f) {
        this.g = UIUtils.dip2Px(getContext(), f);
        RectF rectF = this.f;
        if (rectF != null) {
            Path path = new Path();
            float f2 = this.g;
            path.addRoundRect(rectF, f2, f2, Path.Direction.CW);
            this.e = path;
        }
    }

    @Override // com.facebook.drawee.view.SimpleDraweeView, com.facebook.drawee.view.GenericDraweeView, com.facebook.drawee.view.DraweeView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.but.shinestyle.ShineGradientDraweeView", "com_ss_android_ugc_aweme_commercialize_button_shinestyle_ShineGradientDraweeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (!this.a) {
            if (this.b) {
                Path path = this.e;
                if (path != null) {
                    canvas.clipPath(path);
                }
                super.onDraw(canvas);
                return;
            }
            Bitmap bitmap = this.k;
            if (bitmap != null) {
                bitmap.eraseColor(0);
            }
            Canvas canvas2 = this.j;
            if (canvas2 != null) {
                super.onDraw(canvas2);
            }
            Bitmap bitmap2 = this.l;
            if (bitmap2 != null) {
                canvas.drawBitmap(bitmap2, 0.0f, 0.0f, (Paint) null);
            }
            Bitmap bitmap3 = this.k;
            if (bitmap3 == null) {
                return;
            }
            canvas.drawBitmap(bitmap3, 0.0f, 0.0f, this.i);
            return;
        }
        Bitmap bitmap4 = this.l;
        if (bitmap4 == null) {
            return;
        }
        canvas.drawBitmap(bitmap4, 0.0f, 0.0f, (Paint) null);
    }

    public final Bitmap LJIIL(int i) {
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setShader(new LinearGradient(0.0f, 2 * getHeight(), getWidth(), (-0.5f) * getHeight(), new int[]{LJI(-47.0f, i), i, i, LJI(-9.0f, i)}, new float[]{0.0f, 0.5f, 0.7f, 1.0f}, Shader.TileMode.REPEAT));
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setColor(Color.argb(BuildConfig.VERSION_CODE, 255, 255, 255));
        paint2.setStrokeWidth(UIUtils.dip2Px(getContext(), 4.0f));
        paint2.setMaskFilter(new BlurMaskFilter(UIUtils.dip2Px(getContext(), 10.0f), BlurMaskFilter.Blur.NORMAL));
        float fPx2dip = UIUtils.px2dip(getContext(), getHeight());
        RectF rectF = new RectF(UIUtils.dip2Px(getContext(), -((132.0f * fPx2dip) / this.c)), UIUtils.dip2Px(getContext(), (22.0f * fPx2dip) / this.c), UIUtils.dip2Px(getContext(), (152.0f * fPx2dip) / this.c), UIUtils.dip2Px(getContext(), (fPx2dip * 122.0f) / this.c));
        Paint paint3 = new Paint();
        paint3.setAntiAlias(true);
        paint3.setMaskFilter(new BlurMaskFilter(UIUtils.dip2Px(getContext(), 30.0f), BlurMaskFilter.Blur.NORMAL));
        float[] fArr = new float[3];
        Color.colorToHSV(i, fArr);
        fArr[0] = Math.abs((fArr[0] + 30.0f) % 360);
        paint3.setColor(Color.HSVToColor(fArr));
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        Path path = this.e;
        if (path != null) {
            canvas.clipPath(path);
        }
        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.eraseColor(0);
        canvas.drawPaint(paint);
        canvas.drawOval(rectF, paint3);
        RectF rectF2 = this.f;
        if (rectF2 != null) {
            canvas.drawRect(rectF2, paint2);
        }
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }

    public static int LJI(float f, int i) {
        float[] fArr = new float[3];
        Color.colorToHSV(i, fArr);
        float f2 = 100;
        fArr[1] = Math.abs((((fArr[1] * 100.0f) + f) % f2) / f2);
        return Color.HSVToColor(fArr);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShineGradientDraweeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = 36.0f;
        this.g = UIUtils.dip2Px(getContext(), 4.0f);
        this.h = Color.HSVToColor(new float[]{307.0f, 0.83f, 1.0f});
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        this.i = paint;
        setLayerType(1, null);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        Canvas canvas;
        super.onSizeChanged(i, i2, i3, i4);
        if (i != 0 && i2 != 0) {
            RectF rectF = new RectF(0.0f, 0.0f, getWidth(), getHeight());
            this.f = rectF;
            Path path = new Path();
            float f = this.g;
            path.addRoundRect(rectF, f, f, Path.Direction.CW);
            this.e = path;
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
            this.k = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
            if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap != null) {
                canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
            } else {
                canvas = null;
            }
            this.j = canvas;
            LJIIL(this.h);
        }
    }
}
