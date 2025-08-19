package com.facebook.imagepipeline.core;

import X.C1880780yvx;
import X.C1884880z2Z;
import X.C1884990z2k;
import X.C1885130z2y;
import X.C1885170z32;
import X.C1885180z33;
import X.C1885260z3B;
import X.C1885280z3D;
import X.C1887420z6f;
import X.C1888010z7c;
import X.C2399681Iq3;
import X.C337601Cp;
import X.InterfaceC1885200z35;
import X.InterfaceC1887230z6M;
import Y.AContinuationS191S0300000_37;
import Y.AContinuationS317S0200000_37;
import Y.AContinuationS682S0100000_37;
import android.graphics.Bitmap;
import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.cache.common.CacheKey;
import com.facebook.common.internal.Objects;
import com.facebook.common.internal.Preconditions;
import com.facebook.common.internal.Supplier;
import com.facebook.common.memory.PooledByteBuffer;
import com.facebook.common.references.CloseableReference;
import com.facebook.common.util.UriUtil;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.cache.BufferedDiskCache;
import com.facebook.imagepipeline.cache.CacheKeyFactory;
import com.facebook.imagepipeline.cache.DefaultCacheKeyFactory;
import com.facebook.imagepipeline.cache.InstrumentedMemoryCache;
import com.facebook.imagepipeline.cache.MemoryCache;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.listener.RequestListener;
import com.facebook.imagepipeline.producers.NetworkFetcher;
import com.facebook.imagepipeline.producers.ThreadHandoffProducerQueue;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.alog.middleware.ALogService;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.lancet.FrescoLancet;
import com.ss.android.ugc.aweme.lancet.ImageCacheLancet;
import com.ss.android.ugc.aweme.lancet.miuiwidget.MiuiOptLancet;
import com.ss.android.ugc.aweme.lego.Lego;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes32.dex */
public class ImagePipeline {
    public final MemoryCache<CacheKey, CloseableImage> mAnimBitmapMemoryCache;
    public final MemoryCache<CacheKey, Bitmap> mAnimatedHeifFrameMemoryCache;
    public final MemoryCache<CacheKey, CloseableImage> mBigImgBitmapMemoryCache;
    public final MemoryCache<CacheKey, CloseableImage> mBitmapMemoryCache;
    public final CacheKeyFactory mCacheKeyFactory;
    public final HashMap<String, BufferedDiskCache> mCustomImageBufferedDiskCacheMap;
    public final MemoryCache<CacheKey, PooledByteBuffer> mEncodedMemoryCache;
    public AtomicLong mIdCounter;
    public final Supplier<Boolean> mIsPrefetchEnabledSupplier;
    public final Supplier<Boolean> mLazyDataSource;
    public final BufferedDiskCache mMainBufferedDiskCache;
    public final MemoryCache<CacheKey, CloseableImage> mPrefetchImgBitmapMemoryCache;
    public final C1888010z7c mProducerSequenceFactory;
    public final RequestListener mRequestListener;
    public final BufferedDiskCache mSmallImageBufferedDiskCache;
    public final Supplier<Boolean> mSuppressBitmapPrefetchingSupplier;
    public final ThreadHandoffProducerQueue mThreadHandoffProducerQueue;
    public final C1884990z2k webpOptSwitch;
    public static final CancellationException PREFETCH_EXCEPTION = new CancellationException("Prefetching is not enabled");
    public static boolean isOpenDebug = false;
    public static int CLEAR_BITMAP_MEM = 1;
    public static int CLEAR_ANIM_BITMAP_MEM = 2;
    public static int CLEAR_BIG_BITMAP_MEM = 4;
    public static int CLEAR_PREFETCH_BITMAP_MEM = 8;

    public void clearMemoryCaches() {
        com_facebook_imagepipeline_core_ImagePipeline_com_ss_android_ugc_aweme_lancet_FrescoLancet_clearMemoryCaches(this);
    }

    public DataSource prefetchToDiskCache(ImageRequest imageRequest, Object obj) {
        return com_facebook_imagepipeline_core_ImagePipeline_com_ss_android_ugc_aweme_lancet_ImageCacheLancet_prefetchToDiskCache(this, imageRequest, obj);
    }

    public DataSource prefetchToDiskCache(ImageRequest imageRequest, Object obj, Priority priority) {
        return com_facebook_imagepipeline_core_ImagePipeline_com_ss_android_ugc_aweme_lancet_FrescoLancet_prefetchToDiskCache(this, imageRequest, obj, priority);
    }

    public MemoryCache<CacheKey, CloseableImage> getAnimBitmapMemoryCache() {
        return this.mAnimBitmapMemoryCache;
    }

    public MemoryCache<CacheKey, CloseableImage> getBigImgBitmapMemoryCache() {
        return this.mBigImgBitmapMemoryCache;
    }

