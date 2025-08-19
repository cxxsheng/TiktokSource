package com.lynx.tasm.ui.image;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.common.references.CloseableReference;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.imagepipeline.image.CloseableBitmap;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.background.BackgroundLayerDrawable;
import com.lynx.tasm.event.LynxDetailEvent;
import com.lynx.tasm.image.ImageUtils;
import com.lynx.tasm.ui.image.LynxImageManager;
import com.lynx.tasm.utils.UIThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.lang.ref.WeakReference;

/* loaded from: classes32.dex */
public class FrescoBackgroundImageDrawable extends BackgroundLayerDrawable implements LynxImageManager.DrawableReadyListener, Drawable.Callback {
    public int imgHeight;
    public int imgWidth;
    public boolean mAttached;
    public final Context mContext;
    public int mHeight;
    public Drawable mImageDrawable;
    public boolean mLoadedFromLocal;
    public LynxImageManager mLynxImageManager;
    public WeakReference<LynxBaseUI> mUI;
    public String mUrl;
    public int mWidth;

    @Override // com.lynx.tasm.ui.image.LynxImageManager.DrawableReadyListener
    public void onImageLoaded() {
    }

    @Override // com.lynx.tasm.behavior.ui.background.BackgroundLayerDrawable
    public int getImageHeight() {
        return this.imgHeight;
    }

    @Override // com.lynx.tasm.behavior.ui.background.BackgroundLayerDrawable
    public int getImageWidth() {
        return this.imgWidth;
    }

    @Override // com.lynx.tasm.behavior.ui.background.BackgroundLayerDrawable
    public boolean isReady() {
        if (this.mImageDrawable != null) {
            return true;
        }
        return false;
    }

    @Override // com.lynx.tasm.behavior.ui.background.BackgroundLayerDrawable
    public void onDetach() {
        this.mLynxImageManager.onDetach();
        this.mAttached = false;
    }

    private void attachIfNeeded() {
        if (!this.mAttached) {
            this.mLynxImageManager.onAttach();
            this.mAttached = true;
            this.mLynxImageManager.setDirty(true);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.background.BackgroundLayerDrawable
    public void onAttach() {
        int i;
        attachIfNeeded();
        int i2 = this.mWidth;
        if (i2 > 0 && (i = this.mHeight) > 0) {
            this.mLynxImageManager.maybeUpdateView(i2, i, 0, 0, 0, 0);
        }
    }

    private void updateImageRendering() {
        LynxBaseUI lynxBaseUI;
        WeakReference<LynxBaseUI> weakReference = this.mUI;
        if (weakReference != null && (lynxBaseUI = weakReference.get()) != null) {
            int imageRendering = lynxBaseUI.getImageRendering();
            if (imageRendering == 2) {
                this.mImageDrawable.setFilterBitmap(false);
            } else {
                if (imageRendering != 1 && imageRendering != 0) {
                    return;
                }
                this.mImageDrawable.setFilterBitmap(true);
            }
        }
    }

    @Override // com.lynx.tasm.behavior.ui.background.BackgroundLayerDrawable
    public void setBitmapConfig(Bitmap.Config config) {
        this.mLynxImageManager.setBitmapConfig(config);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        UIThreadUtils.runOnUiThreadImmediately(new Runnable() { // from class: com.lynx.tasm.ui.image.FrescoBackgroundImageDrawable.3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                FrescoBackgroundImageDrawable.this.invalidateSelf();
            }
        });
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        Drawable drawable = this.mImageDrawable;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.mImageDrawable != null) {
            if (this.mLynxImageManager.isEnableAsyncRequest() && this.mLynxImageManager.isAsyncBitmapInValid()) {
                return;
            }
            this.mImageDrawable.draw(canvas);
        }
    }

    @Override // com.lynx.tasm.ui.image.LynxImageManager.DrawableReadyListener
    public void onDrawableReady(Drawable drawable) {
        if (!this.mLoadedFromLocal) {
            this.mImageDrawable = drawable;
            drawable.setBounds(getBounds());
            this.mImageDrawable.setCallback(this);
            updateImageRendering();
            invalidateSelf();
        }
    }

    @Override // com.lynx.tasm.behavior.ui.background.BackgroundLayerDrawable
    public void setLynxUI(LynxBaseUI lynxBaseUI) {
        this.mUI = new WeakReference<>(lynxBaseUI);
        ImageUtils.LocalCacheState localCache = com.lynx.tasm.image.ImageUtils.parseLocalCache(lynxBaseUI.getEnableLocalCache());
        if (lynxBaseUI.getSkipRedirection()) {
            this.mLynxImageManager.setSrcSkippingRedirection(this.mUrl);
        } else {
            this.mLynxImageManager.updateRedirectCheckResult(this.mUrl, null, true, false);
            this.mLynxImageManager.setSrc(this.mUrl);
        }
        this.mLynxImageManager.setUseLocalCache(localCache.mUseLocalCache);
        this.mLynxImageManager.setAwaitLocalCache(localCache.mAwaitLocalCache);
    }

