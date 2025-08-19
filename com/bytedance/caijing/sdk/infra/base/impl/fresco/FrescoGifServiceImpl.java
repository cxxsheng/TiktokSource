package com.bytedance.caijing.sdk.infra.base.impl.fresco;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.base.ktextension.CJPayBasicExtensionKt;
import com.bytedance.caijing.sdk.infra.base.api.fresco.FrescoGifListener;
import com.bytedance.caijing.sdk.infra.base.api.fresco.FrescoGifService;
import com.bytedance.caijing.sdk.infra.base.api.fresco.ImageLoadListener;
import com.bytedance.caijing.sdk.infra.base.api.fresco.ImageMeta;
import com.bytedance.caijing.sdk.infra.base.api.fresco.ImageOptions;
import com.bytedance.caijing.sdk.infra.base.core.support.CJCallback;
import com.bytedance.caijing.sdk.infra.base.core.support.CJResult;
import com.bytedance.caijing.sdk.infra.base.impl.fresco.FrescoGifServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.cache.common.SimpleCacheKey;
import com.facebook.common.executors.CallerThreadExecutor;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.controller.ControllerListener;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.GenericDraweeHierarchyBuilder;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.DraweeView;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.fresco.animation.backend.AnimationBackend;
import com.facebook.fresco.animation.backend.AnimationBackendDelegate;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.fresco.animation.drawable.BaseAnimationListener;
import com.facebook.imagepipeline.core.ImagePipeline;
import com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber;
import com.facebook.imagepipeline.image.CloseableBitmap;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes32.dex */
public final class FrescoGifServiceImpl implements FrescoGifService {

