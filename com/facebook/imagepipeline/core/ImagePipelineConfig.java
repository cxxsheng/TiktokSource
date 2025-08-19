package com.facebook.imagepipeline.core;

import X.C1887690z76;
import X.C1888740z8n;
import X.C1889150z9S;
import X.C1889360z9n;
import X.C1889440z9v;
import X.C1889540zA5;
import X.C1889620zAD;
import X.C1890000zAp;
import X.C1890080zAx;
import X.C1890410zBU;
import X.C1890810zC8;
import X.C1890820zC9;
import X.C1891250zCq;
import X.C2399681Iq3;
import X.C485220Ith;
import X.InterfaceC1886110z4Y;
import X.InterfaceC1887790z7G;
import X.InterfaceC1888400z8F;
import X.InterfaceC1888910z94;
import X.InterfaceC1888980z9B;
import X.InterfaceC1889020z9F;
import X.InterfaceC1889060z9J;
import X.InterfaceC1889190z9W;
import X.InterfaceC1890420zBV;
import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Bitmap;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.cache.disk.DiskCacheConfig;
import com.facebook.common.internal.Preconditions;
import com.facebook.common.internal.Supplier;
import com.facebook.common.logging.FLog;
import com.facebook.common.memory.NoOpMemoryTrimmableRegistry;
import com.facebook.imageformat.ImageFormat;
import com.facebook.imagepipeline.bitmaps.PlatformBitmapFactory;
import com.facebook.imagepipeline.cache.CacheKeyFactory;
import com.facebook.imagepipeline.cache.DefaultCacheKeyFactory;
import com.facebook.imagepipeline.cache.MemoryCacheParams;
import com.facebook.imagepipeline.core.ImagePipelineExperiments;
import com.facebook.imagepipeline.decoder.ImageDecoderConfig;
import com.facebook.imagepipeline.listener.RequestListener;
import com.facebook.imagepipeline.memory.PoolConfig;
import com.facebook.imagepipeline.producers.FetchState;
import com.facebook.imagepipeline.producers.NetworkFetcher;
import com.ss.android.ugc.aweme.image.experiment.ABImageConfigExperimentsOpt;
import com.ss.android.ugc.aweme.lancet.image.ImageConfigExperimentsLancet;
import com.ss.android.ugc.aweme.lancet.miuiwidget.MiuiOptLancet;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* loaded from: classes32.dex */
public class ImagePipelineConfig {
    public ImagePipelineConfigLazySet mImagePipelineConfigLazySet;
    public static C1887690z76 sDefaultImageRequestConfig = new C1887690z76();
    public static boolean mWasImmediate = true;
    public static boolean useSingleImageRequest = false;
    public static ImagePipelineConfig mImagePipelineConfig = null;

    public ImagePipelineExperiments getExperiments() {
        return com_facebook_imagepipeline_core_ImagePipelineConfig_com_ss_android_ugc_aweme_lancet_image_ImageConfigExperimentsLancet_getExperiments(this);
    }

    public static class Builder {
        public static int mHeicDecodeThreads = 1;
        public static boolean mHeicUseWpp = false;
        public static int mHeifDecodeThreads = 1;
        public static boolean mHeifUseWpp = false;
        public static boolean mOptMultiOriginListener = false;
        public static boolean mSRAutoScaleLowerFirst = false;
        public static boolean mUseNewOptHeifBitmap = false;
        public static boolean mUseOptHeifBitmap = false;
        public static int mVvicDecodeThreads = 1;
        public static boolean mVvicUseWpp;
        public Supplier<MemoryCacheParams> mAnimBitmapMemoryCacheParamsSupplier;
        public boolean mAnimatedHeifIndividualCacheEnabled;
        public boolean mAnimatedHeifIndividualCacheForImageRequestEnabled;
        public Supplier<MemoryCacheParams> mBigImgBitmapMemoryCacheParamsSupplier;
        public long mBigImgSizeLimit;
        public Bitmap.Config mBitmapConfig;
        public Supplier<MemoryCacheParams> mBitmapMemoryCacheParamsSupplier;
        public InterfaceC1890420zBV mBitmapMemoryCacheTrimStrategy;
        public CacheKeyFactory mCacheKeyFactory;
        public final Context mContext;
        public HashMap<String, DiskCacheConfig> mCustomImageDiskCacheConfigMap;
        public boolean mDiskCacheEnabled;
        public boolean mDownsampleEnabled;
        public boolean mEnableBigImgCache;
        public boolean mEnableNewLocalVideoThumbnailOpt;
        public Supplier<MemoryCacheParams> mEncodedMemoryCacheParamsSupplier;
        public ExecutorSupplier mExecutorSupplier;
        public final ImagePipelineExperiments.Builder mExperimentsBuilder;
        public InterfaceC1888980z9B mFileCacheFactory;
        public int mHttpConnectionTimeout;
        public InterfaceC1889190z9W mImageCacheStatsTracker;
        public InterfaceC1886110z4Y mImageDecoder;
        public ImageDecoderConfig mImageDecoderConfig;
        public InterfaceC1888400z8F mImageTranscoderFactory;
        public Integer mImageTranscoderType;
        public Supplier<Boolean> mIsPrefetchEnabledSupplier;
        public boolean mIsSplitMemCache;
        public boolean mIsSplitPrefetchCache;
        public DiskCacheConfig mMainDiskCacheConfig;
        public Integer mMemoryChunkType;
        public InterfaceC1889020z9F mMemoryTrimmableRegistry;
        public NetworkFetcher mNetworkFetcher;
        public boolean mOptPrefetchCacheKey;
        public PlatformBitmapFactory mPlatformBitmapFactory;
        public C1889540zA5 mPoolFactory;
        public Supplier<MemoryCacheParams> mPrefetchImgBitmapMemoryCacheParamsSupplier;
        public InterfaceC1887790z7G mProgressiveJpegConfig;
        public Set<RequestListener> mRequestListeners;
        public boolean mResizeAndRotateEnabledForNetwork;
        public boolean mRetainPreviousImage;
        public boolean mSaveAfterSrPostBitmap;
        public boolean mSavePreSrPostBitmap;
        public boolean mShowHeifDebugLog;
        public DiskCacheConfig mSmallImageDiskCacheConfig;
        public Map<String, String> mWaitParseParamFromUrl;
        public boolean mWasImmediate;

