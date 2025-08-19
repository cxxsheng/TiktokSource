package com.ss.android.ugc.tools.image;

import X.AbstractC1390720mBX;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.cache.common.CacheKey;
import com.facebook.cache.disk.FileCache;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.ControllerListener;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.cache.DefaultCacheKeyFactory;
import com.facebook.imagepipeline.common.ImageDecodeOptions;
import com.facebook.imagepipeline.common.ImageDecodeOptionsBuilder;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.core.ImagePipelineFactory;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.listener.RequestListener;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.facebook.imagepipeline.request.Postprocessor;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class AVFresco {
    public static final AVFresco INSTANCE = new AVFresco();

    public static final class FrescoConfig {
        public final SimpleDraweeView LIZ;
        public String LIZIZ;
        public Bitmap.Config LIZJ;
        public RequestListener LIZLLL;
        public ControllerListener<? super ImageInfo> LJ;
        public Postprocessor LJFF;
        public boolean LJI;
        public final int LJII;
        public final int LJIIIIZZ;
        public boolean LJIIIZ;

        public final FrescoConfig autoPlay(boolean z) {
            this.LJI = z;
            return this;
        }

        public final FrescoConfig config(Bitmap.Config config) {
            Intrinsics.checkNotNullParameter(config, "config");
            this.LIZJ = config;
            return this;
        }

        public final FrescoConfig controllerListener(ControllerListener<? super ImageInfo> controllerListener) {
            Intrinsics.checkNotNullParameter(controllerListener, "controllerListener");
            this.LJ = controllerListener;
            return this;
        }

        public final FrescoConfig postprocessor(Postprocessor postprocessor) {
            Intrinsics.checkNotNullParameter(postprocessor, "postprocessor");
            this.LJFF = postprocessor;
            return this;
        }

        public final FrescoConfig requestListener(RequestListener requestListener) {
            Intrinsics.checkNotNullParameter(requestListener, "requestListener");
            this.LIZLLL = requestListener;
            return this;
        }

        public final FrescoConfig url(String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            this.LIZIZ = url;
            return this;
        }

        public FrescoConfig(SimpleDraweeView drawView) {
            Intrinsics.checkNotNullParameter(drawView, "drawView");
            this.LIZ = drawView;
            this.LJII = -1;
            this.LJIIIIZZ = -1;
        }
    }

    public static void LIZLLL(ImageRequestBuilder imageRequestBuilder) {
        Intrinsics.checkNotNullParameter(imageRequestBuilder, "<this>");
        imageRequestBuilder.setCacheChoice(ImageRequest.CacheChoice.CUSTOM);
        imageRequestBuilder.setCustomCacheName("fresco_creative_tools_small_cover_image_cache");
    }

    public static void LIZJ(String url, boolean z) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (!z) {
            AVFrescoHelper.tryDownloadImage(url);
        } else {
            if (LIZIZ(url, z)) {
                return;
            }
            ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(url));
            Intrinsics.checkNotNullExpressionValue(imageRequestBuilderNewBuilderWithSource, "newBuilderWithSource(...)");
            LIZLLL(imageRequestBuilderNewBuilderWithSource);
            ImagePipelineFactory.getInstance().getImagePipeline().prefetchToDiskCache(imageRequestBuilderNewBuilderWithSource.build(), null);
        }
    }

    public static boolean LIZIZ(String url, boolean z) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (!z) {
            return AVFrescoHelper.isDownloaded(Uri.parse(url));
        }
        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(url));
        Intrinsics.checkNotNullExpressionValue(imageRequestBuilderNewBuilderWithSource, "newBuilderWithSource(...)");
        LIZLLL(imageRequestBuilderNewBuilderWithSource);
        Boolean boolValueOf = null;
        CacheKey encodedCacheKey = DefaultCacheKeyFactory.getInstance().getEncodedCacheKey(imageRequestBuilderNewBuilderWithSource.build(), null);
        FileCache fileCache = ImagePipelineFactory.getInstance().getCustomImageFileCacheMap().get("fresco_creative_tools_small_cover_image_cache");
        if (fileCache != null) {
            boolValueOf = Boolean.valueOf(fileCache.hasKey(encodedCacheKey));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isImageDownload useCustomCache:");
        sb.append(z);
        sb.append(" isCacheInDisk:");
        sb.append(boolValueOf);
        sb.append(" url:");
        sb.append(url);
        StringBuilderCache.release(sb);
        if (boolValueOf != null) {
            return boolValueOf.booleanValue();
        }
        return false;
    }

    public static void LIZ(FrescoConfig frescoConfig, AbstractC1390720mBX abstractC1390720mBX) {
        ResizeOptions resizeOptions;
        int i;
        Intrinsics.checkNotNullParameter(frescoConfig, "frescoConfig");
        if (TextUtils.isEmpty(frescoConfig.LIZIZ)) {
            return;
        }
        if (abstractC1390720mBX != null && abstractC1390720mBX.LIZ()) {
            abstractC1390720mBX.LIZJ();
        }
        int i2 = frescoConfig.LJII;
        if (i2 > 0 && (i = frescoConfig.LJIIIIZZ) > 0) {
            resizeOptions = new ResizeOptions(i2, i);
            if (abstractC1390720mBX != null && abstractC1390720mBX.LIZ()) {
                abstractC1390720mBX.LIZJ = resizeOptions;
            }
        } else {
            resizeOptions = null;
        }
        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(frescoConfig.LIZIZ));
        if (resizeOptions != null) {
            imageRequestBuilderNewBuilderWithSource.setResizeOptions(resizeOptions);
        }
        ImageDecodeOptionsBuilder imageDecodeOptionsBuilder = new ImageDecodeOptionsBuilder();
        imageDecodeOptionsBuilder.setForceStaticImage(!frescoConfig.LJI);
        Bitmap.Config config = frescoConfig.LIZJ;
        if (config != null) {
            imageDecodeOptionsBuilder.setBitmapConfig(config);
        }
        imageRequestBuilderNewBuilderWithSource.setImageDecodeOptions(new ImageDecodeOptions(imageDecodeOptionsBuilder));
        RequestListener requestListener = frescoConfig.LIZLLL;
        if (requestListener != null) {
            imageRequestBuilderNewBuilderWithSource.setRequestListener(requestListener);
        }
        Postprocessor postprocessor = frescoConfig.LJFF;
        if (postprocessor != null) {
            imageRequestBuilderNewBuilderWithSource.setPostprocessor(postprocessor);
        }
        if (frescoConfig.LJIIIZ) {
            Intrinsics.checkNotNull(imageRequestBuilderNewBuilderWithSource);
            LIZLLL(imageRequestBuilderNewBuilderWithSource);
        }
        ImageRequest imageRequestBuild = imageRequestBuilderNewBuilderWithSource.build();
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(frescoConfig.LIZ.getController());
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(frescoConfig.LJ);
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(frescoConfig.LJI);
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setImageRequest(imageRequestBuild);
        if (abstractC1390720mBX != null && abstractC1390720mBX.LIZ()) {
            abstractC1390720mBX.LIZIZ();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setCallerContext((Object) abstractC1390720mBX);
        }
        frescoConfig.LIZ.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
    }
}
