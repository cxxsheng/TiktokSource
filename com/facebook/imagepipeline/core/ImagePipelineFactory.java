package com.facebook.imagepipeline.core;

import X.C1884100z1J;
import X.C1888010z7c;
import X.C1888020z7d;
import X.C1888040z7f;
import X.C1888390z8E;
import X.C1888670z8g;
import X.C1888830z8w;
import X.C1888840z8x;
import X.C1888920z95;
import X.C1889150z9S;
import X.C1889200z9X;
import X.C1889210z9Y;
import X.C1889220z9Z;
import X.C1889260z9d;
import X.C1889540zA5;
import X.C2399681Iq3;
import X.InterfaceC1238670iEI;
import X.InterfaceC1885200z35;
import X.InterfaceC1886110z4Y;
import X.InterfaceC1888230z7y;
import X.InterfaceC1888400z8F;
import X.InterfaceC1888780z8r;
import X.InterfaceC1889010z9E;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import com.GlobalProxyLancet;
import com.facebook.cache.common.CacheKey;
import com.facebook.cache.disk.DiskCacheConfig;
import com.facebook.cache.disk.FileCache;
import com.facebook.common.internal.Preconditions;
import com.facebook.common.logging.FLog;
import com.facebook.common.memory.PooledByteBuffer;
import com.facebook.common.references.CloseableReference;
import com.facebook.common.util.Lazy;
import com.facebook.imageformat.DefaultImageFormats;
import com.facebook.imageformat.ImageFormat;
import com.facebook.imageformat.ImageFormatChecker;
import com.facebook.imagepipeline.animated.factory.AnimatedFactory;
import com.facebook.imagepipeline.animated.factory.AnimatedFactoryProvider;
import com.facebook.imagepipeline.bitmaps.PlatformBitmapFactory;
import com.facebook.imagepipeline.cache.BufferedDiskCache;
import com.facebook.imagepipeline.cache.CountingMemoryCache;
import com.facebook.imagepipeline.cache.InstrumentedMemoryCache;
import com.facebook.imagepipeline.core.ImagePipelineConfig;
import com.facebook.imagepipeline.drawable.DrawableFactory;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.nativecode.NativeJpegTranscoder;
import com.facebook.imagepipeline.producers.ThreadHandoffProducerQueue;
import com.facebook.imageutils.BitmapUtil;
import com.fackbook.imagepipeline.DefaultImagepipelineConfig;
import java.util.HashMap;
import kotlin.reflect.KProperty;

