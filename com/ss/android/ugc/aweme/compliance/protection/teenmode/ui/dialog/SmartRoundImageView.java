package com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.dialog;

import X.C0XNL;
import X.C1891750zDe;
import X.C1892360zEd;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.core.listener.ImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.interfaces.DraweeController;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class SmartRoundImageView extends SmartImageView {
    public final Paint a;
    public Bitmap b;
    public Drawable c;
    public Canvas d;
    public volatile boolean e;
    public float f;
    public boolean g;
    public boolean h;
    public RectF i;

    public final void setRadius(float f) {
    }

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    @Override // com.bytedance.lighten.loader.SmartImageView
    public final void init() {
        super.init();
        RoundingParams roundingParams = getHierarchy().getRoundingParams();
        if (roundingParams == null) {
            roundingParams = new RoundingParams();
        }
        getHierarchy().setRoundingParams(roundingParams);
        getHierarchy().setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
        updateDrawable();
    }

    public final void updateDrawable() {
        Bitmap.Config config;
        if (!this.g) {
            return;
        }
        Drawable drawable = getDrawable();
        this.c = drawable;
        if (drawable != null && getWidth() > 0 && getHeight() > 0) {
            Drawable drawable2 = this.c;
            Intrinsics.checkNotNull(drawable2);
            if (drawable2.getOpacity() != -1) {
                config = Bitmap.Config.ARGB_8888;
            } else {
                config = Bitmap.Config.RGB_565;
            }
            Drawable drawable3 = this.c;
            Intrinsics.checkNotNull(drawable3);
            int intrinsicWidth = drawable3.getIntrinsicWidth();
            Drawable drawable4 = this.c;
            Intrinsics.checkNotNull(drawable4);
            int intrinsicHeight = drawable4.getIntrinsicHeight();
            if (intrinsicWidth <= 0) {
                intrinsicWidth = getWidth();
            }
            if (intrinsicHeight <= 0) {
                intrinsicHeight = getHeight();
            }
            Bitmap bitmap = this.b;
            if (bitmap != null) {
                Intrinsics.checkNotNull(bitmap);
                if (intrinsicWidth == bitmap.getWidth()) {
                    Bitmap bitmap2 = this.b;
                    Intrinsics.checkNotNull(bitmap2);
                    if (intrinsicHeight == bitmap2.getHeight()) {
                        Canvas canvas = this.d;
                        if (canvas != null) {
                            Intrinsics.checkNotNull(canvas);
                            canvas.drawColor(0, PorterDuff.Mode.CLEAR);
                            return;
                        }
                        return;
                    }
                }
                Bitmap bitmap3 = this.b;
                Intrinsics.checkNotNull(bitmap3);
                if (!bitmap3.isRecycled()) {
                    Bitmap bitmap4 = this.b;
                    Intrinsics.checkNotNull(bitmap4);
                    bitmap4.recycle();
                }
            }
            this.i = new RectF(new Rect(0, 0, intrinsicWidth, intrinsicHeight));
            this.f = UIUtils.dip2Px(getContext(), 12.0f);
            this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(intrinsicWidth, intrinsicHeight, config);
            Bitmap bitmap5 = this.b;
            Intrinsics.checkNotNull(bitmap5);
            this.d = new Canvas(bitmap5);
            Drawable drawable5 = this.c;
            Intrinsics.checkNotNull(drawable5);
            Canvas canvas2 = this.d;
            Intrinsics.checkNotNull(canvas2);
            int width = canvas2.getWidth();
            Canvas canvas3 = this.d;
            Intrinsics.checkNotNull(canvas3);
            drawable5.setBounds(0, 0, width, canvas3.getHeight());
            Bitmap bitmap6 = this.b;
            Intrinsics.checkNotNull(bitmap6);
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            BitmapShader bitmapShader = new BitmapShader(bitmap6, tileMode, tileMode);
            this.a.setAntiAlias(true);
            this.a.setShader(bitmapShader);
        }
    }

    @Override // com.facebook.drawee.view.DraweeView
    public void setController(DraweeController draweeController) {
        if (this.g) {
            this.e = true;
            setImageDrawable(null);
        }
        super.setController(draweeController);
    }

    @Override // com.bytedance.lighten.loader.SmartImageView, com.facebook.drawee.view.SimpleDraweeView, com.facebook.drawee.view.GenericDraweeView, com.facebook.drawee.view.DraweeView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.tee.ui.di.SmartRoundImageView", "com_ss_android_ugc_aweme_compliance_protection_teenmode_ui_dialog_SmartRoundImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.lighten.loader.SmartImageView
    public final void display(C1892360zEd request) {
        Intrinsics.checkNotNullParameter(request, "request");
        if (C1891750zDe.LJFF()) {
            this.h = request.LJJIJLIJ;
        } else {
            this.g = request.LJJIJLIJ;
        }
        if (C1891750zDe.LJFF()) {
            final ImageDisplayListener imageDisplayListener = request.LJJIJIIJI;
            if (imageDisplayListener == null) {
                request.LJJIJIIJI = new DummyImageDisplayListener() { // from class: X.0X7V
                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onFailed(Uri uri, View view, Throwable th) {
                        Intrinsics.checkNotNullParameter(uri, "uri");
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                        Intrinsics.checkNotNullParameter(uri, "uri");
                        if (animatable != null) {
                            this.LIZIZ.e = true;
                            this.LIZIZ.g = true;
                        } else {
                            this.LIZIZ.e = false;
                            this.LIZIZ.g = false;
                        }
                    }
                };
            } else {
                request.LJJIJIIJI = new ImageDisplayListener() { // from class: X.0zF7
                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onRelease(Uri uri) {
                        Intrinsics.checkNotNullParameter(uri, "uri");
                        imageDisplayListener.onRelease(uri);
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onIntermediateImageFailed(Uri uri, Throwable throwable) {
                        Intrinsics.checkNotNullParameter(uri, "uri");
                        Intrinsics.checkNotNullParameter(throwable, "throwable");
                        imageDisplayListener.onIntermediateImageFailed(uri, throwable);
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onIntermediateImageSet(Uri uri, ImageInfo imageInfo) {
                        Intrinsics.checkNotNullParameter(uri, "uri");
                        imageDisplayListener.onIntermediateImageSet(uri, imageInfo);
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onStart(Uri uri, View view) {
                        Intrinsics.checkNotNullParameter(uri, "uri");
                        imageDisplayListener.onStart(uri, view);
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onFailed(Uri uri, View view, Throwable th) {
                        Intrinsics.checkNotNullParameter(uri, "uri");
                        imageDisplayListener.onFailed(uri, view, th);
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                        Intrinsics.checkNotNullParameter(uri, "uri");
                        if (animatable != null) {
                            this.e = true;
                            this.g = true;
                        } else {
                            this.e = false;
                            this.g = false;
                        }
                        imageDisplayListener.onComplete(uri, view, imageInfo, animatable);
                    }
                };
            }
        } else if (this.g) {
            final ImageDisplayListener imageDisplayListener2 = request.LJJIJIIJI;
            if (imageDisplayListener2 == null) {
                request.LJJIJIIJI = new DummyImageDisplayListener() { // from class: X.0X7W
                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onFailed(Uri uri, View view, Throwable th) {
                        Intrinsics.checkNotNullParameter(uri, "uri");
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                        Intrinsics.checkNotNullParameter(uri, "uri");
                        this.LIZIZ.e = true;
                    }
                };
            } else {
                request.LJJIJIIJI = new ImageDisplayListener() { // from class: X.0zF8
                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onRelease(Uri uri) {
                        Intrinsics.checkNotNullParameter(uri, "uri");
                        imageDisplayListener2.onRelease(uri);
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onIntermediateImageFailed(Uri uri, Throwable throwable) {
                        Intrinsics.checkNotNullParameter(uri, "uri");
                        Intrinsics.checkNotNullParameter(throwable, "throwable");
                        imageDisplayListener2.onIntermediateImageFailed(uri, throwable);
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onIntermediateImageSet(Uri uri, ImageInfo imageInfo) {
                        Intrinsics.checkNotNullParameter(uri, "uri");
                        imageDisplayListener2.onIntermediateImageSet(uri, imageInfo);
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onStart(Uri uri, View view) {
                        Intrinsics.checkNotNullParameter(uri, "uri");
                        imageDisplayListener2.onStart(uri, view);
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onFailed(Uri uri, View view, Throwable th) {
                        Intrinsics.checkNotNullParameter(uri, "uri");
                        imageDisplayListener2.onFailed(uri, view, th);
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                        Intrinsics.checkNotNullParameter(uri, "uri");
                        this.e = true;
                        imageDisplayListener2.onComplete(uri, view, imageInfo, animatable);
                    }
                };
            }
        }
        super.display(request);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (C1891750zDe.LJFF()) {
            if (this.g && this.h) {
                if (this.e) {
                    updateDrawable();
                    this.e = false;
                }
                Drawable drawable = this.c;
                if (drawable != null && this.d != null) {
                    Intrinsics.checkNotNull(drawable);
                    Canvas canvas2 = this.d;
                    Intrinsics.checkNotNull(canvas2);
                    drawable.draw(canvas2);
                }
                RectF rectF = this.i;
                float f = this.f;
                canvas.drawRoundRect(rectF, f, f, this.a);
                float f2 = this.i.bottom;
                float f3 = this.f;
                canvas.drawRect(0.0f, f2 - f3, f3, f2, this.a);
                RectF rectF2 = this.i;
                float f4 = rectF2.right;
                float f5 = this.f;
                float f6 = rectF2.bottom;
                canvas.drawRect(f4 - f5, f6 - f5, f4, f6, this.a);
                return;
            }
            super.onDraw(canvas);
            return;
        }
        if (this.g) {
            if (this.e) {
                updateDrawable();
                this.e = false;
            }
            Drawable drawable2 = this.c;
            if (drawable2 != null && this.d != null) {
                Intrinsics.checkNotNull(drawable2);
                Canvas canvas3 = this.d;
                Intrinsics.checkNotNull(canvas3);
                drawable2.draw(canvas3);
            }
            RectF rectF3 = this.i;
            float f7 = this.f;
            canvas.drawRoundRect(rectF3, f7, f7, this.a);
            float f8 = this.i.bottom;
            float f9 = this.f;
            canvas.drawRect(0.0f, f8 - f9, f9, f8, this.a);
            RectF rectF4 = this.i;
            float f10 = rectF4.right;
            float f11 = this.f;
            float f12 = rectF4.bottom;
            canvas.drawRect(f10 - f11, f12 - f11, f10, f12, this.a);
            return;
        }
        super.onDraw(canvas);
    }

    public SmartRoundImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new Paint();
        this.e = true;
        this.i = new RectF();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        updateDrawable();
    }
}