    public MemoryCache<CacheKey, CloseableImage> getBitmapMemoryCache() {
        return this.mBitmapMemoryCache;
    }

    public CacheKeyFactory getCacheKeyFactory() {
        return this.mCacheKeyFactory;
    }

    public C1884990z2k getWebpOptSwitch() {
        return this.webpOptSwitch;
    }

    public Supplier<Boolean> isLazyDataSource() {
        return this.mLazyDataSource;
    }

    public void clearCaches() {
        clearMemoryCaches();
        clearDiskCaches();
    }

    public boolean isPaused() {
        return this.mThreadHandoffProducerQueue.isQueueing();
    }

    private String generateUniqueFutureId() {
        return String.valueOf(this.mIdCounter.getAndIncrement());
    }

    public void clearEncodeMemoryCaches() {
        this.mEncodedMemoryCache.removeAll(new InterfaceC1885200z35<CacheKey>() { // from class: X.0z3J
            @Override // X.InterfaceC1885200z35
            public boolean apply(CacheKey cacheKey) {
                return true;
            }
        });
    }

    public void clearHeifMemoryCaches() {
        InterfaceC1885200z35<CacheKey> interfaceC1885200z35 = new InterfaceC1885200z35<CacheKey>() { // from class: X.0z3K
            @Override // X.InterfaceC1885200z35
            public boolean apply(CacheKey cacheKey) {
                return true;
            }
        };
        MemoryCache<CacheKey, Bitmap> memoryCache = this.mAnimatedHeifFrameMemoryCache;
        if (memoryCache != null) {
            memoryCache.removeAll(interfaceC1885200z35);
        }
    }

    public boolean isCustomCacheMapNullOrEmpty() {
        HashMap<String, BufferedDiskCache> map = this.mCustomImageBufferedDiskCacheMap;
        if (map != null && !map.isEmpty()) {
            return false;
        }
        return true;
    }

    public void clearBitmapMemoryCaches() {
        InterfaceC1885200z35<CacheKey> interfaceC1885200z35 = new InterfaceC1885200z35<CacheKey>() { // from class: X.0z3H
            @Override // X.InterfaceC1885200z35
            public boolean apply(CacheKey cacheKey) {
                return true;
            }
        };
        this.mBitmapMemoryCache.removeAll(interfaceC1885200z35);
        MemoryCache<CacheKey, CloseableImage> memoryCache = this.mBigImgBitmapMemoryCache;
        if (memoryCache != null) {
            memoryCache.removeAll(interfaceC1885200z35);
        }
        MemoryCache<CacheKey, CloseableImage> memoryCache2 = this.mAnimBitmapMemoryCache;
        if (memoryCache2 != null) {
            memoryCache2.removeAll(interfaceC1885200z35);
        }
        MemoryCache<CacheKey, CloseableImage> memoryCache3 = this.mPrefetchImgBitmapMemoryCache;
        if (memoryCache3 != null) {
            memoryCache3.removeAll(interfaceC1885200z35);
        }
    }

    public void pause() {
        if (isOpenDebug) {
            ALogService.LIZLLL("Fresco", "ImagePipeline pause!");
        }
        this.mThreadHandoffProducerQueue.startQueueing();
    }

    public void resume() {
        if (isOpenDebug) {
            ALogService.LIZLLL("Fresco", "ImagePipeline resume!");
        }
        this.mThreadHandoffProducerQueue.stopQueuing();
    }

    public void clearDiskCaches() {
        this.mMainBufferedDiskCache.clearAll();
        this.mSmallImageBufferedDiskCache.clearAll();
        if (!isCustomCacheMapNullOrEmpty()) {
            Iterator<String> it = this.mCustomImageBufferedDiskCacheMap.keySet().iterator();
            while (it.hasNext()) {
                BufferedDiskCache bufferedDiskCache = this.mCustomImageBufferedDiskCacheMap.get(it.next());
                if (bufferedDiskCache != null) {
                    bufferedDiskCache.clearAll();
                }
            }
        }
    }

    public void com_facebook_imagepipeline_core_ImagePipeline__clearMemoryCaches$___twin___() {
        InterfaceC1885200z35<CacheKey> interfaceC1885200z35 = new InterfaceC1885200z35<CacheKey>() { // from class: X.0z3G
            @Override // X.InterfaceC1885200z35
            public boolean apply(CacheKey cacheKey) {
                return true;
            }
        };
        this.mBitmapMemoryCache.removeAll(interfaceC1885200z35);
        MemoryCache<CacheKey, CloseableImage> memoryCache = this.mBigImgBitmapMemoryCache;
        if (memoryCache != null) {
            memoryCache.removeAll(interfaceC1885200z35);
        }
        MemoryCache<CacheKey, CloseableImage> memoryCache2 = this.mAnimBitmapMemoryCache;
        if (memoryCache2 != null) {
            memoryCache2.removeAll(interfaceC1885200z35);
        }
        MemoryCache<CacheKey, CloseableImage> memoryCache3 = this.mPrefetchImgBitmapMemoryCache;
        if (memoryCache3 != null) {
            memoryCache3.removeAll(interfaceC1885200z35);
        }
        this.mEncodedMemoryCache.removeAll(interfaceC1885200z35);
    }

