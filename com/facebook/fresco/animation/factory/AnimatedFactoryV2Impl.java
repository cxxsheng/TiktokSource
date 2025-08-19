package com.facebook.fresco.animation.factory;

import X.C1889260z9d;
import X.C1889770zAS;
import X.C1889780zAT;
import X.C1890190zB8;
import X.ExecutorServiceC1889930zAi;
import X.InterfaceC1886110z4Y;
import X.InterfaceC1890230zBC;
import X.InterfaceC1890460zBZ;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import com.facebook.cache.common.CacheKey;
import com.facebook.common.executors.UiThreadImmediateExecutorService;
import com.facebook.common.internal.Supplier;
import com.facebook.common.references.CloseableReference;
import com.facebook.common.time.RealtimeSinceBootClock;
import com.facebook.fresco.animation.backend.AnimationBackend;
import com.facebook.fresco.animation.backend.AnimationBackendDelegate;
import com.facebook.fresco.animation.bitmap.BitmapAnimationBackend;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.fresco.animation.factory.AnimatedFactoryV2Impl;
import com.facebook.imageformat.DefaultImageFormats;
import com.facebook.imageformat.ImageFormat;
import com.facebook.imagepipeline.animated.base.AnimatedImage;
import com.facebook.imagepipeline.animated.factory.AnimatedFactory;
import com.facebook.imagepipeline.bitmaps.PlatformBitmapFactory;
import com.facebook.imagepipeline.cache.CountingMemoryCache;
import com.facebook.imagepipeline.common.ImageDecodeOptions;
import com.facebook.imagepipeline.core.ExecutorSupplier;
import com.facebook.imagepipeline.core.ImagePipelineFactory;
import com.facebook.imagepipeline.drawable.DrawableFactory;
import com.facebook.imagepipeline.image.CloseableAnimatedImage;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.image.CloseableStaticBitmap;
import com.facebook.imagepipeline.image.EncodedImage;
import com.facebook.imagepipeline.image.ImmutableQualityInfo;
import com.facebook.imagepipeline.image.QualityInfo;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes32.dex */
public class AnimatedFactoryV2Impl implements AnimatedFactory {
    public static int sAnimationCachingStrategy = 1;
    public InterfaceC1890230zBC mAnimatedDrawableBackendProvider;
    public DrawableFactory mAnimatedDrawableFactory;
    public C1890190zB8 mAnimatedDrawableUtil;
    public final C1889260z9d<CacheKey, Bitmap> mAnimatedHeifBackingCache;
    public InterfaceC1890460zBZ mAnimatedImageFactory;
    public final CountingMemoryCache<CacheKey, CloseableImage> mBackingCache;
    public final ExecutorSupplier mExecutorSupplier;
    public final PlatformBitmapFactory mPlatformBitmapFactory;

    public PlatformBitmapFactory getPlatformBitmapFactory() {
        return this.mPlatformBitmapFactory;
    }

    private InterfaceC1890460zBZ buildAnimatedImageFactory() {
        return new C1889780zAT(new InterfaceC1890230zBC() { // from class: X.0zAd
            @Override // X.InterfaceC1890230zBC
            public final InterfaceC1890100zAz get(C1889790zAU c1889790zAU, Rect rect) {
                return new C1889860zAb(this.LIZ.getAnimatedDrawableUtil(), c1889790zAU, rect);
            }
        }, this.mPlatformBitmapFactory);
    }

    private InterfaceC1890230zBC getAnimatedDrawableBackendProvider() {
        if (this.mAnimatedDrawableBackendProvider == null) {
            this.mAnimatedDrawableBackendProvider = new InterfaceC1890230zBC() { // from class: X.0zAc
                @Override // X.InterfaceC1890230zBC
                public final InterfaceC1890100zAz get(C1889790zAU c1889790zAU, Rect rect) {
                    return new C1889860zAb(this.LIZ.getAnimatedDrawableUtil(), c1889790zAU, rect);
                }
            };
        }
        return this.mAnimatedDrawableBackendProvider;
    }

