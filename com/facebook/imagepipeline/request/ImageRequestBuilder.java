package com.facebook.imagepipeline.request;

import X.AbstractC1887730z7A;
import X.AbstractC1887740z7B;
import X.C0UJ5;
import X.C1791730wcK;
import X.C1884810z2S;
import X.C1884950z2g;
import X.C1885260z3B;
import X.C1889150z9S;
import X.InterfaceC1887710z78;
import X.InterfaceC784190Uik;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.facebook.common.internal.Preconditions;
import com.facebook.common.logging.FLog;
import com.facebook.common.util.UriUtil;
import com.facebook.imagepipeline.common.ImageDecodeOptions;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.common.RotationOptions;
import com.facebook.imagepipeline.core.ImagePipelineConfig;
import com.facebook.imagepipeline.listener.RequestListener;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.ugc.aweme.ab.ImageCacheActivityWhiteList;
import com.ss.android.ugc.aweme.lancet.FrescoLancet;
import com.ss.android.ugc.aweme.lancet.miuiwidget.MiuiOptLancet;
import com.ss.ttvideoengine.TTVideoEngine;
import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public class ImageRequestBuilder {
    public static boolean enableGlobalSecurityTag;
    public static InterfaceC784190Uik mHeaderInterceptor;
    public static C0UJ5 mRequestBackUrlReplace;
    public static InterfaceC1887710z78 mRequestUrlReplace;
    public List<Uri> mBackupUris;
    public C1884810z2S mBlurHashOptions;
    public C1884950z2g mCalculateColorConfig;
    public Map<String, String> mCustomParam;
    public Map<String, String> mHttpHeader;
    public String mMimeType;
    public String mPublicKey;
    public RequestListener mRequestListener;
    public ResizeOptions mResizeOptions;
    public RotationOptions mRotationOptions;
    public Uri mSourceUri;
    public String mUrlKey;
    public Map<String, String> mWaitParseParamFromUrl;
    public ImageRequest.RequestLevel mLowestPermittedRequestLevel = ImageRequest.RequestLevel.FULL_FETCH;
    public ImageDecodeOptions mImageDecodeOptions = ImageDecodeOptions.defaults();
    public ImageRequest.CacheChoice mCacheChoice = ImageRequest.CacheChoice.DEFAULT;
    public boolean mProgressiveRenderingEnabled = ImagePipelineConfig.getDefaultImageRequestConfig().isProgressiveRenderingEnabled();
    public boolean mProgressiveRenderingAnimatedEnabled = ImagePipelineConfig.getDefaultImageRequestConfig().isProgressiveRenderingAnimatedEnabled();
    public boolean mProgressiveRenderingHeicEnabled = ImagePipelineConfig.getDefaultImageRequestConfig().isProgressiveRenderingHeicEnabled();
    public boolean mLocalThumbnailPreviewsEnabled = false;
    public boolean mLoadThumbnailOnly = false;
    public Priority mRequestPriority = Priority.MEDIUM;
    public Postprocessor mPostprocessor = null;
    public boolean mDiskCacheEnabled = true;
    public boolean mResizedImageDiskCacheEnabled = false;
    public boolean mMemoryCacheEnabled = true;
    public C1791730wcK mBytesRange = null;
    public String mCustomCacheName = null;
    public int mAwebpScanNumber = 1;
    public boolean enableSecurityTag = false;
    public boolean mIsPrefetch = false;
    public boolean useSingleHeaderBlurhash = false;
    public boolean isFallBackToMainMemory = false;
    public boolean mMultiplexerEnabled = true;
    public boolean mNeedReplaceUri = true;
    public boolean mIsOptPrefetch = false;
    public int mSampleSize = -1;
    public int mTargetWidth = -1;
    public int mTargetHeight = -1;

    public static void setRequestBackUrlReplace(C0UJ5 c0uj5) {
    }

    public ImageRequestBuilder disableDiskCache() {
        this.mDiskCacheEnabled = false;
        return this;
    }

    public ImageRequestBuilder disableMemoryCache() {
        this.mMemoryCacheEnabled = false;
        return this;
    }

    public boolean isDiskCacheEnabled() {
        return com_facebook_imagepipeline_request_ImageRequestBuilder_com_ss_android_ugc_aweme_lancet_FrescoLancet_isImageRequestDiskCacheEnabled(this);
    }

    public boolean isMemoryCacheEnabled() {
        return com_facebook_imagepipeline_request_ImageRequestBuilder_com_ss_android_ugc_aweme_lancet_FrescoLancet_isMemoryCacheEnabled(this);
    }

    public boolean com_facebook_imagepipeline_request_ImageRequestBuilder__isMemoryCacheEnabled$___twin___() {
        return this.mMemoryCacheEnabled;
    }

    public int getAwebpScanNumber() {
        return this.mAwebpScanNumber;
    }

    public List<Uri> getBackupUris() {
        return this.mBackupUris;
    }

    public C1884810z2S getBlurHashOptions() {
        return this.mBlurHashOptions;
    }

    public C1791730wcK getBytesRange() {
        return this.mBytesRange;
    }

    public ImageRequest.CacheChoice getCacheChoice() {
        return this.mCacheChoice;
    }

    public C1884950z2g getCalculateColorConfig() {
        return this.mCalculateColorConfig;
    }

    public String getCustomCacheName() {
        return this.mCustomCacheName;
    }

    public Map<String, String> getCustomParam() {
        return this.mCustomParam;
    }

    public ImageDecodeOptions getImageDecodeOptions() {
        return this.mImageDecodeOptions;
    }

    public boolean getLoadThumbnailOnly() {
        return this.mLoadThumbnailOnly;
    }

    public ImageRequest.RequestLevel getLowestPermittedRequestLevel() {
        return this.mLowestPermittedRequestLevel;
    }

    public String getMimeType() {
        return this.mMimeType;
    }

    public Postprocessor getPostprocessor() {
        return this.mPostprocessor;
    }

    public boolean getPrefetchMark() {
        return this.mIsPrefetch;
    }

    public String getPublicKey() {
        return this.mPublicKey;
    }

    public RequestListener getRequestListener() {
        return this.mRequestListener;
    }

    public Priority getRequestPriority() {
        return this.mRequestPriority;
    }

    public ResizeOptions getResizeOptions() {
        return this.mResizeOptions;
    }

    public RotationOptions getRotationOptions() {
        return this.mRotationOptions;
    }

    public int getSampleSize() {
        return this.mSampleSize;
    }

    public Uri getSourceUri() {
        return this.mSourceUri;
    }

    public int getTargetHeight() {
        return this.mTargetHeight;
    }

    public int getTargetWidth() {
        return this.mTargetWidth;
    }

    public String getUrlKey() {
        return this.mUrlKey;
    }

    public Map<String, String> getWaitParseParamFromUrl() {
        return this.mWaitParseParamFromUrl;
    }

    public boolean isFallBackToMainMemory() {
        return this.isFallBackToMainMemory;
    }

    public boolean isLocalThumbnailPreviewsEnabled() {
        return this.mLocalThumbnailPreviewsEnabled;
    }

    public boolean isMultiplexerEnabled() {
        return this.mMultiplexerEnabled;
    }

    public boolean isNeedReplaceUri() {
        return this.mNeedReplaceUri;
    }

    public boolean isOptPrefetch() {
        return this.mIsOptPrefetch;
    }

    public boolean isProgressiveRenderingAnimatedEnabled() {
        return this.mProgressiveRenderingAnimatedEnabled;
    }

    public boolean isProgressiveRenderingEnabled() {
        return this.mProgressiveRenderingEnabled;
    }

    public boolean isProgressiveRenderingHeicEnabled() {
        return this.mProgressiveRenderingHeicEnabled;
    }

    public boolean isResizedImageDiskCacheEnabled() {
        return this.mResizedImageDiskCacheEnabled;
    }

    public boolean isUseSingleHeaderBlurhash() {
        return this.useSingleHeaderBlurhash;
    }

    public boolean com_facebook_imagepipeline_request_ImageRequestBuilder__isDiskCacheEnabled$___twin___() {
        if (this.mDiskCacheEnabled && UriUtil.isNetworkUri(this.mSourceUri)) {
            return true;
        }
        return false;
    }

    public Map<String, String> getHttpHeader() {
        if ((enableGlobalSecurityTag || this.enableSecurityTag) && this.mHttpHeader == null) {
            HashMap map = new HashMap();
            this.mHttpHeader = map;
            map.put("x-security-argus", "StaticResource/img/BDFresco");
        }
        InterfaceC784190Uik interfaceC784190Uik = mHeaderInterceptor;
        if (interfaceC784190Uik != null) {
            this.mHttpHeader = interfaceC784190Uik.interceptHeader(this.mSourceUri, this.mHttpHeader);
        }
        return this.mHttpHeader;
    }

    public void validate() throws NumberFormatException {
        Uri uri = this.mSourceUri;
        if (uri != null) {
            if (UriUtil.isLocalResourceUri(uri)) {
                if (this.mSourceUri.isAbsolute()) {
                    if (!this.mSourceUri.getPath().isEmpty()) {
                        try {
                            Integer.parseInt(this.mSourceUri.getPath().substring(1));
                        } catch (NumberFormatException unused) {
                            throw new BuilderException("Resource URI path must be a resource id.");
                        }
                    } else {
                        throw new BuilderException("Resource URI must not be empty");
                    }
                } else {
                    throw new BuilderException("Resource URI path must be absolute.");
                }
            }
            if (this.mCustomCacheName == null && this.mCacheChoice.equals(ImageRequest.CacheChoice.CUSTOM)) {
                throw new BuilderException("CustomCacheName must be set as you have choice your cacheChoice as 'CUSTOM'");
            }
            if (UriUtil.isLocalAssetUri(this.mSourceUri) && !this.mSourceUri.isAbsolute()) {
                throw new BuilderException("Asset URI path must be absolute.");
            }
            return;
        }
        throw new BuilderException("Source must be set!");
    }

    public ImageRequest build() {
        Object obj;
        validate();
        Map<String, String> waitParseParamFromUrl = getWaitParseParamFromUrl();
        Map<String, String> waitParseParamFromUrl2 = C1889150z9S.getWaitParseParamFromUrl();
        if (waitParseParamFromUrl2 != null) {
            if (this.mCustomParam == null) {
                this.mCustomParam = new HashMap();
            }
            updateCustomParam(this.mSourceUri, this.mCustomParam, waitParseParamFromUrl2);
        }
        if (waitParseParamFromUrl != null) {
            if (this.mCustomParam == null) {
                this.mCustomParam = new HashMap();
            }
            updateCustomParam(this.mSourceUri, this.mCustomParam, waitParseParamFromUrl);
        }
        AbstractC1887730z7A.getStrategy();
        if (AbstractC1887740z7B.getStrategy() != null && getSourceUri() != null) {
            AbstractC1887740z7B strategy = AbstractC1887740z7B.getStrategy();
            String string = getSourceUri().toString();
            strategy.getClass();
            Map<String, Object> imageStrategyResult = TTVideoEngine.getImageStrategyResult(string, null);
            if (imageStrategyResult != null && !imageStrategyResult.isEmpty()) {
                if (imageStrategyResult.containsKey("super_resolution")) {
                    Object obj2 = imageStrategyResult.get("super_resolution");
                    if (obj2 != null) {
                        try {
                            JSONObject jSONObject = new JSONObject(obj2.toString());
                            if (jSONObject.optBoolean("enable")) {
                                this.mPostprocessor = (Postprocessor) getPostProcesorByStrategy(2, "com.bytedance.fresco.sr.SRPostProcessor", jSONObject);
                            }
                        } catch (JSONException e) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                } else if (imageStrategyResult.containsKey("sharpen") && (obj = imageStrategyResult.get("sharpen")) != null) {
                    try {
                        JSONObject jSONObject2 = new JSONObject(obj.toString());
                        if (jSONObject2.optBoolean("enable")) {
                            this.mPostprocessor = (Postprocessor) getPostProcesorByStrategy(4, "com.bytedance.fresco.sharp.SharpPostProcessor", jSONObject2);
                        }
                    } catch (JSONException e2) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    }
                }
            }
        }
        return new ImageRequest(this);
    }

    public static void setEnableGlobalSecurityTag(boolean z) {
        enableGlobalSecurityTag = z;
    }

    public static void setHeaderInterceptor(InterfaceC784190Uik interfaceC784190Uik) {
        mHeaderInterceptor = interfaceC784190Uik;
    }

    public static void setRequestUrlReplace(InterfaceC1887710z78 interfaceC1887710z78) {
        mRequestUrlReplace = interfaceC1887710z78;
    }

    public ImageRequestBuilder enableResizedImageDiskCache(boolean z) {
        this.mResizedImageDiskCacheEnabled = z;
        return this;
    }

    public ImageRequestBuilder setAwebpScanNumber(int i) {
        this.mAwebpScanNumber = i;
        return this;
    }

    public ImageRequestBuilder setBackup(List<Uri> list) {
        this.mBackupUris = list;
        return this;
    }

    public ImageRequestBuilder setBlurHashOptions(C1884810z2S c1884810z2S) {
        this.mBlurHashOptions = c1884810z2S;
        return this;
    }

    public ImageRequestBuilder setBytesRange(C1791730wcK c1791730wcK) {
        this.mBytesRange = c1791730wcK;
        return this;
    }

    public ImageRequestBuilder setCacheChoice(ImageRequest.CacheChoice cacheChoice) {
        this.mCacheChoice = cacheChoice;
        return this;
    }

    public ImageRequestBuilder setCalculateColorConfig(C1884950z2g c1884950z2g) {
        this.mCalculateColorConfig = c1884950z2g;
        return this;
    }

    public ImageRequestBuilder setCustomParam(Map<String, String> map) {
        this.mCustomParam = map;
        return this;
    }

    public ImageRequestBuilder setEnableSecurityTag(boolean z) {
        this.enableSecurityTag = z;
        return this;
    }

    public ImageRequestBuilder setFallBackToMainMemory(boolean z) {
        this.isFallBackToMainMemory = z;
        return this;
    }

    public ImageRequestBuilder setImageDecodeOptions(ImageDecodeOptions imageDecodeOptions) {
        this.mImageDecodeOptions = imageDecodeOptions;
        return this;
    }

    public ImageRequestBuilder setLoadThumbnailOnly(boolean z) {
        this.mLoadThumbnailOnly = z;
        return this;
    }

    public ImageRequestBuilder setLocalThumbnailPreviewsEnabled(boolean z) {
        this.mLocalThumbnailPreviewsEnabled = z;
        return this;
    }

    public ImageRequestBuilder setLowestPermittedRequestLevel(ImageRequest.RequestLevel requestLevel) {
        this.mLowestPermittedRequestLevel = requestLevel;
        return this;
    }

    public ImageRequestBuilder setMimeType(String str) {
        this.mMimeType = str;
        return this;
    }

    public ImageRequestBuilder setMultiplexerEnabled(boolean z) {
        this.mMultiplexerEnabled = z;
        return this;
    }

    public ImageRequestBuilder setNeedReplaceUri(boolean z) {
        this.mNeedReplaceUri = z;
        return this;
    }

    public ImageRequestBuilder setOpenHeaderBlurhash(boolean z) {
        this.useSingleHeaderBlurhash = z;
        return this;
    }

    public ImageRequestBuilder setOptPrefetch(boolean z) {
        this.mIsOptPrefetch = z;
        return this;
    }

    public ImageRequestBuilder setPostprocessor(Postprocessor postprocessor) {
        this.mPostprocessor = postprocessor;
        return this;
    }

    public ImageRequestBuilder setPrefetchMark(boolean z) {
        this.mIsPrefetch = z;
        return this;
    }

    public ImageRequestBuilder setProgressiveRenderingAnimatedEnabled(boolean z) {
        this.mProgressiveRenderingAnimatedEnabled = z;
        return this;
    }

    public ImageRequestBuilder setProgressiveRenderingEnabled(boolean z) {
        this.mProgressiveRenderingEnabled = z;
        return this;
    }

    public ImageRequestBuilder setProgressiveRenderingHeicEnabled(boolean z) {
        this.mProgressiveRenderingHeicEnabled = z;
        return this;
    }

    public ImageRequestBuilder setPublicKey(String str) {
        this.mPublicKey = str;
        return this;
    }

    public ImageRequestBuilder setRequestListener(RequestListener requestListener) {
        this.mRequestListener = requestListener;
        return this;
    }

    public ImageRequestBuilder setRequestPriority(Priority priority) {
        this.mRequestPriority = priority;
        return this;
    }

    public ImageRequestBuilder setResizeOptions(ResizeOptions resizeOptions) {
        this.mResizeOptions = resizeOptions;
        return this;
    }

    public ImageRequestBuilder setRotationOptions(RotationOptions rotationOptions) {
        this.mRotationOptions = rotationOptions;
        return this;
    }

    public ImageRequestBuilder setSampleSize(int i) {
        this.mSampleSize = i;
        return this;
    }

    public ImageRequestBuilder setTargetHeight(int i) {
        this.mTargetHeight = i;
        return this;
    }

    public ImageRequestBuilder setTargetWidth(int i) {
        this.mTargetWidth = i;
        return this;
    }

    public ImageRequestBuilder setUrlKey(String str) {
        this.mUrlKey = str;
        return this;
    }

    public ImageRequestBuilder setWaitParseParamFromUrl(Map<String, String> map) {
        this.mWaitParseParamFromUrl = map;
        return this;
    }

    public ImageRequestBuilder setCustomCacheName(String str) {
        Preconditions.checkNotNull(str);
        this.mCustomCacheName = str;
        return this;
    }

    public static ImageRequestBuilder newBuilderWithResourceId(int i) {
        return newBuilderWithSource(UriUtil.getUriForResourceId(i));
    }

    public static ImageRequestBuilder newBuilderWithSource(Uri uri) {
        ImageRequestBuilder imageRequestBuilder = new ImageRequestBuilder();
        imageRequestBuilder.setSource(uri);
        return imageRequestBuilder;
    }

    public ImageRequestBuilder setSource(Uri uri) {
        Preconditions.checkNotNull(uri);
        InterfaceC1887710z78 interfaceC1887710z78 = mRequestUrlReplace;
        if (interfaceC1887710z78 != null) {
            uri = interfaceC1887710z78.replaceRequestUrl(uri);
        }
        this.mSourceUri = uri;
        return this;
    }

    /* loaded from: classes9.dex */
    public static class BuilderException extends RuntimeException {
        /* JADX WARN: Illegal instructions before constructor call */
        public BuilderException(String str) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Invalid request builder: ");
            sb.append(str);
            super(StringBuilderCache.release(sb));
        }
    }

    public ImageRequestBuilder setAutoRotateEnabled(boolean z) {
        if (z) {
            setRotationOptions(RotationOptions.autoRotate());
            return this;
        }
        setRotationOptions(RotationOptions.disableRotation());
        return this;
    }

    public static boolean com_facebook_imagepipeline_request_ImageRequestBuilder_com_ss_android_ugc_aweme_lancet_FrescoLancet_isImageRequestDiskCacheEnabled(ImageRequestBuilder imageRequestBuilder) {
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return imageRequestBuilder.com_facebook_imagepipeline_request_ImageRequestBuilder__isDiskCacheEnabled$___twin___();
        }
        if (imageRequestBuilder.getCustomCacheName() != null) {
            return imageRequestBuilder.com_facebook_imagepipeline_request_ImageRequestBuilder__isDiskCacheEnabled$___twin___();
        }
        if (C1885260z3B.LIZ) {
            String[] strArr = ImageCacheActivityWhiteList.LIZ;
            if (ImageCacheActivityWhiteList.LIZ(FrescoLancet.sTopActivityName)) {
                return false;
            }
        }
        return imageRequestBuilder.com_facebook_imagepipeline_request_ImageRequestBuilder__isDiskCacheEnabled$___twin___();
    }

    public static boolean com_facebook_imagepipeline_request_ImageRequestBuilder_com_ss_android_ugc_aweme_lancet_FrescoLancet_isMemoryCacheEnabled(ImageRequestBuilder imageRequestBuilder) {
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return imageRequestBuilder.com_facebook_imagepipeline_request_ImageRequestBuilder__isMemoryCacheEnabled$___twin___();
        }
        if (imageRequestBuilder.getCustomCacheName() != null) {
            return imageRequestBuilder.com_facebook_imagepipeline_request_ImageRequestBuilder__isMemoryCacheEnabled$___twin___();
        }
        if (C1885260z3B.LIZIZ) {
            String[] strArr = ImageCacheActivityWhiteList.LIZ;
            if (ImageCacheActivityWhiteList.LIZ(FrescoLancet.sTopActivityName)) {
                return false;
            }
        }
        return imageRequestBuilder.com_facebook_imagepipeline_request_ImageRequestBuilder__isMemoryCacheEnabled$___twin___();
    }

    private int getScaleType(float f) {
        if (f <= 0.0f) {
            return -1;
        }
        if (Math.abs(f - 1.1f) <= 1.0E-6f) {
            return 4;
        }
        if (Math.abs(f - 1.2f) <= 1.0E-6f) {
            return 8;
        }
        if (Math.abs(f - 1.3f) <= 1.0E-6f) {
            return 16;
        }
        if (Math.abs(f - 1.4f) <= 1.0E-6f) {
            return 32;
        }
        if (Math.abs(f - 1.5f) <= 1.0E-6f) {
            return 1;
        }
        if (Math.abs(f - 2.0f) > 1.0E-6f) {
            return -1;
        }
        return 2;
    }

    public ImageRequestBuilder setHttpHeader(Map<String, String> map) {
        Map<String, String> map2 = this.mHttpHeader;
        if (map2 == null) {
            this.mHttpHeader = new HashMap();
        } else {
            map2.clear();
        }
        boolean z = false;
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if ((enableGlobalSecurityTag || this.enableSecurityTag) && !TextUtils.isEmpty(entry.getKey()) && entry.getKey().contains("x-security-argus")) {
                if (entry.getValue() != null && !entry.getValue().contains("StaticResource/")) {
                    Map<String, String> map3 = this.mHttpHeader;
                    String key = entry.getKey();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(entry.getValue());
                    sb.append(" StaticResource/img/BDFresco");
                    map3.put(key, StringBuilderCache.release(sb));
                } else {
                    this.mHttpHeader.put(entry.getKey(), entry.getValue());
                }
                z = true;
            } else {
                this.mHttpHeader.put(entry.getKey(), entry.getValue());
            }
        }
        if ((enableGlobalSecurityTag || this.enableSecurityTag) && !z) {
            this.mHttpHeader.put("x-security-argus", "StaticResource/img/BDFresco");
        }
        return this;
    }

    public static ImageRequestBuilder fromRequest(ImageRequest imageRequest) {
        if (!ImagePipelineConfig.useSingleImageRequest) {
            ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = newBuilderWithSource(imageRequest.getSourceUri());
            imageRequestBuilderNewBuilderWithSource.setImageDecodeOptions(imageRequest.getImageDecodeOptions());
            imageRequestBuilderNewBuilderWithSource.setBytesRange(imageRequest.getBytesRange());
            imageRequestBuilderNewBuilderWithSource.setCacheChoice(imageRequest.getCacheChoice());
            imageRequestBuilderNewBuilderWithSource.setLocalThumbnailPreviewsEnabled(imageRequest.getLocalThumbnailPreviewsEnabled());
            imageRequestBuilderNewBuilderWithSource.setLoadThumbnailOnly(imageRequest.getLoadThumbnailOnlyForAndroidSdkAboveQ());
            imageRequestBuilderNewBuilderWithSource.setLowestPermittedRequestLevel(imageRequest.getLowestPermittedRequestLevel());
            imageRequestBuilderNewBuilderWithSource.setPostprocessor(imageRequest.getPostprocessor());
            imageRequestBuilderNewBuilderWithSource.setProgressiveRenderingEnabled(imageRequest.getProgressiveRenderingEnabled());
            imageRequestBuilderNewBuilderWithSource.setRequestPriority(imageRequest.getPriority());
            imageRequestBuilderNewBuilderWithSource.setResizeOptions(imageRequest.getResizeOptions());
            imageRequestBuilderNewBuilderWithSource.setRequestListener(imageRequest.getRequestListener());
            imageRequestBuilderNewBuilderWithSource.setRotationOptions(imageRequest.getRotationOptions());
            if (imageRequest.getCustomCacheName() != null) {
                imageRequestBuilderNewBuilderWithSource.setCustomCacheName(imageRequest.getCustomCacheName());
            }
            return imageRequestBuilderNewBuilderWithSource;
        }
        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource2 = newBuilderWithSource(imageRequest.getSourceUri());
        imageRequestBuilderNewBuilderWithSource2.setImageDecodeOptions(imageRequest.getImageDecodeOptions());
        imageRequestBuilderNewBuilderWithSource2.setBytesRange(imageRequest.getBytesRange());
        imageRequestBuilderNewBuilderWithSource2.setCacheChoice(imageRequest.getCacheChoice());
        imageRequestBuilderNewBuilderWithSource2.setLocalThumbnailPreviewsEnabled(imageRequest.getLocalThumbnailPreviewsEnabled());
        imageRequestBuilderNewBuilderWithSource2.setLoadThumbnailOnly(imageRequest.getLoadThumbnailOnlyForAndroidSdkAboveQ());
        imageRequestBuilderNewBuilderWithSource2.setLowestPermittedRequestLevel(imageRequest.getLowestPermittedRequestLevel());
        imageRequestBuilderNewBuilderWithSource2.setPostprocessor(imageRequest.getPostprocessor());
        imageRequestBuilderNewBuilderWithSource2.setProgressiveRenderingEnabled(imageRequest.getProgressiveRenderingEnabled());
        imageRequestBuilderNewBuilderWithSource2.setRequestPriority(imageRequest.getPriority());
        imageRequestBuilderNewBuilderWithSource2.setResizeOptions(imageRequest.getResizeOptions());
        imageRequestBuilderNewBuilderWithSource2.setRequestListener(imageRequest.getRequestListener());
        imageRequestBuilderNewBuilderWithSource2.setRotationOptions(imageRequest.getRotationOptions());
        imageRequestBuilderNewBuilderWithSource2.setAwebpScanNumber(imageRequest.getAwebpScanNumber());
        imageRequestBuilderNewBuilderWithSource2.setProgressiveRenderingAnimatedEnabled(imageRequest.getProgressiveRenderingAnimatedEnabled());
        imageRequestBuilderNewBuilderWithSource2.setProgressiveRenderingHeicEnabled(imageRequest.getProgressiveRenderingHeicEnabled());
        imageRequestBuilderNewBuilderWithSource2.setMultiplexerEnabled(imageRequest.isMultiplexerEnabled());
        imageRequestBuilderNewBuilderWithSource2.setSampleSize(imageRequest.getSampleSize());
        imageRequestBuilderNewBuilderWithSource2.setOptPrefetch(imageRequest.isOptPrefetch());
        imageRequestBuilderNewBuilderWithSource2.setOpenHeaderBlurhash(imageRequest.isUseSingleHeaderBlurhash());
        imageRequestBuilderNewBuilderWithSource2.setPrefetchMark(imageRequest.isPrefetch());
        imageRequestBuilderNewBuilderWithSource2.setTargetWidth(imageRequest.getTargetWidth());
        imageRequestBuilderNewBuilderWithSource2.setTargetHeight(imageRequest.getTargetHeight());
        if (imageRequest.getCustomCacheName() != null) {
            imageRequestBuilderNewBuilderWithSource2.setCustomCacheName(imageRequest.getCustomCacheName());
        }
        if (imageRequest.getHttpHeader() != null) {
            imageRequestBuilderNewBuilderWithSource2.setHttpHeader(imageRequest.getHttpHeader());
        }
        return imageRequestBuilderNewBuilderWithSource2;
    }

    private void updateCustomParam(Uri uri, Map<String, String> map, Map<String, String> map2) {
        if (uri == null) {
            return;
        }
        try {
            for (String str : map2.keySet()) {
                String str2 = map2.get(str);
                String queryParameter = uri.getQueryParameter(str);
                if (!TextUtils.isEmpty(queryParameter)) {
                    map.put(str2, queryParameter);
                }
            }
        } catch (Exception unused) {
            FLog.e("ImageRequestBuilder", "updateCustomParam failed");
        }
    }

    public Object getPostProcesorByStrategy(int i, String str, JSONObject jSONObject) throws NoSuchMethodException, SecurityException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str);
            if (i != 2) {
                if (i != 4) {
                    return null;
                }
                int iOptInt = jSONObject.optInt("template");
                if (iOptInt == 10) {
                    Class<?> cls = Float.TYPE;
                    Constructor declaredConstructor = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredConstructor(Integer.TYPE, cls, cls, cls, Boolean.TYPE, cls, cls);
                    declaredConstructor.setAccessible(true);
                    return declaredConstructor.newInstance(Integer.valueOf(jSONObject.optInt("algorithm_type")), Float.valueOf((float) jSONObject.optDouble("wt")), Float.valueOf((float) jSONObject.optDouble("thr")), Float.valueOf((float) jSONObject.optDouble("ovrt")), Boolean.valueOf(jSONObject.optBoolean("enable_adaptive")), Float.valueOf((float) jSONObject.optDouble("g0")), Float.valueOf((float) jSONObject.optDouble("lc_wt_thr")));
                }
                Constructor declaredConstructor2 = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredConstructor(Integer.TYPE);
                declaredConstructor2.setAccessible(true);
                return declaredConstructor2.newInstance(Integer.valueOf(iOptInt));
            }
            Class<?> cls2 = Integer.TYPE;
            Constructor declaredConstructor3 = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredConstructor(cls2, cls2, cls2, cls2, Boolean.TYPE);
            declaredConstructor3.setAccessible(true);
            try {
                return declaredConstructor3.newInstance(Integer.valueOf(jSONObject.optInt("algorithm_type")), Integer.valueOf(getScaleType((float) jSONObject.optDouble("scale_type"))), Integer.valueOf(jSONObject.optInt("max_width")), Integer.valueOf(jSONObject.optInt("max_height")), Boolean.valueOf(JSONObjectProtectorUtils.getBoolean(jSONObject, "enable_all_sr")));
            } catch (Exception e) {
                e = e;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        } catch (Exception e2) {
            e = e2;
        }
    }
}
