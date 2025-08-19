package com.ss.android.ugc.aweme.views;

import X.C0XNL;
import X.C591850N3c;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;

/* loaded from: classes7.dex */
public class CircleDraweeView extends C591850N3c {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f13679m = 0;
    public final Paint b;
    public Bitmap c;
    public Drawable d;
    public BitmapShader e;
    public Canvas f;
    public volatile boolean g;
    public float h;
    public final RectF i;
    public int j;
    public float k;
    public boolean l;

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    public final void updateDrawable() {
        Bitmap.Config config;
        if (!this.l) {
            return;
        }
        Drawable drawable = getDrawable();
        this.d = drawable;
        if (drawable != null && getWidth() > 0 && getHeight() > 0) {
            if (this.d.getOpacity() != -1) {
                config = Bitmap.Config.ARGB_8888;
            } else {
                config = Bitmap.Config.RGB_565;
            }
            int intrinsicWidth = this.d.getIntrinsicWidth();
            int intrinsicHeight = this.d.getIntrinsicHeight();
            if (intrinsicWidth <= 0) {
                intrinsicWidth = getWidth();
            }
            if (intrinsicHeight <= 0) {
                intrinsicHeight = getHeight();
            }
            Bitmap bitmap = this.c;
            if (bitmap != null) {
                if (intrinsicWidth == bitmap.getWidth() && intrinsicHeight == this.c.getHeight()) {
                    Canvas canvas = this.f;
                    if (canvas != null) {
                        canvas.drawColor(0, PorterDuff.Mode.CLEAR);
                        return;
                    }
                    return;
                }
                if (!this.c.isRecycled()) {
                    this.c.recycle();
                }
            }
            float f = this.k;
            this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap((int) (intrinsicWidth * f), (int) (intrinsicHeight * f), config);
            Canvas canvas2 = new Canvas(this.c);
            this.f = canvas2;
            float f2 = this.k;
            if (f2 > 1.0f) {
                canvas2.translate(((-intrinsicWidth) * (f2 - 1.0f)) / 2.0f, ((-intrinsicHeight) * (f2 - 1.0f)) / 2.0f);
            }
            Bitmap bitmap2 = this.c;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            this.e = new BitmapShader(bitmap2, tileMode, tileMode);
            this.b.setAntiAlias(true);
            this.b.setShader(this.e);
        }
    }

    public void setClipStyle(int i) {
        this.j = i;
    }

    @Override // X.C591850N3c
    public void setEnableAnimation(boolean z) {
        super.setEnableAnimation(z);
    }

    public void setRectFRadius(float f) {
        this.h = f;
    }

    @Override // X.C591850N3c, com.facebook.drawee.view.DraweeView
    public void setController(DraweeController draweeController) {
        if (this.l) {
            this.g = true;
            setImageDrawable(null);
        }
        super.setController(draweeController);
    }

    public void setScaleBitmap(float f) {
        if (f < 1.0f) {
            f = 1.0f;
        }
        this.k = f;
    }

    @Override // X.C591850N3c, com.facebook.drawee.view.SimpleDraweeView, com.facebook.drawee.view.GenericDraweeView, com.facebook.drawee.view.DraweeView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vie3.CircleDraweeView", "com_ss_android_ugc_aweme_views_CircleDraweeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public CircleDraweeView(Context context) {
        super(context);
        float fDip2Px = UIUtils.dip2Px(getContext(), 6.0f);
        this.b = new Paint();
        this.g = true;
        this.h = fDip2Px;
        this.i = new RectF();
        this.j = 0;
        this.k = 1.0f;
        this.l = false;
        new BaseControllerListener<ImageInfo>() { // from class: X.0OCv
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFailure(String str, Throwable th) {
            }

            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onRelease(String str) {
            }

            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final /* bridge */ /* synthetic */ void onIntermediateImageSet(String str, Object obj) {
            }

            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                this.LIZ.g = true;
            }
        };
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        if (this.l) {
            if (this.g) {
                updateDrawable();
                this.g = false;
            }
            Drawable drawable = this.d;
            if (drawable != null && (canvas2 = this.f) != null) {
                drawable.setBounds(0, 0, canvas2.getWidth(), this.f.getHeight());
                this.d.draw(this.f);
            }
            if (this.j == 0) {
                canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, (float) (getWidth() / 2.0d), this.b);
                return;
            }
            this.i.set(0.0f, 0.0f, getWidth(), getHeight());
            RectF rectF = this.i;
            float f = this.h;
            canvas.drawRoundRect(rectF, f, f, this.b);
            return;
        }
        super.onDraw(canvas);
    }

    public CircleDraweeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        float fDip2Px = UIUtils.dip2Px(getContext(), 6.0f);
        this.b = new Paint();
        this.g = true;
        this.h = fDip2Px;
        this.i = new RectF();
        this.j = 0;
        this.k = 1.0f;
        this.l = false;
        new BaseControllerListener<ImageInfo>() { // from class: X.0OCv
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFailure(String str, Throwable th) {
            }

            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onRelease(String str) {
            }

            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final /* bridge */ /* synthetic */ void onIntermediateImageSet(String str, Object obj) {
            }

            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                this.LIZ.g = true;
            }
        };
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        updateDrawable();
    }
}