    public C1890190zB8 getAnimatedDrawableUtil() {
        if (this.mAnimatedDrawableUtil == null) {
            this.mAnimatedDrawableUtil = new C1890190zB8();
        }
        return this.mAnimatedDrawableUtil;
    }

    public InterfaceC1890460zBZ getAnimatedImageFactory() {
        if (this.mAnimatedImageFactory == null) {
            this.mAnimatedImageFactory = buildAnimatedImageFactory();
        }
        return this.mAnimatedImageFactory;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0zAS] */
    /* JADX WARN: Type inference failed for: r8v0, types: [X.0zAh] */
    /* JADX WARN: Type inference failed for: r9v0, types: [X.0zAo] */
    private C1889770zAS createDrawableFactory() {
        final ?? r8 = new Supplier<Integer>() { // from class: X.0zAh
            @Override // com.facebook.common.internal.Supplier
            public final Integer get() {
                return Integer.valueOf(AnimatedFactoryV2Impl.sAnimationCachingStrategy);
            }
        };
        final ExecutorServiceC1889930zAi executorServiceC1889930zAi = new ExecutorServiceC1889930zAi(this.mExecutorSupplier.forDecode());
        final ?? r9 = new Supplier<Integer>() { // from class: X.0zAo
            @Override // com.facebook.common.internal.Supplier
            public final Integer get() {
                return 3;
            }
        };
        final InterfaceC1890230zBC animatedDrawableBackendProvider = getAnimatedDrawableBackendProvider();
        final UiThreadImmediateExecutorService uiThreadImmediateExecutorService = UiThreadImmediateExecutorService.getInstance();
        final RealtimeSinceBootClock realtimeSinceBootClock = RealtimeSinceBootClock.get();
        final PlatformBitmapFactory platformBitmapFactory = this.mPlatformBitmapFactory;
        final CountingMemoryCache<CacheKey, CloseableImage> countingMemoryCache = this.mBackingCache;
        final C1889260z9d<CacheKey, Bitmap> c1889260z9d = this.mAnimatedHeifBackingCache;
        return new DrawableFactory(animatedDrawableBackendProvider, uiThreadImmediateExecutorService, executorServiceC1889930zAi, realtimeSinceBootClock, platformBitmapFactory, countingMemoryCache, c1889260z9d, r8, r9) { // from class: X.0zAS
            public final InterfaceC1890230zBC LIZ;
            public final ScheduledExecutorService LIZIZ;
            public final ExecutorService LIZJ;
            public final InterfaceC1885000z2l LIZLLL;
            public final PlatformBitmapFactory LJ;
            public final CountingMemoryCache<CacheKey, CloseableImage> LJFF;
            public final C1889260z9d<CacheKey, Bitmap> LJI;
            public final Supplier<Integer> LJII;
            public final Supplier<Integer> LJIIIIZZ;

            @Override // com.facebook.imagepipeline.drawable.DrawableFactory
            public final boolean supportsImageType(CloseableImage closeableImage) {
                return closeableImage instanceof CloseableAnimatedImage;
            }

            public final C1889270z9e LIZIZ(C1889790zAU c1889790zAU) {
                int iHashCode;
                if (TextUtils.isEmpty(c1889790zAU.getSourceUri())) {
                    iHashCode = c1889790zAU.hashCode();
                } else {
                    iHashCode = c1889790zAU.getSourceUri().hashCode();
                }
                return new C1889270z9e(new C1777910wG2(iHashCode), this.LJI);
            }

            public final C1889290z9g LIZ(C1889790zAU c1889790zAU) {
                int iHashCode;
                if (TextUtils.isEmpty(c1889790zAU.getSourceUri())) {
                    iHashCode = c1889790zAU.hashCode();
                } else {
                    iHashCode = c1889790zAU.getSourceUri().hashCode();
                }
                C1889290z9g c1889290z9g = new C1889290z9g(new C1777910wG2(iHashCode), this.LJFF);
                int decodedFrameSize = c1889790zAU.getDecodedFrameSize();
                if (decodedFrameSize > 0) {
                    int i = 0;
                    do {
                        if (c1889790zAU.hasDecodedFrame(i)) {
                            CloseableReference<CloseableImage> closeableReferenceOf = null;
                            try {
                                closeableReferenceOf = CloseableReference.of(new CloseableStaticBitmap(c1889790zAU.getDecodedFrame(i), ImmutableQualityInfo.FULL_QUALITY, 0));
                                c1889290z9g.cache(i, closeableReferenceOf);
                            } finally {
                                CloseableReference.closeSafely(closeableReferenceOf);
                            }
                        }
                        i++;
                    } while (i < decodedFrameSize);
                }
                return c1889290z9g;
            }

            @Override // com.facebook.imagepipeline.drawable.DrawableFactory
            /* renamed from: LIZJ, reason: merged with bridge method [inline-methods] */
            public final AnimatedDrawable2 createDrawable(CloseableImage closeableImage) {
                InterfaceC1890070zAw c1889280z9f;
                C1890030zAs c1890030zAs;
                C1890020zAr c1890020zAr;
                CloseableAnimatedImage closeableAnimatedImage = (CloseableAnimatedImage) closeableImage;
                C1889790zAU imageResult = closeableAnimatedImage.getImageResult();
                ImageFormat imageFormat = null;
                if (imageResult.getImage().getFrameCount() <= 0) {
                    return null;
                }
                int iIntValue = this.LJII.get().intValue();
                if (iIntValue != 1) {
                    if (iIntValue != 2) {
                        if (iIntValue != 3) {
                            c1889280z9f = new C1877610yqq();
                        } else {
                            c1889280z9f = new C1886150z4c();
                        }
                    } else {
                        c1889280z9f = new C1889280z9f(LIZ(imageResult), LIZIZ(imageResult), false);
                    }
                } else {
                    c1889280z9f = new C1889280z9f(LIZ(imageResult), LIZIZ(imageResult), true);
                }
                int decodeStatus = imageResult.getImage().getDecodeStatus();
                C1889790zAU imageResult2 = closeableAnimatedImage.getImageResult();
                AnimatedImage image = imageResult2.getImage();
                InterfaceC1890100zAz interfaceC1890100zAz = this.LIZ.get(imageResult2, new Rect(0, 0, image.getWidth(), image.getHeight()));
                C1889890zAe c1889890zAe = new C1889890zAe(c1889280z9f, interfaceC1890100zAz);
                int iIntValue2 = closeableAnimatedImage.getOptions().preDecodeFrameCount;
                if (iIntValue2 <= 0) {
                    iIntValue2 = this.LJIIIIZZ.get().intValue();
                }
                ImagePipelineFactory.getInstance().isShowHeifDebugLog();
                if (iIntValue2 > 0 && (!DefaultImageFormats.isHeifFormatAnimated(closeableAnimatedImage.getImageFormat()) || ImagePipelineFactory.getInstance().isAnimatedHeifIndividualCacheEnabled() || ImagePipelineFactory.getInstance().isAnimatedHeifIndividualCacheForImageRequestEnabled())) {
                    c1890030zAs = new C1890030zAs(iIntValue2);
                    c1890020zAr = new C1890020zAr(this.LJ, c1889890zAe, closeableAnimatedImage.getOptions().bitmapConfig, this.LIZJ);
                } else {
                    c1890030zAs = null;
                    c1890020zAr = null;
                }
                BitmapAnimationBackend bitmapAnimationBackend = new BitmapAnimationBackend(this.LJ, c1889280z9f, new C1890120zB1(interfaceC1890100zAz), c1889890zAe, c1890030zAs, c1890020zAr);
                bitmapAnimationBackend.LJIIJ = closeableAnimatedImage.getOptions().bitmapConfig;
                bitmapAnimationBackend.LJIIL = closeableAnimatedImage.getImageFormat();
                bitmapAnimationBackend.LJIILIIL = closeableAnimatedImage.getOptions().animatedHeifIndividualCacheEnabled;
                AnimatedImage image2 = closeableAnimatedImage.getImage();
                if (image2 != null) {
                    imageFormat = image2.getImageFormat();
                }
                return new AnimatedDrawable2(new C1890940zCL(imageFormat, bitmapAnimationBackend, bitmapAnimationBackend, this.LIZLLL, this.LIZIZ), closeableAnimatedImage.getOptions().decodeContext, c1889280z9f, decodeStatus, imageResult.getImage().getImageFormat());
            }

            @Override // com.facebook.imagepipeline.drawable.DrawableFactory
            public final Drawable createDrawable(CloseableImage closeableImage, Drawable drawable) {
                C1889790zAU animatedImageResult;
                AnimatedImage image;
                C1890030zAs c1890030zAs;
                C1890020zAr c1890020zAr;
                CloseableAnimatedImage closeableAnimatedImage = (CloseableAnimatedImage) closeableImage;
                C1889790zAU imageResult = closeableAnimatedImage.getImageResult();
                int decodeStatus = imageResult.getImage().getDecodeStatus();
                if (imageResult.getImage().getFrameCount() <= 0) {
                    return drawable;
                }
                if ((drawable instanceof AnimatedDrawable2) && (decodeStatus == 2 || decodeStatus == 3)) {
                    AnimatedDrawable2 animatedDrawable2 = (AnimatedDrawable2) drawable;
                    InterfaceC1890070zAw bitmapFrameCache = animatedDrawable2.getBitmapFrameCache();
                    AnimatedImage image2 = imageResult.getImage();
                    AnimationBackend animationBackend = animatedDrawable2.getAnimationBackend();
                    if (animationBackend instanceof AnimationBackendDelegate) {
                        AnimationBackend animationBackend2 = ((AnimationBackendDelegate) animationBackend).getAnimationBackend();
                        if ((animationBackend2 instanceof BitmapAnimationBackend) && (animatedImageResult = ((C1890120zB1) ((BitmapAnimationBackend) animationBackend2).LIZJ).LIZ.getAnimatedImageResult()) != null && (image = animatedImageResult.getImage()) != null && image2 != null && image2 != image) {
                            AnimatedImage image3 = imageResult.getImage();
                            InterfaceC1890100zAz interfaceC1890100zAz = this.LIZ.get(imageResult, new Rect(0, 0, image3.getWidth(), image3.getHeight()));
                            C1889890zAe c1889890zAe = new C1889890zAe(bitmapFrameCache, interfaceC1890100zAz);
                            int iIntValue = this.LJIIIIZZ.get().intValue();
                            if (iIntValue > 0 && !DefaultImageFormats.isHeifFormatAnimated(closeableImage.getImageFormat())) {
                                c1890030zAs = new C1890030zAs(iIntValue);
                                c1890020zAr = new C1890020zAr(this.LJ, c1889890zAe, closeableAnimatedImage.getOptions().bitmapConfig, this.LIZJ);
                            } else {
                                c1890030zAs = null;
                                c1890020zAr = null;
                            }
                            BitmapAnimationBackend bitmapAnimationBackend = new BitmapAnimationBackend(this.LJ, bitmapFrameCache, new C1890120zB1(interfaceC1890100zAz), c1889890zAe, c1890030zAs, c1890020zAr);
                            bitmapAnimationBackend.LJIIJ = closeableAnimatedImage.getOptions().bitmapConfig;
                            bitmapAnimationBackend.LJIIL = closeableAnimatedImage.getImageFormat();
                            bitmapAnimationBackend.LJIILIIL = closeableAnimatedImage.getOptions().animatedHeifIndividualCacheEnabled;
                            animatedDrawable2.updateDrawable(new C1890940zCL(bitmapAnimationBackend, bitmapAnimationBackend, this.LIZLLL, this.LIZIZ), closeableAnimatedImage.getOptions().decodeContext, decodeStatus);
                            return animatedDrawable2;
                        }
                    }
                    return animatedDrawable2;
                }
                return createDrawable(closeableImage);
            }

            {
                this.LIZ = animatedDrawableBackendProvider;
                this.LIZIZ = uiThreadImmediateExecutorService;
                this.LIZJ = executorServiceC1889930zAi;
                this.LIZLLL = realtimeSinceBootClock;
                this.LJ = platformBitmapFactory;
                this.LJFF = countingMemoryCache;
                this.LJI = c1889260z9d;
                this.LJII = r8;
                this.LJIIIIZZ = r9;
            }
        };
    }

