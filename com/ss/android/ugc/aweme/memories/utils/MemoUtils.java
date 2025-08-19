package com.ss.android.ugc.aweme.memories.utils;

import android.net.Uri;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.imagepipeline.common.ImageDecodeOptions;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes9.dex */
public final class MemoUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(322));

    public static CoroutineContext LIZ() {
        return (CoroutineContext) LIZ.getValue();
    }

    public static void LIZIZ(SmartImageView smartImageView, String str, boolean z, Pair pair, ImageDecodeOptions imageDecodeOptions) {
        String str2;
        ResizeOptions resizeOptions;
        if (smartImageView != null && str != null && !StringsKt__StringsKt.isBlank(str)) {
            if (z) {
                str2 = "video/";
            } else {
                str2 = "image/";
            }
            ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(str));
            imageRequestBuilderNewBuilderWithSource.enableResizedImageDiskCache(true);
            imageRequestBuilderNewBuilderWithSource.setCacheChoice(ImageRequest.CacheChoice.CUSTOM);
            imageRequestBuilderNewBuilderWithSource.setCustomCacheName("tools_fresco_disk_cache");
            imageRequestBuilderNewBuilderWithSource.setRequestPriority(Priority.HIGH);
            imageRequestBuilderNewBuilderWithSource.setLocalThumbnailPreviewsEnabled(true);
            imageRequestBuilderNewBuilderWithSource.setMimeType(str2);
            if (pair != null && ((Number) pair.getFirst()).intValue() > 0 && ((Number) pair.getSecond()).intValue() > 0) {
                if (((Number) pair.getFirst()).intValue() > ((Number) pair.getSecond()).intValue()) {
                    resizeOptions = new ResizeOptions(((Number) pair.getFirst()).intValue(), (int) ((((Number) pair.getSecond()).floatValue() / 0.6f) * 0.8f));
                } else {
                    resizeOptions = new ResizeOptions(((Number) pair.getFirst()).intValue(), ((Number) pair.getSecond()).intValue());
                }
                imageRequestBuilderNewBuilderWithSource.setResizeOptions(resizeOptions);
            }
            if (imageDecodeOptions != null) {
                imageRequestBuilderNewBuilderWithSource.setImageDecodeOptions(imageDecodeOptions);
            }
            ImageRequest imageRequestBuild = imageRequestBuilderNewBuilderWithSource.build();
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(smartImageView.getController());
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setImageRequest(imageRequestBuild);
            AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
            smartImageView.setActualImageScaleType(ScaleType.CENTER_CROP);
            smartImageView.setController(abstractDraweeControllerBuild);
        }
    }
}