/* loaded from: classes32.dex */
public class ImagePipelineFactory {
    public static final Class<?> TAG = ImagePipelineFactory.class;
    public static InterfaceC1886110z4Y sHeifDecoder;
    public static ImagePipelineFactory sInstance;
    public CountingMemoryCache<CacheKey, CloseableImage> mAnimBitmapCountingMemoryCache;
    public InstrumentedMemoryCache<CacheKey, CloseableImage> mAnimBitmapMemoryCache;
    public AnimatedFactory mAnimatedFactory;
    public C1889260z9d<CacheKey, Bitmap> mAnimatedHeifFrameMemoryCache;
    public CountingMemoryCache<CacheKey, CloseableImage> mBigImgBitmapCountingMemoryCache;
    public InstrumentedMemoryCache<CacheKey, CloseableImage> mBigImgBitmapMemoryCache;
    public long mBigImgSizeLimit;
    public CountingMemoryCache<CacheKey, CloseableImage> mBitmapCountingMemoryCache;
    public InstrumentedMemoryCache<CacheKey, CloseableImage> mBitmapMemoryCache;
    public HashMap<String, BufferedDiskCache> mCustomImageBufferedDiskCacheMap;
    public HashMap<String, FileCache> mCustomImageFileCacheMap;
    public CountingMemoryCache<CacheKey, PooledByteBuffer> mEncodedCountingMemoryCache;
    public InstrumentedMemoryCache<CacheKey, PooledByteBuffer> mEncodedMemoryCache;
    public InterfaceC1238670iEI mIConfig;
    public InterfaceC1886110z4Y mImageDecoder;
    public ImagePipeline mImagePipeline;
    public InterfaceC1888400z8F mImageTranscoderFactory;
    public InstrumentedMemoryCache<CacheKey, Bitmap> mInstrumentedHeifFrameMemoryCache;
    public BufferedDiskCache mMainBufferedDiskCache;
    public FileCache mMainFileCache;
    public PlatformBitmapFactory mPlatformBitmapFactory;
    public InterfaceC1888780z8r mPlatformDecoder;
    public CountingMemoryCache<CacheKey, CloseableImage> mPrefetchImgBitmapCountingMemoryCache;
    public InstrumentedMemoryCache<CacheKey, CloseableImage> mPrefetchImgBitmapMemoryCache;
    public C1888020z7d mProducerFactory;
    public C1888010z7c mProducerSequenceFactory;
    public BufferedDiskCache mSmallImageBufferedDiskCache;
    public FileCache mSmallImageFileCache;
    public Lazy<ThreadHandoffProducerQueue> mThreadHandoffProducerQueue = new Lazy<ThreadHandoffProducerQueue>() { // from class: X.0z7e
        @Override // com.facebook.common.util.Lazy
        public final ThreadHandoffProducerQueue initialValue() {
            return new ThreadHandoffProducerQueue(this.LIZ.mConfig.get().getExecutorSupplier().forLightweightBackgroundTasks());
        }
    };
    public Lazy<ImagePipelineConfig> mConfig = new Lazy<ImagePipelineConfig>() { // from class: X.0z3U
        /* JADX WARN: Type inference failed for: r1v0, types: [com.facebook.imagepipeline.core.ImagePipelineConfig, java.lang.Object] */
        @Override // com.facebook.common.util.Lazy
        public final ImagePipelineConfig initialValue() {
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.beginSection("ImagePipelineConfig()");
            }
            InterfaceC1238670iEI interfaceC1238670iEI = this.LIZ.mIConfig;
            if (interfaceC1238670iEI != null) {
                ImagePipelineConfig imagePipelineConfig = interfaceC1238670iEI.getImagePipelineConfig();
                Preconditions.checkNotNull(imagePipelineConfig);
                if (C2399681Iq3.isTracing()) {
                    C2399681Iq3.endSection();
                }
                return imagePipelineConfig;
            }
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.endSection();
            }
            return super.initialValue();
        }
    };
    public boolean mIsSplitMemCache = false;
    public boolean mEnableBigImgCache = false;
    public boolean mIsSplitPrefetchCache = false;
    public boolean mEnableNewLocalVideoThumbnailOpt = false;

    public long getBigImgSizeLimit() {
        return this.mBigImgSizeLimit;
    }

    public boolean isNewLocalVideoThumbnailOptEnabled() {
        return this.mEnableNewLocalVideoThumbnailOpt;
    }

    public static ImagePipelineFactory getInstance() {
        ImagePipelineFactory imagePipelineFactory = sInstance;
        Preconditions.checkNotNull(imagePipelineFactory, "ImagePipelineFactory was not initialized!");
        return imagePipelineFactory;
    }

    public static synchronized boolean hasBeenInitialized() {
        boolean z;
        if (sInstance == null) {
            z = false;
        } else {
            z = true;
        }
        return z;
    }

    public C1889260z9d<CacheKey, Bitmap> getAnimatedHeifFrameMemoryCache() {
        if (this.mAnimatedHeifFrameMemoryCache == null) {
            this.mAnimatedHeifFrameMemoryCache = C1888920z95.get();
        }
        return this.mAnimatedHeifFrameMemoryCache;
    }

    public ImagePipelineConfig getImagePipelineConfig() {
        tryInitConfig();
        return this.mConfig.get();
    }

    public boolean isAnimatedHeifIndividualCacheEnabled() {
        return this.mConfig.get().isAnimatedHeifIndividualCacheEnabled();
    }

    public boolean isAnimatedHeifIndividualCacheForImageRequestEnabled() {
        return this.mConfig.get().isAnimatedHeifIndividualCacheForImageRequestEnabled();
    }

    public boolean isShowHeifDebugLog() {
        return this.mConfig.get().isShowHeifDebugLog();
    }

    static {
        DefaultImagepipelineConfig.LJJJJJ.getClass();
        kotlin.Lazy lazy = DefaultImagepipelineConfig.LIZIZ;
        KProperty[] kPropertyArr = DefaultImagepipelineConfig.LIZ;
        sInstance = (ImagePipelineFactory) lazy.getValue();
    }

    public InstrumentedMemoryCache<CacheKey, CloseableImage> getAnimBitmapMemoryCache() {
        if (this.mAnimBitmapMemoryCache == null) {
            this.mAnimBitmapMemoryCache = C1889210z9Y.get(getAnimBitmapCountingMemoryCache(), this.mConfig.get().getImageCacheStatsTracker());
        }
        return this.mAnimBitmapMemoryCache;
    }

    public InstrumentedMemoryCache<CacheKey, Bitmap> getAnimatedHeifMemoryCache() {
        if (this.mInstrumentedHeifFrameMemoryCache == null) {
            this.mInstrumentedHeifFrameMemoryCache = C1889220z9Z.get(getAnimatedHeifFrameMemoryCache(), this.mConfig.get().getImageCacheStatsTracker());
        }
        return this.mInstrumentedHeifFrameMemoryCache;
    }

    public InstrumentedMemoryCache<CacheKey, CloseableImage> getBigImgBitmapMemoryCache() {
        if (this.mBigImgBitmapMemoryCache == null) {
            this.mBigImgBitmapMemoryCache = C1889210z9Y.get(getBigImgBitmapCountingMemoryCache(), this.mConfig.get().getImageCacheStatsTracker());
        }
        return this.mBigImgBitmapMemoryCache;
    }

    public InstrumentedMemoryCache<CacheKey, CloseableImage> getBitmapMemoryCache() {
        if (this.mBitmapMemoryCache == null) {
            tryInitConfig();
            this.mBitmapMemoryCache = C1889210z9Y.get(getBitmapCountingMemoryCache(), this.mConfig.get().getImageCacheStatsTracker());
        }
        return this.mBitmapMemoryCache;
    }

    public InstrumentedMemoryCache<CacheKey, PooledByteBuffer> getEncodedMemoryCache() {
        if (this.mEncodedMemoryCache == null) {
            tryInitConfig();
            this.mEncodedMemoryCache = C1889200z9X.get(getEncodedCountingMemoryCache(), this.mConfig.get().getImageCacheStatsTracker());
        }
        return this.mEncodedMemoryCache;
    }

    public PlatformBitmapFactory getPlatformBitmapFactory() {
        if (this.mPlatformBitmapFactory == null) {
            tryInitConfig();
            this.mPlatformBitmapFactory = buildPlatformBitmapFactory(this.mConfig.get().getPoolFactory(), getPlatformDecoder());
        }
        return this.mPlatformBitmapFactory;
    }

    public InstrumentedMemoryCache<CacheKey, CloseableImage> getPrefetchImgBitmapMemoryCache() {
        if (this.mPrefetchImgBitmapMemoryCache == null) {
            this.mPrefetchImgBitmapMemoryCache = C1889210z9Y.get(getPrefetchImgBitmapCountingMemoryCache(), this.mConfig.get().getImageCacheStatsTracker());
        }
        return this.mPrefetchImgBitmapMemoryCache;
    }

    public boolean isEnableBigImgCache() {
        if (!this.mEnableBigImgCache && !ImagePipelineConfig.getInstance().isEnableBigImgCache()) {
            return false;
        }
        return true;
    }

    public boolean isSplitMemCache() {
        if (!this.mIsSplitMemCache && !ImagePipelineConfig.getInstance().isSplitMemCache()) {
            return false;
        }
        return true;
    }

    public boolean isSplitPrefetchCache() {
        if (!this.mIsSplitPrefetchCache && !ImagePipelineConfig.getInstance().isEnablePrefetchImgCache()) {
            return false;
        }
        return true;
    }

    public InterfaceC1886110z4Y buildHeifDecoder() {
        if (sHeifDecoder == null) {
            try {
                sHeifDecoder = (InterfaceC1886110z4Y) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.fresco.heif.HeifDecoder$HeifFormatDecoder").getConstructor(InterfaceC1888230z7y.class).newInstance(this.mConfig.get().getPoolFactory().getPooledByteBufferFactory());
            } catch (Throwable unused) {
                return null;
            }
        }
        return sHeifDecoder;
    }

    public CountingMemoryCache<CacheKey, CloseableImage> getAnimBitmapCountingMemoryCache() {
        if (this.mAnimBitmapCountingMemoryCache == null) {
            this.mAnimBitmapCountingMemoryCache = C1888840z8x.get(this.mConfig.get().getAnimBitmapMemoryCacheParamsSupplier(), this.mConfig.get().getMemoryTrimmableRegistry(), this.mConfig.get().getBitmapMemoryCacheTrimStrategy());
        }
        return this.mAnimBitmapCountingMemoryCache;
    }

    public CountingMemoryCache<CacheKey, CloseableImage> getBigImgBitmapCountingMemoryCache() {
        if (this.mBigImgBitmapCountingMemoryCache == null) {
            this.mBigImgBitmapCountingMemoryCache = C1888840z8x.get(this.mConfig.get().getBigImgBitmapMemoryCacheParamsSupplier(), this.mConfig.get().getMemoryTrimmableRegistry(), this.mConfig.get().getBitmapMemoryCacheTrimStrategy());
        }
        return this.mBigImgBitmapCountingMemoryCache;
    }

    public CountingMemoryCache<CacheKey, CloseableImage> getBitmapCountingMemoryCache() {
        if (this.mBitmapCountingMemoryCache == null) {
            tryInitConfig();
            this.mBitmapCountingMemoryCache = C1888840z8x.get(this.mConfig.get().getBitmapMemoryCacheParamsSupplier(), this.mConfig.get().getMemoryTrimmableRegistry(), this.mConfig.get().getBitmapMemoryCacheTrimStrategy());
        }
        return this.mBitmapCountingMemoryCache;
    }

    public CountingMemoryCache<CacheKey, PooledByteBuffer> getEncodedCountingMemoryCache() {
        if (this.mEncodedCountingMemoryCache == null) {
            tryInitConfig();
            this.mEncodedCountingMemoryCache = C1888830z8w.get(this.mConfig.get().getEncodedMemoryCacheParamsSupplier(), this.mConfig.get().getMemoryTrimmableRegistry());
        }
        return this.mEncodedCountingMemoryCache;
    }

    public FileCache getMainFileCache() {
        if (this.mMainFileCache == null) {
            tryInitConfig();
            this.mMainFileCache = this.mConfig.get().getFileCacheFactory().get(this.mConfig.get().getMainDiskCacheConfig());
        }
        return this.mMainFileCache;
    }

    public CountingMemoryCache<CacheKey, CloseableImage> getPrefetchImgBitmapCountingMemoryCache() {
        if (this.mPrefetchImgBitmapCountingMemoryCache == null) {
            this.mPrefetchImgBitmapCountingMemoryCache = C1888840z8x.get(this.mConfig.get().getPrefetchImgBitmapMemoryCacheParamsSupplier(), this.mConfig.get().getMemoryTrimmableRegistry(), this.mConfig.get().getBitmapMemoryCacheTrimStrategy());
        }
        return this.mPrefetchImgBitmapCountingMemoryCache;
    }

    public FileCache getSmallImageFileCache() {
        if (this.mSmallImageFileCache == null) {
            tryInitConfig();
            this.mSmallImageFileCache = this.mConfig.get().getFileCacheFactory().get(this.mConfig.get().getSmallImageDiskCacheConfig());
        }
        return this.mSmallImageFileCache;
    }

    private void tryInitConfig() {
        if (this.mConfig != null) {
            return;
        }
        synchronized (this) {
            if (this.mConfig != null) {
                return;
            }
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.beginSection("ImagePipelineConfig()");
            }
            ImagePipelineConfig imagePipelineConfig = this.mIConfig.getImagePipelineConfig();
            Preconditions.checkNotNull(imagePipelineConfig);
            ImagePipelineConfig imagePipelineConfig2 = imagePipelineConfig;
            this.mThreadHandoffProducerQueue.set(new ThreadHandoffProducerQueue(imagePipelineConfig2.getExecutorSupplier().forLightweightBackgroundTasks()));
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.endSection();
            }
            this.mConfig.set(imagePipelineConfig2);
        }
    }

    public AnimatedFactory getAnimatedFactory() {
        if (this.mAnimatedFactory == null) {
            tryInitConfig();
            if (!this.mIsSplitMemCache && !this.mConfig.get().isSplitMemCache()) {
                this.mAnimatedFactory = AnimatedFactoryProvider.getAnimatedFactory(getPlatformBitmapFactory(), this.mConfig.get().getExecutorSupplier(), getBitmapCountingMemoryCache(), getAnimatedHeifFrameMemoryCache());
            } else {
                this.mAnimatedFactory = AnimatedFactoryProvider.getAnimatedFactory(getPlatformBitmapFactory(), this.mConfig.get().getExecutorSupplier(), getAnimBitmapCountingMemoryCache(), getAnimatedHeifFrameMemoryCache());
            }
        }
        return this.mAnimatedFactory;
    }

    public synchronized HashMap<String, FileCache> getCustomImageFileCacheMap() {
        if (this.mCustomImageFileCacheMap == null) {
            this.mCustomImageFileCacheMap = new HashMap<>();
            HashMap<String, DiskCacheConfig> customImageDiskCacheConfigMap = this.mConfig.get().getCustomImageDiskCacheConfigMap();
            for (String str : customImageDiskCacheConfigMap.keySet()) {
                this.mCustomImageFileCacheMap.put(str, this.mConfig.get().getFileCacheFactory().get(customImageDiskCacheConfigMap.get(str)));
            }
        }
        return this.mCustomImageFileCacheMap;
    }

    public InterfaceC1888780z8r getPlatformDecoder() {
        if (this.mPlatformDecoder == null) {
            tryInitConfig();
            this.mPlatformDecoder = buildPlatformDecoder(this.mConfig.get().getPoolFactory(), this.mConfig.get().getExperiments().isGingerbreadDecoderEnabled(), this.mConfig.get().getExperiments().isPieDecoderEnabled(), this.mConfig.get().getExperiments().isQDecoderEnabled());
        }
        return this.mPlatformDecoder;
    }

    private InterfaceC1886110z4Y getImageDecoder() {
        InterfaceC1886110z4Y gifDecoder;
        InterfaceC1886110z4Y webPDecoder;
        InterfaceC1886110z4Y heifDecoder;
        if (this.mImageDecoder == null) {
            tryInitConfig();
            if (this.mConfig.get().getImageDecoder() != null) {
                this.mImageDecoder = this.mConfig.get().getImageDecoder();
            } else {
                AnimatedFactory animatedFactory = getAnimatedFactory();
                InterfaceC1886110z4Y interfaceC1886110z4YBuildHeifDecoder = buildHeifDecoder();
                if (animatedFactory != null) {
                    gifDecoder = animatedFactory.getGifDecoder(Bitmap.Config.RGB_565);
                    webPDecoder = animatedFactory.getWebPDecoder(Bitmap.Config.RGB_565);
                    heifDecoder = animatedFactory.getHeifDecoder(Bitmap.Config.ARGB_8888);
                } else {
                    gifDecoder = null;
                    webPDecoder = null;
                    heifDecoder = null;
                }
                if (this.mConfig.get().getImageDecoderConfig() == null) {
                    this.mImageDecoder = new C1888670z8g(gifDecoder, webPDecoder, heifDecoder, interfaceC1886110z4YBuildHeifDecoder, getPlatformDecoder());
                } else {
                    this.mImageDecoder = new C1888670z8g(gifDecoder, webPDecoder, heifDecoder, interfaceC1886110z4YBuildHeifDecoder, getPlatformDecoder(), this.mConfig.get().getImageDecoderConfig().getCustomImageDecoders());
                    ImageFormatChecker.getInstance().setCustomImageFormatCheckers(this.mConfig.get().getImageDecoderConfig().getCustomImageFormats());
                }
            }
        }
        return this.mImageDecoder;
    }

    public static synchronized void shutDown() {
        ImagePipelineFactory imagePipelineFactory = sInstance;
        if (imagePipelineFactory != null) {
            imagePipelineFactory.getBitmapMemoryCache().removeAll(new InterfaceC1885200z35<Object>() { // from class: X.0z99
                @Override // X.InterfaceC1885200z35
                public final boolean apply(Object obj) {
                    return true;
                }
            });
            sInstance.getEncodedMemoryCache().removeAll(new InterfaceC1885200z35<Object>() { // from class: X.0z99
                @Override // X.InterfaceC1885200z35
                public final boolean apply(Object obj) {
                    return true;
                }
            });
            sInstance.getAnimatedHeifFrameMemoryCache().removeAll(new InterfaceC1885200z35<Object>() { // from class: X.0z99
                @Override // X.InterfaceC1885200z35
                public final boolean apply(Object obj) {
                    return true;
                }
            });
            if ((sInstance.mIsSplitMemCache || ImagePipelineConfig.getInstance().isSplitMemCache()) && sInstance.getAnimBitmapMemoryCache() != null) {
                sInstance.getAnimBitmapMemoryCache().removeAll(new InterfaceC1885200z35<Object>() { // from class: X.0z99
                    @Override // X.InterfaceC1885200z35
                    public final boolean apply(Object obj) {
                        return true;
                    }
                });
            }
            if ((sInstance.mEnableBigImgCache || ImagePipelineConfig.getInstance().isEnableBigImgCache()) && sInstance.getBigImgBitmapMemoryCache() != null) {
                sInstance.getBigImgBitmapMemoryCache().removeAll(new InterfaceC1885200z35<Object>() { // from class: X.0z99
                    @Override // X.InterfaceC1885200z35
                    public final boolean apply(Object obj) {
                        return true;
                    }
                });
            }
            if ((sInstance.mIsSplitPrefetchCache || ImagePipelineConfig.getInstance().isEnablePrefetchImgCache()) && sInstance.getPrefetchImgBitmapMemoryCache() != null) {
                sInstance.getPrefetchImgBitmapMemoryCache().removeAll(new InterfaceC1885200z35<Object>() { // from class: X.0z99
                    @Override // X.InterfaceC1885200z35
                    public final boolean apply(Object obj) {
                        return true;
                    }
                });
            }
            sInstance = null;
        }
    }

    public HashMap<String, BufferedDiskCache> getCustomImageBufferedDiskCacheMap() {
        if (this.mCustomImageBufferedDiskCacheMap == null) {
            this.mCustomImageBufferedDiskCacheMap = new HashMap<>();
            HashMap<String, FileCache> customImageFileCacheMap = getCustomImageFileCacheMap();
            for (String str : customImageFileCacheMap.keySet()) {
                BufferedDiskCache bufferedDiskCache = new BufferedDiskCache(customImageFileCacheMap.get(str), this.mConfig.get().getPoolFactory().getPooledByteBufferFactory(this.mConfig.get().getMemoryChunkType()), this.mConfig.get().getPoolFactory().getPooledByteStreams(), this.mConfig.get().getExecutorSupplier().forLocalStorageRead(), this.mConfig.get().getExecutorSupplier().forLocalStorageWrite(), this.mConfig.get().getImageCacheStatsTracker());
                DiskCacheConfig diskCacheConfig = this.mConfig.get().getCustomImageDiskCacheConfigMap().get(str);
                if (diskCacheConfig != null) {
                    bufferedDiskCache.setNeedMD5(diskCacheConfig.getNeedMD5());
                    bufferedDiskCache.setNeedEncrypt(diskCacheConfig.getNeedEncrypt());
                }
                this.mCustomImageBufferedDiskCacheMap.put(str, bufferedDiskCache);
            }
        }
        return this.mCustomImageBufferedDiskCacheMap;
    }

    public ImagePipeline getImagePipeline() {
        if (this.mImagePipeline == null) {
            tryInitConfig();
            if (!this.mIsSplitMemCache && !this.mConfig.get().isSplitMemCache()) {
                this.mImagePipeline = new ImagePipeline(getProducerSequenceFactory(), this.mConfig.get().getRequestListeners(), this.mConfig.get().getIsPrefetchEnabledSupplier(), getBitmapMemoryCache(), getAnimatedHeifMemoryCache(), getEncodedMemoryCache(), getMainBufferedDiskCache(), getSmallImageBufferedDiskCache(), getCustomImageBufferedDiskCacheMap(), this.mConfig.get().getCacheKeyFactory(), this.mThreadHandoffProducerQueue.get(), new C1884100z1J(Boolean.FALSE), this.mConfig.get().getExperiments().isLazyDataSource());
            } else {
                this.mImagePipeline = new ImagePipeline(getProducerSequenceFactory(), this.mConfig.get().getRequestListeners(), this.mConfig.get().getIsPrefetchEnabledSupplier(), getBitmapMemoryCache(), getAnimBitmapMemoryCache(), getAnimatedHeifMemoryCache(), getEncodedMemoryCache(), getMainBufferedDiskCache(), getSmallImageBufferedDiskCache(), getCustomImageBufferedDiskCacheMap(), this.mConfig.get().getCacheKeyFactory(), this.mThreadHandoffProducerQueue.get(), new C1884100z1J(Boolean.FALSE), this.mConfig.get().getExperiments().isLazyDataSource());
            }
        }
        return this.mImagePipeline;
    }

    public InterfaceC1888400z8F getImageTranscoderFactory() {
        if (this.mImageTranscoderFactory == null) {
            tryInitConfig();
            if (this.mConfig.get().getImageTranscoderFactory() == null && this.mConfig.get().getImageTranscoderType() == null && this.mConfig.get().getExperiments().isNativeCodeDisabled()) {
                this.mImageTranscoderFactory = new C1888390z8E(this.mConfig.get().getExperiments().getMaxBitmapSize());
            } else {
                final int maxBitmapSize = this.mConfig.get().getExperiments().getMaxBitmapSize();
                final boolean useDownsamplingRatioForResizing = this.mConfig.get().getExperiments().getUseDownsamplingRatioForResizing();
                final InterfaceC1888400z8F imageTranscoderFactory = this.mConfig.get().getImageTranscoderFactory();
                final Integer imageTranscoderType = this.mConfig.get().getImageTranscoderType();
                this.mImageTranscoderFactory = new InterfaceC1888400z8F(maxBitmapSize, useDownsamplingRatioForResizing, imageTranscoderFactory, imageTranscoderType) { // from class: X.0z8D
                    public final int LIZ;
                    public final boolean LIZIZ;
                    public final InterfaceC1888400z8F LIZJ;
                    public final Integer LIZLLL;

                    @Override // X.InterfaceC1888400z8F
                    public InterfaceC1888340z89 createImageTranscoder(ImageFormat imageFormat, boolean z) {
                        InterfaceC1888340z89 interfaceC1888340z89CreateImageTranscoder;
                        InterfaceC1888340z89 interfaceC1888340z89CreateImageTranscoder2;
                        InterfaceC1888400z8F interfaceC1888400z8F = this.LIZJ;
                        if (interfaceC1888400z8F == null || (interfaceC1888340z89CreateImageTranscoder2 = interfaceC1888400z8F.createImageTranscoder(imageFormat, z)) == null) {
                            Integer num = this.LIZLLL;
                            if (num != null) {
                                int iIntValue = num.intValue();
                                if (iIntValue != 0) {
                                    if (iIntValue == 1) {
                                        interfaceC1888340z89CreateImageTranscoder = new C1888390z8E(this.LIZ).createImageTranscoder(imageFormat, z);
                                    } else {
                                        throw new IllegalArgumentException("Invalid ImageTranscoderType");
                                    }
                                } else {
                                    interfaceC1888340z89CreateImageTranscoder = new InterfaceC1888400z8F(this.LIZ, this.LIZIZ) { // from class: X.0z8C
                                        public final int LIZ;
                                        public final boolean LIZIZ;

                                        {
                                            this.LIZ = i;
                                            this.LIZIZ = z;
                                        }

                                        @Override // X.InterfaceC1888400z8F
                                        public InterfaceC1888340z89 createImageTranscoder(ImageFormat imageFormat2, boolean z2) {
                                            if (imageFormat2 != DefaultImageFormats.JPEG) {
                                                return null;
                                            }
                                            return new NativeJpegTranscoder(z2, this.LIZ, this.LIZIZ);
                                        }
                                    }.createImageTranscoder(imageFormat, z);
                                }
                                if (interfaceC1888340z89CreateImageTranscoder != null) {
                                    return interfaceC1888340z89CreateImageTranscoder;
                                }
                            }
                            InterfaceC1888340z89 interfaceC1888340z89CreateImageTranscoder3 = new InterfaceC1888400z8F(this.LIZ, this.LIZIZ) { // from class: X.0z8C
                                public final int LIZ;
                                public final boolean LIZIZ;

                                {
                                    this.LIZ = i;
                                    this.LIZIZ = z;
                                }

                                @Override // X.InterfaceC1888400z8F
                                public InterfaceC1888340z89 createImageTranscoder(ImageFormat imageFormat2, boolean z2) {
                                    if (imageFormat2 != DefaultImageFormats.JPEG) {
                                        return null;
                                    }
                                    return new NativeJpegTranscoder(z2, this.LIZ, this.LIZIZ);
                                }
                            }.createImageTranscoder(imageFormat, z);
                            if (interfaceC1888340z89CreateImageTranscoder3 == null) {
                                return new C1888390z8E(this.LIZ).createImageTranscoder(imageFormat, z);
                            }
                            return interfaceC1888340z89CreateImageTranscoder3;
                        }
                        return interfaceC1888340z89CreateImageTranscoder2;
                    }

                    {
                        this.LIZ = maxBitmapSize;
                        this.LIZIZ = useDownsamplingRatioForResizing;
                        this.LIZJ = imageTranscoderFactory;
                        this.LIZLLL = imageTranscoderType;
                    }
                };
            }
        }
        return this.mImageTranscoderFactory;
    }

    public BufferedDiskCache getMainBufferedDiskCache() {
        if (this.mMainBufferedDiskCache == null) {
            tryInitConfig();
            BufferedDiskCache bufferedDiskCache = new BufferedDiskCache(getMainFileCache(), this.mConfig.get().getPoolFactory().getPooledByteBufferFactory(this.mConfig.get().getMemoryChunkType()), this.mConfig.get().getPoolFactory().getPooledByteStreams(), this.mConfig.get().getExecutorSupplier().forLocalStorageRead(), this.mConfig.get().getExecutorSupplier().forLocalStorageWrite(), this.mConfig.get().getImageCacheStatsTracker());
            this.mMainBufferedDiskCache = bufferedDiskCache;
            C1889150z9S.setMainStagingArea(bufferedDiskCache.getStagingArea());
            C1889150z9S.setMainFileCache(getMainFileCache());
            this.mMainBufferedDiskCache.setNeedMD5(this.mConfig.get().getMainDiskCacheConfig().getNeedMD5());
            this.mMainBufferedDiskCache.setNeedEncrypt(this.mConfig.get().getMainDiskCacheConfig().getNeedEncrypt());
        }
        return this.mMainBufferedDiskCache;
    }

    public C1888010z7c getProducerSequenceFactory() {
        boolean z;
        tryInitConfig();
        if (Build.VERSION.SDK_INT >= 24 && this.mConfig.get().getExperiments().getUseBitmapPrepareToDraw()) {
            z = true;
        } else {
            z = false;
        }
        if (this.mProducerSequenceFactory == null) {
            this.mProducerSequenceFactory = new C1888010z7c(this.mConfig.get().getContext().getApplicationContext().getContentResolver(), getProducerFactory(), this.mConfig.get().getNetworkFetcher(), this.mConfig.get().isResizeAndRotateEnabledForNetwork(), this.mConfig.get().getExperiments().isWebpSupportEnabled(), this.mThreadHandoffProducerQueue.get(), this.mConfig.get().isDownsampleEnabled(), z, this.mConfig.get().getExperiments().isPartialImageCachingEnabled(), this.mConfig.get().isDiskCacheEnabled(), getImageTranscoderFactory());
        }
        return this.mProducerSequenceFactory;
    }

    public BufferedDiskCache getSmallImageBufferedDiskCache() {
        if (this.mSmallImageBufferedDiskCache == null) {
            tryInitConfig();
            BufferedDiskCache bufferedDiskCache = new BufferedDiskCache(getSmallImageFileCache(), this.mConfig.get().getPoolFactory().getPooledByteBufferFactory(this.mConfig.get().getMemoryChunkType()), this.mConfig.get().getPoolFactory().getPooledByteStreams(), this.mConfig.get().getExecutorSupplier().forLocalStorageRead(), this.mConfig.get().getExecutorSupplier().forLocalStorageWrite(), this.mConfig.get().getImageCacheStatsTracker());
            this.mSmallImageBufferedDiskCache = bufferedDiskCache;
            bufferedDiskCache.setNeedMD5(this.mConfig.get().getMainDiskCacheConfig().getNeedMD5());
            this.mSmallImageBufferedDiskCache.setNeedEncrypt(this.mConfig.get().getMainDiskCacheConfig().getNeedEncrypt());
        }
        return this.mSmallImageBufferedDiskCache;
    }

    private C1888020z7d getProducerFactory() {
        if (this.mProducerFactory == null) {
            tryInitConfig();
            this.mProducerFactory = ((C1888040z7f) this.mConfig.get().getExperiments().getProducerFactoryMethod()).createProducerFactory(this.mConfig.get().getContext(), this.mConfig.get().getPoolFactory().getSmallByteArrayPool(), getImageDecoder(), this.mConfig.get().getProgressiveJpegConfig(), this.mConfig.get().isDownsampleEnabled(), this.mConfig.get().isResizeAndRotateEnabledForNetwork(), this.mConfig.get().getExperiments().isDecodeCancellationEnabled(), this.mConfig.get().getExecutorSupplier(), this.mConfig.get().getPoolFactory().getPooledByteBufferFactory(this.mConfig.get().getMemoryChunkType()), getBitmapMemoryCache(), getAnimatedHeifMemoryCache(), getEncodedMemoryCache(), getMainBufferedDiskCache(), getSmallImageBufferedDiskCache(), getCustomImageBufferedDiskCacheMap(), this.mConfig.get().getCacheKeyFactory(), getPlatformBitmapFactory(), this.mConfig.get().getExperiments().getBitmapPrepareToDrawMinSizeBytes(), this.mConfig.get().getExperiments().getBitmapPrepareToDrawMaxSizeBytes(), this.mConfig.get().getExperiments().getBitmapPrepareToDrawForPrefetch(), this.mConfig.get().getExperiments().getMaxBitmapSize(), this.mConfig.get().getExperiments().isOomOptEnabled());
        }
        return this.mProducerFactory;
    }

    public static void setInstance(ImagePipelineFactory imagePipelineFactory) {
        sInstance = imagePipelineFactory;
    }

    public void setBigImgSizeLimit(long j) {
        this.mBigImgSizeLimit = j;
    }

    public void setEnableBigImgCache(boolean z) {
        this.mEnableBigImgCache = z;
    }

    public void setNewLocalVideoThumbnailOptEnabled(boolean z) {
        this.mEnableNewLocalVideoThumbnailOpt = z;
    }

    public void setSplitMemCache(boolean z) {
        this.mIsSplitMemCache = z;
    }

    public void setSplitPrefetchCache(boolean z) {
        this.mIsSplitPrefetchCache = z;
    }

    public DrawableFactory getAnimatedDrawableFactory(Context context) {
        AnimatedFactory animatedFactory = getAnimatedFactory();
        if (animatedFactory == null) {
            return null;
        }
        return animatedFactory.getAnimatedDrawableFactory(context);
    }

    public static synchronized void initialize(ImagePipelineConfig imagePipelineConfig) {
        if (sInstance != null) {
            FLog.w(TAG, "ImagePipelineFactory has already been initialized! `ImagePipelineFactory.initialize(...)` should only be called once to avoid unexpected behavior.");
        }
        sInstance = new ImagePipelineFactory(imagePipelineConfig);
    }

    public ImagePipelineFactory(InterfaceC1238670iEI interfaceC1238670iEI) {
        Preconditions.checkNotNull(interfaceC1238670iEI);
        this.mIConfig = interfaceC1238670iEI;
    }

    public ImagePipelineFactory(ImagePipelineConfig imagePipelineConfig) {
        if (C2399681Iq3.isTracing()) {
            C2399681Iq3.beginSection("ImagePipelineConfig()");
        }
        Lazy<ImagePipelineConfig> lazy = this.mConfig;
        Preconditions.checkNotNull(imagePipelineConfig);
        lazy.set(imagePipelineConfig);
        this.mThreadHandoffProducerQueue.set(new ThreadHandoffProducerQueue(imagePipelineConfig.getExecutorSupplier().forLightweightBackgroundTasks()));
        if (C2399681Iq3.isTracing()) {
            C2399681Iq3.endSection();
        }
    }

    public static synchronized void initialize(Context context) {
        if (C2399681Iq3.isTracing()) {
            C2399681Iq3.beginSection("ImagePipelineFactory#initialize");
        }
        initialize(ImagePipelineConfig.newBuilder(context).build());
        if (C2399681Iq3.isTracing()) {
            C2399681Iq3.endSection();
        }
    }

    public static PlatformBitmapFactory buildPlatformBitmapFactory(C1889540zA5 c1889540zA5, InterfaceC1888780z8r interfaceC1888780z8r) {
        final InterfaceC1889010z9E bitmapPool = c1889540zA5.getBitmapPool();
        return new PlatformBitmapFactory(bitmapPool) { // from class: X.0z8p
            public final InterfaceC1889010z9E LIZ;

            {
                this.LIZ = bitmapPool;
            }

            @Override // com.facebook.imagepipeline.bitmaps.PlatformBitmapFactory
            public CloseableReference<Bitmap> createBitmapInternal(int i, int i2, Bitmap.Config config) {
                boolean z;
                int i3 = i * i2;
                Bitmap bitmap = this.LIZ.get(BitmapUtil.LIZIZ(config) * i3);
                if (bitmap.getAllocationByteCount() >= i3 * BitmapUtil.LIZIZ(config)) {
                    z = true;
                } else {
                    z = false;
                }
                Preconditions.checkArgument(z);
                bitmap.reconfigure(i, i2, config);
                return CloseableReference.of(bitmap, this.LIZ);
            }
        };
    }

    public static synchronized void initialize(InterfaceC1238670iEI interfaceC1238670iEI, Boolean bool) {
        if (sInstance != null) {
            FLog.w(TAG, "ImagePipelineFactory has already been initialized! `ImagePipelineFactory.initialize(...)` should only be called once to avoid unexpected behavior.");
        }
        ImagePipelineFactory imagePipelineFactory = new ImagePipelineFactory(interfaceC1238670iEI);
        sInstance = imagePipelineFactory;
        if (Boolean.TRUE == bool) {
            imagePipelineFactory.tryInitConfig();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0021, code lost:
    
        r3 = r4.getFlexByteArrayPoolMaxNumThreads();
        r1 = r4.getBitmapPool();
        r0 = new androidx.core.util.Pools.SynchronizedPool(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0033, code lost:
    
        return new X.C1888820z8v(r1, r3, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0006, code lost:
    
        if (r6 == false) goto L5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
    
        if (r7 != false) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.InterfaceC1888780z8r buildPlatformDecoder(X.C1889540zA5 r4, boolean r5, boolean r6, boolean r7) {
        /*
            int r1 = android.os.Build.VERSION.SDK_INT
            r0 = 28
            if (r1 != r0) goto L1b
            if (r6 != 0) goto L21
        L8:
            int r3 = r4.getFlexByteArrayPoolMaxNumThreads()
            X.0z8u r2 = new X.0z8u
            X.0z9E r1 = r4.getBitmapPool()
            androidx.core.util.Pools$SynchronizedPool r0 = new androidx.core.util.Pools$SynchronizedPool
            r0.<init>(r3)
            r2.<init>(r1, r3, r0)
            return r2
        L1b:
            r0 = 29
            if (r1 != r0) goto L34
            if (r7 == 0) goto L8
        L21:
            int r3 = r4.getFlexByteArrayPoolMaxNumThreads()
            X.0z8v r2 = new X.0z8v
            X.0z9E r1 = r4.getBitmapPool()
            androidx.core.util.Pools$SynchronizedPool r0 = new androidx.core.util.Pools$SynchronizedPool
            r0.<init>(r3)
            r2.<init>(r1, r3, r0)
            return r2
        L34:
            r0 = 26
            if (r1 >= r0) goto L8
            int r3 = r4.getFlexByteArrayPoolMaxNumThreads()
            X.0z8y r2 = new X.0z8y
            X.0z9E r1 = r4.getBitmapPool()
            androidx.core.util.Pools$SynchronizedPool r0 = new androidx.core.util.Pools$SynchronizedPool
            r0.<init>(r3)
            r2.<init>(r1, r3, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.imagepipeline.core.ImagePipelineFactory.buildPlatformDecoder(X.0zA5, boolean, boolean, boolean):X.0z8r");
    }
}
