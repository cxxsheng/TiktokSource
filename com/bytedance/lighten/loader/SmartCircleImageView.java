package com.bytedance.lighten.loader;

import X.C0XNL;
import X.C1891750zDe;
import X.C1892360zEd;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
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
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.core.listener.ImageDisplayListener;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.interfaces.DraweeController;
import defpackage.v2;

/* loaded from: classes14.dex */
public class SmartCircleImageView extends SmartImageView {
    public boolean isAnimEnable;
    public Bitmap mBitmap;
    public Paint mBitmapPaint;
    public Drawable mDrawable;
    public boolean mForceClip;
    public int mRadius;
    public Canvas mTempCanvas;
    public volatile boolean mUpdateDrawable;

    public boolean com_bytedance_lighten_loader_SmartCircleImageView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.bytedance.lighten.loader.SmartImageView, com.facebook.drawee.view.SimpleDraweeView, com.facebook.drawee.view.GenericDraweeView, com.facebook.drawee.view.DraweeView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_lighten_loader_SmartCircleImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // com.bytedance.lighten.loader.SmartImageView
    public void init() {
        super.init();
        RoundingParams roundingParams = getHierarchy().getRoundingParams();
        if (roundingParams == null) {
            roundingParams = new RoundingParams();
        }
        roundingParams.setRoundAsCircle(true);
        getHierarchy().setRoundingParams(roundingParams);
        getHierarchy().setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
        updateDrawable();
    }

    private void updateDrawable() {
        Bitmap.Config config;
        if (!this.mForceClip) {
            return;
        }
        Drawable drawable = getDrawable();
        this.mDrawable = drawable;
        if (drawable != null && getWidth() > 0 && getHeight() > 0) {
            if (this.mDrawable.getOpacity() != -1) {
                config = Bitmap.Config.ARGB_8888;
            } else {
                config = Bitmap.Config.RGB_565;
            }
            int intrinsicWidth = this.mDrawable.getIntrinsicWidth();
            int intrinsicHeight = this.mDrawable.getIntrinsicHeight();
            if (intrinsicWidth <= 0) {
                intrinsicWidth = getWidth();
            }
            if (intrinsicHeight <= 0) {
                intrinsicHeight = getHeight();
            }
            Bitmap bitmap = this.mBitmap;
            if (bitmap != null) {
                if (intrinsicWidth == bitmap.getWidth() && intrinsicHeight == this.mBitmap.getHeight()) {
                    Canvas canvas = this.mTempCanvas;
                    if (canvas != null) {
                        canvas.drawColor(0, PorterDuff.Mode.CLEAR);
                        return;
                    }
                    return;
                }
                if (!this.mBitmap.isRecycled()) {
                    this.mBitmap.recycle();
                }
            }
            this.mRadius = Math.min(intrinsicWidth, intrinsicHeight) / 2;
            this.mBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(intrinsicWidth, intrinsicHeight, config);
            Canvas canvas2 = new Canvas(this.mBitmap);
            this.mTempCanvas = canvas2;
            this.mDrawable.setBounds(0, 0, canvas2.getWidth(), this.mTempCanvas.getHeight());
            Bitmap bitmap2 = this.mBitmap;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            BitmapShader bitmapShader = new BitmapShader(bitmap2, tileMode, tileMode);
            this.mBitmapPaint.setAntiAlias(true);
            this.mBitmapPaint.setShader(bitmapShader);
        }
    }

    @Override // com.facebook.drawee.view.DraweeView
    public void setController(DraweeController draweeController) {
        if (this.mForceClip) {
            this.mUpdateDrawable = true;
            setImageDrawable(null);
        }
        super.setController(draweeController);
    }

    @Override // com.bytedance.lighten.loader.SmartImageView
    public void display(C1892360zEd c1892360zEd) {
        if (C1891750zDe.LJFF()) {
            this.isAnimEnable = c1892360zEd.LJJIJLIJ;
        } else {
            this.mForceClip = c1892360zEd.LJJIJLIJ;
        }
        wrapListenerIfNeed(c1892360zEd);
        super.display(c1892360zEd);
    }

    public SmartCircleImageView(Context context) {
        super(context);
        this.mBitmapPaint = new Paint();
        this.mUpdateDrawable = true;
    }

