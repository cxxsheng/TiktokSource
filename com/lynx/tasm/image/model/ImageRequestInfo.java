package com.lynx.tasm.image.model;

import android.graphics.Bitmap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes32.dex */
public class ImageRequestInfo {
    public boolean mAutoPlay;
    public final int mCacheChoice;
    public Object mCallerContext;
    public final Bitmap.Config mConfig;
    public final Map<String, String> mCustomParam;
    public Integer mDiskCacheChoice;
    public final boolean mEnableAsyncRequest;
    public boolean mEnableDownSampling;
    public final boolean mEnableGifLiteDecoder;
    public final boolean mEnableResourceHint;
    public final int mLoopCount;
    public final List<BitmapPostProcessor> mProcessors;
    public final int mResizeHeight;
    public final int mResizeWidth;
    public final String mUrl;
    public boolean mUseLocalCache;

    public int getCacheChoice() {
        return this.mCacheChoice;
    }

    public Object getCallerContext() {
        return this.mCallerContext;
    }

    public Bitmap.Config getConfig() {
        return this.mConfig;
    }

    public Map<String, String> getCustomParam() {
        return this.mCustomParam;
    }

    public Integer getDiskCacheChoice() {
        return this.mDiskCacheChoice;
    }

    public int getLoopCount() {
        return this.mLoopCount;
    }

    public List<BitmapPostProcessor> getProcessors() {
        return this.mProcessors;
    }

    public int getResizeHeight() {
        return this.mResizeHeight;
    }

    public int getResizeWidth() {
        return this.mResizeWidth;
    }

    public String getUrl() {
        return this.mUrl;
    }

    public boolean isAutoPlay() {
        return this.mAutoPlay;
    }

    public boolean isEnableAsyncRequest() {
        return this.mEnableAsyncRequest;
    }

    public boolean isEnableDownSampling() {
        return this.mEnableDownSampling;
    }

    public boolean isEnableGifLiteDecoder() {
        return this.mEnableGifLiteDecoder;
    }

    public boolean isEnableResourceHint() {
        return this.mEnableResourceHint;
    }

    public boolean isUseLocalCache() {
        return this.mUseLocalCache;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        String str = this.mUrl;
        int iHashCode3 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = ((((iHashCode * 31) + this.mResizeWidth) * 31) + this.mResizeHeight) * 31;
        Bitmap.Config config = this.mConfig;
        if (config != null) {
            iHashCode2 = config.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i2 = (((((((((i + iHashCode2) * 31) + (this.mEnableResourceHint ? 1 : 0)) * 31) + (this.mEnableGifLiteDecoder ? 1 : 0)) * 31) + (this.mEnableDownSampling ? 1 : 0)) * 31) + (this.mEnableAsyncRequest ? 1 : 0)) * 31;
        List<BitmapPostProcessor> list = this.mProcessors;
        if (list != null) {
            iHashCode3 = list.hashCode();
        }
        return i2 + iHashCode3;
    }

    public ImageRequestInfo(ImageRequestInfoBuilder imageRequestInfoBuilder) {
        this.mEnableDownSampling = true;
        this.mUrl = imageRequestInfoBuilder.getUrl();
        this.mResizeWidth = imageRequestInfoBuilder.getResizeWidth();
        this.mEnableAsyncRequest = imageRequestInfoBuilder.isEnableAsyncRequest();
        this.mDiskCacheChoice = imageRequestInfoBuilder.getDiskCacheChoice();
        this.mResizeHeight = imageRequestInfoBuilder.getResizeHeight();
        this.mLoopCount = imageRequestInfoBuilder.getLoopCount();
        this.mConfig = imageRequestInfoBuilder.getConfig();
        this.mEnableGifLiteDecoder = imageRequestInfoBuilder.enableGifLiteDecoder();
        this.mCustomParam = imageRequestInfoBuilder.getCustomParam();
        this.mCacheChoice = imageRequestInfoBuilder.getCacheChoice();
        this.mProcessors = imageRequestInfoBuilder.getProcessors();
        this.mEnableResourceHint = imageRequestInfoBuilder.isEnableResourceHint();
        this.mEnableDownSampling = imageRequestInfoBuilder.isEnableDownSampling();
        this.mCallerContext = imageRequestInfoBuilder.getCallerContext();
        this.mAutoPlay = imageRequestInfoBuilder.isEnableAnimationAutoPlay();
        this.mUseLocalCache = imageRequestInfoBuilder.isUseLocalCache();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ImageRequestInfo imageRequestInfo = (ImageRequestInfo) obj;
        if (this.mResizeWidth != imageRequestInfo.mResizeWidth || this.mResizeHeight != imageRequestInfo.mResizeHeight || this.mEnableResourceHint != imageRequestInfo.mEnableResourceHint || this.mEnableGifLiteDecoder != imageRequestInfo.mEnableGifLiteDecoder || this.mEnableDownSampling != imageRequestInfo.mEnableDownSampling || this.mEnableAsyncRequest != imageRequestInfo.mEnableAsyncRequest || !Objects.equals(this.mUrl, imageRequestInfo.mUrl) || this.mConfig != imageRequestInfo.mConfig) {
            return false;
        }
        return Objects.equals(this.mProcessors, imageRequestInfo.mProcessors);
    }
}
