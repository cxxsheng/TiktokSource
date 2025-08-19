package com.ss.android.ugc.aweme.innerpush.tools;

import X.C0G0D;
import X.C1746130vQm;
import X.C1892360zEd;
import X.C2227308hI;
import X.InterfaceC1892800zFL;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.common.utility.io.FileUtils;
import com.bytedance.lighten.core.CacheChoice;
import com.bytedance.lighten.core.ISmartImageView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.ImageDisplayListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.binaryresource.BinaryResource;
import com.facebook.binaryresource.FileBinaryResource;
import com.facebook.cache.common.CacheKey;
import com.facebook.cache.disk.FileCache;
import com.facebook.common.executors.UiThreadImmediateExecutorService;
import com.facebook.common.memory.PooledByteBuffer;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.BaseDataSubscriber;
import com.facebook.datasource.DataSource;
import com.facebook.datasource.DataSubscriber;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.controller.ControllerListener;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.view.DraweeView;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.cache.DefaultCacheKeyFactory;
import com.facebook.imagepipeline.common.ImageDecodeOptions;
import com.facebook.imagepipeline.common.ImageDecodeOptionsBuilder;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.core.ImagePipeline;
import com.facebook.imagepipeline.core.ImagePipelineFactory;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.listener.BaseRequestListener;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.facebook.imagepipeline.request.Postprocessor;
import com.ss.android.image.BaseImageManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.AppImageUri;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.service.IIMMainProxy;
import com.ss.android.ugc.aweme.im.service.IIMService;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS85S0201000_37;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes32.dex */
public final class ImFrescoHelper {
    public static final ImFrescoHelper INSTANCE = new ImFrescoHelper();
    public static final Lazy imService$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS335S0000000_37.get$arr$(557));
    public static final ImFrescoHelper$requestListener$1 requestListener = new BaseRequestListener() { // from class: com.ss.android.ugc.aweme.innerpush.tools.ImFrescoHelper$requestListener$1
        @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
        public void onRequestFailure(ImageRequest imageRequest, String str, Throwable th, boolean z) {
        }

        @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
        public void onRequestStart(ImageRequest imageRequest, Object obj, String str, boolean z) {
        }

        @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
        public void onRequestSuccess(ImageRequest imageRequest, String str, boolean z) {
        }

        @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.producers.ProducerListener
        public void onUltimateProducerReached(String str, String str2, boolean z) {
        }
    };
    public static final InterfaceC1892800zFL lightenRequestListener = new InterfaceC1892800zFL() { // from class: com.ss.android.ugc.aweme.innerpush.tools.ImFrescoHelper$lightenRequestListener$1
        @Override // X.InterfaceC1892800zFL
        public void onRequestCancellation(String str) {
        }

        @Override // X.InterfaceC1892800zFL
        public void onRequestFailure(Uri uri, C1892360zEd c1892360zEd, String str, Throwable th, boolean z) {
        }

        @Override // X.InterfaceC1892800zFL
        public void onRequestStart(Uri uri, C1892360zEd c1892360zEd, Object obj, String str, boolean z) {
        }

        @Override // X.InterfaceC1892800zFL
        public void onRequestSuccess(Uri uri, C1892360zEd c1892360zEd, String str, boolean z) {
        }

        @Override // X.InterfaceC1892800zFL
        public void onUltimateProducerReached(String str, String str2, boolean z) {
        }
    };

    public interface FetchDecodedImgCallback {
        void onFailure(RuntimeException runtimeException);

        void onSuccess(DataSource<CloseableReference<CloseableImage>> dataSource);
    }

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AppImageUri.Type.values().length];
            try {
                iArr[AppImageUri.Type.RES_ID.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.inn.t.ImFrescoHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[AppImageUri.Type.URL_MODEL.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.inn.t.ImFrescoHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[AppImageUri.Type.URL.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.inn.t.ImFrescoHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @JvmStatic
    public static /* synthetic */ void getLightenRequestListener$annotations() {
    }

    public static final InterfaceC1892800zFL getLightenRequestListener() {
        return lightenRequestListener;
    }

    @JvmStatic
    public static final boolean userFrescoImCache() {
        return getImFrescoExpValue().LIZ;
    }

    private final IIMService getImService() {
        return (IIMService) imService$delegate.getValue();
    }

    @JvmStatic
    public static final C1746130vQm getImFrescoExpValue() {
        C1746130vQm c1746130vQmUserFrescoImCache;
        IIMMainProxy imMainProxy = INSTANCE.getImService().getImMainProxy();
        if (imMainProxy == null || (c1746130vQmUserFrescoImCache = imMainProxy.userFrescoImCache()) == null) {
            return new C1746130vQm(false, 0, 0, 0);
        }
        return c1746130vQmUserFrescoImCache;
    }

    @JvmStatic
    public static final ControllerListener<ImageInfo> createMonitorListener(final ControllerListener<ImageInfo> controllerListener) {
        return new ControllerListener<ImageInfo>() { // from class: com.ss.android.ugc.aweme.innerpush.tools.ImFrescoHelper.createMonitorListener.1
            @Override // com.facebook.drawee.controller.ControllerListener
            public void onRelease(String id) {
                Intrinsics.checkNotNullParameter(id, "id");
                ControllerListener<ImageInfo> controllerListener2 = controllerListener;
                if (controllerListener2 != null) {
                    controllerListener2.onRelease(id);
                }
            }

            @Override // com.facebook.drawee.controller.ControllerListener
            public void onIntermediateImageSet(String id, ImageInfo imageInfo) {
                Intrinsics.checkNotNullParameter(id, "id");
                ControllerListener<ImageInfo> controllerListener2 = controllerListener;
                if (controllerListener2 != null) {
                    controllerListener2.onIntermediateImageSet(id, imageInfo);
                }
            }

            @Override // com.facebook.drawee.controller.ControllerListener
            public void onFailure(String id, Throwable throwable) {
                Intrinsics.checkNotNullParameter(id, "id");
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                ControllerListener<ImageInfo> controllerListener2 = controllerListener;
                if (controllerListener2 != null) {
                    controllerListener2.onFailure(id, throwable);
                }
            }

            @Override // com.facebook.drawee.controller.ControllerListener
            public void onIntermediateImageFailed(String id, Throwable throwable) {
                Intrinsics.checkNotNullParameter(id, "id");
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                ControllerListener<ImageInfo> controllerListener2 = controllerListener;
                if (controllerListener2 != null) {
                    controllerListener2.onIntermediateImageFailed(id, throwable);
                }
            }

            @Override // com.facebook.drawee.controller.ControllerListener
            public void onSubmit(String id, Object callerContext) {
                Intrinsics.checkNotNullParameter(id, "id");
                Intrinsics.checkNotNullParameter(callerContext, "callerContext");
                ControllerListener<ImageInfo> controllerListener2 = controllerListener;
                if (controllerListener2 != null) {
                    controllerListener2.onSubmit(id, callerContext);
                }
            }

            @Override // com.facebook.drawee.controller.ControllerListener
            public void onFinalImageSet(String id, ImageInfo imageInfo, Animatable animatable) {
                Intrinsics.checkNotNullParameter(id, "id");
                ControllerListener<ImageInfo> controllerListener2 = controllerListener;
                if (controllerListener2 != null) {
                    controllerListener2.onFinalImageSet(id, imageInfo, animatable);
                }
            }
        };
    }

    private final String buildCallerId(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("%%from=im");
        return StringBuilderCache.release(sb);
    }

    @JvmStatic
    public static final boolean isUrlModelValid(UrlModel urlModel) {
        if (urlModel != null && urlModel.getUrlList() != null) {
            List<String> urlList = urlModel.getUrlList();
            Intrinsics.checkNotNull(urlList);
            if (urlList.size() > 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    @JvmStatic
    public static final String getImageFilePath(String str) {
        boolean z;
        BinaryResource resource;
        FileBinaryResource fileBinaryResource;
        File file;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return "";
        }
        Uri uri = Uri.parse(str);
        if (!INSTANCE.isDownloaded(uri, false, false)) {
            return "";
        }
        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(uri);
        if (userFrescoImCache()) {
            imageRequestBuilderNewBuilderWithSource.setCustomCacheName("im_fresco_cache");
            imageRequestBuilderNewBuilderWithSource.setCacheChoice(ImageRequest.CacheChoice.CUSTOM);
        }
        ImageRequest imageRequestBuild = imageRequestBuilderNewBuilderWithSource.build();
        if (imageRequestBuild == null) {
            return "";
        }
        CacheKey encodedCacheKey = DefaultCacheKeyFactory.getInstance().getEncodedCacheKey(imageRequestBuild, null);
        if (userFrescoImCache()) {
            FileCache fileCache = ImagePipelineFactory.getInstance().getCustomImageFileCacheMap().get(imageRequestBuild.getCustomCacheName());
            if (fileCache == null) {
                return "";
            }
            resource = fileCache.getResource(encodedCacheKey);
        } else {
            resource = ImagePipelineFactory.getInstance().getMainFileCache().getResource(encodedCacheKey);
        }
        if (resource == null || !(resource instanceof FileBinaryResource) || (fileBinaryResource = (FileBinaryResource) resource) == null || (file = fileBinaryResource.getFile()) == null) {
            return "";
        }
        String absolutePath = file.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        return absolutePath;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static final void loadLighten(final FrescoLoadParams params) {
        LightenImageRequestBuilder lightenImageRequestBuilderLoad;
        Intrinsics.checkNotNullParameter(params, "params");
        ImageView view = params.getView();
        if (view == 0) {
            return;
        }
        if (isUrlModelValid(params.getUrlModel())) {
            lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(params.getUrlModel()));
        } else if (!TextUtils.isEmpty(params.getUrl())) {
            String url = params.getUrl();
            Intrinsics.checkNotNull(url);
            lightenImageRequestBuilderLoad = Lighten.load(url);
        } else if (params.getResId() != -1) {
            lightenImageRequestBuilderLoad = Lighten.load(params.getResId());
        } else {
            return;
        }
        if (lightenImageRequestBuilderLoad != null) {
            ImFrescoHelper imFrescoHelper = INSTANCE;
            imFrescoHelper.generaDefaultDrawable(view, params);
            lightenImageRequestBuilderLoad.LJJIJ = CacheChoice.CUSTOM;
            if (params.getUseEncrypt()) {
                lightenImageRequestBuilderLoad.LJJJJI = "im_encrypt_fresco_cache";
            } else if (params.getUsePrivate()) {
                lightenImageRequestBuilderLoad.LJJJJI = "im_private_fresco_cache";
            } else if (userFrescoImCache()) {
                lightenImageRequestBuilderLoad.LJJJJI = "im_fresco_cache";
            } else {
                lightenImageRequestBuilderLoad.LJJIJ = CacheChoice.DEFAULT;
            }
            lightenImageRequestBuilderLoad.callerId(imFrescoHelper.buildCallerId(params.getCallerId()));
            if (params.getCircleOptions() != null) {
                lightenImageRequestBuilderLoad.circle(params.getCircleOptions());
            }
            lightenImageRequestBuilderLoad.LJJJJJ = lightenRequestListener;
            if (view instanceof ISmartImageView) {
                lightenImageRequestBuilderLoad.into((ISmartImageView) view);
            } else {
                lightenImageRequestBuilderLoad.intoImageView(view);
            }
            lightenImageRequestBuilderLoad.autoPlayAnimations(params.getAutoPlayAnimations());
            Bitmap.Config config = params.getConfig();
            if (config == null) {
                config = Bitmap.Config.RGB_565;
            }
            lightenImageRequestBuilderLoad.bitmapConfig(config);
            lightenImageRequestBuilderLoad.display(new ImageDisplayListener() { // from class: com.ss.android.ugc.aweme.innerpush.tools.ImFrescoHelper.loadLighten.1
                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public void onRelease(Uri uri) {
                    ImLightenDisplayListener lightenDisplayListener = params.getLightenDisplayListener();
                    if (lightenDisplayListener != null) {
                        lightenDisplayListener.onRelease(uri);
                    }
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public void onIntermediateImageFailed(Uri uri, Throwable th) {
                    ImLightenDisplayListener lightenDisplayListener = params.getLightenDisplayListener();
                    if (lightenDisplayListener != null) {
                        lightenDisplayListener.onIntermediateImageFailed(uri, th);
                    }
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public void onIntermediateImageSet(Uri uri, com.bytedance.lighten.core.ImageInfo imageInfo) {
                    ImLightenDisplayListener lightenDisplayListener = params.getLightenDisplayListener();
                    if (lightenDisplayListener != null) {
                        lightenDisplayListener.onIntermediateImageSet(uri, imageInfo);
                    }
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public void onStart(Uri uri, View view2) {
                    ImLightenDisplayListener lightenDisplayListener = params.getLightenDisplayListener();
                    if (lightenDisplayListener != null) {
                        lightenDisplayListener.onStart(uri, view2);
                    }
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public void onFailed(Uri uri, View view2, Throwable th) {
                    ImLightenDisplayListener lightenDisplayListener = params.getLightenDisplayListener();
                    if (lightenDisplayListener != null) {
                        lightenDisplayListener.onFailed(uri, view2, th);
                    }
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public void onComplete(Uri uri, View view2, com.bytedance.lighten.core.ImageInfo imageInfo, Animatable animatable) {
                    ImLightenDisplayListener lightenDisplayListener = params.getLightenDisplayListener();
                    if (lightenDisplayListener != null) {
                        lightenDisplayListener.onComplete(uri, view2, imageInfo, animatable);
                    }
                }
            });
        }
    }

    @JvmStatic
    public static final void loadFresco(final FrescoLoadParams params) {
        ImageRequestBuilder imageRequestBuilder;
        ImageRequest imageRequestBuild;
        Intrinsics.checkNotNullParameter(params, "params");
        if (!Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            Task.call(new Callable() { // from class: com.ss.android.ugc.aweme.innerpush.tools.ImFrescoHelper.loadFresco.1
                @Override // java.util.concurrent.Callable
                public /* bridge */ /* synthetic */ Object call() {
                    call();
                    return Unit.INSTANCE;
                }

                @Override // java.util.concurrent.Callable
                public final void call() {
                    ImFrescoHelper.loadFresco(params);
                }
            }, Task.UI_THREAD_EXECUTOR);
            return;
        }
        ImageView view = params.getView();
        if (view == null) {
            return;
        }
        ImFrescoHelper imFrescoHelper = INSTANCE;
        imFrescoHelper.generaDefaultDrawable(view, params);
        ResizeOptions resizeOptions = null;
        if (params.getWidth() > 0 && params.getHeight() > 0) {
            resizeOptions = params.getMaxBitmapSize() > 0.0f ? new ResizeOptions(params.getWidth(), params.getHeight(), params.getMaxBitmapSize()) : new ResizeOptions(params.getWidth(), params.getHeight());
        }
        if (isUrlModelValid(params.getUrlModel()) && (view instanceof SimpleDraweeView)) {
            Priority priority = params.getPriority();
            if (priority == null) {
                priority = Priority.MEDIUM;
            }
            Bitmap.Config config = params.getConfig();
            if (config == null) {
                config = Bitmap.Config.RGB_565;
            }
            ImageRequest[] imageRequestArray = imFrescoHelper.getImageRequestArray(params.getUrlModel(), priority, config, resizeOptions, params.getPostprocessor(), params.getUsePrivate(), params.getForceGifStatic());
            if (imageRequestArray.length == 0) {
                return;
            }
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            DraweeView draweeView = (DraweeView) view;
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(draweeView.getController());
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setFirstAvailableImageRequests(imageRequestArray);
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilder = pipelineDraweeControllerBuilderNewDraweeControllerBuilder;
            if (!TextUtils.isEmpty(params.getLowUrl()) && (imageRequestBuilder = imFrescoHelper.getImageRequestBuilder(params.getLowUrl(), Priority.MEDIUM, Bitmap.Config.RGB_565, resizeOptions, params.getPostprocessor(), params.getUsePrivate(), params.getUseEncrypt(), params.getForceGifStatic())) != null && (imageRequestBuild = imageRequestBuilder.build()) != null) {
                pipelineDraweeControllerBuilder.setLowResImageRequest(imageRequestBuild);
                pipelineDraweeControllerBuilder.setRetainImageOnFailure(true);
            }
            imFrescoHelper.generaFrescoControll(pipelineDraweeControllerBuilder, params);
            pipelineDraweeControllerBuilder.setCallerContext((Object) imFrescoHelper.buildCallerId(params.getCallerId()));
            pipelineDraweeControllerBuilder.setAutoPlayAnimations(params.getAutoPlayAnimations());
            draweeView.setController(pipelineDraweeControllerBuilder.build());
            return;
        }
        if (!TextUtils.isEmpty(params.getUrl()) && (view instanceof SimpleDraweeView)) {
            ImageRequestBuilder imageRequestBuilder2 = imFrescoHelper.getImageRequestBuilder(params.getUrl(), params.getPriority(), params.getConfig(), resizeOptions, params.getPostprocessor(), params.getUsePrivate(), params.getUseEncrypt(), params.getForceGifStatic());
            if (imageRequestBuilder2 == null) {
                return;
            }
            if (params.getConfig() != null) {
                ImageDecodeOptionsBuilder imageDecodeOptionsBuilder = new ImageDecodeOptionsBuilder();
                imageDecodeOptionsBuilder.setBitmapConfig(params.getConfig());
                imageDecodeOptionsBuilder.setForceStaticImage(params.getForceGifStatic());
                imageRequestBuilder2.setImageDecodeOptions(new ImageDecodeOptions(imageDecodeOptionsBuilder));
            }
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder2 = Fresco.newDraweeControllerBuilder();
            DraweeView draweeView2 = (DraweeView) view;
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setOldController(draweeView2.getController());
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setImageRequest(imageRequestBuilder2.build());
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilder2 = pipelineDraweeControllerBuilderNewDraweeControllerBuilder2;
            imFrescoHelper.generaFrescoControll(pipelineDraweeControllerBuilder2, params);
            pipelineDraweeControllerBuilder2.setAutoPlayAnimations(params.getAutoPlayAnimations());
            pipelineDraweeControllerBuilder2.setCallerContext((Object) imFrescoHelper.buildCallerId(params.getCallerId()));
            draweeView2.setController(pipelineDraweeControllerBuilder2.build());
            return;
        }
        if (params.getResId() != -1) {
            view.setImageURI(ImageRequestBuilder.newBuilderWithResourceId(params.getResId()).build().getSourceUri());
        }
    }

    private final void generaFrescoControll(PipelineDraweeControllerBuilder pipelineDraweeControllerBuilder, final FrescoLoadParams frescoLoadParams) {
        if (TextUtils.isEmpty(frescoLoadParams.getCallerId())) {
            if (pipelineDraweeControllerBuilder != null) {
                pipelineDraweeControllerBuilder.setControllerListener(frescoLoadParams.getFrescoDisplayListener());
            }
        } else if (pipelineDraweeControllerBuilder != null) {
            pipelineDraweeControllerBuilder.setControllerListener(new BaseControllerListener<ImageInfo>() { // from class: com.ss.android.ugc.aweme.innerpush.tools.ImFrescoHelper.generaFrescoControll.1
                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public void onRelease(String str) {
                    BaseControllerListener<ImageInfo> frescoDisplayListener = frescoLoadParams.getFrescoDisplayListener();
                    if (frescoDisplayListener != null) {
                        frescoDisplayListener.onRelease(str);
                    }
                }

                @Override // com.facebook.drawee.controller.BaseControllerListener
                public void onControllerStart(ImageRequest imageRequest, long j) {
                    BaseControllerListener<ImageInfo> frescoDisplayListener = frescoLoadParams.getFrescoDisplayListener();
                    if (frescoDisplayListener != null) {
                        frescoDisplayListener.onControllerStart(imageRequest, j);
                    }
                }

                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public void onFailure(String str, Throwable th) {
                    BaseControllerListener<ImageInfo> frescoDisplayListener = frescoLoadParams.getFrescoDisplayListener();
                    if (frescoDisplayListener != null) {
                        frescoDisplayListener.onFailure(str, th);
                    }
                }

                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public void onIntermediateImageFailed(String str, Throwable th) {
                    BaseControllerListener<ImageInfo> frescoDisplayListener = frescoLoadParams.getFrescoDisplayListener();
                    if (frescoDisplayListener != null) {
                        frescoDisplayListener.onIntermediateImageFailed(str, th);
                    }
                }

                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public void onSubmit(String str, Object obj) {
                    BaseControllerListener<ImageInfo> frescoDisplayListener = frescoLoadParams.getFrescoDisplayListener();
                    if (frescoDisplayListener != null) {
                        frescoDisplayListener.onSubmit(str, obj);
                    }
                }

                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public void onIntermediateImageSet(String str, ImageInfo imageInfo) {
                    BaseControllerListener<ImageInfo> frescoDisplayListener = frescoLoadParams.getFrescoDisplayListener();
                    if (frescoDisplayListener != null) {
                        frescoDisplayListener.onIntermediateImageSet(str, imageInfo);
                    }
                }

                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public void onFinalImageSet(String str, ImageInfo imageInfo, Animatable animatable) {
                    BaseControllerListener<ImageInfo> frescoDisplayListener = frescoLoadParams.getFrescoDisplayListener();
                    if (frescoDisplayListener != null) {
                        frescoDisplayListener.onFinalImageSet(str, imageInfo, animatable);
                    }
                }

                @Override // com.facebook.drawee.controller.BaseControllerListener
                public void onIntermediateImageSet(String str, ImageInfo imageInfo, Animatable animatable) {
                    BaseControllerListener<ImageInfo> frescoDisplayListener = frescoLoadParams.getFrescoDisplayListener();
                    if (frescoDisplayListener != null) {
                        frescoDisplayListener.onIntermediateImageSet(str, imageInfo, animatable);
                    }
                }

                /* renamed from: onFinalImageSet, reason: avoid collision after fix types in other method */
                public void onFinalImageSet2(String str, ImageInfo imageInfo, Animatable animatable, ImageRequest imageRequest, Map<Object, Object> map) {
                    onFinalImageSet(str, imageInfo, animatable);
                }

                @Override // com.facebook.drawee.controller.BaseControllerListener
                public /* bridge */ /* synthetic */ void onFinalImageSet(String str, ImageInfo imageInfo, Animatable animatable, ImageRequest imageRequest, Map map) {
                    onFinalImageSet2(str, imageInfo, animatable, imageRequest, (Map<Object, Object>) map);
                }
            });
        }
    }

    @JvmStatic
    public static final void requestImage(UrlModel urlModel, final FetchDecodedImgCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ImFrescoHelper imFrescoHelper = INSTANCE;
        final ImageRequest[] imageRequestArray = imFrescoHelper.getImageRequestArray(urlModel, Priority.MEDIUM, Bitmap.Config.RGB_565, null, null, false, false);
        final ImagePipeline imagePipeline = Fresco.getImagePipeline();
        BaseDataSubscriber<CloseableReference<CloseableImage>> baseDataSubscriber = new BaseDataSubscriber<CloseableReference<CloseableImage>>() { // from class: com.ss.android.ugc.aweme.innerpush.tools.ImFrescoHelper$requestImage$dataSubscriber$1
            public int mCurrentIndex = 1;

            @Override // com.facebook.datasource.BaseDataSubscriber
            public void onNewResultImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
                Intrinsics.checkNotNullParameter(dataSource, "dataSource");
                callback.onSuccess(dataSource);
            }

            @Override // com.facebook.datasource.BaseDataSubscriber
            public void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
                Throwable failureCause;
                if (dataSource != null) {
                    failureCause = dataSource.getFailureCause();
                } else {
                    failureCause = null;
                }
                ImFrescoHelper imFrescoHelper2 = ImFrescoHelper.INSTANCE;
                ImagePipeline imagePipeline2 = imagePipeline;
                Intrinsics.checkNotNull(imagePipeline2);
                ImageRequest[] imageRequestArr = imageRequestArray;
                int i = this.mCurrentIndex;
                this.mCurrentIndex = i + 1;
                if (!imFrescoHelper2.fetchDataImpl(imagePipeline2, imageRequestArr, i, this)) {
                    callback.onFailure(new RuntimeException(failureCause));
                }
            }
        };
        Intrinsics.checkNotNull(imagePipeline);
        imFrescoHelper.fetchDataImpl(imagePipeline, imageRequestArray, 0, baseDataSubscriber);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0085  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void bindSessionAvatar(com.ss.android.ugc.aweme.base.ui.AvatarImageView r6, X.AbstractC1859050yMu r7) {
        /*
            java.lang.String r0 = "avatarImageView"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "session"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            com.ss.android.ugc.aweme.innerpush.tools.FrescoLoadParams r2 = new com.ss.android.ugc.aweme.innerpush.tools.FrescoLoadParams
            r2.<init>(r6)
            r5 = 1
            r2.setAvatar(r5)
            com.ss.android.ugc.aweme.innerpush.tools.ImFrescoHelper r0 = com.ss.android.ugc.aweme.innerpush.tools.ImFrescoHelper.INSTANCE
            com.ss.android.ugc.aweme.im.service.IIMService r0 = r0.getImService()
            com.ss.android.ugc.aweme.im.service.IIMMainProxy r0 = r0.getImMainProxy()
            if (r0 == 0) goto L95
            boolean r0 = r0.userFrescoImPrivateCache()
        L23:
            r2.setUsePrivate(r0)
            com.ss.android.ugc.aweme.base.model.AppImageUri r4 = r7.LIZJ()
            r3 = 2131245916(0x7f083b5c, float:1.8108322E38)
            if (r4 == 0) goto L91
            com.ss.android.ugc.aweme.base.model.AppImageUri$Type r0 = r4.LIZIZ()
            if (r0 == 0) goto L4c
            int[] r1 = com.ss.android.ugc.aweme.innerpush.tools.ImFrescoHelper.WhenMappings.$EnumSwitchMapping$0
            int r0 = r0.ordinal()
            r1 = r1[r0]
            if (r1 == r5) goto L89
            r0 = 2
            if (r1 == r0) goto L62
            r0 = 3
            if (r1 != r0) goto L4c
            java.lang.String r0 = r4.LIZJ()
            r2.setUrl(r0)
        L4c:
            loadFresco(r2)
            java.lang.String r1 = r7.LJIIIZ()
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L61
            com.ss.android.ugc.aweme.innerpush.tools.ImFrescoHelper$bindSessionAvatar$1 r0 = new com.ss.android.ugc.aweme.innerpush.tools.ImFrescoHelper$bindSessionAvatar$1
            r0.<init>()
            androidx.core.view.ViewCompat.setAccessibilityDelegate(r6, r0)
        L61:
            return
        L62:
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r4.LIZLLL()
            java.util.List r0 = r0.getUrlList()
            if (r0 == 0) goto L85
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r4.LIZLLL()
            java.util.List r0 = r0.getUrlList()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r0 = r0.size()
            if (r0 == 0) goto L85
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r4.LIZLLL()
            r2.setUrlModel(r0)
            goto L4c
        L85:
            r2.setResId(r3)
            goto L4c
        L89:
            int r0 = r4.LIZ()
            r2.setResId(r0)
            goto L4c
        L91:
            r2.setResId(r3)
            goto L4c
        L95:
            r0 = 0
            goto L23
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.innerpush.tools.ImFrescoHelper.bindSessionAvatar(com.ss.android.ugc.aweme.base.ui.AvatarImageView, X.0yMu):void");
    }

    private final void generaDefaultDrawable(ImageView imageView, FrescoLoadParams frescoLoadParams) {
        if (imageView instanceof SimpleDraweeView) {
            DraweeView draweeView = (DraweeView) imageView;
            GenericDraweeHierarchy genericDraweeHierarchy = (GenericDraweeHierarchy) draweeView.getHierarchy();
            if (frescoLoadParams.getPlaceDrawable() != null) {
                if (frescoLoadParams.getPlaceScaleType() != null) {
                    genericDraweeHierarchy.setPlaceholderImage(frescoLoadParams.getPlaceDrawable(), frescoLoadParams.getPlaceScaleType());
                } else {
                    genericDraweeHierarchy.setPlaceholderImage(frescoLoadParams.getPlaceDrawable());
                }
            }
            if (frescoLoadParams.getFailureImageDrawable() != null) {
                if (frescoLoadParams.getFailureScaleType() != null) {
                    genericDraweeHierarchy.setFailureImage(frescoLoadParams.getFailureImageDrawable(), frescoLoadParams.getFailureScaleType());
                } else {
                    genericDraweeHierarchy.setFailureImage(frescoLoadParams.getFailureImageDrawable());
                }
            }
            if (frescoLoadParams.getActualImageScaleType() != null) {
                genericDraweeHierarchy.setActualImageScaleType(frescoLoadParams.getActualImageScaleType());
            }
            if (frescoLoadParams.getFailureImageDrawable() == null) {
                if (frescoLoadParams.isAvatar()) {
                    genericDraweeHierarchy.setFailureImage(ContextCompat.getDrawable(draweeView.getContext(), R.drawable.im_ic_img_signin_defaultavatar));
                } else {
                    genericDraweeHierarchy.setFailureImage(ContextCompat.getDrawable(draweeView.getContext(), R.color.__res_0x7f060040));
                }
            }
        }
    }

    @JvmStatic
    public static final boolean hasLoadCache(UrlModel urlModel, boolean z, boolean z2) {
        return !TextUtils.isEmpty(getImageUrl(urlModel, z, z2));
    }

    @JvmStatic
    public static final void bindAvatarWithFailure(SimpleDraweeView simpleDraweeView, UrlModel urlModel, Drawable drawable) {
        boolean zUserFrescoImPrivateCache;
        if (simpleDraweeView != null) {
            FrescoLoadParamsBuilder frescoLoadParamsBuilder = new FrescoLoadParamsBuilder(simpleDraweeView);
            IIMMainProxy imMainProxy = INSTANCE.getImService().getImMainProxy();
            if (imMainProxy != null) {
                zUserFrescoImPrivateCache = imMainProxy.userFrescoImPrivateCache();
            } else {
                zUserFrescoImPrivateCache = false;
            }
            frescoLoadParamsBuilder.setUsePrivate(zUserFrescoImPrivateCache);
            frescoLoadParamsBuilder.setFailureDrawable(drawable);
            frescoLoadParamsBuilder.setIsAvatar(true);
            frescoLoadParamsBuilder.setUrlModel(urlModel);
            loadFresco(frescoLoadParamsBuilder.build());
        }
    }

    @JvmStatic
    public static final void bindAvatar(SimpleDraweeView simpleDraweeView, UrlModel urlModel, String callerId) {
        boolean zUserFrescoImPrivateCache;
        Intrinsics.checkNotNullParameter(callerId, "callerId");
        if (simpleDraweeView != null) {
            FrescoLoadParamsBuilder frescoLoadParamsBuilder = new FrescoLoadParamsBuilder(simpleDraweeView);
            frescoLoadParamsBuilder.setCallerId(callerId);
            frescoLoadParamsBuilder.setUrlModel(urlModel);
            IIMMainProxy imMainProxy = INSTANCE.getImService().getImMainProxy();
            if (imMainProxy != null) {
                zUserFrescoImPrivateCache = imMainProxy.userFrescoImPrivateCache();
            } else {
                zUserFrescoImPrivateCache = false;
            }
            frescoLoadParamsBuilder.setUsePrivate(zUserFrescoImPrivateCache);
            frescoLoadParamsBuilder.setIsAvatar(true);
            loadFresco(frescoLoadParamsBuilder.build());
        }
    }

    @JvmStatic
    public static final void bindAvatarWithFailure(SimpleDraweeView simpleDraweeView, String str, Drawable drawable) {
        boolean zUserFrescoImPrivateCache;
        if (simpleDraweeView != null) {
            FrescoLoadParamsBuilder frescoLoadParamsBuilder = new FrescoLoadParamsBuilder(simpleDraweeView);
            frescoLoadParamsBuilder.setConfig(Bitmap.Config.ARGB_8888);
            IIMMainProxy imMainProxy = INSTANCE.getImService().getImMainProxy();
            if (imMainProxy != null) {
                zUserFrescoImPrivateCache = imMainProxy.userFrescoImPrivateCache();
            } else {
                zUserFrescoImPrivateCache = false;
            }
            frescoLoadParamsBuilder.setUsePrivate(zUserFrescoImPrivateCache);
            frescoLoadParamsBuilder.setFailureDrawable(drawable);
            frescoLoadParamsBuilder.setIsAvatar(true);
            frescoLoadParamsBuilder.setUrl(str);
            loadFresco(frescoLoadParamsBuilder.build());
        }
    }

    @JvmStatic
    public static final String getImageUrl(UrlModel urlModel, boolean z, boolean z2) {
        if (urlModel != null) {
            try {
                if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState(), "mounted")) {
                    List listLIZIZ = C0G0D.LIZIZ(urlModel.getUrlList());
                    if (listLIZIZ.isEmpty()) {
                        return "";
                    }
                    int size = listLIZIZ.size();
                    for (int i = 0; i < size; i++) {
                        if (INSTANCE.isDownloaded(Uri.parse((String) listLIZIZ.get(i)), z, z2)) {
                            return (String) listLIZIZ.get(i);
                        }
                    }
                    return "";
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.inn.t.imf3", "gimur", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return "";
    }

    private final boolean isDownloaded(Uri uri, boolean z, boolean z2) {
        if (uri == null) {
            return false;
        }
        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(uri);
        ImageRequest.CacheChoice cacheChoice = ImageRequest.CacheChoice.CUSTOM;
        imageRequestBuilderNewBuilderWithSource.setCacheChoice(cacheChoice);
        if (z2) {
            imageRequestBuilderNewBuilderWithSource.setCustomCacheName("im_encrypt_fresco_cache");
        } else if (z) {
            imageRequestBuilderNewBuilderWithSource.setCustomCacheName("im_private_fresco_cache");
        } else if (userFrescoImCache()) {
            imageRequestBuilderNewBuilderWithSource.setCustomCacheName("im_fresco_cache");
        } else {
            imageRequestBuilderNewBuilderWithSource.setCacheChoice(ImageRequest.CacheChoice.DEFAULT);
        }
        ImageRequest imageRequestBuild = imageRequestBuilderNewBuilderWithSource.build();
        CacheKey encodedCacheKey = DefaultCacheKeyFactory.getInstance().getEncodedCacheKey(imageRequestBuild, null);
        if (imageRequestBuilderNewBuilderWithSource.getCacheChoice() == cacheChoice) {
            FileCache fileCache = ImagePipelineFactory.getInstance().getCustomImageFileCacheMap().get(imageRequestBuild.getCustomCacheName());
            if (fileCache == null) {
                return false;
            }
            return fileCache.hasKey(encodedCacheKey);
        }
        return ImagePipelineFactory.getInstance().getMainFileCache().hasKey(encodedCacheKey);
    }

    @JvmStatic
    public static final void bindAvatar(SimpleDraweeView simpleDraweeView, String str, boolean z, String callerId) {
        boolean zUserFrescoImPrivateCache;
        Intrinsics.checkNotNullParameter(callerId, "callerId");
        if (simpleDraweeView != null) {
            FrescoLoadParamsBuilder frescoLoadParamsBuilder = new FrescoLoadParamsBuilder(simpleDraweeView);
            frescoLoadParamsBuilder.setCallerId(callerId);
            frescoLoadParamsBuilder.setConfig(Bitmap.Config.ARGB_8888);
            IIMMainProxy imMainProxy = INSTANCE.getImService().getImMainProxy();
            if (imMainProxy != null) {
                zUserFrescoImPrivateCache = imMainProxy.userFrescoImPrivateCache();
            } else {
                zUserFrescoImPrivateCache = false;
            }
            frescoLoadParamsBuilder.setUsePrivate(zUserFrescoImPrivateCache);
            frescoLoadParamsBuilder.setIsAvatar(true);
            frescoLoadParamsBuilder.setAutoPlay(z);
            frescoLoadParamsBuilder.setUrl(str);
            loadFresco(frescoLoadParamsBuilder.build());
        }
    }

    public final boolean fetchDataImpl(ImagePipeline imagePipeline, ImageRequest[] imageRequestArray, int i, DataSubscriber<CloseableReference<CloseableImage>> dataSubscriber) {
        Intrinsics.checkNotNullParameter(imagePipeline, "imagePipeline");
        Intrinsics.checkNotNullParameter(imageRequestArray, "imageRequestArray");
        Intrinsics.checkNotNullParameter(dataSubscriber, "dataSubscriber");
        if (i >= imageRequestArray.length) {
            return false;
        }
        imagePipeline.fetchDecodedImage(imageRequestArray[i], null).subscribe(dataSubscriber, UiThreadImmediateExecutorService.getInstance());
        return true;
    }

    @JvmStatic
    public static final String getImageAbsolutePath(Context context, String str, boolean z, boolean z2) {
        BinaryResource resource;
        FileBinaryResource fileBinaryResource;
        File file;
        if (context == null || str == null || str.length() == 0) {
            return "";
        }
        if (!INSTANCE.isDownloaded(Uri.parse(str), z, z2)) {
            return "";
        }
        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(str));
        ImageRequest.CacheChoice cacheChoice = ImageRequest.CacheChoice.CUSTOM;
        imageRequestBuilderNewBuilderWithSource.setCacheChoice(cacheChoice);
        if (z2) {
            imageRequestBuilderNewBuilderWithSource.setCustomCacheName("im_encrypt_fresco_cache");
        } else if (z) {
            imageRequestBuilderNewBuilderWithSource.setCustomCacheName("im_private_fresco_cache");
        } else if (userFrescoImCache()) {
            imageRequestBuilderNewBuilderWithSource.setCustomCacheName("im_fresco_cache");
        } else {
            imageRequestBuilderNewBuilderWithSource.setCacheChoice(ImageRequest.CacheChoice.DEFAULT);
        }
        ImageRequest imageRequestBuild = imageRequestBuilderNewBuilderWithSource.build();
        CacheKey encodedCacheKey = DefaultCacheKeyFactory.getInstance().getEncodedCacheKey(imageRequestBuild, null);
        if (imageRequestBuilderNewBuilderWithSource.getCacheChoice() == cacheChoice) {
            FileCache fileCache = ImagePipelineFactory.getInstance().getCustomImageFileCacheMap().get(imageRequestBuild.getCustomCacheName());
            if (fileCache == null) {
                return "";
            }
            resource = fileCache.getResource(encodedCacheKey);
        } else {
            resource = ImagePipelineFactory.getInstance().getMainFileCache().getResource(encodedCacheKey);
        }
        if (resource == null || !(resource instanceof FileBinaryResource) || (fileBinaryResource = (FileBinaryResource) resource) == null || (file = fileBinaryResource.getFile()) == null) {
            return "";
        }
        String tmpDir = new BaseImageManager(context).getTmpDir();
        String strMd5Hex = DigestUtils.md5Hex(file.getName());
        File file2 = new File(tmpDir, strMd5Hex);
        if (!file2.exists()) {
            FileUtils.copyFile(file.getAbsolutePath(), tmpDir, strMd5Hex);
        }
        String absolutePath = file2.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        return absolutePath;
    }

    public final void loadStretchNinePatchDrawable(final SimpleDraweeView simpleDraweeView, String str, String callerId, final int i, final NinePatchDrawableCallback ninePatchDrawableCallback) {
        Intrinsics.checkNotNullParameter(callerId, "callerId");
        if (str == null) {
            if (ninePatchDrawableCallback != null) {
                ninePatchDrawableCallback.onFail("url is null");
            }
        } else {
            Fresco.getImagePipeline().fetchEncodedImage(ImageRequestBuilder.newBuilderWithSource(Uri.parse(str)).build(), buildCallerId(callerId)).subscribe(new BaseDataSubscriber<CloseableReference<PooledByteBuffer>>() { // from class: com.ss.android.ugc.aweme.innerpush.tools.ImFrescoHelper.loadStretchNinePatchDrawable.2
                @Override // com.facebook.datasource.BaseDataSubscriber
                public void onFailureImpl(DataSource<CloseableReference<PooledByteBuffer>> dataSource) {
                    NinePatchDrawableCallback ninePatchDrawableCallback2 = ninePatchDrawableCallback;
                    if (ninePatchDrawableCallback2 != null) {
                        ninePatchDrawableCallback2.onFail("onFailureImpl");
                    }
                }

                @Override // com.facebook.datasource.BaseDataSubscriber
                public void onNewResultImpl(DataSource<CloseableReference<PooledByteBuffer>> dataSource) {
                    CloseableReference<PooledByteBuffer> result;
                    if (dataSource != null && dataSource.isFinished() && dataSource.getResult() != null && (result = dataSource.getResult()) != null && result.get() != null) {
                        CloseableReference<PooledByteBuffer> result2 = dataSource.getResult();
                        Intrinsics.checkNotNull(result2);
                        Observable observableSubscribeOn = Observable.just(result2.get()).subscribeOn(Schedulers.io());
                        final AFLambdaS365S0000000_12 aFLambdaS365S0000000_12 = AFLambdaS365S0000000_12.get$arr$(453);
                        Observable observableObserveOn = observableSubscribeOn.map(new Function(aFLambdaS365S0000000_12) { // from class: com.ss.android.ugc.aweme.innerpush.tools.ImFrescoHelper$sam$io_reactivex_functions_Function$0
                            public final /* synthetic */ Function1 function;

                            {
                                Intrinsics.checkNotNullParameter(aFLambdaS365S0000000_12, "function");
                                this.function = aFLambdaS365S0000000_12;
                            }

                            @Override // io.reactivex.functions.Function
                            public final /* synthetic */ Object apply(Object obj) {
                                return this.function.invoke(obj);
                            }
                        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
                        final ALambdaS85S0201000_37 aLambdaS85S0201000_37 = new ALambdaS85S0201000_37(i, ninePatchDrawableCallback, simpleDraweeView, 2);
                        Consumer consumer = new Consumer(aLambdaS85S0201000_37) { // from class: com.ss.android.ugc.aweme.innerpush.tools.ImFrescoHelper$sam$io_reactivex_functions_Consumer$0
                            public final /* synthetic */ Function1 function;

                            {
                                Intrinsics.checkNotNullParameter(aLambdaS85S0201000_37, "function");
                                this.function = aLambdaS85S0201000_37;
                            }

                            @Override // io.reactivex.functions.Consumer
                            public final /* synthetic */ void accept(Object obj) {
                                this.function.invoke(obj);
                            }
                        };
                        final ALambdaS921S0100000_37 aLambdaS921S0100000_37 = new ALambdaS921S0100000_37(ninePatchDrawableCallback, 371);
                        observableObserveOn.subscribe(consumer, new Consumer(aLambdaS921S0100000_37) { // from class: com.ss.android.ugc.aweme.innerpush.tools.ImFrescoHelper$sam$io_reactivex_functions_Consumer$0
                            public final /* synthetic */ Function1 function;

                            {
                                Intrinsics.checkNotNullParameter(aLambdaS921S0100000_37, "function");
                                this.function = aLambdaS921S0100000_37;
                            }

                            @Override // io.reactivex.functions.Consumer
                            public final /* synthetic */ void accept(Object obj) {
                                this.function.invoke(obj);
                            }
                        });
                        return;
                    }
                    NinePatchDrawableCallback ninePatchDrawableCallback2 = ninePatchDrawableCallback;
                    if (ninePatchDrawableCallback2 != null) {
                        ninePatchDrawableCallback2.onFail("dataSource is not ready");
                    }
                }
            }, UiThreadImmediateExecutorService.getInstance());
        }
    }

    private final ImageRequest[] getImageRequestArray(UrlModel urlModel, Priority priority, Bitmap.Config config, ResizeOptions resizeOptions, Postprocessor postprocessor, boolean z, boolean z2) {
        ImageRequestBuilder imageRequestBuilder;
        ImageRequest imageRequestBuild;
        if (urlModel == null) {
            return new ImageRequest[0];
        }
        ArrayList arrayList = new ArrayList();
        List<String> urlList = urlModel.getUrlList();
        Intrinsics.checkNotNull(urlList);
        for (String str : urlList) {
            if (str != null && str.length() != 0 && (imageRequestBuilder = getImageRequestBuilder(str, priority, config, resizeOptions, postprocessor, z, false, z2)) != null && (imageRequestBuild = imageRequestBuilder.build()) != null) {
                arrayList.add(imageRequestBuild);
            }
        }
        if (arrayList.isEmpty()) {
            return new ImageRequest[0];
        }
        return (ImageRequest[]) arrayList.toArray(new ImageRequest[0]);
    }

    public final ImageRequestBuilder getImageRequestBuilder(String str, Priority priority, Bitmap.Config config, ResizeOptions resizeOptions, Postprocessor postprocessor, boolean z, boolean z2, boolean z3) {
        boolean z4;
        Uri uriFromFile;
        if (str != null && str.length() != 0) {
            z4 = false;
        } else {
            z4 = true;
        }
        if (z4) {
            return null;
        }
        if (str != null && StringsKt__StringsJVMKt.startsWith$default(str, "/", false, 2, null)) {
            uriFromFile = Uri.fromFile(new File(str));
        } else {
            uriFromFile = Uri.parse(str);
        }
        return getImageRequestBuilder(uriFromFile, priority, config, resizeOptions, postprocessor, z, z2, z3);
    }

    private final ImageRequestBuilder getImageRequestBuilder(Uri uri, Priority priority, Bitmap.Config config, ResizeOptions resizeOptions, Postprocessor postprocessor, boolean z, boolean z2, boolean z3) {
        if (uri == null) {
            return null;
        }
        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(uri);
        imageRequestBuilderNewBuilderWithSource.setRequestListener(requestListener);
        if (priority != null) {
            imageRequestBuilderNewBuilderWithSource.setRequestPriority(priority);
        }
        ImageDecodeOptionsBuilder imageDecodeOptionsBuilder = new ImageDecodeOptionsBuilder();
        imageDecodeOptionsBuilder.setPreDecodeFrameCount(1);
        imageDecodeOptionsBuilder.setDecodeAllFrames(false);
        imageDecodeOptionsBuilder.setForceStaticImage(z3);
        if (config != null) {
            imageDecodeOptionsBuilder.setBitmapConfig(config);
        }
        imageRequestBuilderNewBuilderWithSource.setImageDecodeOptions(imageDecodeOptionsBuilder.build());
        if (resizeOptions != null) {
            imageRequestBuilderNewBuilderWithSource.setResizeOptions(resizeOptions);
        }
        if (postprocessor != null) {
            imageRequestBuilderNewBuilderWithSource.setPostprocessor(postprocessor);
        }
        imageRequestBuilderNewBuilderWithSource.setCacheChoice(ImageRequest.CacheChoice.CUSTOM);
        if (z2) {
            imageRequestBuilderNewBuilderWithSource.setCustomCacheName("im_encrypt_fresco_cache");
            return imageRequestBuilderNewBuilderWithSource;
        }
        if (z) {
            imageRequestBuilderNewBuilderWithSource.setCustomCacheName("im_private_fresco_cache");
            return imageRequestBuilderNewBuilderWithSource;
        }
        if (userFrescoImCache()) {
            imageRequestBuilderNewBuilderWithSource.setCustomCacheName("im_fresco_cache");
            return imageRequestBuilderNewBuilderWithSource;
        }
        imageRequestBuilderNewBuilderWithSource.setCacheChoice(ImageRequest.CacheChoice.DEFAULT);
        return imageRequestBuilderNewBuilderWithSource;
    }
}