        public ImagePipelineExperiments.Builder experiment() {
            return this.mExperimentsBuilder;
        }

        public long getBigImgSizeLimit() {
            return this.mBigImgSizeLimit;
        }

        public int getHeicDecodeThreads() {
            return mHeicDecodeThreads;
        }

        public int getHeifDecodeThreads() {
            return mHeifDecodeThreads;
        }

        public Integer getImageTranscoderType() {
            return this.mImageTranscoderType;
        }

        public Integer getMemoryChunkType() {
            return this.mMemoryChunkType;
        }

        public int getVvicDecodeThreads() {
            return mVvicDecodeThreads;
        }

        public Map<String, String> getWaitParseParamFromUrl() {
            return this.mWaitParseParamFromUrl;
        }

        public boolean isDiskCacheEnabled() {
            return this.mDiskCacheEnabled;
        }

        public boolean isDownsampleEnabled() {
            return this.mDownsampleEnabled;
        }

        public boolean isEnableAnimatedHeifIndividualCache() {
            return this.mAnimatedHeifIndividualCacheEnabled;
        }

        public boolean isEnableAnimatedHeifIndividualCacheForImageRequest() {
            return this.mAnimatedHeifIndividualCacheForImageRequestEnabled;
        }

        public boolean isEnableBigImgCache() {
            return this.mEnableBigImgCache;
        }

        public boolean isHeicUseWpp() {
            return mHeicUseWpp;
        }

        public boolean isHeifUseWpp() {
            return mHeifUseWpp;
        }

        public boolean isNewLocalVideoThumbnailOptEnabled() {
            return this.mEnableNewLocalVideoThumbnailOpt;
        }

        public boolean isOptMultiOriginListener() {
            return mOptMultiOriginListener;
        }

        public boolean isOptPrefetchCacheKey() {
            return this.mOptPrefetchCacheKey;
        }

        public boolean isRetainPreviousImage() {
            return this.mRetainPreviousImage;
        }

        public boolean isSRAutoScaleLowerFirst() {
            return mSRAutoScaleLowerFirst;
        }

        public boolean isSaveAfterPostBitmap() {
            return this.mSaveAfterSrPostBitmap;
        }

        public boolean isSavePrePostBitmap() {
            return this.mSavePreSrPostBitmap;
        }

        public boolean isShowHeifDebugLog() {
            return this.mShowHeifDebugLog;
        }

        public boolean isSplitMemCache() {
            return this.mIsSplitMemCache;
        }

        public boolean isSplitPrefetchCache() {
            return this.mIsSplitPrefetchCache;
        }

        public boolean isUseNewOptHeifBitmap() {
            return mUseNewOptHeifBitmap;
        }

        public boolean isUseOptHeifBitmap() {
            return mUseOptHeifBitmap;
        }

        public boolean isVvicUseWpp() {
            return mVvicUseWpp;
        }

        public ImagePipelineConfig build() {
            return new ImagePipelineConfig(this);
        }

        public Builder setBigImgSizeLimit(long j) {
            this.mBigImgSizeLimit = j;
            return this;
        }

        public Builder setBitmapMemoryCacheTrimStrategy(InterfaceC1890420zBV interfaceC1890420zBV) {
            this.mBitmapMemoryCacheTrimStrategy = interfaceC1890420zBV;
            return this;
        }

        public Builder setBitmapsConfig(Bitmap.Config config) {
            this.mBitmapConfig = config;
            return this;
        }

        public Builder setCacheKeyFactory(CacheKeyFactory cacheKeyFactory) {
            this.mCacheKeyFactory = cacheKeyFactory;
            return this;
        }

        public Builder setCustomImageDiskCacheConfigMap(HashMap<String, DiskCacheConfig> map) {
            this.mCustomImageDiskCacheConfigMap = map;
            return this;
        }

        public Builder setDiskCacheEnabled(boolean z) {
            this.mDiskCacheEnabled = z;
            return this;
        }

        public Builder setDownsampleEnabled(boolean z) {
            this.mDownsampleEnabled = z;
            return this;
        }

        public Builder setEnableAnimatedHeifIndividualCache(boolean z) {
            this.mAnimatedHeifIndividualCacheEnabled = z;
            return this;
        }

        public Builder setEnableAnimatedHeifIndividualCacheForImageRequest(boolean z) {
            this.mAnimatedHeifIndividualCacheForImageRequestEnabled = z;
            return this;
        }

        public Builder setEnableBigImgCache(boolean z) {
            this.mEnableBigImgCache = z;
            return this;
        }

        public Builder setEnableSaveAfterSrPostBitmap(boolean z) {
            this.mSaveAfterSrPostBitmap = z;
            return this;
        }

        public Builder setEnableSavePreSrPostBitmap(boolean z) {
            this.mSavePreSrPostBitmap = z;
            return this;
        }

        public Builder setExecutorSupplier(ExecutorSupplier executorSupplier) {
            this.mExecutorSupplier = executorSupplier;
            return this;
        }

        public Builder setFileCacheFactory(InterfaceC1888980z9B interfaceC1888980z9B) {
            this.mFileCacheFactory = interfaceC1888980z9B;
            return this;
        }

        public Builder setHeicDecodeThreads(int i) {
            mHeicDecodeThreads = i;
            return this;
        }

        public Builder setHeicUseWpp(boolean z) {
            mHeicUseWpp = z;
            return this;
        }

        public Builder setHeifDecodeThreads(int i) {
            mHeifDecodeThreads = i;
            return this;
        }

        public Builder setHeifUseWpp(boolean z) {
            mHeifUseWpp = z;
            return this;
        }

        public Builder setHttpConnectionTimeout(int i) {
            this.mHttpConnectionTimeout = i;
            return this;
        }

        public Builder setImageCacheStatsTracker(InterfaceC1889190z9W interfaceC1889190z9W) {
            this.mImageCacheStatsTracker = interfaceC1889190z9W;
            return this;
        }

        public Builder setImageDecoder(InterfaceC1886110z4Y interfaceC1886110z4Y) {
            this.mImageDecoder = interfaceC1886110z4Y;
            return this;
        }