    public static void openDebug(boolean z) {
        isOpenDebug = z;
    }

    private InterfaceC1885200z35<CacheKey> predicateForUri(final Uri uri) {
        return new InterfaceC1885200z35<CacheKey>() { // from class: X.0z3E
            @Override // X.InterfaceC1885200z35
            public boolean apply(CacheKey cacheKey) {
                return cacheKey.containsUri(uri);
            }
        };
    }

    public void clearMainDiskCacheByPercentage(Double d) {
        this.mMainBufferedDiskCache.clearByPercentage(d);
    }

    public void clearMainDiskCacheByTimestamp(long j) {
        this.mMainBufferedDiskCache.clearByTimestamp(j);
    }

    public void clearSmallDiskCacheByPercentage(Double d) {
        this.mSmallImageBufferedDiskCache.clearByPercentage(d);
    }

    public void clearSmallDiskCacheByTimestamp(long j) {
        this.mSmallImageBufferedDiskCache.clearByTimestamp(j);
    }

    public void evictFromCache(Uri uri) {
        evictFromMemoryCache(uri);
        evictFromDiskCache(uri);
    }

    public void evictFromDiskCache(Uri uri) {
        evictFromDiskCache(ImageRequest.fromUri(uri));
    }

    public void setNetWorkFetcher(NetworkFetcher networkFetcher) {
        this.mProducerSequenceFactory.setNetworkFetcher(networkFetcher);
    }

    private Priority getPriority(ImageRequest imageRequest) {
        if (imageRequest != null) {
            return imageRequest.getPriority();
        }
        return Priority.HIGH;
    }

    public boolean isInBitmapMemoryCache(Uri uri) {
        if (uri == null) {
            return false;
        }
        return isInBitmapMemoryCache(ImageRequest.fromUri(uri));
    }

    public DataSource<Boolean> isInDiskCache(Uri uri) {
        return isInDiskCache(ImageRequest.fromUri(uri));
    }

    public static void com_facebook_imagepipeline_core_ImagePipeline_com_ss_android_ugc_aweme_lancet_FrescoLancet_clearMemoryCaches(ImagePipeline imagePipeline) {
        boolean z = C337601Cp.LIZ;
        if (C337601Cp.LIZ) {
            Fresco.getImagePipeline().clearBitmapMemoryCaches();
        } else {
            imagePipeline.com_facebook_imagepipeline_core_ImagePipeline__clearMemoryCaches$___twin___();
        }
    }

    public boolean isInDiskCacheSync(Uri uri) {
        if (!isInDiskCacheSync(uri, ImageRequest.CacheChoice.SMALL) && !isInDiskCacheSync(uri, ImageRequest.CacheChoice.DEFAULT)) {
            return false;
        }
        return true;
    }

    public void clearAllCustomDiskCacheByTimestamp(long j) {
        if (!isCustomCacheMapNullOrEmpty()) {
            Iterator<String> it = this.mCustomImageBufferedDiskCacheMap.keySet().iterator();
            while (it.hasNext()) {
                BufferedDiskCache bufferedDiskCache = this.mCustomImageBufferedDiskCacheMap.get(it.next());
                if (bufferedDiskCache != null) {
                    bufferedDiskCache.clearByTimestamp(j);
                }
            }
        }
    }

    public void clearBitmapMemoryCaches(int i) {
        MemoryCache<CacheKey, CloseableImage> memoryCache;
        MemoryCache<CacheKey, CloseableImage> memoryCache2;
        MemoryCache<CacheKey, CloseableImage> memoryCache3;
        InterfaceC1885200z35<CacheKey> interfaceC1885200z35 = new InterfaceC1885200z35<CacheKey>() { // from class: X.0z3I
            @Override // X.InterfaceC1885200z35
            public boolean apply(CacheKey cacheKey) {
                return true;
            }
        };
        if ((CLEAR_BITMAP_MEM | i) > 0) {
            this.mBitmapMemoryCache.removeAll(interfaceC1885200z35);
        }
        if ((CLEAR_BIG_BITMAP_MEM | i) > 0 && (memoryCache3 = this.mBigImgBitmapMemoryCache) != null) {
            memoryCache3.removeAll(interfaceC1885200z35);
        }
        if ((CLEAR_ANIM_BITMAP_MEM | i) > 0 && (memoryCache2 = this.mAnimBitmapMemoryCache) != null) {
            memoryCache2.removeAll(interfaceC1885200z35);
        }
        if ((i | CLEAR_PREFETCH_BITMAP_MEM) > 0 && (memoryCache = this.mPrefetchImgBitmapMemoryCache) != null) {
            memoryCache.removeAll(interfaceC1885200z35);
        }
    }