    private void wrapListenerIfNeed(C1892360zEd c1892360zEd) {
        if (C1891750zDe.LJFF()) {
            final ImageDisplayListener imageDisplayListener = c1892360zEd.LJJIJIIJI;
            if (imageDisplayListener == null) {
                c1892360zEd.LJJIJIIJI = new DummyImageDisplayListener() { // from class: X.0X7T
                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onFailed(Uri uri, View view, Throwable th) {
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                        if (animatable != null) {
                            this.LIZIZ.mUpdateDrawable = true;
                            this.LIZIZ.mForceClip = true;
                        } else {
                            this.LIZIZ.mUpdateDrawable = false;
                            this.LIZIZ.mForceClip = false;
                        }
                    }
                };
                return;
            } else {
                c1892360zEd.LJJIJIIJI = new ImageDisplayListener() { // from class: X.0zF5
                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onRelease(Uri uri) {
                        imageDisplayListener.onRelease(uri);
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onIntermediateImageFailed(Uri uri, Throwable th) {
                        imageDisplayListener.onIntermediateImageFailed(uri, th);
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onIntermediateImageSet(Uri uri, ImageInfo imageInfo) {
                        imageDisplayListener.onIntermediateImageSet(uri, imageInfo);
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onStart(Uri uri, View view) {
                        imageDisplayListener.onStart(uri, view);
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onFailed(Uri uri, View view, Throwable th) {
                        imageDisplayListener.onFailed(uri, view, th);
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                        if (animatable != null) {
                            this.LIZJ.mUpdateDrawable = true;
                            this.LIZJ.mForceClip = true;
                        } else {
                            this.LIZJ.mUpdateDrawable = false;
                            this.LIZJ.mForceClip = false;
                        }
                        imageDisplayListener.onComplete(uri, view, imageInfo, animatable);
                    }
                };
                return;
            }
        }
        if (!this.mForceClip) {
            return;
        }
        final ImageDisplayListener imageDisplayListener2 = c1892360zEd.LJJIJIIJI;
        if (imageDisplayListener2 == null) {
            c1892360zEd.LJJIJIIJI = new DummyImageDisplayListener() { // from class: X.0X7U
                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onFailed(Uri uri, View view, Throwable th) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                    this.LIZIZ.mUpdateDrawable = true;
                }
            };
        } else {
            c1892360zEd.LJJIJIIJI = new ImageDisplayListener() { // from class: X.0zF6
                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onRelease(Uri uri) {
                    imageDisplayListener2.onRelease(uri);
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onIntermediateImageFailed(Uri uri, Throwable th) {
                    imageDisplayListener2.onIntermediateImageFailed(uri, th);
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onIntermediateImageSet(Uri uri, ImageInfo imageInfo) {
                    imageDisplayListener2.onIntermediateImageSet(uri, imageInfo);
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onStart(Uri uri, View view) {
                    imageDisplayListener2.onStart(uri, view);
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onFailed(Uri uri, View view, Throwable th) {
                    imageDisplayListener2.onFailed(uri, view, th);
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                    this.LIZJ.mUpdateDrawable = true;
                    imageDisplayListener2.onComplete(uri, view, imageInfo, animatable);
                }
            };
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        Canvas canvas2;
        Canvas canvas3;
        if (C1891750zDe.LJFF()) {
            if (this.mForceClip && this.isAnimEnable) {
                if (this.mUpdateDrawable) {
                    updateDrawable();
                    this.mUpdateDrawable = false;
                }
                Drawable drawable = this.mDrawable;
                if (drawable != null && (canvas3 = this.mTempCanvas) != null) {
                    drawable.draw(canvas3);
                }
                canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, this.mRadius, this.mBitmapPaint);
                return;
            }
            super.onDraw(canvas);
            return;
        }
        if (this.mForceClip) {
            if (this.mUpdateDrawable) {
                updateDrawable();
                this.mUpdateDrawable = false;
            }
            Drawable drawable2 = this.mDrawable;
            if (drawable2 != null && (canvas2 = this.mTempCanvas) != null) {
                drawable2.draw(canvas2);
            }
            canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, this.mRadius, this.mBitmapPaint);
            return;
        }
        super.onDraw(canvas);
    }

    public SmartCircleImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mBitmapPaint = new Paint();
        this.mUpdateDrawable = true;
    }

    public static boolean com_bytedance_lighten_loader_SmartCircleImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(SmartCircleImageView smartCircleImageView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(smartCircleImageView.com_bytedance_lighten_loader_SmartCircleImageView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, smartCircleImageView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lig21.loa.SmartCircleImageView", "com_bytedance_lighten_loader_SmartCircleImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public SmartCircleImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mBitmapPaint = new Paint();
        this.mUpdateDrawable = true;
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        updateDrawable();
    }
}