    public static void setAnimationCachingStrategy(int i) {
        sAnimationCachingStrategy = i;
    }

    @Override // com.facebook.imagepipeline.animated.factory.AnimatedFactory
    public InterfaceC1886110z4Y getGifDecoder(final Bitmap.Config config) {
        return new InterfaceC1886110z4Y() { // from class: X.0zAW
            @Override // X.InterfaceC1886110z4Y
            public final CloseableImage decode(EncodedImage encodedImage, int i, QualityInfo qualityInfo, ImageDecodeOptions imageDecodeOptions) {
                return ((C1889780zAT) this.LIZIZ.getAnimatedImageFactory()).decodeGif(encodedImage, imageDecodeOptions, config);
            }
        };
    }

    @Override // com.facebook.imagepipeline.animated.factory.AnimatedFactory
    public InterfaceC1886110z4Y getHeifDecoder(final Bitmap.Config config) {
        return new InterfaceC1886110z4Y() { // from class: X.0zAY
            @Override // X.InterfaceC1886110z4Y
            public final CloseableImage decode(EncodedImage encodedImage, int i, QualityInfo qualityInfo, ImageDecodeOptions imageDecodeOptions) {
                return ((C1889780zAT) this.LIZIZ.getAnimatedImageFactory()).decodeHeif(encodedImage, imageDecodeOptions, config);
            }
        };
    }