        public Builder setImageTranscoderFactory(InterfaceC1888400z8F interfaceC1888400z8F) {
            this.mImageTranscoderFactory = interfaceC1888400z8F;
            return this;
        }

        public Builder setIsPrefetchEnabledSupplier(Supplier<Boolean> supplier) {
            this.mIsPrefetchEnabledSupplier = supplier;
            return this;
        }

        public Builder setMainDiskCacheConfig(DiskCacheConfig diskCacheConfig) {
            this.mMainDiskCacheConfig = diskCacheConfig;
            return this;
        }

        public Builder setMemoryTrimmableRegistry(InterfaceC1889020z9F interfaceC1889020z9F) {
            this.mMemoryTrimmableRegistry = interfaceC1889020z9F;
            return this;
        }

        public Builder setNetworkFetcher(NetworkFetcher networkFetcher) {
            this.mNetworkFetcher = networkFetcher;
            return this;
        }

        public Builder setNewLocalVideoThumbnailOptEnabled(boolean z) {
            this.mEnableNewLocalVideoThumbnailOpt = z;
            return this;
        }

        public Builder setOptMultiOriginListener(boolean z) {
            mOptMultiOriginListener = z;
            return this;
        }

        public Builder setOptPrefetchCacheKey(boolean z) {
            this.mOptPrefetchCacheKey = z;
            return this;
        }

        public Builder setPlatformBitmapFactory(PlatformBitmapFactory platformBitmapFactory) {
            this.mPlatformBitmapFactory = platformBitmapFactory;
            return this;
        }

        public Builder setPoolFactory(C1889540zA5 c1889540zA5) {
            this.mPoolFactory = c1889540zA5;
            return this;
        }

        public Builder setProgressiveJpegConfig(InterfaceC1887790z7G interfaceC1887790z7G) {
            this.mProgressiveJpegConfig = interfaceC1887790z7G;
            return this;
        }

        public Builder setRequestListeners(Set<RequestListener> set) {
            this.mRequestListeners = set;
            return this;
        }

        public Builder setResizeAndRotateEnabledForNetwork(boolean z) {
            this.mResizeAndRotateEnabledForNetwork = z;
            return this;
        }

        public Builder setRetainPreviousImage(boolean z) {
            this.mRetainPreviousImage = z;
            return this;
        }

        public Builder setSRAutoScaleLowerFirst(boolean z) {
            mSRAutoScaleLowerFirst = z;
            return this;
        }

        public Builder setShowHeifDebugLog(boolean z) {
            this.mShowHeifDebugLog = z;
            return this;
        }

        public Builder setSmallImageDiskCacheConfig(DiskCacheConfig diskCacheConfig) {
            this.mSmallImageDiskCacheConfig = diskCacheConfig;
            return this;
        }

        public Builder setSplitMemCache(boolean z) {
            this.mIsSplitMemCache = z;
            return this;
        }

        public Builder setSplitPrefetchCache(boolean z) {
            this.mIsSplitPrefetchCache = z;
            return this;
        }

        public Builder setUseNewOptHeifBitmap(boolean z) {
            mUseNewOptHeifBitmap = z;
            return this;
        }

        public Builder setUseOptHeifBitmap(boolean z) {
            mUseOptHeifBitmap = z;
            return this;
        }

        public Builder setVvicDecodeThreads(int i) {
            mVvicDecodeThreads = i;
            return this;
        }

        public Builder setVvicUseWpp(boolean z) {
            mVvicUseWpp = z;
            return this;
        }

        public Builder setWaitParseParamFromUrl(Map<String, String> map) {
            this.mWaitParseParamFromUrl = map;
            return this;
        }

        public Builder setWasImmediate(boolean z) {
            this.mWasImmediate = z;
            return this;
        }

        public Builder setAnimBitmapMemoryCacheParamsSupplier(Supplier<MemoryCacheParams> supplier) {
            Preconditions.checkNotNull(supplier);
            this.mAnimBitmapMemoryCacheParamsSupplier = supplier;
            return this;
        }

        public Builder setBigImgBitmapMemoryCacheParamsSupplier(Supplier<MemoryCacheParams> supplier) {
            Preconditions.checkNotNull(supplier);
            this.mBigImgBitmapMemoryCacheParamsSupplier = supplier;
            return this;
        }

        public Builder setBitmapMemoryCacheParamsSupplier(Supplier<MemoryCacheParams> supplier) {
            Preconditions.checkNotNull(supplier);
            this.mBitmapMemoryCacheParamsSupplier = supplier;
            return this;
        }

        public Builder setEncodedMemoryCacheParamsSupplier(Supplier<MemoryCacheParams> supplier) {
            Preconditions.checkNotNull(supplier);
            this.mEncodedMemoryCacheParamsSupplier = supplier;
            return this;
        }

        public Builder setImageTranscoderType(int i) {
            this.mImageTranscoderType = Integer.valueOf(i);
            return this;
        }

        public Builder setMemoryChunkType(int i) {
            this.mMemoryChunkType = Integer.valueOf(i);
            return this;
        }

        public Builder setPrefetchImgBitmapMemoryCacheParamsSupplier(Supplier<MemoryCacheParams> supplier) {
            Preconditions.checkNotNull(supplier);
            this.mPrefetchImgBitmapMemoryCacheParamsSupplier = supplier;
            return this;
        }

        public Builder(Context context) {
            this.mResizeAndRotateEnabledForNetwork = true;
            this.mHttpConnectionTimeout = -1;
            this.mExperimentsBuilder = new ImagePipelineExperiments.Builder(this);
            this.mDiskCacheEnabled = true;
            this.mAnimatedHeifIndividualCacheEnabled = false;
            this.mAnimatedHeifIndividualCacheForImageRequestEnabled = false;
            this.mWasImmediate = true;
            this.mIsSplitMemCache = false;
            this.mShowHeifDebugLog = false;
            this.mEnableBigImgCache = false;
            this.mBigImgSizeLimit = 2097152L;
            this.mRetainPreviousImage = false;
            this.mSavePreSrPostBitmap = true;
            this.mSaveAfterSrPostBitmap = false;
            this.mEnableNewLocalVideoThumbnailOpt = false;
            this.mIsSplitPrefetchCache = false;
            this.mOptPrefetchCacheKey = false;
            Preconditions.checkNotNull(context);
            this.mContext = context;
        }

