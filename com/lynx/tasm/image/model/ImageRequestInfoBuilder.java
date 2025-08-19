package com.lynx.tasm.image.model;

import android.graphics.Bitmap;
import java.util.List;
import java.util.Map;

/* loaded from: classes32.dex */
public class ImageRequestInfoBuilder {
    public int mCacheChoice;
    public Object mCallerContext;
    public Bitmap.Config mConfig;
    public Map<String, String> mCustomParam;
    public Integer mDiskCacheChoice;
    public boolean mEnableAnimationAutoPlay;
    public boolean mEnableAsyncRequest;
    public boolean mEnableDownSampling = true;
    public boolean mEnableGifLiteDecoder;
    public boolean mEnableResourceHint;
    public int mLoopCount;
    public List<BitmapPostProcessor> mProcessors;
    public int mResizeHeight;
    public int mResizeWidth;
    public String mUrl;
    public boolean mUseLocalCache;

    public boolean enableGifLiteDecoder() {
        return this.mEnableGifLiteDecoder;
    }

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

    public boolean isEnableAnimationAutoPlay() {
        return this.mEnableAnimationAutoPlay;
    }

    public boolean isEnableAsyncRequest() {
        return this.mEnableAsyncRequest;
    }

    public boolean isEnableDownSampling() {
        return this.mEnableDownSampling;
    }

    public boolean isEnableResourceHint() {
        return this.mEnableResourceHint;
    }

    public boolean isUseLocalCache() {
        return this.mUseLocalCache;
    }

    public ImageRequestInfo build() {
        return new ImageRequestInfo(this);
    }

    public ImageRequestInfoBuilder setBitmapConfig(Bitmap.Config config) {
        this.mConfig = config;
        return this;
    }

    public ImageRequestInfoBuilder setBitmapPostProcessor(List<BitmapPostProcessor> list) {
        this.mProcessors = list;
        return this;
    }

    public ImageRequestInfoBuilder setCacheChoice(int i) {
        this.mCacheChoice = i;
        return this;
    }

    public ImageRequestInfoBuilder setCallerContext(Object obj) {
        this.mCallerContext = obj;
        return this;
    }

    public void setCustomParam(Map<String, String> map) {
        this.mCustomParam = map;
    }

    public void setDiskCacheChoice(Integer num) {
        this.mDiskCacheChoice = num;
    }

    public ImageRequestInfoBuilder setEnableAnimationAutoPlay(boolean z) {
        this.mEnableAnimationAutoPlay = z;
        return this;
    }

    public ImageRequestInfoBuilder setEnableAsyncRequest(boolean z) {
        this.mEnableAsyncRequest = z;
        return this;
    }

    public ImageRequestInfoBuilder setEnableDownSampling(boolean z) {
        this.mEnableDownSampling = z;
        return this;
    }

    public ImageRequestInfoBuilder setEnableGifLiteDecoder(boolean z) {
        this.mEnableGifLiteDecoder = z;
        return this;
    }

    public ImageRequestInfoBuilder setEnableResourceHint(boolean z) {
        this.mEnableResourceHint = z;
        return this;
    }

    public ImageRequestInfoBuilder setLoopCount(int i) {
        this.mLoopCount = i;
        return this;
    }

    public ImageRequestInfoBuilder setResizeHeight(int i) {
        this.mResizeHeight = i;
        return this;
    }

    public ImageRequestInfoBuilder setResizeWidth(int i) {
        this.mResizeWidth = i;
        return this;
    }

    public ImageRequestInfoBuilder setUrl(String str) {
        this.mUrl = str;
        return this;
    }

    public ImageRequestInfoBuilder setUseLocalCache(boolean z) {
        this.mUseLocalCache = z;
        return this;
    }

    public static ImageRequestInfoBuilder newBuilderWithSource(String str) {
        ImageRequestInfoBuilder imageRequestInfoBuilder = new ImageRequestInfoBuilder();
        imageRequestInfoBuilder.setUrl(str);
        return imageRequestInfoBuilder;
    }
}