    public void clearCustomDiskCacheByPercentage(Double d) {
        if (!isCustomCacheMapNullOrEmpty()) {
            Iterator<String> it = this.mCustomImageBufferedDiskCacheMap.keySet().iterator();
            while (it.hasNext()) {
                BufferedDiskCache bufferedDiskCache = this.mCustomImageBufferedDiskCacheMap.get(it.next());
                if (bufferedDiskCache != null) {
                    bufferedDiskCache.clearByPercentage(d);
                }
            }
        }
    }

    public void evictFromDiskCache(ImageRequest imageRequest) {
        BufferedDiskCache bufferedDiskCache;
        CacheKey encodedCacheKey = this.mCacheKeyFactory.getEncodedCacheKey(imageRequest, null);
        this.mMainBufferedDiskCache.remove(encodedCacheKey);
        this.mSmallImageBufferedDiskCache.remove(encodedCacheKey);
        if (!isCustomCacheMapNullOrEmpty() && imageRequest != null && (bufferedDiskCache = this.mCustomImageBufferedDiskCacheMap.get(imageRequest.getCustomCacheName())) != null) {
            bufferedDiskCache.remove(encodedCacheKey);
        }
    }

    public void evictFromMemoryCache(Uri uri) {
        ImageRequest imageRequestFromUri = ImageRequest.fromUri(uri);
        if (imageRequestFromUri == null) {
            return;
        }
        final Uri uri2 = Uri.parse(DefaultCacheKeyFactory.getInstance().getBitmapCacheKey(imageRequestFromUri, null).getUriString());
        InterfaceC1885200z35<CacheKey> interfaceC1885200z35 = new InterfaceC1885200z35<CacheKey>() { // from class: X.0z3F
            @Override // X.InterfaceC1885200z35
            public boolean apply(CacheKey cacheKey) {
                return cacheKey.containsUri(uri2);
            }
        };
        this.mBitmapMemoryCache.removeAll(interfaceC1885200z35);
        MemoryCache<CacheKey, CloseableImage> memoryCache = this.mBigImgBitmapMemoryCache;
        if (memoryCache != null) {
            memoryCache.removeAll(interfaceC1885200z35);
        }
        MemoryCache<CacheKey, CloseableImage> memoryCache2 = this.mAnimBitmapMemoryCache;
        if (memoryCache2 != null) {
            memoryCache2.removeAll(interfaceC1885200z35);
        }
        MemoryCache<CacheKey, CloseableImage> memoryCache3 = this.mPrefetchImgBitmapMemoryCache;
        if (memoryCache3 != null) {
            memoryCache3.removeAll(interfaceC1885200z35);
        }
        this.mEncodedMemoryCache.removeAll(interfaceC1885200z35);
    }

    public DataSource<Boolean> isInDiskCache(ImageRequest imageRequest) {
        CacheKey encodedCacheKey = this.mCacheKeyFactory.getEncodedCacheKey(imageRequest, null);
        C1884880z2Z c1884880z2Z = new C1884880z2Z();
        this.mMainBufferedDiskCache.contains(encodedCacheKey).continueWithTask(new AContinuationS317S0200000_37(this, encodedCacheKey, 4)).continueWithTask(new AContinuationS191S0300000_37(this, imageRequest, encodedCacheKey, 0)).continueWith(new AContinuationS682S0100000_37(c1884880z2Z, 0));
        return c1884880z2Z;
    }

    public CloseableReference<CloseableImage> getCachedImage(CacheKey cacheKey) {
        CloseableReference<CloseableImage> closeableReference;
        MemoryCache<CacheKey, CloseableImage> memoryCache = this.mBitmapMemoryCache;
        if (memoryCache == null || cacheKey == null) {
            return null;
        }
        MemoryCache<CacheKey, CloseableImage> memoryCache2 = this.mBigImgBitmapMemoryCache;
        MemoryCache<CacheKey, CloseableImage> memoryCache3 = this.mPrefetchImgBitmapMemoryCache;
        if (((ImagePipelineFactory.getInstance().isEnableBigImgCache() && memoryCache2 != null && (closeableReference = memoryCache2.get(cacheKey)) != null) || (closeableReference = memoryCache.get(cacheKey)) != null || (ImagePipelineFactory.getInstance().isSplitPrefetchCache() && memoryCache3 != null && (closeableReference = memoryCache3.get(cacheKey)) != null)) && !closeableReference.get().getQualityInfo().isOfFullQuality()) {
            closeableReference.close();
            return null;
        }
        return closeableReference;
    }