        public Builder setImageDecoderConfig(ImageDecoderConfig imageDecoderConfig) {
            this.mImageDecoderConfig = imageDecoderConfig;
            Iterator<ImageFormat> it = imageDecoderConfig.getCustomImageDecoders().keySet().iterator();
            while (it.hasNext()) {
                C485220Ith.LIZ.add(it.next().getFileExtension());
            }
            return this;
        }
    }

    public static C1887690z76 getDefaultImageRequestConfig() {
        return sDefaultImageRequestConfig;
    }

    public static boolean isWasImmediate() {
        return mWasImmediate;
    }

    public static void resetDefaultRequestConfig() {
        sDefaultImageRequestConfig = new C1887690z76();
    }

    public ImagePipelineExperiments com_facebook_imagepipeline_core_ImagePipelineConfig__getExperiments$___twin___() {
        return this.mImagePipelineConfigLazySet.getMImagePipelineExperiments();
    }

    public Supplier<MemoryCacheParams> getAnimBitmapMemoryCacheParamsSupplier() {
        return this.mImagePipelineConfigLazySet.getMAnimBitmapMemoryCacheParamsSupplier();
    }

    public Supplier<MemoryCacheParams> getBigImgBitmapMemoryCacheParamsSupplier() {
        return this.mImagePipelineConfigLazySet.getMBigImgBitmapMemoryCacheParamsSupplier();
    }

    public Bitmap.Config getBitmapConfig() {
        return this.mImagePipelineConfigLazySet.getMBitmapConfig();
    }

    public Supplier<MemoryCacheParams> getBitmapMemoryCacheParamsSupplier() {
        return this.mImagePipelineConfigLazySet.getMBitmapMemoryCacheParamsSupplier();
    }

    public InterfaceC1890420zBV getBitmapMemoryCacheTrimStrategy() {
        return this.mImagePipelineConfigLazySet.getMBitmapMemoryCacheTrimStrategy();
    }

    public CacheKeyFactory getCacheKeyFactory() {
        return this.mImagePipelineConfigLazySet.getMCacheKeyFactory();
    }

    public Context getContext() {
        return this.mImagePipelineConfigLazySet.getMContext();
    }

    public HashMap<String, DiskCacheConfig> getCustomImageDiskCacheConfigMap() {
        return this.mImagePipelineConfigLazySet.getMCustomImageDiskCacheConfigMap();
    }

    public Supplier<MemoryCacheParams> getEncodedMemoryCacheParamsSupplier() {
        return this.mImagePipelineConfigLazySet.getMEncodedMemoryCacheParamsSupplier();
    }

    public ExecutorSupplier getExecutorSupplier() {
        return this.mImagePipelineConfigLazySet.getMExecutorSupplier();
    }

    public InterfaceC1888980z9B getFileCacheFactory() {
        return this.mImagePipelineConfigLazySet.getMFileCacheFactory();
    }

    public InterfaceC1889190z9W getImageCacheStatsTracker() {
        return this.mImagePipelineConfigLazySet.getMImageCacheStatsTracker();
    }

    public InterfaceC1886110z4Y getImageDecoder() {
        return this.mImagePipelineConfigLazySet.getMImageDecoder();
    }

    public ImageDecoderConfig getImageDecoderConfig() {
        return this.mImagePipelineConfigLazySet.getMImageDecoderConfig();
    }

    public InterfaceC1888400z8F getImageTranscoderFactory() {
        return this.mImagePipelineConfigLazySet.getMImageTranscoderFactory();
    }

    public Integer getImageTranscoderType() {
        return this.mImagePipelineConfigLazySet.getMImageTranscoderType();
    }

    public Supplier<Boolean> getIsPrefetchEnabledSupplier() {
        return this.mImagePipelineConfigLazySet.getMIsPrefetchEnabledSupplier();
    }

    public DiskCacheConfig getMainDiskCacheConfig() {
        return this.mImagePipelineConfigLazySet.getMMainDiskCacheConfig();
    }

    public InterfaceC1889020z9F getMemoryTrimmableRegistry() {
        return this.mImagePipelineConfigLazySet.getMMemoryTrimmableRegistry();
    }

    public NetworkFetcher getNetworkFetcher() {
        return this.mImagePipelineConfigLazySet.getMNetworkFetcher();
    }

    public PlatformBitmapFactory getPlatformBitmapFactory() {
        return this.mImagePipelineConfigLazySet.getMPlatformBitmapFactory();
    }

    public C1889540zA5 getPoolFactory() {
        return this.mImagePipelineConfigLazySet.getMPoolFactory();
    }

    public Supplier<MemoryCacheParams> getPrefetchImgBitmapMemoryCacheParamsSupplier() {
        return this.mImagePipelineConfigLazySet.getMPrefetchImgBitmapMemoryCacheParamsSupplier();
    }

    public InterfaceC1887790z7G getProgressiveJpegConfig() {
        return this.mImagePipelineConfigLazySet.getMProgressiveJpegConfig();
    }

    public DiskCacheConfig getSmallImageDiskCacheConfig() {
        return this.mImagePipelineConfigLazySet.getMSmallImageDiskCacheConfig();
    }

    public static ImagePipelineConfig getInstance() {
        if (mImagePipelineConfig == null) {
            mImagePipelineConfig = new ImagePipelineConfig();
        }
        return mImagePipelineConfig;
    }

    public long getBigImgSizeLimit() {
        return this.mImagePipelineConfigLazySet.getMBigImgSizeLimit().longValue();
    }

    public int getMemoryChunkType() {
        return this.mImagePipelineConfigLazySet.getMMemoryChunkType().intValue();
    }

    public Set<RequestListener> getRequestListeners() {
        return Collections.unmodifiableSet(this.mImagePipelineConfigLazySet.getMRequestListeners());
    }

    public boolean isAnimatedHeifIndividualCacheEnabled() {
        return this.mImagePipelineConfigLazySet.getMAnimatedHeifIndividualCacheEnabled().booleanValue();
    }

    public boolean isAnimatedHeifIndividualCacheForImageRequestEnabled() {
        return this.mImagePipelineConfigLazySet.getMAnimatedHeifIndividualCacheForImageRequestEnabled().booleanValue();
    }