    @Override // com.facebook.imagepipeline.animated.factory.AnimatedFactory
    public InterfaceC1886110z4Y getWebPDecoder(final Bitmap.Config config) {
        return new InterfaceC1886110z4Y() { // from class: X.0zAX
            @Override // X.InterfaceC1886110z4Y
            public final CloseableImage decode(EncodedImage encodedImage, int i, QualityInfo qualityInfo, ImageDecodeOptions imageDecodeOptions) {
                return ((C1889780zAT) this.LIZIZ.getAnimatedImageFactory()).decodeWebP(encodedImage, imageDecodeOptions, config);
            }
        };
    }

    @Override // com.facebook.imagepipeline.animated.factory.AnimatedFactory
    public DrawableFactory getAnimatedDrawableFactory(Context context) {
        if (this.mAnimatedDrawableFactory == null) {
            this.mAnimatedDrawableFactory = createDrawableFactory();
        }
        return this.mAnimatedDrawableFactory;
    }

    public AnimatedFactoryV2Impl(PlatformBitmapFactory platformBitmapFactory, ExecutorSupplier executorSupplier, CountingMemoryCache<CacheKey, CloseableImage> countingMemoryCache, C1889260z9d<CacheKey, Bitmap> c1889260z9d) {
        this.mPlatformBitmapFactory = platformBitmapFactory;
        this.mExecutorSupplier = executorSupplier;
        this.mBackingCache = countingMemoryCache;
        this.mAnimatedHeifBackingCache = c1889260z9d;
    }
}
