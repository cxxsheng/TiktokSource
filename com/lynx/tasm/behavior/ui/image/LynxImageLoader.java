package com.lynx.tasm.behavior.ui.image;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.lynx.tasm.base.TraceEvent;
import com.lynx.tasm.image.model.AnimationListener;
import com.lynx.tasm.image.model.ImageLoadListener;
import com.lynx.tasm.image.model.ImageRequestInfo;
import com.lynx.tasm.image.model.LynxImageFetcher;
import com.lynx.tasm.service.ILynxImageService;
import com.lynx.tasm.service.LynxServiceCenter;

/* loaded from: classes32.dex */
public class LynxImageLoader {
    public boolean mEnableImageFetcher;
    public LynxImageFetcher mImageFetcher;
    public ILynxImageService mLynxImageService = (ILynxImageService) LynxServiceCenter.inst().getService(ILynxImageService.class);

    public boolean canParseUrl(String str) {
        if (!this.mEnableImageFetcher) {
            return this.mLynxImageService.canParseUrl(str);
        }
        return false;
    }

    public boolean pauseAnimation(Drawable drawable) {
        if (!this.mEnableImageFetcher) {
            return this.mLynxImageService.pauseAnimation(drawable);
        }
        return false;
    }

    public void releaseAnimDrawable(Drawable drawable) {
        if (!this.mEnableImageFetcher) {
            this.mLynxImageService.releaseAnimDrawable(drawable);
        }
    }

    public void releaseImage(ImageRequestInfo imageRequestInfo) {
        if (!this.mEnableImageFetcher) {
            this.mLynxImageService.releaseImage(imageRequestInfo);
        } else {
            this.mImageFetcher.releaseImage(imageRequestInfo);
        }
    }

    public boolean resumeAnimation(Drawable drawable) {
        if (!this.mEnableImageFetcher) {
            return this.mLynxImageService.resumeAnimation(drawable);
        }
        return false;
    }

    public boolean startAnimation(Drawable drawable) {
        if (!this.mEnableImageFetcher) {
            return this.mLynxImageService.startAnimation(drawable);
        }
        return false;
    }

    public boolean stopAnimation(Drawable drawable) {
        if (!this.mEnableImageFetcher) {
            return this.mLynxImageService.stopAnimation(drawable);
        }
        return false;
    }

    public LynxImageLoader(LynxImageFetcher lynxImageFetcher) {
        boolean z;
        this.mImageFetcher = lynxImageFetcher;
        if (lynxImageFetcher != null) {
            z = true;
        } else {
            z = false;
        }
        this.mEnableImageFetcher = z;
    }

    public void fetchImage(ImageRequestInfo imageRequestInfo, ImageLoadListener imageLoadListener, AnimationListener animationListener, Context context) {
        TraceEvent.beginSection("LynxImageServiceProxy.fetchImage");
        if (this.mEnableImageFetcher) {
            this.mImageFetcher.loadImage(imageRequestInfo, imageLoadListener, animationListener, context);
        } else {
            this.mLynxImageService.fetchImage(imageRequestInfo, imageLoadListener, animationListener, context);
        }
        TraceEvent.endSection("LynxImageServiceProxy.fetchImage");
    }
}