    public boolean isDiskCacheEnabled() {
        return this.mImagePipelineConfigLazySet.getMDiskCacheEnabled().booleanValue();
    }

    public boolean isDownsampleEnabled() {
        return this.mImagePipelineConfigLazySet.getMDownsampleEnabled().booleanValue();
    }

    public boolean isResizeAndRotateEnabledForNetwork() {
        return this.mImagePipelineConfigLazySet.getMResizeAndRotateEnabledForNetwork().booleanValue();
    }

    public boolean isShowHeifDebugLog() {
        return this.mImagePipelineConfigLazySet.getMShowHeifDebugLog().booleanValue();
    }

    public static HashMap<String, DiskCacheConfig> getDefaultCustomDiskCacheConfigMap() {
        try {
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.beginSection("DiskCacheConfig.getDefaultCustomDiskCacheConfigMap");
            }
            return new HashMap<>();
        } finally {
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.endSection();
            }
        }
    }

    public boolean isEnableBigImgCache() {
        try {
            return this.mImagePipelineConfigLazySet.getMEnableBigImgCache().booleanValue();
        } catch (Throwable th) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isEnableBigImgCache: t = ");
            sb.append(th);
            FLog.e("debug_tt", StringBuilderCache.release(sb));
            return false;
        }
    }

    public boolean isEnablePrefetchImgCache() {
        try {
            return this.mImagePipelineConfigLazySet.getMEnablePrefetchImgCache().booleanValue();
        } catch (Throwable th) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isEnablePrefetchImgCache: t = ");
            sb.append(th);
            FLog.e("debug_tt", StringBuilderCache.release(sb));
            return false;
        }
    }

    public boolean isNewLocalVideoThumbnailOptEnabled() {
        try {
            return this.mImagePipelineConfigLazySet.getMEnableNewLocalVideoThumbnailOpt().booleanValue();
        } catch (Throwable th) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isNewLocalVideoThumbnailOptEnabled: t = ");
            sb.append(th);
            FLog.e("debug_tt", StringBuilderCache.release(sb));
            return false;
        }
    }

    public boolean isSplitMemCache() {
        try {
            return this.mImagePipelineConfigLazySet.getMIsSplitMemCache().booleanValue();
        } catch (Throwable th) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isSplitMemCache: t = ");
            sb.append(th);
            FLog.e("debug_tt", StringBuilderCache.release(sb));
            return false;
        }
    }

    public boolean isUseOptHeifBitmap() {
        try {
            return this.mImagePipelineConfigLazySet.getMUseOptHeifBitmap().booleanValue();
        } catch (Throwable th) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isUseOptHeifBitmap: t = ");
            sb.append(th);
            FLog.e("debug_tt", StringBuilderCache.release(sb));
            return false;
        }
    }

    public ImagePipelineConfig() {
        InterfaceC1888910z94 webpBitmapFactory;
        ImagePipelineConfigLazySet imagePipelineConfigLazySet = new ImagePipelineConfigLazySet();
        this.mImagePipelineConfigLazySet = imagePipelineConfigLazySet;
        if (imagePipelineConfigLazySet.getMImagePipelineExperiments() != null && (webpBitmapFactory = this.mImagePipelineConfigLazySet.getMImagePipelineExperiments().getWebpBitmapFactory()) != null) {
            setWebpBitmapFactory(webpBitmapFactory, this.mImagePipelineConfigLazySet.getMImagePipelineExperiments(), new C1888740z8n(getPoolFactory()));
        } else if (this.mImagePipelineConfigLazySet.getMImagePipelineExperiments() != null && !this.mImagePipelineConfigLazySet.getMImagePipelineExperiments().isWebpSupportEnabled()) {
        }
    }

    public void preloadConfig() {
        this.mImagePipelineConfigLazySet.getMImagePipelineExperiments();
        this.mImagePipelineConfigLazySet.getMBitmapConfig();
        this.mImagePipelineConfigLazySet.getMImageDecoderConfig();
        this.mImagePipelineConfigLazySet.getMPoolFactory();
        this.mImagePipelineConfigLazySet.getMImageDecoderConfig();
        this.mImagePipelineConfigLazySet.getMBitmapMemoryCacheParamsSupplier();
        this.mImagePipelineConfigLazySet.getMAnimBitmapMemoryCacheParamsSupplier();
        this.mImagePipelineConfigLazySet.getMBitmapMemoryCacheTrimStrategy();
        this.mImagePipelineConfigLazySet.getMCacheKeyFactory();
        this.mImagePipelineConfigLazySet.getMContext();
        this.mImagePipelineConfigLazySet.getMIsSplitMemCache();
        this.mImagePipelineConfigLazySet.getMAnimatedHeifIndividualCacheEnabled();
        this.mImagePipelineConfigLazySet.getMShowHeifDebugLog();
        this.mImagePipelineConfigLazySet.getMAnimatedHeifIndividualCacheForImageRequestEnabled();
        this.mImagePipelineConfigLazySet.getMDiskCacheEnabled();
        this.mImagePipelineConfigLazySet.getMDownsampleEnabled();
        this.mImagePipelineConfigLazySet.getMEncodedMemoryCacheParamsSupplier();
        this.mImagePipelineConfigLazySet.getMExecutorSupplier();
        this.mImagePipelineConfigLazySet.getMFileCacheFactory();
        this.mImagePipelineConfigLazySet.getMHttpNetworkTimeout();
        this.mImagePipelineConfigLazySet.getMImageCacheStatsTracker();
        this.mImagePipelineConfigLazySet.getMImageTranscoderFactory();
        this.mImagePipelineConfigLazySet.getMIsPrefetchEnabledSupplier();
        this.mImagePipelineConfigLazySet.getMMainDiskCacheConfig();
        this.mImagePipelineConfigLazySet.getMMemoryChunkType();
        this.mImagePipelineConfigLazySet.getMMemoryTrimmableRegistry();
        this.mImagePipelineConfigLazySet.getMImageDecoder();
        this.mImagePipelineConfigLazySet.getMPlatformBitmapFactory();
        this.mImagePipelineConfigLazySet.getMProgressiveJpegConfig();
        this.mImagePipelineConfigLazySet.getMRequestListeners();
        this.mImagePipelineConfigLazySet.getMResizeAndRotateEnabledForNetwork();
        this.mImagePipelineConfigLazySet.getMSmallImageDiskCacheConfig();
        this.mImagePipelineConfigLazySet.getMCustomImageDiskCacheConfigMap();
        this.mImagePipelineConfigLazySet.getMWasImmediate();
        this.mImagePipelineConfigLazySet.getMEnableBigImgCache();
        this.mImagePipelineConfigLazySet.getMBigImgBitmapMemoryCacheParamsSupplier();
        this.mImagePipelineConfigLazySet.getMBigImgSizeLimit();
        this.mImagePipelineConfigLazySet.getMEnablePrefetchImgCache();
        this.mImagePipelineConfigLazySet.getMPrefetchImgBitmapMemoryCacheParamsSupplier();
        this.mImagePipelineConfigLazySet.getUseSingleImageRequest();
        this.mImagePipelineConfigLazySet.getMEnableNewLocalVideoThumbnailOpt();
        this.mImagePipelineConfigLazySet.getMRetainPreviousImage();
        this.mImagePipelineConfigLazySet.getMUseOptHeifBitmap();
    }

    public static Builder newBuilder(Context context) {
        return new Builder(context);
    }

    public static InterfaceC1888400z8F getImageTranscoderFactory(Builder builder) {
        InterfaceC1888400z8F interfaceC1888400z8F = builder.mImageTranscoderFactory;
        if (interfaceC1888400z8F != null) {
            if (builder.mImageTranscoderType == null) {
                return interfaceC1888400z8F;
            }
            throw new IllegalStateException("You can't define a custom ImageTranscoderFactory and provide an ImageTranscoderType");
        }
        return null;
    }

    public static DiskCacheConfig getDefaultMainDiskCacheConfig(Context context) {
        try {
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.beginSection("DiskCacheConfig.getDefaultMainDiskCacheConfig");
            }
            return DiskCacheConfig.newBuilder(context).build();
        } finally {
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.endSection();
            }
        }
    }

    public static ImagePipelineExperiments com_facebook_imagepipeline_core_ImagePipelineConfig_com_ss_android_ugc_aweme_lancet_image_ImageConfigExperimentsLancet_getExperiments(ImagePipelineConfig imagePipelineConfig) {
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return imagePipelineConfig.com_facebook_imagepipeline_core_ImagePipelineConfig__getExperiments$___twin___();
        }
        if (((Boolean) ABImageConfigExperimentsOpt.LIZ.getValue()).booleanValue() || (((Boolean) ABImageConfigExperimentsOpt.LIZIZ.getValue()).booleanValue() && !Lego.INSTANCE.isBootFinish())) {
            if (ImageConfigExperimentsLancet.sCustomImageConfigExperiment == null) {
                ImagePipelineExperiments.Builder builderNewBuilder = ImagePipelineExperiments.newBuilder(newBuilder(AppContextManager.INSTANCE.getApplicationContext()));
                builderNewBuilder.setBitmapPrepareToDraw(true, 0, 10485760, true);
                ImageConfigExperimentsLancet.sCustomImageConfigExperiment = builderNewBuilder.build();
            }
            return ImageConfigExperimentsLancet.sCustomImageConfigExperiment;
        }
        return imagePipelineConfig.com_facebook_imagepipeline_core_ImagePipelineConfig__getExperiments$___twin___();
    }

    public ImagePipelineConfig(Builder builder) {
        this.mImagePipelineConfigLazySet = new ImagePipelineConfigLazySet();
        if (C2399681Iq3.isTracing()) {
            C2399681Iq3.beginSection("ImagePipelineConfig()");
        }
        this.mImagePipelineConfigLazySet.setMImagePipelineExperiments(builder.mExperimentsBuilder.build());
        ImagePipelineConfigLazySet imagePipelineConfigLazySet = this.mImagePipelineConfigLazySet;
        Supplier<MemoryCacheParams> supplier = builder.mBitmapMemoryCacheParamsSupplier;
        imagePipelineConfigLazySet.setMBitmapMemoryCacheParamsSupplier(supplier == null ? new C1889620zAD((ActivityManager) builder.mContext.getSystemService("activity")) : supplier);
        ImagePipelineConfigLazySet imagePipelineConfigLazySet2 = this.mImagePipelineConfigLazySet;
        Supplier<MemoryCacheParams> supplier2 = builder.mBigImgBitmapMemoryCacheParamsSupplier;
        imagePipelineConfigLazySet2.setMBigImgBitmapMemoryCacheParamsSupplier(supplier2 == null ? new C1889620zAD((ActivityManager) builder.mContext.getSystemService("activity")) : supplier2);
        ImagePipelineConfigLazySet imagePipelineConfigLazySet3 = this.mImagePipelineConfigLazySet;
        Supplier<MemoryCacheParams> supplier3 = builder.mPrefetchImgBitmapMemoryCacheParamsSupplier;
        imagePipelineConfigLazySet3.setMPrefetchImgBitmapMemoryCacheParamsSupplier(supplier3 == null ? new C1889620zAD((ActivityManager) builder.mContext.getSystemService("activity")) : supplier3);
        ImagePipelineConfigLazySet imagePipelineConfigLazySet4 = this.mImagePipelineConfigLazySet;
        Supplier<MemoryCacheParams> supplier4 = builder.mAnimBitmapMemoryCacheParamsSupplier;
        imagePipelineConfigLazySet4.setMAnimBitmapMemoryCacheParamsSupplier(supplier4 == null ? new C1889620zAD((ActivityManager) builder.mContext.getSystemService("activity")) : supplier4);
        ImagePipelineConfigLazySet imagePipelineConfigLazySet5 = this.mImagePipelineConfigLazySet;
        InterfaceC1890420zBV interfaceC1890420zBV = builder.mBitmapMemoryCacheTrimStrategy;
        imagePipelineConfigLazySet5.setMBitmapMemoryCacheTrimStrategy(interfaceC1890420zBV == null ? new C1890410zBU() : interfaceC1890420zBV);
        C1889150z9S.setSplitMemCache(builder.isSplitMemCache());
        C1889150z9S.setEnableBigImgCache(builder.isEnableBigImgCache());
        C1889150z9S.setBigImgSizeLimit(builder.getBigImgSizeLimit());
        C1889150z9S.setRetainPreviousImage(builder.isRetainPreviousImage());
        C1889150z9S.setEnableSavePreSrPostBitmap(builder.isSavePrePostBitmap());
        C1889150z9S.setEnableSaveAfterSrPostBitmap(builder.isSaveAfterPostBitmap());
        C1889150z9S.setNewLocalVideoThumbnailOptEnabled(builder.isNewLocalVideoThumbnailOptEnabled());
        C1889150z9S.setWaitParseParamFromUrl(builder.getWaitParseParamFromUrl());
        C1889150z9S.setUseOptHeifBitmap(builder.isUseOptHeifBitmap());
        C1889150z9S.setUseNewOptHeifBitmap(builder.isUseNewOptHeifBitmap());
        C1889150z9S.setVvicUseWpp(builder.isVvicUseWpp());
        C1889150z9S.setVvicDecodeThreads(builder.getVvicDecodeThreads());
        C1889150z9S.setHeicUseWpp(builder.isHeicUseWpp());
        C1889150z9S.setHeicDecodeThreads(builder.getHeicDecodeThreads());
        C1889150z9S.setHeifUseWpp(builder.isHeifUseWpp());
        C1889150z9S.setHeifDecodeThreads(builder.getHeifDecodeThreads());
        C1889150z9S.setOptMultiOriginListener(builder.isOptMultiOriginListener());
        C1889150z9S.setSRAutoScaleLowerFirst(builder.isSRAutoScaleLowerFirst());
        C1889150z9S.setSplitPrefetchCache(builder.isSplitPrefetchCache());
        C1889150z9S.setOptPrefetchCacheKey(builder.isOptPrefetchCacheKey());
        ImagePipelineConfigLazySet imagePipelineConfigLazySet6 = this.mImagePipelineConfigLazySet;
        Bitmap.Config config = builder.mBitmapConfig;
        imagePipelineConfigLazySet6.setMBitmapConfig(config == null ? Bitmap.Config.ARGB_8888 : config);
        ImagePipelineConfigLazySet imagePipelineConfigLazySet7 = this.mImagePipelineConfigLazySet;
        CacheKeyFactory cacheKeyFactory = builder.mCacheKeyFactory;
        imagePipelineConfigLazySet7.setMCacheKeyFactory(cacheKeyFactory == null ? DefaultCacheKeyFactory.getInstance() : cacheKeyFactory);
        ImagePipelineConfigLazySet imagePipelineConfigLazySet8 = this.mImagePipelineConfigLazySet;
        Context context = builder.mContext;
        Preconditions.checkNotNull(context);
        imagePipelineConfigLazySet8.setMContext(context);
        ImagePipelineConfigLazySet imagePipelineConfigLazySet9 = this.mImagePipelineConfigLazySet;
        InterfaceC1888980z9B interfaceC1888980z9B = builder.mFileCacheFactory;
        imagePipelineConfigLazySet9.setMFileCacheFactory(interfaceC1888980z9B == null ? new C1890810zC8(new C1890820zC9()) : interfaceC1888980z9B);
        this.mImagePipelineConfigLazySet.setMDownsampleEnabled(Boolean.valueOf(builder.mDownsampleEnabled));
        ImagePipelineConfigLazySet imagePipelineConfigLazySet10 = this.mImagePipelineConfigLazySet;
        Supplier<MemoryCacheParams> supplier5 = builder.mEncodedMemoryCacheParamsSupplier;
        imagePipelineConfigLazySet10.setMEncodedMemoryCacheParamsSupplier(supplier5 == null ? new Supplier<MemoryCacheParams>() { // from class: X.0zAy
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.facebook.common.internal.Supplier
            public MemoryCacheParams get() {
                int i;
                int iMin = (int) Math.min(Runtime.getRuntime().maxMemory(), 2147483647L);
                if (iMin < 16777216) {
                    i = 1048576;
                } else if (iMin < 33554432) {
                    i = 2097152;
                } else {
                    i = 4194304;
                }
                return new MemoryCacheParams(i, UserPublishActiveness.INVALID_VALUE, i, UserPublishActiveness.INVALID_VALUE, i / 8);
            }
        } : supplier5);
        ImagePipelineConfigLazySet imagePipelineConfigLazySet11 = this.mImagePipelineConfigLazySet;
        InterfaceC1889190z9W interfaceC1889190z9W = builder.mImageCacheStatsTracker;
        imagePipelineConfigLazySet11.setMImageCacheStatsTracker(interfaceC1889190z9W == null ? C1890000zAp.getInstance() : interfaceC1889190z9W);
        this.mImagePipelineConfigLazySet.setMImageDecoder(builder.mImageDecoder);
        this.mImagePipelineConfigLazySet.setMImageTranscoderFactory(getImageTranscoderFactory(builder));
        this.mImagePipelineConfigLazySet.setMImageTranscoderType(builder.mImageTranscoderType);
        ImagePipelineConfigLazySet imagePipelineConfigLazySet12 = this.mImagePipelineConfigLazySet;
        Supplier<Boolean> supplier6 = builder.mIsPrefetchEnabledSupplier;
        imagePipelineConfigLazySet12.setMIsPrefetchEnabledSupplier(supplier6 == null ? new Supplier<Boolean>() { // from class: X.0zB7
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.facebook.common.internal.Supplier
            public Boolean get() {
                return Boolean.TRUE;
            }
        } : supplier6);
        ImagePipelineConfigLazySet imagePipelineConfigLazySet13 = this.mImagePipelineConfigLazySet;
        DiskCacheConfig diskCacheConfig = builder.mMainDiskCacheConfig;
        imagePipelineConfigLazySet13.setMMainDiskCacheConfig(diskCacheConfig == null ? getDefaultMainDiskCacheConfig(builder.mContext) : diskCacheConfig);
        ImagePipelineConfigLazySet imagePipelineConfigLazySet14 = this.mImagePipelineConfigLazySet;
        InterfaceC1889020z9F interfaceC1889020z9F = builder.mMemoryTrimmableRegistry;
        imagePipelineConfigLazySet14.setMMemoryTrimmableRegistry(interfaceC1889020z9F == null ? NoOpMemoryTrimmableRegistry.getInstance() : interfaceC1889020z9F);
        ImagePipelineConfigLazySet imagePipelineConfigLazySet15 = this.mImagePipelineConfigLazySet;
        imagePipelineConfigLazySet15.setMMemoryChunkType(Integer.valueOf(getMemoryChunkType(builder, imagePipelineConfigLazySet15.getMImagePipelineExperiments())));
        ImagePipelineConfigLazySet imagePipelineConfigLazySet16 = this.mImagePipelineConfigLazySet;
        int i = builder.mHttpConnectionTimeout;
        imagePipelineConfigLazySet16.setMHttpNetworkTimeout(Integer.valueOf(i < 0 ? 30000 : i));
        if (C2399681Iq3.isTracing()) {
            C2399681Iq3.beginSection("ImagePipelineConfig->mNetworkFetcher");
        }
        ImagePipelineConfigLazySet imagePipelineConfigLazySet17 = this.mImagePipelineConfigLazySet;
        NetworkFetcher<? extends FetchState> networkFetcher = builder.mNetworkFetcher;
        imagePipelineConfigLazySet17.setMNetworkFetcher(networkFetcher == null ? new C1891250zCq(imagePipelineConfigLazySet17.getMHttpNetworkTimeout().intValue()) : networkFetcher);
        if (C2399681Iq3.isTracing()) {
            C2399681Iq3.endSection();
        }
        this.mImagePipelineConfigLazySet.setMPlatformBitmapFactory(builder.mPlatformBitmapFactory);
        ImagePipelineConfigLazySet imagePipelineConfigLazySet18 = this.mImagePipelineConfigLazySet;
        C1889540zA5 c1889540zA5 = builder.mPoolFactory;
        imagePipelineConfigLazySet18.setMPoolFactory(c1889540zA5 == null ? new C1889540zA5(PoolConfig.newBuilder().build()) : c1889540zA5);
        ImagePipelineConfigLazySet imagePipelineConfigLazySet19 = this.mImagePipelineConfigLazySet;
        InterfaceC1887790z7G interfaceC1887790z7G = builder.mProgressiveJpegConfig;
        imagePipelineConfigLazySet19.setMProgressiveJpegConfig(interfaceC1887790z7G == null ? new C1890080zAx() : interfaceC1887790z7G);
        ImagePipelineConfigLazySet imagePipelineConfigLazySet20 = this.mImagePipelineConfigLazySet;
        Set<? extends RequestListener> set = builder.mRequestListeners;
        imagePipelineConfigLazySet20.setMRequestListeners(set == null ? new HashSet<>() : set);
        this.mImagePipelineConfigLazySet.setMResizeAndRotateEnabledForNetwork(Boolean.valueOf(builder.mResizeAndRotateEnabledForNetwork));
        ImagePipelineConfigLazySet imagePipelineConfigLazySet21 = this.mImagePipelineConfigLazySet;
        DiskCacheConfig diskCacheConfig2 = builder.mSmallImageDiskCacheConfig;
        imagePipelineConfigLazySet21.setMSmallImageDiskCacheConfig(diskCacheConfig2 == null ? imagePipelineConfigLazySet21.getMMainDiskCacheConfig() : diskCacheConfig2);
        ImagePipelineConfigLazySet imagePipelineConfigLazySet22 = this.mImagePipelineConfigLazySet;
        HashMap<String, DiskCacheConfig> map = builder.mCustomImageDiskCacheConfigMap;
        imagePipelineConfigLazySet22.setMCustomImageDiskCacheConfigMap(map == null ? getDefaultCustomDiskCacheConfigMap() : map);
        this.mImagePipelineConfigLazySet.setMImageDecoderConfig(builder.mImageDecoderConfig);
        int flexByteArrayPoolMaxNumThreads = this.mImagePipelineConfigLazySet.getMPoolFactory().getFlexByteArrayPoolMaxNumThreads();
        ImagePipelineConfigLazySet imagePipelineConfigLazySet23 = this.mImagePipelineConfigLazySet;
        ExecutorSupplier executorSupplier = builder.mExecutorSupplier;
        imagePipelineConfigLazySet23.setMExecutorSupplier(executorSupplier == null ? new C1889440z9v(flexByteArrayPoolMaxNumThreads) : executorSupplier);
        this.mImagePipelineConfigLazySet.setMAnimatedHeifIndividualCacheEnabled(Boolean.valueOf(builder.mAnimatedHeifIndividualCacheEnabled));
        this.mImagePipelineConfigLazySet.setMShowHeifDebugLog(Boolean.valueOf(builder.isShowHeifDebugLog()));
        this.mImagePipelineConfigLazySet.setMAnimatedHeifIndividualCacheForImageRequestEnabled(Boolean.valueOf(builder.mAnimatedHeifIndividualCacheForImageRequestEnabled));
        this.mImagePipelineConfigLazySet.setMDiskCacheEnabled(Boolean.valueOf(builder.mDiskCacheEnabled));
        mWasImmediate = builder.mWasImmediate;
        InterfaceC1888910z94 webpBitmapFactory = this.mImagePipelineConfigLazySet.getMImagePipelineExperiments().getWebpBitmapFactory();
        if (webpBitmapFactory != null) {
            setWebpBitmapFactory(webpBitmapFactory, this.mImagePipelineConfigLazySet.getMImagePipelineExperiments(), new C1888740z8n(getPoolFactory()));
        } else if (this.mImagePipelineConfigLazySet.getMImagePipelineExperiments().isWebpSupportEnabled()) {
        }
        if (C2399681Iq3.isTracing()) {
            C2399681Iq3.endSection();
        }
    }

    public static int getMemoryChunkType(Builder builder, ImagePipelineExperiments imagePipelineExperiments) {
        Integer num = builder.mMemoryChunkType;
        if (num != null) {
            return num.intValue();
        }
        if (imagePipelineExperiments.isNativeCodeDisabled()) {
            return 1;
        }
        return 0;
    }

    public static void setWebpBitmapFactory(InterfaceC1888910z94 interfaceC1888910z94, ImagePipelineExperiments imagePipelineExperiments, InterfaceC1889060z9J interfaceC1889060z9J) {
        C1889360z9n.LIZ = interfaceC1888910z94;
        imagePipelineExperiments.getWebpErrorLogger();
        if (interfaceC1889060z9J != null) {
            interfaceC1888910z94.setBitmapCreator(interfaceC1889060z9J);
        }
    }
}
