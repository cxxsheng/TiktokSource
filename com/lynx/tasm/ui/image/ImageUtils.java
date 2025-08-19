package com.lynx.tasm.ui.image;

import android.graphics.Bitmap;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.facebook.cache.common.CacheKey;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.cache.CacheKeyFactory;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.lynx.tasm.core.LynxThreadPool;
import com.lynx.tasm.ui.image.helper.ByteDanceFrescoUtils;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes32.dex */
public class ImageUtils {
    public static void runOnImageAsyncThread(Runnable runnable) {
        if (ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) != ThreadMethodProxy.currentThread()) {
            runnable.run();
        } else {
            LynxThreadPool.getImageRequestExecutor().execute(runnable);
        }
    }

    public static CacheKey getCacheKey(ImageRequest imageRequest, Object obj) {
        CacheKeyFactory cacheKeyFactory = Fresco.getImagePipeline().getCacheKeyFactory();
        if (cacheKeyFactory != null && imageRequest != null) {
            if (imageRequest.getPostprocessor() != null) {
                return cacheKeyFactory.getPostprocessedBitmapCacheKey(imageRequest, obj);
            }
            return cacheKeyFactory.getBitmapCacheKey(imageRequest, obj);
        }
        return null;
    }

    public static ImageRequestBuilder getImageRequestBuilder(Uri uri, Bitmap.Config config, boolean z) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(uri);
        ByteDanceFrescoUtils.fixAnimationBug(imageRequestBuilderNewBuilderWithSource, config, z);
        return imageRequestBuilderNewBuilderWithSource;
    }
}