    public boolean isInBitmapMemoryCache(ImageRequest imageRequest) {
        MemoryCache<CacheKey, CloseableImage> memoryCache;
        MemoryCache<CacheKey, CloseableImage> memoryCache2;
        if (imageRequest == null) {
            return false;
        }
        CacheKey bitmapCacheKey = this.mCacheKeyFactory.getBitmapCacheKey(imageRequest, null);
        CloseableReference<CloseableImage> closeableReference = this.mBitmapMemoryCache.get(bitmapCacheKey);
        if (closeableReference == null && ((!ImagePipelineFactory.getInstance().isEnableBigImgCache() || (memoryCache2 = this.mBigImgBitmapMemoryCache) == null || (closeableReference = memoryCache2.get(bitmapCacheKey)) == null) && ImagePipelineFactory.getInstance().isSplitPrefetchCache() && (memoryCache = this.mPrefetchImgBitmapMemoryCache) != null)) {
            closeableReference = memoryCache.get(bitmapCacheKey);
        }
        try {
            return CloseableReference.isValid(closeableReference);
        } finally {
            CloseableReference.closeSafely(closeableReference);
        }
    }

    public boolean isInDiskCacheSync(ImageRequest imageRequest) {
        BufferedDiskCache bufferedDiskCache;
        CacheKey encodedCacheKey = this.mCacheKeyFactory.getEncodedCacheKey(imageRequest, null);
        int i = C1885280z3D.LIZ[imageRequest.getCacheChoice().ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3 && !isCustomCacheMapNullOrEmpty() && (bufferedDiskCache = this.mCustomImageBufferedDiskCacheMap.get(imageRequest.getCustomCacheName())) != null) {
                    return bufferedDiskCache.diskCheckSync(encodedCacheKey);
                }
                return false;
            }
            return this.mSmallImageBufferedDiskCache.diskCheckSync(encodedCacheKey);
        }
        return this.mMainBufferedDiskCache.diskCheckSync(encodedCacheKey);
    }

    public DataSource<CloseableReference<PooledByteBuffer>> fetchEncodedImage(ImageRequest imageRequest, Object obj) {
        return fetchEncodedImage(imageRequest, obj, null);
    }

    public DataSource<CloseableReference<CloseableImage>> fetchImageFromBitmapCache(ImageRequest imageRequest, Object obj) {
        return fetchDecodedImage(imageRequest, obj, ImageRequest.RequestLevel.BITMAP_MEMORY_CACHE);
    }

    public Supplier<DataSource<CloseableReference<PooledByteBuffer>>> getEncodedImageDataSourceSupplier(final ImageRequest imageRequest, final Object obj) {
        return new Supplier<DataSource<CloseableReference<PooledByteBuffer>>>() { // from class: X.0z1z
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.facebook.common.internal.Supplier
            public DataSource<CloseableReference<PooledByteBuffer>> get() {
                return this.LIZJ.fetchEncodedImage(imageRequest, obj);
            }

            public String toString() {
                Objects.ToStringHelper stringHelper = Objects.toStringHelper(this);
                stringHelper.add("uri", imageRequest.getSourceUri());
                return stringHelper.toString();
            }
        };
    }

    public DataSource<Void> com_facebook_imagepipeline_core_ImagePipeline__prefetchToDiskCache$___twin___(ImageRequest imageRequest, Object obj) {
        return prefetchToDiskCache(imageRequest, obj, getPriority(imageRequest));
    }

    public DataSource<CloseableReference<CloseableImage>> fetchDecodedImage(ImageRequest imageRequest, Object obj) {
        return fetchDecodedImage(imageRequest, obj, ImageRequest.RequestLevel.FULL_FETCH);
    }

    public boolean isInDiskCacheSync(Uri uri, ImageRequest.CacheChoice cacheChoice) {
        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(uri);
        imageRequestBuilderNewBuilderWithSource.setCacheChoice(cacheChoice);
        return isInDiskCacheSync(imageRequestBuilderNewBuilderWithSource.build());
    }

    public void clearCustomDiskCacheByTimestamp(String str, long j) {
        BufferedDiskCache bufferedDiskCache;
        this.mSmallImageBufferedDiskCache.clearByTimestamp(j);
        if (!isCustomCacheMapNullOrEmpty() && (bufferedDiskCache = this.mCustomImageBufferedDiskCacheMap.get(str)) != null) {
            bufferedDiskCache.clearByTimestamp(j);
        }
    }

    public CacheKey getCacheKey(ImageRequest imageRequest, Object obj) {
        CacheKeyFactory cacheKeyFactory = this.mCacheKeyFactory;
        if (cacheKeyFactory != null && imageRequest != null) {
            if (imageRequest.getPostprocessor() != null) {
                return cacheKeyFactory.getPostprocessedBitmapCacheKey(imageRequest, obj);
            }
            return cacheKeyFactory.getBitmapCacheKey(imageRequest, obj);
        }
        return null;
    }

    public RequestListener getRequestListenerForRequest(ImageRequest imageRequest, RequestListener requestListener) {
        if (requestListener == null) {
            if (imageRequest.getRequestListener() == null) {
                return this.mRequestListener;
            }
            return new C1885130z2y(this.mRequestListener, imageRequest.getRequestListener());
        }
        if (imageRequest.getRequestListener() == null) {
            return new C1885130z2y(this.mRequestListener, requestListener);
        }
        return new C1885130z2y(this.mRequestListener, requestListener, imageRequest.getRequestListener());
    }

    public DataSource<Void> prefetchToBitmapCache(ImageRequest imageRequest, Object obj) {
        InterfaceC1887230z6M<Void> decodedImagePrefetchProducerSequence;
        if (!this.mIsPrefetchEnabledSupplier.get().booleanValue()) {
            return C1880780yvx.LIZ(PREFETCH_EXCEPTION);
        }
        try {
            if (this.mSuppressBitmapPrefetchingSupplier.get().booleanValue()) {
                decodedImagePrefetchProducerSequence = this.mProducerSequenceFactory.getEncodedImagePrefetchProducerSequence(imageRequest);
            } else {
                decodedImagePrefetchProducerSequence = this.mProducerSequenceFactory.getDecodedImagePrefetchProducerSequence(imageRequest);
            }
            return submitPrefetchRequest(decodedImagePrefetchProducerSequence, imageRequest, ImageRequest.RequestLevel.FULL_FETCH, obj, getPriority(imageRequest));
        } catch (Exception e) {
            return C1880780yvx.LIZ(e);
        }
    }

    public DataSource<CloseableReference<CloseableImage>> fetchDecodedImage(ImageRequest imageRequest, Object obj, RequestListener requestListener) {
        return fetchDecodedImage(imageRequest, obj, ImageRequest.RequestLevel.FULL_FETCH, requestListener);
    }

    public Supplier<DataSource<CloseableReference<CloseableImage>>> getDataSourceSupplier(final ImageRequest imageRequest, final Object obj, final ImageRequest.RequestLevel requestLevel) {
        return new Supplier<DataSource<CloseableReference<CloseableImage>>>() { // from class: X.0z21
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.facebook.common.internal.Supplier
            public DataSource<CloseableReference<CloseableImage>> get() {
                return this.LIZLLL.fetchDecodedImage(imageRequest, obj, requestLevel);
            }

            public String toString() {
                Objects.ToStringHelper stringHelper = Objects.toStringHelper(this);
                stringHelper.add("uri", imageRequest.getSourceUri());
                return stringHelper.toString();
            }
        };
    }

    public DataSource<CloseableReference<CloseableImage>> fetchDecodedImage(ImageRequest imageRequest, Object obj, ImageRequest.RequestLevel requestLevel) {
        return fetchDecodedImage(imageRequest, obj, requestLevel, null);
    }

    public static DataSource com_facebook_imagepipeline_core_ImagePipeline_com_ss_android_ugc_aweme_lancet_ImageCacheLancet_prefetchToDiskCache(ImagePipeline imagePipeline, ImageRequest imageRequest, Object obj) {
        if (!Lego.INSTANCE.isBootFinish()) {
            ConcurrentHashMap<String, Boolean> concurrentHashMap = ImageCacheLancet.cacheMap;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(imageRequest.getSourceUri().getScheme());
            sb.append("://");
            sb.append(imageRequest.getSourceUri().getPath());
            concurrentHashMap.put(StringBuilderCache.release(sb), Boolean.TRUE);
        }
        return imagePipeline.com_facebook_imagepipeline_core_ImagePipeline__prefetchToDiskCache$___twin___(imageRequest, obj);
    }

    public DataSource<Void> com_facebook_imagepipeline_core_ImagePipeline__prefetchToDiskCache$___twin___(ImageRequest imageRequest, Object obj, Priority priority) {
        if (!this.mIsPrefetchEnabledSupplier.get().booleanValue()) {
            return C1880780yvx.LIZ(PREFETCH_EXCEPTION);
        }
        try {
            return submitPrefetchRequest(this.mProducerSequenceFactory.getEncodedImagePrefetchProducerSequence(imageRequest), imageRequest, ImageRequest.RequestLevel.FULL_FETCH, obj, priority);
        } catch (Exception e) {
            return C1880780yvx.LIZ(e);
        }
    }

    public DataSource<CloseableReference<PooledByteBuffer>> fetchEncodedImage(ImageRequest imageRequest, Object obj, RequestListener requestListener) {
        ImageRequest imageRequestBuild = imageRequest;
        Preconditions.checkNotNull(imageRequestBuild.getSourceUri());
        try {
            InterfaceC1887230z6M<CloseableReference<PooledByteBuffer>> encodedImageProducerSequence = this.mProducerSequenceFactory.getEncodedImageProducerSequence(imageRequestBuild);
            if (imageRequestBuild.getResizeOptions() != null) {
                ImageRequestBuilder imageRequestBuilderFromRequest = ImageRequestBuilder.fromRequest(imageRequestBuild);
                imageRequestBuilderFromRequest.setResizeOptions(null);
                imageRequestBuild = imageRequestBuilderFromRequest.build();
            }
            return submitFetchRequest(encodedImageProducerSequence, imageRequestBuild, ImageRequest.RequestLevel.FULL_FETCH, obj, requestListener);
        } catch (Exception e) {
            return C1880780yvx.LIZ(e);
        }
    }

    public Supplier<DataSource<CloseableReference<CloseableImage>>> getDataSourceSupplier(final ImageRequest imageRequest, final Object obj, final ImageRequest.RequestLevel requestLevel, final RequestListener requestListener) {
        return new Supplier<DataSource<CloseableReference<CloseableImage>>>() { // from class: X.0z20
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.facebook.common.internal.Supplier
            public DataSource<CloseableReference<CloseableImage>> get() {
                return this.LJ.fetchDecodedImage(imageRequest, obj, requestLevel, requestListener);
            }

            public String toString() {
                Objects.ToStringHelper stringHelper = Objects.toStringHelper(this);
                stringHelper.add("uri", imageRequest.getSourceUri());
                return stringHelper.toString();
            }
        };
    }

    public static DataSource com_facebook_imagepipeline_core_ImagePipeline_com_ss_android_ugc_aweme_lancet_FrescoLancet_prefetchToDiskCache(ImagePipeline imagePipeline, ImageRequest imageRequest, Object obj, Priority priority) {
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return imagePipeline.com_facebook_imagepipeline_core_ImagePipeline__prefetchToDiskCache$___twin___(imageRequest, obj, priority);
        }
        boolean z = C1885260z3B.LIZ;
        if (C1885260z3B.LIZ) {
            try {
                FrescoLancet.sDiskCacheEnabledField.setBoolean(imageRequest, true);
                FrescoLancet.sMemoryCacheEnabledField.setBoolean(imageRequest, true);
            } catch (Throwable th) {
                ALog.e("FrescoLancet", "prefetchToDiskCache error", th);
            }
        }
        return imagePipeline.com_facebook_imagepipeline_core_ImagePipeline__prefetchToDiskCache$___twin___(imageRequest, obj, priority);
    }

    public DataSource<CloseableReference<CloseableImage>> fetchDecodedImage(ImageRequest imageRequest, Object obj, ImageRequest.RequestLevel requestLevel, RequestListener requestListener) {
        return fetchDecodedImage(imageRequest, obj, requestLevel, requestListener, getPriority(imageRequest));
    }

    private <T> DataSource<CloseableReference<T>> submitFetchRequest(InterfaceC1887230z6M<CloseableReference<T>> interfaceC1887230z6M, ImageRequest imageRequest, ImageRequest.RequestLevel requestLevel, Object obj, RequestListener requestListener) {
        return submitFetchRequest(interfaceC1887230z6M, imageRequest, requestLevel, obj, requestListener, getPriority(imageRequest));
    }

    private DataSource<Void> submitPrefetchRequest(InterfaceC1887230z6M<Void> interfaceC1887230z6M, ImageRequest imageRequest, ImageRequest.RequestLevel requestLevel, Object obj, Priority priority) {
        RequestListener requestListenerForRequest = getRequestListenerForRequest(imageRequest, null);
        if (imageRequest != null) {
            try {
                imageRequest.setPrefetchMark(true);
            } catch (Exception e) {
                return C1880780yvx.LIZ(e);
            }
        }
        return C1885180z33.create(interfaceC1887230z6M, new C1887420z6f(imageRequest, generateUniqueFutureId(), requestListenerForRequest, obj, ImageRequest.RequestLevel.getMax(imageRequest.getLowestPermittedRequestLevel(), requestLevel), true, false, Priority.getLowerPriority(priority, Priority.MEDIUM)), requestListenerForRequest);
    }

    public DataSource<CloseableReference<CloseableImage>> fetchDecodedImage(ImageRequest imageRequest, Object obj, ImageRequest.RequestLevel requestLevel, RequestListener requestListener, Priority priority) {
        try {
            return submitFetchRequest(this.mProducerSequenceFactory.getDecodedImageProducerSequence(imageRequest), imageRequest, requestLevel, obj, requestListener, priority);
        } catch (Exception e) {
            return C1880780yvx.LIZ(e);
        }
    }

    private <T> DataSource<CloseableReference<T>> submitFetchRequest(InterfaceC1887230z6M<CloseableReference<T>> interfaceC1887230z6M, ImageRequest imageRequest, ImageRequest.RequestLevel requestLevel, Object obj, RequestListener requestListener, Priority priority) {
        boolean z;
        if (C2399681Iq3.isTracing()) {
            C2399681Iq3.beginSection("ImagePipeline#submitFetchRequest");
        }
        RequestListener requestListenerForRequest = getRequestListenerForRequest(imageRequest, requestListener);
        try {
            try {
                ImageRequest.RequestLevel max = ImageRequest.RequestLevel.getMax(imageRequest.getLowestPermittedRequestLevel(), requestLevel);
                String strGenerateUniqueFutureId = generateUniqueFutureId();
                boolean zIsPrefetch = imageRequest.isPrefetch();
                if (!imageRequest.getProgressiveRenderingEnabled() && !imageRequest.getProgressiveRenderingAnimatedEnabled() && UriUtil.isNetworkUri(imageRequest.getSourceUri())) {
                    z = false;
                } else {
                    z = true;
                }
                DataSource<CloseableReference<T>> dataSourceCreate = C1885170z32.create(interfaceC1887230z6M, new C1887420z6f(imageRequest, strGenerateUniqueFutureId, requestListenerForRequest, obj, max, zIsPrefetch, z, priority), requestListenerForRequest);
                if (C2399681Iq3.isTracing()) {
                    C2399681Iq3.endSection();
                }
                return dataSourceCreate;
            } catch (Exception e) {
                C1884880z2Z c1884880z2ZLIZ = C1880780yvx.LIZ(e);
                if (C2399681Iq3.isTracing()) {
                    C2399681Iq3.endSection();
                }
                return c1884880z2ZLIZ;
            }
        } catch (Throwable th) {
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.endSection();
            }
            throw th;
        }
    }

    public ImagePipeline(C1888010z7c c1888010z7c, Set<RequestListener> set, Supplier<Boolean> supplier, MemoryCache<CacheKey, CloseableImage> memoryCache, MemoryCache<CacheKey, Bitmap> memoryCache2, MemoryCache<CacheKey, PooledByteBuffer> memoryCache3, BufferedDiskCache bufferedDiskCache, BufferedDiskCache bufferedDiskCache2, HashMap<String, BufferedDiskCache> map, CacheKeyFactory cacheKeyFactory, ThreadHandoffProducerQueue threadHandoffProducerQueue, Supplier<Boolean> supplier2, Supplier<Boolean> supplier3) {
        this(c1888010z7c, set, supplier, memoryCache, null, memoryCache2, memoryCache3, bufferedDiskCache, bufferedDiskCache2, map, cacheKeyFactory, threadHandoffProducerQueue, supplier2, supplier3);
    }

    public ImagePipeline(C1888010z7c c1888010z7c, Set<RequestListener> set, Supplier<Boolean> supplier, MemoryCache<CacheKey, CloseableImage> memoryCache, MemoryCache<CacheKey, CloseableImage> memoryCache2, MemoryCache<CacheKey, Bitmap> memoryCache3, MemoryCache<CacheKey, PooledByteBuffer> memoryCache4, BufferedDiskCache bufferedDiskCache, BufferedDiskCache bufferedDiskCache2, HashMap<String, BufferedDiskCache> map, CacheKeyFactory cacheKeyFactory, ThreadHandoffProducerQueue threadHandoffProducerQueue, Supplier<Boolean> supplier2, Supplier<Boolean> supplier3) {
        InstrumentedMemoryCache<CacheKey, CloseableImage> bigImgBitmapMemoryCache;
        this.mIdCounter = new AtomicLong();
        this.mProducerSequenceFactory = c1888010z7c;
        this.mRequestListener = new C1885130z2y(set);
        this.mIsPrefetchEnabledSupplier = supplier;
        this.mBitmapMemoryCache = memoryCache;
        if (ImagePipelineFactory.getInstance().isEnableBigImgCache()) {
            bigImgBitmapMemoryCache = ImagePipelineFactory.getInstance().getBigImgBitmapMemoryCache();
        } else {
            bigImgBitmapMemoryCache = null;
        }
        this.mBigImgBitmapMemoryCache = bigImgBitmapMemoryCache;
        this.mPrefetchImgBitmapMemoryCache = ImagePipelineFactory.getInstance().isSplitPrefetchCache() ? ImagePipelineFactory.getInstance().getPrefetchImgBitmapMemoryCache() : null;
        this.mAnimBitmapMemoryCache = memoryCache2;
        this.mAnimatedHeifFrameMemoryCache = memoryCache3;
        this.mEncodedMemoryCache = memoryCache4;
        this.mMainBufferedDiskCache = bufferedDiskCache;
        this.mSmallImageBufferedDiskCache = bufferedDiskCache2;
        this.mCustomImageBufferedDiskCacheMap = map;
        this.mCacheKeyFactory = cacheKeyFactory;
        this.mThreadHandoffProducerQueue = threadHandoffProducerQueue;
        this.mSuppressBitmapPrefetchingSupplier = supplier2;
        this.mLazyDataSource = supplier3;
        this.webpOptSwitch = new C1884990z2k();
    }
}