    /* loaded from: classes30.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] LIZ;

        static {
            int[] iArr = new int[Bitmap.Config.values().length];
            try {
                iArr[Bitmap.Config.ARGB_8888.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.fre.FrescoGifServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[Bitmap.Config.RGB_565.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.cai.sd.inf1.ba.im.fre.FrescoGifServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[Bitmap.Config.ARGB_4444.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.b.cai.sd.inf1.ba.im.fre.FrescoGifServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[Bitmap.Config.ALPHA_8.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.b.cai.sd.inf1.ba.im.fre.FrescoGifServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            LIZ = iArr;
        }
    }

    public static final class LoopCountBackend extends AnimationBackendDelegate<AnimationBackend> {
        public final int LIZ;

        @Override // com.facebook.fresco.animation.backend.AnimationBackendDelegate, com.facebook.fresco.animation.backend.AnimationInformation
        public final int getLoopCount() {
            return this.LIZ;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LoopCountBackend(AnimationBackend animationBackend, int i) {
            super(animationBackend);
            Intrinsics.checkNotNullParameter(animationBackend, "animationBackend");
            this.LIZ = i;
        }
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.fresco.FrescoGifService
    public final boolean cacheExist(String str) {
        return LIZ(str);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.fresco.FrescoGifService
    public final ImageView getSimpleDraweeView(Context context) {
        return new SimpleDraweeView(context);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.fresco.FrescoGifService
    public final void frescoInitialize(Context context) {
        if (!Fresco.hasBeenInitialized()) {
            Fresco.initialize(context);
        }
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.fresco.FrescoGifService
    public final Uri buildUriFromFresco(int i) {
        return new Uri.Builder().scheme("res").path(String.valueOf(i)).build();
    }

    public static boolean LIZ(String str) {
        if (str != null) {
            try {
                if (!StringsKt__StringsKt.isBlank(str)) {
                    if (Fresco.getImagePipelineFactory().getMainBufferedDiskCache().containsSync(new SimpleCacheKey(str))) {
                        return true;
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.cai.sd.inf1.ba.im.fre.fre6", "con36inbuf6dis3ca", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        if (LIZIZ(str)) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ(String str) {
        if (str != null) {
            try {
                if (!StringsKt__StringsKt.isBlank(str)) {
                    return Fresco.getImagePipelineFactory().getMainFileCache().hasKey(new SimpleCacheKey(str));
                }
                return false;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.cai.sd.inf1.ba.im.fre.fre6", "con36infica", "java/lang/Throwable", ProfileManager.VERSION);
                return false;
            }
        }
        return false;
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.fresco.FrescoGifService
    public final Bitmap getCacheImageWithUrl(Context context, String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            if (LIZIZ(url)) {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(Fresco.getImagePipelineFactory().getMainFileCache().getResource(new SimpleCacheKey(url)).openStream());
            }
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cai.sd.inf1.ba.im.fre.fre6", "gcaimwur", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.fresco.FrescoGifService
    public final void preLoad(Context context, String str) {
        if (!LIZ(str) && context != null && str != null && !StringsKt__StringsKt.isBlank(str)) {
            try {
                if (!Fresco.hasBeenInitialized()) {
                    Fresco.initialize(context);
                }
                ImagePipeline imagePipeline = Fresco.getImagePipeline();
                ImageRequest imageRequestFromUri = ImageRequest.fromUri(Uri.parse(str));
                imagePipeline.prefetchToBitmapCache(imageRequestFromUri, context);
                imagePipeline.prefetchToDiskCache(imageRequestFromUri, context);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.cai.sd.inf1.ba.im.fre.fre6", "pre1lo", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.fresco.FrescoGifService
    public final ImageView getSimpleDraweeView(Context context, ImageOptions options) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(options, "options");
        GenericDraweeHierarchyBuilder genericDraweeHierarchyBuilder = new GenericDraweeHierarchyBuilder(context.getResources());
        RoundingParams roundingParams = new RoundingParams();
        Float cornerRadius = options.getCornerRadius();
        if (cornerRadius != null) {
            roundingParams.setCornersRadius(CJPayBasicExtensionKt.dip2pxF(cornerRadius.floatValue(), context));
        }
        float[] cornerRadii = options.getCornerRadii();
        if (cornerRadii != null && cornerRadii.length == 4) {
            roundingParams.setCornersRadii(CJPayBasicExtensionKt.dip2pxF(cornerRadii[0], context), CJPayBasicExtensionKt.dip2pxF(cornerRadii[1], context), CJPayBasicExtensionKt.dip2pxF(cornerRadii[2], context), CJPayBasicExtensionKt.dip2pxF(cornerRadii[3], context));
        }
        roundingParams.setRoundAsCircle(options.getRoundAsCircle());
        genericDraweeHierarchyBuilder.setRoundingParams(roundingParams);
        Drawable placeholderImage = options.getPlaceholderImage();
        if (placeholderImage != null) {
            genericDraweeHierarchyBuilder.setPlaceholderImage(placeholderImage, ScalingUtils.ScaleType.CENTER_CROP);
        }
        SimpleDraweeView simpleDraweeView = new SimpleDraweeView(context);
        simpleDraweeView.setHierarchy(genericDraweeHierarchyBuilder.build());
        return simpleDraweeView;
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.fresco.FrescoGifService
    public final void downloadImage(Context context, String url, final CJCallback<ImageMeta> callback) {
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (url.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            callback.onResult(new CJResult<>(-1, "url empty", null));
            return;
        }
        try {
            Fresco.getImagePipeline().fetchDecodedImage(ImageRequestBuilder.newBuilderWithSource(Uri.parse(url)).build(), context).subscribe(new BaseBitmapDataSubscriber() { // from class: com.bytedance.caijing.sdk.infra.base.impl.fresco.FrescoGifServiceImpl.downloadImage.1
                @Override // com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber
                public final void onNewResultImpl(Bitmap bitmap) {
                }

                @Override // com.facebook.datasource.BaseDataSubscriber
                public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
                    if (dataSource != null) {
                        dataSource.close();
                    }
                    callback.onResult(new CJResult<>(-1, "load fail", null));
                }

                @Override // com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber, com.facebook.datasource.BaseDataSubscriber
                public final void onNewResultImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
                    CloseableImage closeableImage;
                    int i;
                    Intrinsics.checkNotNullParameter(dataSource, "dataSource");
                    if (!dataSource.isFinished()) {
                        return;
                    }
                    CloseableReference<CloseableImage> result = dataSource.getResult();
                    ImageMeta imageMeta = null;
                    if (result != null && (closeableImage = result.get()) != null && (closeableImage instanceof CloseableBitmap)) {
                        FrescoGifServiceImpl frescoGifServiceImpl = this;
                        CloseableBitmap closeableBitmap = (CloseableBitmap) closeableImage;
                        Bitmap underlyingBitmap = closeableBitmap.getUnderlyingBitmap();
                        if (underlyingBitmap != null) {
                            Bitmap bitmapCopy = underlyingBitmap.copy(underlyingBitmap.getConfig(), true);
                            Intrinsics.checkNotNullExpressionValue(bitmapCopy, "copy(...)");
                            frescoGifServiceImpl.getClass();
                            int i2 = 2;
                            if (closeableImage.isHitDiskCache()) {
                                i = 2;
                            } else if (closeableImage.isHitMemoryCache()) {
                                i = 1;
                            } else {
                                i = 0;
                            }
                            int width = underlyingBitmap.getWidth() * underlyingBitmap.getHeight();
                            Bitmap.Config config = underlyingBitmap.getConfig();
                            Intrinsics.checkNotNullExpressionValue(config, "getConfig(...)");
                            int i3 = WhenMappings.LIZ[config.ordinal()];
                            if (i3 != 1) {
                                if (i3 != 2 && i3 != 3) {
                                    i2 = 1;
                                }
                            } else {
                                i2 = 4;
                            }
                            imageMeta = new ImageMeta(bitmapCopy, i, 0, width * i2, closeableBitmap.getWidth(), closeableBitmap.getHeight());
                        }
                    }
                    try {
                        callback.onResult(new CJResult<>(1, "", imageMeta));
                    } finally {
                        CloseableReference.closeSafely(result);
                    }
                }
            }, CallerThreadExecutor.getInstance());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cai.sd.inf1.ba.im.fre.fre6", "dowim", "java/lang/Throwable", ProfileManager.VERSION);
            callback.onResult(new CJResult<>(-1, th.toString(), null));
        }
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.fresco.FrescoGifService
    public final void loadImage(ImageView view, String imageUrl, final ImageLoadListener listener) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (view instanceof SimpleDraweeView) {
            DraweeView draweeView = (DraweeView) view;
            draweeView.setTag(imageUrl);
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(draweeView.getController());
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new ControllerListener<ImageInfo>() { // from class: com.bytedance.caijing.sdk.infra.base.impl.fresco.FrescoGifServiceImpl.loadImage.1
                @Override // com.facebook.drawee.controller.ControllerListener
                public final void onIntermediateImageFailed(String str, Throwable th) {
                }

                @Override // com.facebook.drawee.controller.ControllerListener
                public final void onRelease(String str) {
                }

                @Override // com.facebook.drawee.controller.ControllerListener
                public final void onSubmit(String str, Object obj) {
                }

                @Override // com.facebook.drawee.controller.ControllerListener
                public final /* bridge */ /* synthetic */ void onIntermediateImageSet(String str, ImageInfo imageInfo) {
                }

