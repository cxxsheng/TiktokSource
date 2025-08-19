package com.facebook.imagepipeline.core;

import X.C1889540zA5;
import X.C1890150zB4;
import X.InterfaceC1886110z4Y;
import X.InterfaceC1887790z7G;
import X.InterfaceC1888400z8F;
import X.InterfaceC1888980z9B;
import X.InterfaceC1889020z9F;
import X.InterfaceC1889190z9W;
import X.InterfaceC1890140zB3;
import X.InterfaceC1890420zBV;
import android.content.Context;
import android.graphics.Bitmap;
import com.facebook.cache.disk.DiskCacheConfig;
import com.facebook.common.internal.Supplier;
import com.facebook.imagepipeline.bitmaps.PlatformBitmapFactory;
import com.facebook.imagepipeline.cache.CacheKeyFactory;
import com.facebook.imagepipeline.cache.MemoryCacheParams;
import com.facebook.imagepipeline.decoder.ImageDecoderConfig;
import com.facebook.imagepipeline.listener.RequestListener;
import com.facebook.imagepipeline.producers.FetchState;
import com.facebook.imagepipeline.producers.NetworkFetcher;
import java.util.HashMap;
import java.util.Set;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes32.dex */
public final class ImagePipelineConfigLazySet {
    public static final /* synthetic */ KProperty[] LJJJJI;
    public final InterfaceC1890140zB3 LIZ = C1890150zB4.lazySet(AFLambdaS335S0000000_37.get$arr$(303));
    public final InterfaceC1890140zB3 LIZIZ = C1890150zB4.lazySet(AFLambdaS335S0000000_37.get$arr$(304));
    public final InterfaceC1890140zB3 LIZJ = C1890150zB4.lazySet(AFLambdaS335S0000000_37.get$arr$(298));
    public final InterfaceC1890140zB3 LIZLLL = C1890150zB4.lazySet(AFLambdaS335S0000000_37.get$arr$(305));
    public final InterfaceC1890140zB3 LJ = C1890150zB4.lazySet(AFLambdaS335S0000000_37.get$arr$(306));
    public final InterfaceC1890140zB3 LJFF = C1890150zB4.lazySet(AFLambdaS335S0000000_37.get$arr$(307));
    public final InterfaceC1890140zB3 LJI = C1890150zB4.lazySet(AFLambdaS335S0000000_37.get$arr$(310));
    public final InterfaceC1890140zB3 LJII = C1890150zB4.lazySet(AFLambdaS335S0000000_37.get$arr$(316));
    public final InterfaceC1890140zB3 LJIIIIZZ = C1890150zB4.lazySet(AFLambdaS335S0000000_37.get$arr$(314));
    public final InterfaceC1890140zB3 LJIIIZ = C1890150zB4.lazySet(AFLambdaS335S0000000_37.get$arr$(315));
    public final InterfaceC1890140zB3 LJIIJ = C1890150zB4.lazySet(AFLambdaS335S0000000_37.get$arr$(318));
    public final InterfaceC1890140zB3 LJIIJJI = C1890150zB4.lazySet(AFLambdaS335S0000000_37.get$arr$(319));
    public final InterfaceC1890140zB3 LJIIL = C1890150zB4.lazySet(AFLambdaS335S0000000_37.get$arr$(322));
    public final InterfaceC1890140zB3 LJIILIIL = C1890150zB4.lazySet(AFLambdaS335S0000000_37.get$arr$(323));
    public final InterfaceC1890140zB3 LJIILJJIL = C1890150zB4.lazySet(AFLambdaS335S0000000_37.get$arr$(324));
    public final InterfaceC1890140zB3 LJIILL = C1890150zB4.lazySet(AFLambdaS335S0000000_37.get$arr$(326));
    public final InterfaceC1890140zB3 LJIILLIIL = C1890150zB4.lazySet(AFLambdaS335S0000000_37.get$arr$(328));
    public final InterfaceC1890140zB3 LJIIZILJ = C1890150zB4.lazySet(AFLambdaS335S0000000_37.get$arr$(327));
    public final InterfaceC1890140zB3 LJIJ = C1890150zB4.lazySet(AFLambdaS335S0000000_37.get$arr$(329));
    public final InterfaceC1890140zB3 LJIJI = C1890150zB4.lazySet(AFLambdaS335S0000000_37.get$arr$(317));
    public final InterfaceC1890140zB3 LJIJJ = C1890150zB4.lazySet(AFLambdaS335S0000000_37.get$arr$(330));
    public final InterfaceC1890140zB3 LJIJJLI = C1890150zB4.lazySet(AFLambdaS335S0000000_37.get$arr$(331));
    public final InterfaceC1890140zB3 LJIL = C1890150zB4.lazySet(AFLambdaS335S0000000_37.get$arr$(333));
    public final InterfaceC1890140zB3 LJJ = C1890150zB4.lazySet(AFLambdaS335S0000000_37.get$arr$(334));
    public final InterfaceC1890140zB3 LJJI = C1890150zB4.lazySet(AFLambdaS335S0000000_37.get$arr$(335));
    public final InterfaceC1890140zB3 LJJIFFI = C1890150zB4.lazySet(AFLambdaS335S0000000_37.get$arr$(338));
    public final InterfaceC1890140zB3 LJJII = C1890150zB4.lazySet(AFLambdaS335S0000000_37.get$arr$(320));
    public final InterfaceC1890140zB3 LJJIII = C1890150zB4.lazySet(AFLambdaS335S0000000_37.get$arr$(321));
    public final InterfaceC1890140zB3 LJJIIJ = C1890150zB4.lazySet(AFLambdaS335S0000000_37.get$arr$(325));
    public final InterfaceC1890140zB3 LJJIIJZLJL = C1890150zB4.lazySet(AFLambdaS335S0000000_37.get$arr$(299));
    public final InterfaceC1890140zB3 LJJIIZ = C1890150zB4.lazySet(AFLambdaS335S0000000_37.get$arr$(337));
    public final InterfaceC1890140zB3 LJJIIZI = C1890150zB4.lazySet(AFLambdaS335S0000000_37.get$arr$(300));
    public final InterfaceC1890140zB3 LJJIJ = C1890150zB4.lazySet(AFLambdaS335S0000000_37.get$arr$(309));
    public final InterfaceC1890140zB3 LJJIJIIJI = C1890150zB4.lazySet(AFLambdaS335S0000000_37.get$arr$(308));
    public final InterfaceC1890140zB3 LJJIJIIJIL = C1890150zB4.lazySet(AFLambdaS335S0000000_37.get$arr$(340));
    public final InterfaceC1890140zB3 LJJIJIL = C1890150zB4.lazySet(AFLambdaS335S0000000_37.get$arr$(341));
    public final InterfaceC1890140zB3 LJJIJL = C1890150zB4.lazySet(AFLambdaS335S0000000_37.get$arr$(311));
    public final InterfaceC1890140zB3 LJJIJLIJ = C1890150zB4.lazySet(AFLambdaS335S0000000_37.get$arr$(301));
    public final InterfaceC1890140zB3 LJJIL = C1890150zB4.lazySet(AFLambdaS335S0000000_37.get$arr$(313));
    public final InterfaceC1890140zB3 LJJIZ = C1890150zB4.lazySet(AFLambdaS335S0000000_37.get$arr$(332));
    public final InterfaceC1890140zB3 LJJJ = C1890150zB4.lazySet(AFLambdaS335S0000000_37.get$arr$(302));
    public final InterfaceC1890140zB3 LJJJI = C1890150zB4.lazySet(AFLambdaS335S0000000_37.get$arr$(336));
    public final InterfaceC1890140zB3 LJJJIL = C1890150zB4.lazySet(AFLambdaS335S0000000_37.get$arr$(312));
    public final InterfaceC1890140zB3 LJJJJ = C1890150zB4.lazySet(AFLambdaS335S0000000_37.get$arr$(339));

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(ImagePipelineConfigLazySet.class), "mBitmapConfig", "getMBitmapConfig()Landroid/graphics/Bitmap$Config;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(ImagePipelineConfigLazySet.class), "mBitmapMemoryCacheParamsSupplier", "getMBitmapMemoryCacheParamsSupplier()Lcom/facebook/common/internal/Supplier;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        MutablePropertyReference1Impl mutablePropertyReference1Impl3 = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(ImagePipelineConfigLazySet.class), "mAnimBitmapMemoryCacheParamsSupplier", "getMAnimBitmapMemoryCacheParamsSupplier()Lcom/facebook/common/internal/Supplier;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl3);
        MutablePropertyReference1Impl mutablePropertyReference1Impl4 = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(ImagePipelineConfigLazySet.class), "mBitmapMemoryCacheTrimStrategy", "getMBitmapMemoryCacheTrimStrategy()Lcom/facebook/imagepipeline/cache/CountingMemoryCache$CacheTrimStrategy;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl4);
        MutablePropertyReference1Impl mutablePropertyReference1Impl5 = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(ImagePipelineConfigLazySet.class), "mCacheKeyFactory", "getMCacheKeyFactory()Lcom/facebook/imagepipeline/cache/CacheKeyFactory;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl5);
        MutablePropertyReference1Impl mutablePropertyReference1Impl6 = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(ImagePipelineConfigLazySet.class), "mContext", "getMContext()Landroid/content/Context;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl6);
        MutablePropertyReference1Impl mutablePropertyReference1Impl7 = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(ImagePipelineConfigLazySet.class), "mDownsampleEnabled", "getMDownsampleEnabled()Ljava/lang/Boolean;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl7);
        MutablePropertyReference1Impl mutablePropertyReference1Impl8 = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(ImagePipelineConfigLazySet.class), "mFileCacheFactory", "getMFileCacheFactory()Lcom/facebook/imagepipeline/core/FileCacheFactory;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl8);
        MutablePropertyReference1Impl mutablePropertyReference1Impl9 = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(ImagePipelineConfigLazySet.class), "mEncodedMemoryCacheParamsSupplier", "getMEncodedMemoryCacheParamsSupplier()Lcom/facebook/common/internal/Supplier;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl9);
        MutablePropertyReference1Impl mutablePropertyReference1Impl10 = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(ImagePipelineConfigLazySet.class), "mExecutorSupplier", "getMExecutorSupplier()Lcom/facebook/imagepipeline/core/ExecutorSupplier;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl10);
        MutablePropertyReference1Impl mutablePropertyReference1Impl11 = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(ImagePipelineConfigLazySet.class), "mImageCacheStatsTracker", "getMImageCacheStatsTracker()Lcom/facebook/imagepipeline/cache/ImageCacheStatsTracker;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl11);
        MutablePropertyReference1Impl mutablePropertyReference1Impl12 = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(ImagePipelineConfigLazySet.class), "mImageDecoder", "getMImageDecoder()Lcom/facebook/imagepipeline/decoder/ImageDecoder;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl12);
        MutablePropertyReference1Impl mutablePropertyReference1Impl13 = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(ImagePipelineConfigLazySet.class), "mImageTranscoderFactory", "getMImageTranscoderFactory()Lcom/facebook/imagepipeline/transcoder/ImageTranscoderFactory;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl13);
        MutablePropertyReference1Impl mutablePropertyReference1Impl14 = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(ImagePipelineConfigLazySet.class), "mImageTranscoderType", "getMImageTranscoderType()Ljava/lang/Integer;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl14);
        MutablePropertyReference1Impl mutablePropertyReference1Impl15 = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(ImagePipelineConfigLazySet.class), "mIsPrefetchEnabledSupplier", "getMIsPrefetchEnabledSupplier()Lcom/facebook/common/internal/Supplier;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl15);
        MutablePropertyReference1Impl mutablePropertyReference1Impl16 = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(ImagePipelineConfigLazySet.class), "mMainDiskCacheConfig", "getMMainDiskCacheConfig()Lcom/facebook/cache/disk/DiskCacheConfig;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl16);
        MutablePropertyReference1Impl mutablePropertyReference1Impl17 = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(ImagePipelineConfigLazySet.class), "mMemoryTrimmableRegistry", "getMMemoryTrimmableRegistry()Lcom/facebook/common/memory/MemoryTrimmableRegistry;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl17);
        MutablePropertyReference1Impl mutablePropertyReference1Impl18 = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(ImagePipelineConfigLazySet.class), "mMemoryChunkType", "getMMemoryChunkType()Ljava/lang/Integer;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl18);
        MutablePropertyReference1Impl mutablePropertyReference1Impl19 = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(ImagePipelineConfigLazySet.class), "mNetworkFetcher", "getMNetworkFetcher()Lcom/facebook/imagepipeline/producers/NetworkFetcher;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl19);
        MutablePropertyReference1Impl mutablePropertyReference1Impl20 = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(ImagePipelineConfigLazySet.class), "mHttpNetworkTimeout", "getMHttpNetworkTimeout()Ljava/lang/Integer;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl20);
        MutablePropertyReference1Impl mutablePropertyReference1Impl21 = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(ImagePipelineConfigLazySet.class), "mPlatformBitmapFactory", "getMPlatformBitmapFactory()Lcom/facebook/imagepipeline/bitmaps/PlatformBitmapFactory;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl21);
        MutablePropertyReference1Impl mutablePropertyReference1Impl22 = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(ImagePipelineConfigLazySet.class), "mPoolFactory", "getMPoolFactory()Lcom/facebook/imagepipeline/memory/PoolFactory;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl22);
        MutablePropertyReference1Impl mutablePropertyReference1Impl23 = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(ImagePipelineConfigLazySet.class), "mProgressiveJpegConfig", "getMProgressiveJpegConfig()Lcom/facebook/imagepipeline/decoder/ProgressiveJpegConfig;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl23);
        MutablePropertyReference1Impl mutablePropertyReference1Impl24 = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(ImagePipelineConfigLazySet.class), "mRequestListeners", "getMRequestListeners()Ljava/util/Set;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl24);
        MutablePropertyReference1Impl mutablePropertyReference1Impl25 = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(ImagePipelineConfigLazySet.class), "mResizeAndRotateEnabledForNetwork", "getMResizeAndRotateEnabledForNetwork()Ljava/lang/Boolean;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl25);
        MutablePropertyReference1Impl mutablePropertyReference1Impl26 = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(ImagePipelineConfigLazySet.class), "mSmallImageDiskCacheConfig", "getMSmallImageDiskCacheConfig()Lcom/facebook/cache/disk/DiskCacheConfig;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl26);
        MutablePropertyReference1Impl mutablePropertyReference1Impl27 = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(ImagePipelineConfigLazySet.class), "mImageDecoderConfig", "getMImageDecoderConfig()Lcom/facebook/imagepipeline/decoder/ImageDecoderConfig;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl27);
        MutablePropertyReference1Impl mutablePropertyReference1Impl28 = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(ImagePipelineConfigLazySet.class), "mImagePipelineExperiments", "getMImagePipelineExperiments()Lcom/facebook/imagepipeline/core/ImagePipelineExperiments;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl28);
        MutablePropertyReference1Impl mutablePropertyReference1Impl29 = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(ImagePipelineConfigLazySet.class), "mIsSplitMemCache", "getMIsSplitMemCache()Ljava/lang/Boolean;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl29);
        MutablePropertyReference1Impl mutablePropertyReference1Impl30 = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(ImagePipelineConfigLazySet.class), "mAnimatedHeifIndividualCacheEnabled", "getMAnimatedHeifIndividualCacheEnabled()Ljava/lang/Boolean;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl30);
        MutablePropertyReference1Impl mutablePropertyReference1Impl31 = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(ImagePipelineConfigLazySet.class), "mShowHeifDebugLog", "getMShowHeifDebugLog()Ljava/lang/Boolean;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl31);
        MutablePropertyReference1Impl mutablePropertyReference1Impl32 = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(ImagePipelineConfigLazySet.class), "mAnimatedHeifIndividualCacheForImageRequestEnabled", "getMAnimatedHeifIndividualCacheForImageRequestEnabled()Ljava/lang/Boolean;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl32);
        MutablePropertyReference1Impl mutablePropertyReference1Impl33 = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(ImagePipelineConfigLazySet.class), "mDiskCacheEnabled", "getMDiskCacheEnabled()Ljava/lang/Boolean;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl33);
        MutablePropertyReference1Impl mutablePropertyReference1Impl34 = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(ImagePipelineConfigLazySet.class), "mCustomImageDiskCacheConfigMap", "getMCustomImageDiskCacheConfigMap()Ljava/util/HashMap;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl34);
        MutablePropertyReference1Impl mutablePropertyReference1Impl35 = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(ImagePipelineConfigLazySet.class), "mWasImmediate", "getMWasImmediate()Ljava/lang/Boolean;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl35);
        MutablePropertyReference1Impl mutablePropertyReference1Impl36 = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(ImagePipelineConfigLazySet.class), "useSingleImageRequest", "getUseSingleImageRequest()Ljava/lang/Boolean;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl36);
        MutablePropertyReference1Impl mutablePropertyReference1Impl37 = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(ImagePipelineConfigLazySet.class), "mEnableBigImgCache", "getMEnableBigImgCache()Ljava/lang/Boolean;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl37);
        MutablePropertyReference1Impl mutablePropertyReference1Impl38 = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(ImagePipelineConfigLazySet.class), "mBigImgBitmapMemoryCacheParamsSupplier", "getMBigImgBitmapMemoryCacheParamsSupplier()Lcom/facebook/common/internal/Supplier;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl38);
        MutablePropertyReference1Impl mutablePropertyReference1Impl39 = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(ImagePipelineConfigLazySet.class), "mEnablePrefetchImgCache", "getMEnablePrefetchImgCache()Ljava/lang/Boolean;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl39);
        MutablePropertyReference1Impl mutablePropertyReference1Impl40 = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(ImagePipelineConfigLazySet.class), "mPrefetchImgBitmapMemoryCacheParamsSupplier", "getMPrefetchImgBitmapMemoryCacheParamsSupplier()Lcom/facebook/common/internal/Supplier;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl40);
        MutablePropertyReference1Impl mutablePropertyReference1Impl41 = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(ImagePipelineConfigLazySet.class), "mBigImgSizeLimit", "getMBigImgSizeLimit()Ljava/lang/Long;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl41);
        MutablePropertyReference1Impl mutablePropertyReference1Impl42 = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(ImagePipelineConfigLazySet.class), "mRetainPreviousImage", "getMRetainPreviousImage()Ljava/lang/Boolean;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl42);
        MutablePropertyReference1Impl mutablePropertyReference1Impl43 = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(ImagePipelineConfigLazySet.class), "mEnableNewLocalVideoThumbnailOpt", "getMEnableNewLocalVideoThumbnailOpt()Ljava/lang/Boolean;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl43);
        MutablePropertyReference1Impl mutablePropertyReference1Impl44 = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(ImagePipelineConfigLazySet.class), "mUseOptHeifBitmap", "getMUseOptHeifBitmap()Ljava/lang/Boolean;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl44);
        LJJJJI = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2, mutablePropertyReference1Impl3, mutablePropertyReference1Impl4, mutablePropertyReference1Impl5, mutablePropertyReference1Impl6, mutablePropertyReference1Impl7, mutablePropertyReference1Impl8, mutablePropertyReference1Impl9, mutablePropertyReference1Impl10, mutablePropertyReference1Impl11, mutablePropertyReference1Impl12, mutablePropertyReference1Impl13, mutablePropertyReference1Impl14, mutablePropertyReference1Impl15, mutablePropertyReference1Impl16, mutablePropertyReference1Impl17, mutablePropertyReference1Impl18, mutablePropertyReference1Impl19, mutablePropertyReference1Impl20, mutablePropertyReference1Impl21, mutablePropertyReference1Impl22, mutablePropertyReference1Impl23, mutablePropertyReference1Impl24, mutablePropertyReference1Impl25, mutablePropertyReference1Impl26, mutablePropertyReference1Impl27, mutablePropertyReference1Impl28, mutablePropertyReference1Impl29, mutablePropertyReference1Impl30, mutablePropertyReference1Impl31, mutablePropertyReference1Impl32, mutablePropertyReference1Impl33, mutablePropertyReference1Impl34, mutablePropertyReference1Impl35, mutablePropertyReference1Impl36, mutablePropertyReference1Impl37, mutablePropertyReference1Impl38, mutablePropertyReference1Impl39, mutablePropertyReference1Impl40, mutablePropertyReference1Impl41, mutablePropertyReference1Impl42, mutablePropertyReference1Impl43, mutablePropertyReference1Impl44};
    }

    public final Supplier<MemoryCacheParams> getMAnimBitmapMemoryCacheParamsSupplier() {
        InterfaceC1890140zB3 interfaceC1890140zB3 = this.LIZJ;
        KProperty[] kPropertyArr = LJJJJI;
        return (Supplier) interfaceC1890140zB3.getValue();
    }

    public final Boolean getMAnimatedHeifIndividualCacheEnabled() {
        InterfaceC1890140zB3 interfaceC1890140zB3 = this.LJJIIJZLJL;
        KProperty[] kPropertyArr = LJJJJI;
        return (Boolean) interfaceC1890140zB3.getValue();
    }

    public final Boolean getMAnimatedHeifIndividualCacheForImageRequestEnabled() {
        InterfaceC1890140zB3 interfaceC1890140zB3 = this.LJJIIZI;
        KProperty[] kPropertyArr = LJJJJI;
        return (Boolean) interfaceC1890140zB3.getValue();
    }

    public final Supplier<MemoryCacheParams> getMBigImgBitmapMemoryCacheParamsSupplier() {
        InterfaceC1890140zB3 interfaceC1890140zB3 = this.LJJIJLIJ;
        KProperty[] kPropertyArr = LJJJJI;
        return (Supplier) interfaceC1890140zB3.getValue();
    }

    public final Long getMBigImgSizeLimit() {
        InterfaceC1890140zB3 interfaceC1890140zB3 = this.LJJJ;
        KProperty[] kPropertyArr = LJJJJI;
        return (Long) interfaceC1890140zB3.getValue();
    }

    public final Bitmap.Config getMBitmapConfig() {
        InterfaceC1890140zB3 interfaceC1890140zB3 = this.LIZ;
        KProperty[] kPropertyArr = LJJJJI;
        return (Bitmap.Config) interfaceC1890140zB3.getValue();
    }

    public final Supplier<MemoryCacheParams> getMBitmapMemoryCacheParamsSupplier() {
        InterfaceC1890140zB3 interfaceC1890140zB3 = this.LIZIZ;
        KProperty[] kPropertyArr = LJJJJI;
        return (Supplier) interfaceC1890140zB3.getValue();
    }

    public final InterfaceC1890420zBV getMBitmapMemoryCacheTrimStrategy() {
        InterfaceC1890140zB3 interfaceC1890140zB3 = this.LIZLLL;
        KProperty[] kPropertyArr = LJJJJI;
        return (InterfaceC1890420zBV) interfaceC1890140zB3.getValue();
    }

    public final CacheKeyFactory getMCacheKeyFactory() {
        InterfaceC1890140zB3 interfaceC1890140zB3 = this.LJ;
        KProperty[] kPropertyArr = LJJJJI;
        return (CacheKeyFactory) interfaceC1890140zB3.getValue();
    }

    public final Context getMContext() {
        InterfaceC1890140zB3 interfaceC1890140zB3 = this.LJFF;
        KProperty[] kPropertyArr = LJJJJI;
        return (Context) interfaceC1890140zB3.getValue();
    }

    public final HashMap<String, DiskCacheConfig> getMCustomImageDiskCacheConfigMap() {
        InterfaceC1890140zB3 interfaceC1890140zB3 = this.LJJIJIIJI;
        KProperty[] kPropertyArr = LJJJJI;
        return (HashMap) interfaceC1890140zB3.getValue();
    }

    public final Boolean getMDiskCacheEnabled() {
        InterfaceC1890140zB3 interfaceC1890140zB3 = this.LJJIJ;
        KProperty[] kPropertyArr = LJJJJI;
        return (Boolean) interfaceC1890140zB3.getValue();
    }

    public final Boolean getMDownsampleEnabled() {
        InterfaceC1890140zB3 interfaceC1890140zB3 = this.LJI;
        KProperty[] kPropertyArr = LJJJJI;
        return (Boolean) interfaceC1890140zB3.getValue();
    }

    public final Boolean getMEnableBigImgCache() {
        InterfaceC1890140zB3 interfaceC1890140zB3 = this.LJJIJL;
        KProperty[] kPropertyArr = LJJJJI;
        return (Boolean) interfaceC1890140zB3.getValue();
    }

    public final Boolean getMEnableNewLocalVideoThumbnailOpt() {
        InterfaceC1890140zB3 interfaceC1890140zB3 = this.LJJJIL;
        KProperty[] kPropertyArr = LJJJJI;
        return (Boolean) interfaceC1890140zB3.getValue();
    }

    public final Boolean getMEnablePrefetchImgCache() {
        InterfaceC1890140zB3 interfaceC1890140zB3 = this.LJJIL;
        KProperty[] kPropertyArr = LJJJJI;
        return (Boolean) interfaceC1890140zB3.getValue();
    }

    public final Supplier<MemoryCacheParams> getMEncodedMemoryCacheParamsSupplier() {
        InterfaceC1890140zB3 interfaceC1890140zB3 = this.LJIIIIZZ;
        KProperty[] kPropertyArr = LJJJJI;
        return (Supplier) interfaceC1890140zB3.getValue();
    }

    public final ExecutorSupplier getMExecutorSupplier() {
        InterfaceC1890140zB3 interfaceC1890140zB3 = this.LJIIIZ;
        KProperty[] kPropertyArr = LJJJJI;
        return (ExecutorSupplier) interfaceC1890140zB3.getValue();
    }

    public final InterfaceC1888980z9B getMFileCacheFactory() {
        InterfaceC1890140zB3 interfaceC1890140zB3 = this.LJII;
        KProperty[] kPropertyArr = LJJJJI;
        return (InterfaceC1888980z9B) interfaceC1890140zB3.getValue();
    }

    public final Integer getMHttpNetworkTimeout() {
        InterfaceC1890140zB3 interfaceC1890140zB3 = this.LJIJI;
        KProperty[] kPropertyArr = LJJJJI;
        return (Integer) interfaceC1890140zB3.getValue();
    }

    public final InterfaceC1889190z9W getMImageCacheStatsTracker() {
        InterfaceC1890140zB3 interfaceC1890140zB3 = this.LJIIJ;
        KProperty[] kPropertyArr = LJJJJI;
        return (InterfaceC1889190z9W) interfaceC1890140zB3.getValue();
    }

    public final InterfaceC1886110z4Y getMImageDecoder() {
        InterfaceC1890140zB3 interfaceC1890140zB3 = this.LJIIJJI;
        KProperty[] kPropertyArr = LJJJJI;
        return (InterfaceC1886110z4Y) interfaceC1890140zB3.getValue();
    }

    public final ImageDecoderConfig getMImageDecoderConfig() {
        InterfaceC1890140zB3 interfaceC1890140zB3 = this.LJJII;
        KProperty[] kPropertyArr = LJJJJI;
        return (ImageDecoderConfig) interfaceC1890140zB3.getValue();
    }

    public final ImagePipelineExperiments getMImagePipelineExperiments() {
        InterfaceC1890140zB3 interfaceC1890140zB3 = this.LJJIII;
        KProperty[] kPropertyArr = LJJJJI;
        return (ImagePipelineExperiments) interfaceC1890140zB3.getValue();
    }

    public final InterfaceC1888400z8F getMImageTranscoderFactory() {
        InterfaceC1890140zB3 interfaceC1890140zB3 = this.LJIIL;
        KProperty[] kPropertyArr = LJJJJI;
        return (InterfaceC1888400z8F) interfaceC1890140zB3.getValue();
    }

    public final Integer getMImageTranscoderType() {
        InterfaceC1890140zB3 interfaceC1890140zB3 = this.LJIILIIL;
        KProperty[] kPropertyArr = LJJJJI;
        return (Integer) interfaceC1890140zB3.getValue();
    }

    public final Supplier<Boolean> getMIsPrefetchEnabledSupplier() {
        InterfaceC1890140zB3 interfaceC1890140zB3 = this.LJIILJJIL;
        KProperty[] kPropertyArr = LJJJJI;
        return (Supplier) interfaceC1890140zB3.getValue();
    }

    public final Boolean getMIsSplitMemCache() {
        InterfaceC1890140zB3 interfaceC1890140zB3 = this.LJJIIJ;
        KProperty[] kPropertyArr = LJJJJI;
        return (Boolean) interfaceC1890140zB3.getValue();
    }

    public final DiskCacheConfig getMMainDiskCacheConfig() {
        InterfaceC1890140zB3 interfaceC1890140zB3 = this.LJIILL;
        KProperty[] kPropertyArr = LJJJJI;
        return (DiskCacheConfig) interfaceC1890140zB3.getValue();
    }

    public final Integer getMMemoryChunkType() {
        InterfaceC1890140zB3 interfaceC1890140zB3 = this.LJIIZILJ;
        KProperty[] kPropertyArr = LJJJJI;
        return (Integer) interfaceC1890140zB3.getValue();
    }

    public final InterfaceC1889020z9F getMMemoryTrimmableRegistry() {
        InterfaceC1890140zB3 interfaceC1890140zB3 = this.LJIILLIIL;
        KProperty[] kPropertyArr = LJJJJI;
        return (InterfaceC1889020z9F) interfaceC1890140zB3.getValue();
    }

    public final NetworkFetcher<? extends FetchState> getMNetworkFetcher() {
        InterfaceC1890140zB3 interfaceC1890140zB3 = this.LJIJ;
        KProperty[] kPropertyArr = LJJJJI;
        return (NetworkFetcher) interfaceC1890140zB3.getValue();
    }

    public final PlatformBitmapFactory getMPlatformBitmapFactory() {
        InterfaceC1890140zB3 interfaceC1890140zB3 = this.LJIJJ;
        KProperty[] kPropertyArr = LJJJJI;
        return (PlatformBitmapFactory) interfaceC1890140zB3.getValue();
    }

    public final C1889540zA5 getMPoolFactory() {
        InterfaceC1890140zB3 interfaceC1890140zB3 = this.LJIJJLI;
        KProperty[] kPropertyArr = LJJJJI;
        return (C1889540zA5) interfaceC1890140zB3.getValue();
    }

    public final Supplier<MemoryCacheParams> getMPrefetchImgBitmapMemoryCacheParamsSupplier() {
        InterfaceC1890140zB3 interfaceC1890140zB3 = this.LJJIZ;
        KProperty[] kPropertyArr = LJJJJI;
        return (Supplier) interfaceC1890140zB3.getValue();
    }

    public final InterfaceC1887790z7G getMProgressiveJpegConfig() {
        InterfaceC1890140zB3 interfaceC1890140zB3 = this.LJIL;
        KProperty[] kPropertyArr = LJJJJI;
        return (InterfaceC1887790z7G) interfaceC1890140zB3.getValue();
    }

    public final Set<RequestListener> getMRequestListeners() {
        InterfaceC1890140zB3 interfaceC1890140zB3 = this.LJJ;
        KProperty[] kPropertyArr = LJJJJI;
        return (Set) interfaceC1890140zB3.getValue();
    }

    public final Boolean getMResizeAndRotateEnabledForNetwork() {
        InterfaceC1890140zB3 interfaceC1890140zB3 = this.LJJI;
        KProperty[] kPropertyArr = LJJJJI;
        return (Boolean) interfaceC1890140zB3.getValue();
    }

    public final Boolean getMRetainPreviousImage() {
        InterfaceC1890140zB3 interfaceC1890140zB3 = this.LJJJI;
        KProperty[] kPropertyArr = LJJJJI;
        return (Boolean) interfaceC1890140zB3.getValue();
    }

    public final Boolean getMShowHeifDebugLog() {
        InterfaceC1890140zB3 interfaceC1890140zB3 = this.LJJIIZ;
        KProperty[] kPropertyArr = LJJJJI;
        return (Boolean) interfaceC1890140zB3.getValue();
    }

    public final DiskCacheConfig getMSmallImageDiskCacheConfig() {
        InterfaceC1890140zB3 interfaceC1890140zB3 = this.LJJIFFI;
        KProperty[] kPropertyArr = LJJJJI;
        return (DiskCacheConfig) interfaceC1890140zB3.getValue();
    }

    public final Boolean getMUseOptHeifBitmap() {
        InterfaceC1890140zB3 interfaceC1890140zB3 = this.LJJJJ;
        KProperty[] kPropertyArr = LJJJJI;
        return (Boolean) interfaceC1890140zB3.getValue();
    }

    public final Boolean getMWasImmediate() {
        InterfaceC1890140zB3 interfaceC1890140zB3 = this.LJJIJIIJIL;
        KProperty[] kPropertyArr = LJJJJI;
        return (Boolean) interfaceC1890140zB3.getValue();
    }

    public final Boolean getUseSingleImageRequest() {
        InterfaceC1890140zB3 interfaceC1890140zB3 = this.LJJIJIL;
        KProperty[] kPropertyArr = LJJJJI;
        return (Boolean) interfaceC1890140zB3.getValue();
    }

    public final void setMAnimBitmapMemoryCacheParamsSupplier(Supplier<MemoryCacheParams> supplier) {
        InterfaceC1890140zB3 interfaceC1890140zB3 = this.LIZJ;
        KProperty[] kPropertyArr = LJJJJI;
        interfaceC1890140zB3.setValue(supplier);
    }

    public final void setMAnimatedHeifIndividualCacheEnabled(Boolean bool) {
        InterfaceC1890140zB3 interfaceC1890140zB3 = this.LJJIIJZLJL;
        KProperty[] kPropertyArr = LJJJJI;
        interfaceC1890140zB3.setValue(bool);
    }

    public final void setMAnimatedHeifIndividualCacheForImageRequestEnabled(Boolean bool) {
        InterfaceC1890140zB3 interfaceC1890140zB3 = this.LJJIIZI;
        KProperty[] kPropertyArr = LJJJJI;
        interfaceC1890140zB3.setValue(bool);
    }

    public final void setMBigImgBitmapMemoryCacheParamsSupplier(Supplier<MemoryCacheParams> supplier) {
        InterfaceC1890140zB3 interfaceC1890140zB3 = this.LJJIJLIJ;
        KProperty[] kPropertyArr = LJJJJI;
        interfaceC1890140zB3.setValue(supplier);
    }

    public final void setMBitmapConfig(Bitmap.Config config) {
        InterfaceC1890140zB3 interfaceC1890140zB3 = this.LIZ;
        KProperty[] kPropertyArr = LJJJJI;
        interfaceC1890140zB3.setValue(config);
    }

    public final void setMBitmapMemoryCacheParamsSupplier(Supplier<MemoryCacheParams> supplier) {
        InterfaceC1890140zB3 interfaceC1890140zB3 = this.LIZIZ;
        KProperty[] kPropertyArr = LJJJJI;
        interfaceC1890140zB3.setValue(supplier);
    }

    public final void setMBitmapMemoryCacheTrimStrategy(InterfaceC1890420zBV interfaceC1890420zBV) {
        InterfaceC1890140zB3 interfaceC1890140zB3 = this.LIZLLL;
        KProperty[] kPropertyArr = LJJJJI;
        interfaceC1890140zB3.setValue(interfaceC1890420zBV);
    }

    public final void setMCacheKeyFactory(CacheKeyFactory cacheKeyFactory) {
        InterfaceC1890140zB3 interfaceC1890140zB3 = this.LJ;
        KProperty[] kPropertyArr = LJJJJI;
        interfaceC1890140zB3.setValue(cacheKeyFactory);
    }

    public final void setMContext(Context context) {
        InterfaceC1890140zB3 interfaceC1890140zB3 = this.LJFF;
        KProperty[] kPropertyArr = LJJJJI;
        interfaceC1890140zB3.setValue(context);
    }

    public final void setMCustomImageDiskCacheConfigMap(HashMap<String, DiskCacheConfig> map) {
        InterfaceC1890140zB3 interfaceC1890140zB3 = this.LJJIJIIJI;
        KProperty[] kPropertyArr = LJJJJI;
        interfaceC1890140zB3.setValue(map);
    }

    public final void setMDiskCacheEnabled(Boolean bool) {
        InterfaceC1890140zB3 interfaceC1890140zB3 = this.LJJIJ;
        KProperty[] kPropertyArr = LJJJJI;
        interfaceC1890140zB3.setValue(bool);
    }

    public final void setMDownsampleEnabled(Boolean bool) {
        InterfaceC1890140zB3 interfaceC1890140zB3 = this.LJI;
        KProperty[] kPropertyArr = LJJJJI;
        interfaceC1890140zB3.setValue(bool);
    }

    public final void setMEncodedMemoryCacheParamsSupplier(Supplier<MemoryCacheParams> supplier) {
        InterfaceC1890140zB3 interfaceC1890140zB3 = this.LJIIIIZZ;
        KProperty[] kPropertyArr = LJJJJI;
        interfaceC1890140zB3.setValue(supplier);
    }

    public final void setMExecutorSupplier(ExecutorSupplier executorSupplier) {
        InterfaceC1890140zB3 interfaceC1890140zB3 = this.LJIIIZ;
        KProperty[] kPropertyArr = LJJJJI;
        interfaceC1890140zB3.setValue(executorSupplier);
    }

    public final void setMFileCacheFactory(InterfaceC1888980z9B interfaceC1888980z9B) {
        InterfaceC1890140zB3 interfaceC1890140zB3 = this.LJII;
        KProperty[] kPropertyArr = LJJJJI;
        interfaceC1890140zB3.setValue(interfaceC1888980z9B);
    }

    public final void setMHttpNetworkTimeout(Integer num) {
        InterfaceC1890140zB3 interfaceC1890140zB3 = this.LJIJI;
        KProperty[] kPropertyArr = LJJJJI;
        interfaceC1890140zB3.setValue(num);
    }

    public final void setMImageCacheStatsTracker(InterfaceC1889190z9W interfaceC1889190z9W) {
        InterfaceC1890140zB3 interfaceC1890140zB3 = this.LJIIJ;
        KProperty[] kPropertyArr = LJJJJI;
        interfaceC1890140zB3.setValue(interfaceC1889190z9W);
    }

    public final void setMImageDecoder(InterfaceC1886110z4Y interfaceC1886110z4Y) {
        InterfaceC1890140zB3 interfaceC1890140zB3 = this.LJIIJJI;
        KProperty[] kPropertyArr = LJJJJI;
        interfaceC1890140zB3.setValue(interfaceC1886110z4Y);
    }

    public final void setMImageDecoderConfig(ImageDecoderConfig imageDecoderConfig) {
        InterfaceC1890140zB3 interfaceC1890140zB3 = this.LJJII;
        KProperty[] kPropertyArr = LJJJJI;
        interfaceC1890140zB3.setValue(imageDecoderConfig);
    }

    public final void setMImagePipelineExperiments(ImagePipelineExperiments imagePipelineExperiments) {
        InterfaceC1890140zB3 interfaceC1890140zB3 = this.LJJIII;
        KProperty[] kPropertyArr = LJJJJI;
        interfaceC1890140zB3.setValue(imagePipelineExperiments);
    }

    public final void setMImageTranscoderFactory(InterfaceC1888400z8F interfaceC1888400z8F) {
        InterfaceC1890140zB3 interfaceC1890140zB3 = this.LJIIL;
        KProperty[] kPropertyArr = LJJJJI;
        interfaceC1890140zB3.setValue(interfaceC1888400z8F);
    }

    public final void setMImageTranscoderType(Integer num) {
        InterfaceC1890140zB3 interfaceC1890140zB3 = this.LJIILIIL;
        KProperty[] kPropertyArr = LJJJJI;
        interfaceC1890140zB3.setValue(num);
    }

    public final void setMIsPrefetchEnabledSupplier(Supplier<Boolean> supplier) {
        InterfaceC1890140zB3 interfaceC1890140zB3 = this.LJIILJJIL;
        KProperty[] kPropertyArr = LJJJJI;
        interfaceC1890140zB3.setValue(supplier);
    }

    public final void setMMainDiskCacheConfig(DiskCacheConfig diskCacheConfig) {
        InterfaceC1890140zB3 interfaceC1890140zB3 = this.LJIILL;
        KProperty[] kPropertyArr = LJJJJI;
        interfaceC1890140zB3.setValue(diskCacheConfig);
    }

    public final void setMMemoryChunkType(Integer num) {
        InterfaceC1890140zB3 interfaceC1890140zB3 = this.LJIIZILJ;
        KProperty[] kPropertyArr = LJJJJI;
        interfaceC1890140zB3.setValue(num);
    }

    public final void setMMemoryTrimmableRegistry(InterfaceC1889020z9F interfaceC1889020z9F) {
        InterfaceC1890140zB3 interfaceC1890140zB3 = this.LJIILLIIL;
        KProperty[] kPropertyArr = LJJJJI;
        interfaceC1890140zB3.setValue(interfaceC1889020z9F);
    }

    public final void setMNetworkFetcher(NetworkFetcher<? extends FetchState> networkFetcher) {
        InterfaceC1890140zB3 interfaceC1890140zB3 = this.LJIJ;
        KProperty[] kPropertyArr = LJJJJI;
        interfaceC1890140zB3.setValue(networkFetcher);
    }

    public final void setMPlatformBitmapFactory(PlatformBitmapFactory platformBitmapFactory) {
        InterfaceC1890140zB3 interfaceC1890140zB3 = this.LJIJJ;
        KProperty[] kPropertyArr = LJJJJI;
        interfaceC1890140zB3.setValue(platformBitmapFactory);
    }

    public final void setMPoolFactory(C1889540zA5 c1889540zA5) {
        InterfaceC1890140zB3 interfaceC1890140zB3 = this.LJIJJLI;
        KProperty[] kPropertyArr = LJJJJI;
        interfaceC1890140zB3.setValue(c1889540zA5);
    }

    public final void setMPrefetchImgBitmapMemoryCacheParamsSupplier(Supplier<MemoryCacheParams> supplier) {
        InterfaceC1890140zB3 interfaceC1890140zB3 = this.LJJIZ;
        KProperty[] kPropertyArr = LJJJJI;
        interfaceC1890140zB3.setValue(supplier);
    }

    public final void setMProgressiveJpegConfig(InterfaceC1887790z7G interfaceC1887790z7G) {
        InterfaceC1890140zB3 interfaceC1890140zB3 = this.LJIL;
        KProperty[] kPropertyArr = LJJJJI;
        interfaceC1890140zB3.setValue(interfaceC1887790z7G);
    }

    public final void setMRequestListeners(Set<? extends RequestListener> set) {
        InterfaceC1890140zB3 interfaceC1890140zB3 = this.LJJ;
        KProperty[] kPropertyArr = LJJJJI;
        interfaceC1890140zB3.setValue(set);
    }

    public final void setMResizeAndRotateEnabledForNetwork(Boolean bool) {
        InterfaceC1890140zB3 interfaceC1890140zB3 = this.LJJI;
        KProperty[] kPropertyArr = LJJJJI;
        interfaceC1890140zB3.setValue(bool);
    }

    public final void setMShowHeifDebugLog(Boolean bool) {
        InterfaceC1890140zB3 interfaceC1890140zB3 = this.LJJIIZ;
        KProperty[] kPropertyArr = LJJJJI;
        interfaceC1890140zB3.setValue(bool);
    }

    public final void setMSmallImageDiskCacheConfig(DiskCacheConfig diskCacheConfig) {
        InterfaceC1890140zB3 interfaceC1890140zB3 = this.LJJIFFI;
        KProperty[] kPropertyArr = LJJJJI;
        interfaceC1890140zB3.setValue(diskCacheConfig);
    }
}
