package com.facebook.imagepipeline.animated.factory;

import X.C1889260z9d;
import X.InterfaceC1889050z9I;
import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.facebook.cache.common.CacheKey;
import com.facebook.imagepipeline.bitmaps.PlatformBitmapFactory;
import com.facebook.imagepipeline.cache.CountingMemoryCache;
import com.facebook.imagepipeline.core.ExecutorSupplier;
import com.facebook.imagepipeline.image.CloseableImage;

/* loaded from: classes32.dex */
public class AnimatedFactoryProvider {
    public static InterfaceC1889050z9I sAnimatedTempBitmapFactory;
    public static AnimatedFactory sImpl;
    public static boolean sImplLoaded;
    public static int sPreDecodeCount;

    public static InterfaceC1889050z9I getAnimatedTempBitmapFactory() {
        return null;
    }

    public static void setAnimatedTempBitmapFactory(InterfaceC1889050z9I interfaceC1889050z9I) {
    }

    public static int getDefaultPreDecodeCount() {
        return sPreDecodeCount;
    }

    public static AnimatedFactory getImpl() {
        if (!sImplLoaded) {
            return null;
        }
        return sImpl;
    }

    public static void setDefaultPreDecodeCount(int i) {
        sPreDecodeCount = i;
    }

    public static AnimatedFactory getAnimatedFactory(PlatformBitmapFactory platformBitmapFactory, ExecutorSupplier executorSupplier, CountingMemoryCache<CacheKey, CloseableImage> countingMemoryCache, C1889260z9d<CacheKey, Bitmap> c1889260z9d) {
        if (!sImplLoaded) {
            try {
                sImpl = (AnimatedFactory) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.facebook.fresco.animation.factory.AnimatedFactoryV2Impl").getConstructor(PlatformBitmapFactory.class, ExecutorSupplier.class, CountingMemoryCache.class, C1889260z9d.class).newInstance(platformBitmapFactory, executorSupplier, countingMemoryCache, c1889260z9d);
            } catch (Throwable unused) {
            }
            if (sImpl != null) {
                sImplLoaded = true;
            }
        }
        return sImpl;
    }
}