                @Override // com.facebook.drawee.controller.ControllerListener
                public final void onFailure(String str, Throwable th) {
                    listener.onFailure(str, th);
                }

                @Override // com.facebook.drawee.controller.ControllerListener
                public final void onFinalImageSet(String str, ImageInfo imageInfo, Animatable animatable) {
                    Integer numValueOf;
                    ImageInfo imageInfo2 = imageInfo;
                    listener.onFinalImageSet(str, animatable);
                    ImageLoadListener imageLoadListener = listener;
                    Integer numValueOf2 = null;
                    if (imageInfo2 != null) {
                        numValueOf = Integer.valueOf(imageInfo2.getWidth());
                        numValueOf2 = Integer.valueOf(imageInfo2.getHeight());
                    } else {
                        numValueOf = null;
                    }
                    imageLoadListener.onFinalImageSetWithSize(str, animatable, numValueOf, numValueOf2);
                }
            });
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilder = pipelineDraweeControllerBuilderNewDraweeControllerBuilder;
            pipelineDraweeControllerBuilder.setUri(Uri.parse(imageUrl));
            draweeView.setController(pipelineDraweeControllerBuilder.build());
            return;
        }
        listener.onFailure(null, new Error("not SimpleDraweeView"));
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.fresco.FrescoGifService
    public final void loadCircleImage(ImageView view, String imageUrl, Drawable drawable, final ImageLoadListener listener) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (view instanceof SimpleDraweeView) {
            DraweeView draweeView = (DraweeView) view;
            draweeView.setTag(imageUrl);
            GenericDraweeHierarchy genericDraweeHierarchy = (GenericDraweeHierarchy) draweeView.getHierarchy();
            RoundingParams roundingParams = new RoundingParams();
            roundingParams.setRoundAsCircle(true);
            genericDraweeHierarchy.setRoundingParams(roundingParams);
            genericDraweeHierarchy.setPlaceholderImage(drawable);
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(draweeView.getController());
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new ControllerListener<ImageInfo>() { // from class: com.bytedance.caijing.sdk.infra.base.impl.fresco.FrescoGifServiceImpl.loadCircleImage.2
                @Override // com.facebook.drawee.controller.ControllerListener
                public final void onIntermediateImageFailed(String str, Throwable th) {
                }

                @Override // com.facebook.drawee.controller.ControllerListener
                public final void onRelease(String str) {
                }

                @Override // com.facebook.drawee.controller.ControllerListener
                public final void onSubmit(String str, Object obj) {
                }

                @Override // com.facebook.drawee.controller.ControllerListener
                public final /* bridge */ /* synthetic */ void onIntermediateImageSet(String str, ImageInfo imageInfo) {
                }

                @Override // com.facebook.drawee.controller.ControllerListener
                public final void onFailure(String str, Throwable th) {
                    listener.onFailure(str, th);
                }

                @Override // com.facebook.drawee.controller.ControllerListener
                public final void onFinalImageSet(String str, ImageInfo imageInfo, Animatable animatable) {
                    listener.onFinalImageSet(str, animatable);
                }
            });
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilder = pipelineDraweeControllerBuilderNewDraweeControllerBuilder;
            pipelineDraweeControllerBuilder.setUri(Uri.parse(imageUrl));
            draweeView.setController(pipelineDraweeControllerBuilder.build());
            return;
        }
        listener.onFailure(null, new Error("not SimpleDraweeView"));
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.fresco.FrescoGifService
    public final void startGif(Context context, ImageView imageView, Uri uri, Drawable drawable, final int i, final FrescoGifListener frescoGifListener) {
        DraweeView draweeView;
        Resources resources = null;
        if ((imageView instanceof SimpleDraweeView) && (draweeView = (DraweeView) imageView) != null && uri != null && context != null && !((Activity) context).isFinishing()) {
            if (!Fresco.hasBeenInitialized()) {
                Fresco.initialize(context);
            }
            if (context != null) {
                resources = context.getResources();
            }
            GenericDraweeHierarchyBuilder genericDraweeHierarchyBuilder = new GenericDraweeHierarchyBuilder(resources);
            genericDraweeHierarchyBuilder.setFadeDuration(0);
            genericDraweeHierarchyBuilder.setPlaceholderImage(drawable);
            draweeView.setHierarchy(genericDraweeHierarchyBuilder.build());
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(uri);
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new BaseControllerListener<ImageInfo>() { // from class: com.bytedance.caijing.sdk.infra.base.impl.fresco.FrescoGifServiceImpl$startGif$2$1$1
                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFailure(String str, Throwable th) {
                    FrescoGifListener frescoGifListener2 = frescoGifListener;
                    if (frescoGifListener2 != null) {
                        frescoGifListener2.onLoadFail();
                    }
                }

                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFinalImageSet(String str, Object obj, final Animatable animatable) {
                    AnimatedDrawable2 animatedDrawable2;
                    if (animatable != null) {
                        final FrescoGifListener frescoGifListener2 = frescoGifListener;
                        int i2 = i;
                        if (frescoGifListener2 != null) {
                            frescoGifListener2.onFinalImageSet(animatable);
                        }
                        try {
                            if ((animatable instanceof AnimatedDrawable2) && (animatedDrawable2 = (AnimatedDrawable2) animatable) != null) {
                                AnimationBackend animationBackend = animatedDrawable2.getAnimationBackend();
                                Intrinsics.checkNotNull(animationBackend);
                                animatedDrawable2.setAnimationBackend(new FrescoGifServiceImpl.LoopCountBackend(animationBackend, i2));
                                animatedDrawable2.setAnimationListener(new BaseAnimationListener() { // from class: com.bytedance.caijing.sdk.infra.base.impl.fresco.FrescoGifServiceImpl$startGif$2$1$1$onFinalImageSet$1$1$1
                                    @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                                    public final void onAnimationStart(AnimatedDrawable2 animatedDrawable22) {
                                        FrescoGifListener frescoGifListener3 = frescoGifListener2;
                                        if (frescoGifListener3 != null) {
                                            frescoGifListener3.onStart(animatedDrawable22);
                                        }
                                    }

                                    @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                                    public final void onAnimationRepeat(AnimatedDrawable2 animatedDrawable22) {
                                        FrescoGifListener frescoGifListener3 = frescoGifListener2;
                                        if (frescoGifListener3 != null) {
                                            frescoGifListener3.onRepeat(animatable);
                                        }
                                    }

                                    @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                                    public final void onAnimationStop(AnimatedDrawable2 animatedDrawable22) {
                                        if (animatedDrawable22 != null) {
                                            animatedDrawable22.setAutoMirrored(false);
                                        }
                                        FrescoGifListener frescoGifListener3 = frescoGifListener2;
                                        if (frescoGifListener3 != null) {
                                            frescoGifListener3.onStop(animatable);
                                        }
                                    }

                                    @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                                    public final void onAnimationFrame(AnimatedDrawable2 animatedDrawable22, int i3) {
                                        FrescoGifListener frescoGifListener3 = frescoGifListener2;
                                        if (frescoGifListener3 != null) {
                                            frescoGifListener3.onFrame(animatedDrawable22, i3);
                                        }
                                    }
                                });
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.cai.sd.inf1.ba.im.fre.FrescoGifServiceImpl$startGif$2$1$1", "onFinalImageSet", "java/lang/Throwable", ProfileManager.VERSION);
                            if (frescoGifListener2 != null) {
                                frescoGifListener2.onLoadFail();
                            }
                        }
                    }
                }
            });
            draweeView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
        }
    }
}