    @Override // com.lynx.tasm.ui.image.LynxImageManager.DrawableReadyListener
    public void onCloseableRefReady(CloseableReference<?> closeableReference) {
        Bitmap underlyingBitmap;
        if (closeableReference != null && closeableReference.isValid()) {
            Object obj = closeableReference.get();
            if (obj instanceof CloseableBitmap) {
                underlyingBitmap = ((CloseableBitmap) obj).getUnderlyingBitmap();
            } else if (!(obj instanceof Bitmap)) {
                return;
            } else {
                underlyingBitmap = (Bitmap) obj;
            }
            if (underlyingBitmap != null) {
                this.mLoadedFromLocal = true;
                BitmapDrawable bitmapDrawable = new BitmapDrawable(this.mContext.getResources(), underlyingBitmap.copy(underlyingBitmap.getConfig(), true));
                this.mImageDrawable = bitmapDrawable;
                bitmapDrawable.setBounds(getBounds());
                this.mImageDrawable.setCallback(this);
                this.imgWidth = underlyingBitmap.getWidth();
                this.imgHeight = underlyingBitmap.getHeight();
                invalidateSelf();
            }
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        UIThreadUtils.removeCallbacks(runnable, drawable);
    }

    @Override // com.lynx.tasm.behavior.ui.background.BackgroundLayerDrawable
    public void onSizeChanged(int i, int i2) {
        attachIfNeeded();
        this.mWidth = i;
        this.mHeight = i2;
        this.mLynxImageManager.maybeUpdateView(i, i2, 0, 0, 0, 0);
    }

    public FrescoBackgroundImageDrawable(final Context context, final String str) {
        Object frescoCallerContext;
        this.mContext = context;
        this.mUrl = str;
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        if (context instanceof LynxContext) {
            frescoCallerContext = ((LynxContext) context).getFrescoCallerContext();
        } else {
            frescoCallerContext = null;
        }
        LynxImageManager lynxImageManager = new LynxImageManager(context, pipelineDraweeControllerBuilderNewDraweeControllerBuilder, null, frescoCallerContext, this, true);
        this.mLynxImageManager = lynxImageManager;
        lynxImageManager.setResizeMethod(ImageResizeMethod.AUTO);
        this.mLynxImageManager.setImageRedirectListener(new ImageAsyncRedirectListener() { // from class: com.lynx.tasm.ui.image.FrescoBackgroundImageDrawable.1
            @Override // com.lynx.tasm.ui.image.ImageAsyncRedirectListener
            public void onAsyncRedirectFinish() {
                int i;
                int i2;
                FrescoBackgroundImageDrawable frescoBackgroundImageDrawable = FrescoBackgroundImageDrawable.this;
                LynxImageManager lynxImageManager2 = frescoBackgroundImageDrawable.mLynxImageManager;
                if (lynxImageManager2 != null && (i = frescoBackgroundImageDrawable.mWidth) > 0 && (i2 = frescoBackgroundImageDrawable.mHeight) > 0) {
                    lynxImageManager2.maybeUpdateView(i, i2, 0, 0, 0, 0);
                }
            }
        });
        this.mLynxImageManager.mLoaderCallback = new ImageLoaderCallback() { // from class: com.lynx.tasm.ui.image.FrescoBackgroundImageDrawable.2
            @Override // com.lynx.tasm.ui.image.ImageLoaderCallback
            public void onImageLoadSuccess(int i, int i2) {
                WeakReference<LynxBaseUI> weakReference;
                FrescoBackgroundImageDrawable frescoBackgroundImageDrawable = FrescoBackgroundImageDrawable.this;
                frescoBackgroundImageDrawable.imgWidth = i;
                frescoBackgroundImageDrawable.imgHeight = i2;
                if ((context instanceof LynxContext) && (weakReference = frescoBackgroundImageDrawable.mUI) != null && weakReference.get() != null) {
                    LynxBaseUI lynxBaseUI = FrescoBackgroundImageDrawable.this.mUI.get();
                    if (lynxBaseUI.getEvents() != null && lynxBaseUI.getEvents().containsKey("bgload")) {
                        LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(lynxBaseUI.getSign(), "bgload");
                        lynxDetailEvent.addDetail("height", Integer.valueOf(i2));
                        lynxDetailEvent.addDetail("width", Integer.valueOf(i));
                        lynxDetailEvent.addDetail("url", str);
                        ((LynxContext) context).getEventEmitter().sendCustomEvent(lynxDetailEvent);
                    }
                }
            }

            @Override // com.lynx.tasm.ui.image.ImageLoaderCallback
            public void onImageLoadFailed(LynxError lynxError, int i, int i2) {
                if (lynxError != null) {
                    Context context2 = context;
                    if (context2 instanceof LynxContext) {
                        ((LynxContext) context2).reportResourceError(str, "image", lynxError);
                        WeakReference<LynxBaseUI> weakReference = FrescoBackgroundImageDrawable.this.mUI;
                        if (weakReference != null && weakReference.get() != null) {
                            LynxBaseUI lynxBaseUI = FrescoBackgroundImageDrawable.this.mUI.get();
                            if (lynxBaseUI.getEvents() != null && lynxBaseUI.getEvents().containsKey("bgerror")) {
                                LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(lynxBaseUI.getSign(), "bgerror");
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(lynxError.getSummaryMessage());
                                sb.append(": ");
                                sb.append(lynxError.getRootCause());
                                lynxDetailEvent.addDetail(BgAudioManagerClient.API_CALLBACK_ERRMSG, StringBuilderCache.release(sb));
                                lynxDetailEvent.addDetail("url", str);
                                lynxDetailEvent.addDetail("lynx_categorized_code", Integer.valueOf(i));
                                lynxDetailEvent.addDetail("error_code", Integer.valueOf(i2));
                                ((LynxContext) context).getEventEmitter().sendCustomEvent(lynxDetailEvent);
                            }
                        }
                    }
                }
            }
        };
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        UIThreadUtils.runOnUiThreadAtTime(runnable, drawable, j);
    }
}
