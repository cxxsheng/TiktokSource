package com.ss.android.ugc.tools.image;

import X.AbstractC1390720mBX;
import X.C1883820z0r;
import X.InterfaceC1358110lKw;
import X.InterfaceC1883910z10;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.util.Consumer;
import com.GlobalProxyLancet;
import com.facebook.common.executors.CallerThreadExecutor;
import com.facebook.common.executors.UiThreadImmediateExecutorService;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.BaseDataSubscriber;
import com.facebook.datasource.DataSource;
import com.facebook.datasource.DataSubscriber;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.controller.ControllerListener;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.cache.DefaultCacheKeyFactory;
import com.facebook.imagepipeline.common.ImageDecodeOptions;
import com.facebook.imagepipeline.common.ImageDecodeOptionsBuilder;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.core.ImagePipeline;
import com.facebook.imagepipeline.core.ImagePipelineFactory;
import com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.listener.RequestListener;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.facebook.imagepipeline.request.Postprocessor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import java.util.ArrayList;

/* loaded from: classes32.dex */
public class AVFrescoHelper {
    public static volatile InterfaceC1883910z10 backImageCallerContextBuilder;

    public static ControllerListener<ImageInfo> createMonitorListener(ControllerListener<ImageInfo> controllerListener, Uri uri, Context context, UrlModel urlModel) {
        return controllerListener;
    }

    public static void bindImage(SimpleDraweeView simpleDraweeView, UrlModel urlModel, AbstractC1390720mBX abstractC1390720mBX) {
        bindImage(simpleDraweeView, urlModel, -1, -1, (Postprocessor) null, abstractC1390720mBX);
    }

    public static void bindImage(SimpleDraweeView simpleDraweeView, UrlModel urlModel, ResizeOptions resizeOptions, Postprocessor postprocessor, ControllerListener<ImageInfo> controllerListener) {
        bindImage(simpleDraweeView, urlModel, resizeOptions, postprocessor, controllerListener, (AbstractC1390720mBX) null);
    }

    public static void bindImage(SimpleDraweeView simpleDraweeView, UrlModel urlModel, ResizeOptions resizeOptions, Postprocessor postprocessor, ControllerListener<ImageInfo> controllerListener, AbstractC1390720mBX abstractC1390720mBX) {
        if (simpleDraweeView == null || urlModel == null || urlModel.getUrlList() == null || urlModel.getUrlList().size() == 0) {
            return;
        }
        if ((abstractC1390720mBX != null || (backImageCallerContextBuilder != null && (abstractC1390720mBX = backImageCallerContextBuilder.build()) != null)) && abstractC1390720mBX.LIZ()) {
            abstractC1390720mBX.LIZJ();
            abstractC1390720mBX.LIZJ = resizeOptions;
        }
        ImageRequest[] imageRequestArrCreateImageRequests = createImageRequests(urlModel, resizeOptions, postprocessor);
        if (imageRequestArrCreateImageRequests == null || imageRequestArrCreateImageRequests.length == 0) {
            return;
        }
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(simpleDraweeView.getController());
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setFirstAvailableImageRequests(imageRequestArrCreateImageRequests);
        if (controllerListener != null) {
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(controllerListener);
        }
        if (abstractC1390720mBX != null && abstractC1390720mBX.LIZ()) {
            abstractC1390720mBX.LIZIZ();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setCallerContext((Object) abstractC1390720mBX);
        }
        simpleDraweeView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
    }

    public static void bindImage(SimpleDraweeView simpleDraweeView, String str, AbstractC1390720mBX abstractC1390720mBX) {
        bindImage(simpleDraweeView, str, -1, -1, Bitmap.Config.ARGB_8888, (RequestListener) null, (BaseControllerListener) null, abstractC1390720mBX);
    }

    public static void bindImage(SimpleDraweeView simpleDraweeView, String str, int i, int i2, Bitmap.Config config) {
        bindImage(simpleDraweeView, str, i, i2, config, (RequestListener) null, (BaseControllerListener) null, (AbstractC1390720mBX) null);
    }

    public static void bindImage(SimpleDraweeView simpleDraweeView, String str, int i, int i2, Bitmap.Config config, AbstractC1390720mBX abstractC1390720mBX) {
        bindImage(simpleDraweeView, str, i, i2, config, (RequestListener) null, (BaseControllerListener) null, abstractC1390720mBX);
    }

    public static void bindImage(SimpleDraweeView simpleDraweeView, String str, int i, int i2, Bitmap.Config config, RequestListener requestListener, BaseControllerListener baseControllerListener) {
        bindImage(simpleDraweeView, str, i, i2, config, requestListener, baseControllerListener, (AbstractC1390720mBX) null);
    }

    public static void bindImage(SimpleDraweeView simpleDraweeView, String str, int i, int i2, Bitmap.Config config, RequestListener requestListener, BaseControllerListener baseControllerListener, AbstractC1390720mBX abstractC1390720mBX) {
        ResizeOptions resizeOptions;
        if (simpleDraweeView == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            bindDrawableResource(simpleDraweeView, R.drawable.__res_0x7f085f0b);
            return;
        }
        if ((abstractC1390720mBX != null || (backImageCallerContextBuilder != null && (abstractC1390720mBX = backImageCallerContextBuilder.build()) != null)) && abstractC1390720mBX.LIZ()) {
            abstractC1390720mBX.LIZJ();
        }
        if (i > 0 && i2 > 0) {
            resizeOptions = new ResizeOptions(i, i2);
            if (abstractC1390720mBX != null && abstractC1390720mBX.LIZ()) {
                abstractC1390720mBX.LIZJ = resizeOptions;
            }
        } else {
            resizeOptions = null;
        }
        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(str));
        if (resizeOptions != null) {
            imageRequestBuilderNewBuilderWithSource.setResizeOptions(resizeOptions);
        }
        if (config != null) {
            ImageDecodeOptionsBuilder imageDecodeOptionsBuilder = new ImageDecodeOptionsBuilder();
            imageDecodeOptionsBuilder.setBitmapConfig(config);
            imageRequestBuilderNewBuilderWithSource.setImageDecodeOptions(new ImageDecodeOptions(imageDecodeOptionsBuilder));
        }
        if (requestListener != null) {
            imageRequestBuilderNewBuilderWithSource.setRequestListener(requestListener);
        }
        ImageRequest imageRequestBuild = imageRequestBuilderNewBuilderWithSource.build();
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(simpleDraweeView.getController());
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(baseControllerListener);
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setImageRequest(imageRequestBuild);
        if (abstractC1390720mBX != null && abstractC1390720mBX.LIZ()) {
            abstractC1390720mBX.LIZIZ();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setCallerContext((Object) abstractC1390720mBX);
        }
        simpleDraweeView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
    }

    public static void bindImage(SimpleDraweeView simpleDraweeView, Uri uri, int i, int i2) {
        bindImage(simpleDraweeView, uri, i, i2, (Postprocessor) null, Bitmap.Config.RGB_565);
    }

    public static void bindImage(SimpleDraweeView simpleDraweeView, Uri uri, int i, int i2, Postprocessor postprocessor, Bitmap.Config config) {
        bindImage(simpleDraweeView, uri, i, i2, postprocessor, config, (BaseControllerListener<ImageInfo>) null);
    }

    public static void bindImage(SimpleDraweeView simpleDraweeView, Uri uri, int i, int i2, boolean z, Postprocessor postprocessor, Bitmap.Config config) {
        bindImage(simpleDraweeView, uri, i, i2, z, postprocessor, config, null, null, null);
    }

    public static void bindImage(SimpleDraweeView simpleDraweeView, Uri uri, int i, int i2, boolean z, Postprocessor postprocessor, Bitmap.Config config, AbstractC1390720mBX abstractC1390720mBX) {
        bindImage(simpleDraweeView, uri, i, i2, z, postprocessor, config, null, null, abstractC1390720mBX);
    }

    public static void bindImage(SimpleDraweeView simpleDraweeView, Uri uri, int i, int i2, Postprocessor postprocessor, Bitmap.Config config, BaseControllerListener<ImageInfo> baseControllerListener) {
        bindImage(simpleDraweeView, uri, i, i2, true, postprocessor, config, baseControllerListener, null, null);
    }

    public static void bindImage(SimpleDraweeView simpleDraweeView, Uri uri, int i, int i2, Postprocessor postprocessor, Bitmap.Config config, BaseControllerListener<ImageInfo> baseControllerListener, RequestListener requestListener) {
        bindImage(simpleDraweeView, uri, i, i2, true, postprocessor, config, baseControllerListener, requestListener, null);
    }

    public static void bindImage(SimpleDraweeView simpleDraweeView, Uri uri, int i, int i2, Postprocessor postprocessor, Bitmap.Config config, BaseControllerListener<ImageInfo> baseControllerListener, RequestListener requestListener, AbstractC1390720mBX abstractC1390720mBX) {
        bindImage(simpleDraweeView, uri, i, i2, true, postprocessor, config, baseControllerListener, requestListener, abstractC1390720mBX);
    }

    public static void bindImage(SimpleDraweeView simpleDraweeView, Uri uri, int i, int i2, boolean z, boolean z2, Postprocessor postprocessor, Bitmap.Config config, BaseControllerListener<ImageInfo> baseControllerListener, RequestListener requestListener, AbstractC1390720mBX abstractC1390720mBX) {
        if (simpleDraweeView == null || uri == null) {
            return;
        }
        if ((abstractC1390720mBX != null || (backImageCallerContextBuilder != null && (abstractC1390720mBX = backImageCallerContextBuilder.build()) != null)) && abstractC1390720mBX.LIZ()) {
            abstractC1390720mBX.LIZJ();
        }
        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(uri);
        if (i > 0 && i2 > 0) {
            ResizeOptions resizeOptions = new ResizeOptions(i, i2);
            imageRequestBuilderNewBuilderWithSource.setResizeOptions(resizeOptions);
            if (abstractC1390720mBX != null && abstractC1390720mBX.LIZ()) {
                abstractC1390720mBX.LIZJ = resizeOptions;
            }
        }
        if (config != null) {
            ImageDecodeOptionsBuilder imageDecodeOptionsBuilder = new ImageDecodeOptionsBuilder();
            imageDecodeOptionsBuilder.setBitmapConfig(config);
            imageRequestBuilderNewBuilderWithSource.setImageDecodeOptions(new ImageDecodeOptions(imageDecodeOptionsBuilder));
        }
        if (postprocessor != null) {
            imageRequestBuilderNewBuilderWithSource.setPostprocessor(postprocessor);
        }
        if (requestListener != null) {
            imageRequestBuilderNewBuilderWithSource.setRequestListener(requestListener);
        }
        if (!z) {
            imageRequestBuilderNewBuilderWithSource.disableDiskCache();
            imageRequestBuilderNewBuilderWithSource.disableMemoryCache();
        }
        if (z2) {
            AVFresco.INSTANCE.getClass();
            AVFresco.LIZLLL(imageRequestBuilderNewBuilderWithSource);
        }
        ImageRequest imageRequestBuild = imageRequestBuilderNewBuilderWithSource.build();
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(simpleDraweeView.getController());
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setImageRequest(imageRequestBuild);
        if (baseControllerListener != null) {
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(baseControllerListener);
        }
        if (abstractC1390720mBX != null && abstractC1390720mBX.LIZ()) {
            abstractC1390720mBX.LIZIZ();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setCallerContext((Object) abstractC1390720mBX);
        }
        simpleDraweeView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
    }

    public static void bindImage(SimpleDraweeView simpleDraweeView, UrlModel urlModel, Bitmap.Config config, boolean z, ControllerListener<ImageInfo> controllerListener) {
        ImageRequest[] imageRequestArrCreateImageRequests;
        if (simpleDraweeView == null || urlModel == null || simpleDraweeView.getContext() == null || (imageRequestArrCreateImageRequests = createImageRequests(urlModel, null, Priority.MEDIUM, null, config)) == null || imageRequestArrCreateImageRequests.length <= 0) {
            return;
        }
        createMonitorListener(null, imageRequestArrCreateImageRequests[0].getSourceUri(), simpleDraweeView.getContext(), urlModel);
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(simpleDraweeView.getController());
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setFirstAvailableImageRequests(imageRequestArrCreateImageRequests);
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(z);
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new C1883820z0r(null, controllerListener));
        simpleDraweeView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
    }

    public static boolean isDownloaded(Uri uri) {
        if (uri == null) {
            return false;
        }
        return ImagePipelineFactory.getInstance().getMainFileCache().hasKey(DefaultCacheKeyFactory.getInstance().getEncodedCacheKey(ImageRequest.fromUri(uri), null));
    }

    public static void tryDownloadImage(String str) {
        if (str == null || str.isEmpty() || isDownloaded(Uri.parse(str))) {
            return;
        }
        ImagePipelineFactory.getInstance().getImagePipeline().prefetchToDiskCache(ImageRequest.fromUri(str), null);
    }

    public static void tryDownloadImageToBitmapCache(String str) {
        if (str == null || str.isEmpty() || isDownloaded(Uri.parse(str))) {
            return;
        }
        ImagePipelineFactory.getInstance().getImagePipeline().prefetchToBitmapCache(ImageRequest.fromUri(str), null);
    }

    public static void bindImageAutoWidth(SimpleDraweeView simpleDraweeView, UrlModel urlModel) {
        bindImageAutoWidth(simpleDraweeView, urlModel, null);
    }

    public static void bindGifImage(SimpleDraweeView simpleDraweeView, String str) {
        bindGifImage(simpleDraweeView, str, -1, -1);
    }

    public static void bindImage(SimpleDraweeView simpleDraweeView, UrlModel urlModel) {
        bindImage(simpleDraweeView, urlModel, -1, -1, (Postprocessor) null);
    }

    public static void bindDrawableResource(SimpleDraweeView simpleDraweeView, int i) {
        if (simpleDraweeView == null) {
            return;
        }
        simpleDraweeView.setImageURI(ImageRequestBuilder.newBuilderWithResourceId(i).build().getSourceUri());
    }

    public static void requestImage(UrlModel urlModel, final InterfaceC1358110lKw interfaceC1358110lKw) {
        final ImageRequest[] imageRequestArrCreateImageRequests = createImageRequests(urlModel, null, null);
        final ImagePipeline imagePipeline = Fresco.getImagePipeline();
        fetchDataImpl(imagePipeline, imageRequestArrCreateImageRequests, 0, new BaseDataSubscriber<CloseableReference<CloseableImage>>() { // from class: X.0yqb
            public int LIZ = 1;

            @Override // com.facebook.datasource.BaseDataSubscriber
            public final void onNewResultImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
                interfaceC1358110lKw.onSuccess(dataSource);
            }

            @Override // com.facebook.datasource.BaseDataSubscriber
            public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
                Throwable failureCause = dataSource.getFailureCause();
                ImagePipeline imagePipeline2 = imagePipeline;
                ImageRequest[] imageRequestArr = imageRequestArrCreateImageRequests;
                int i = this.LIZ;
                this.LIZ = i + 1;
                if (!AVFrescoHelper.fetchDataImpl(imagePipeline2, imageRequestArr, i, this)) {
                    interfaceC1358110lKw.onFailure(new RuntimeException(failureCause));
                }
            }
        });
    }

    public static void bindImage(SimpleDraweeView simpleDraweeView, String str) {
        bindImage(simpleDraweeView, str, -1, -1);
    }

    public static void bindImage(SimpleDraweeView simpleDraweeView, UrlModel urlModel, ControllerListener<ImageInfo> controllerListener) {
        bindImage(simpleDraweeView, urlModel, Bitmap.Config.RGB_565, false, controllerListener);
    }

    public static ImageRequest[] createImageRequests(UrlModel urlModel, ResizeOptions resizeOptions, Postprocessor postprocessor) {
        return createImageRequests(urlModel, resizeOptions, Priority.MEDIUM, postprocessor, Bitmap.Config.RGB_565);
    }

    public static void bindImageAutoWidth(final SimpleDraweeView simpleDraweeView, UrlModel urlModel, ControllerListener<ImageInfo> controllerListener) {
        bindImage(simpleDraweeView, urlModel, new C1883820z0r(controllerListener, new BaseControllerListener<ImageInfo>(simpleDraweeView) { // from class: X.0Qd0
            public final View LIZ;

            {
                this.LIZ = simpleDraweeView;
            }

            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                ImageInfo imageInfo = (ImageInfo) obj;
                if (imageInfo != null) {
                    int width = imageInfo.getWidth();
                    int height = imageInfo.getHeight();
                    if (height > 0) {
                        ViewGroup.LayoutParams layoutParams = this.LIZ.getLayoutParams();
                        layoutParams.width = (layoutParams.height * width) / height;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LIZ, layoutParams);
                    }
                }
            }
        }));
    }

    public static void bindGifImage(SimpleDraweeView simpleDraweeView, String str, AbstractC1390720mBX abstractC1390720mBX) {
        bindGifImage(simpleDraweeView, str, -1, -1, null, abstractC1390720mBX);
    }

    public static void bindGifImage(SimpleDraweeView simpleDraweeView, String str, int i, int i2) {
        bindGifImage(simpleDraweeView, str, i, i2, null);
    }

    public static ImageRequest[] createImageRequests(UrlModel urlModel, ResizeOptions resizeOptions, Priority priority, Postprocessor postprocessor) {
        return createImageRequests(urlModel, resizeOptions, priority, postprocessor, Bitmap.Config.RGB_565);
    }

    public static void bindImage(SimpleDraweeView simpleDraweeView, String str, int i, int i2) {
        bindImage(simpleDraweeView, str, i, i2, Bitmap.Config.ARGB_8888);
    }

    public static ImageRequest[] createImageRequests(UrlModel urlModel, ResizeOptions resizeOptions, Postprocessor postprocessor, Bitmap.Config config) {
        return createImageRequests(urlModel, resizeOptions, Priority.MEDIUM, postprocessor, config);
    }

    public static boolean fetchDataImpl(ImagePipeline imagePipeline, ImageRequest[] imageRequestArr, int i, DataSubscriber<CloseableReference<CloseableImage>> dataSubscriber) {
        if (i >= imageRequestArr.length) {
            return false;
        }
        imagePipeline.fetchDecodedImage(imageRequestArr[i], null).subscribe(dataSubscriber, UiThreadImmediateExecutorService.getInstance());
        return true;
    }

    public static void loadBitmapSynchronized(UrlModel urlModel, int i, int i2, final Consumer<Bitmap> consumer) {
        ResizeOptions resizeOptions;
        ImagePipeline imagePipeline = ImagePipelineFactory.getInstance().getImagePipeline();
        if (i > 0 && i2 > 0) {
            resizeOptions = new ResizeOptions(i, i2);
        } else {
            resizeOptions = null;
        }
        ImageRequest[] imageRequestArrCreateImageRequests = createImageRequests(urlModel, resizeOptions, null);
        if (imageRequestArrCreateImageRequests.length == 0) {
            return;
        }
        final DataSource<CloseableReference<CloseableImage>> dataSourceFetchDecodedImage = imagePipeline.fetchDecodedImage(imageRequestArrCreateImageRequests[0], null);
        dataSourceFetchDecodedImage.subscribe(new BaseBitmapDataSubscriber() { // from class: X.0s2j
            @Override // com.facebook.datasource.BaseDataSubscriber
            public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
                if (dataSource != null) {
                    dataSource.close();
                }
                consumer.accept(null);
            }

            @Override // com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber
            public final void onNewResultImpl(Bitmap bitmap) {
                if (dataSourceFetchDecodedImage.isFinished() && bitmap != null) {
                    consumer.accept(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap));
                    dataSourceFetchDecodedImage.close();
                    return;
                }
                consumer.accept(null);
            }
        }, CallerThreadExecutor.getInstance());
    }

    public static void bindImage(SimpleDraweeView simpleDraweeView, UrlModel urlModel, int i, int i2) {
        bindImage(simpleDraweeView, urlModel, i, i2, (Postprocessor) null);
    }

    public static void bindImage(SimpleDraweeView simpleDraweeView, UrlModel urlModel, ResizeOptions resizeOptions, Postprocessor postprocessor) {
        bindImage(simpleDraweeView, urlModel, resizeOptions, postprocessor, (ControllerListener<ImageInfo>) null);
    }

    public static void bindGifImage(SimpleDraweeView simpleDraweeView, String str, int i, int i2, ControllerListener<ImageInfo> controllerListener) {
        bindGifImage(simpleDraweeView, str, i, i2, controllerListener, null);
    }

    public static ImageRequest[] createImageRequests(UrlModel urlModel, ResizeOptions resizeOptions, Priority priority, Postprocessor postprocessor, Bitmap.Config config) {
        if (urlModel != null && urlModel.getUrlList() != null && urlModel.getUrlList().size() != 0) {
            ArrayList arrayList = new ArrayList();
            for (String str : urlModel.getUrlList()) {
                if (!TextUtils.isEmpty(str)) {
                    ImageDecodeOptionsBuilder imageDecodeOptionsBuilder = new ImageDecodeOptionsBuilder();
                    imageDecodeOptionsBuilder.setBitmapConfig(config);
                    imageDecodeOptionsBuilder.setPreDecodeFrameCount(1);
                    imageDecodeOptionsBuilder.setDecodeAllFrames(false);
                    ImageDecodeOptions imageDecodeOptions = new ImageDecodeOptions(imageDecodeOptionsBuilder);
                    ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(str));
                    imageRequestBuilderNewBuilderWithSource.setRequestPriority(priority);
                    imageRequestBuilderNewBuilderWithSource.setImageDecodeOptions(imageDecodeOptions);
                    if (postprocessor != null) {
                        imageRequestBuilderNewBuilderWithSource.setPostprocessor(postprocessor);
                    }
                    if (resizeOptions != null) {
                        imageRequestBuilderNewBuilderWithSource.setResizeOptions(resizeOptions);
                    }
                    arrayList.add(imageRequestBuilderNewBuilderWithSource.build());
                }
            }
            if (arrayList.size() == 0) {
                return new ImageRequest[0];
            }
            return (ImageRequest[]) arrayList.toArray(new ImageRequest[arrayList.size()]);
        }
        return new ImageRequest[0];
    }

    public static void bindImage(SimpleDraweeView simpleDraweeView, UrlModel urlModel, int i, int i2, Postprocessor postprocessor) {
        ResizeOptions resizeOptions;
        if (i > 0 && i2 > 0) {
            resizeOptions = new ResizeOptions(i, i2);
        } else {
            resizeOptions = null;
        }
        bindImage(simpleDraweeView, urlModel, resizeOptions, postprocessor);
    }

    public static void bindImage(SimpleDraweeView simpleDraweeView, UrlModel urlModel, int i, int i2, Postprocessor postprocessor, AbstractC1390720mBX abstractC1390720mBX) {
        ResizeOptions resizeOptions;
        if (i > 0 && i2 > 0) {
            resizeOptions = new ResizeOptions(i, i2);
        } else {
            resizeOptions = null;
        }
        bindImage(simpleDraweeView, urlModel, resizeOptions, postprocessor, (ControllerListener<ImageInfo>) null, abstractC1390720mBX);
    }

    public static void bindGifImage(SimpleDraweeView simpleDraweeView, String str, int i, int i2, ControllerListener<ImageInfo> controllerListener, AbstractC1390720mBX abstractC1390720mBX) {
        ResizeOptions resizeOptions;
        if (simpleDraweeView == null || TextUtils.isEmpty(str)) {
            return;
        }
        if ((abstractC1390720mBX != null || (backImageCallerContextBuilder != null && (abstractC1390720mBX = backImageCallerContextBuilder.build()) != null)) && abstractC1390720mBX.LIZ()) {
            abstractC1390720mBX.LIZJ();
        }
        if (i > 0 && i2 > 0) {
            resizeOptions = new ResizeOptions(i, i2);
            if (abstractC1390720mBX != null && abstractC1390720mBX.LIZ()) {
                abstractC1390720mBX.LIZJ = resizeOptions;
            }
        } else {
            resizeOptions = null;
        }
        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(str));
        if (resizeOptions != null) {
            imageRequestBuilderNewBuilderWithSource.setResizeOptions(resizeOptions);
        }
        ImageRequest imageRequestBuild = imageRequestBuilderNewBuilderWithSource.build();
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(simpleDraweeView.getController());
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setImageRequest(imageRequestBuild);
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
        if (controllerListener != null) {
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(controllerListener);
        }
        if (abstractC1390720mBX != null && abstractC1390720mBX.LIZ()) {
            abstractC1390720mBX.LIZIZ();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setCallerContext((Object) abstractC1390720mBX);
        }
        simpleDraweeView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
    }

    public static void bindImageWithListener(SimpleDraweeView simpleDraweeView, Uri uri, int i, int i2, RequestListener requestListener, AbstractC1390720mBX abstractC1390720mBX) {
        if (simpleDraweeView != null && uri != null) {
            if ((abstractC1390720mBX != null || (backImageCallerContextBuilder != null && (abstractC1390720mBX = backImageCallerContextBuilder.build()) != null)) && abstractC1390720mBX.LIZ()) {
                abstractC1390720mBX.LIZJ();
            }
            ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(uri);
            if (i > 0 && i2 > 0) {
                ResizeOptions resizeOptions = new ResizeOptions(i, i2);
                imageRequestBuilderNewBuilderWithSource.setResizeOptions(resizeOptions);
                if (abstractC1390720mBX != null && abstractC1390720mBX.LIZ()) {
                    abstractC1390720mBX.LIZJ = resizeOptions;
                }
            }
            imageRequestBuilderNewBuilderWithSource.setRequestListener(requestListener);
            ImageRequest imageRequestBuild = imageRequestBuilderNewBuilderWithSource.build();
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(simpleDraweeView.getController());
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setImageRequest(imageRequestBuild);
            if (abstractC1390720mBX != null && abstractC1390720mBX.LIZ()) {
                abstractC1390720mBX.LIZIZ();
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setCallerContext((Object) abstractC1390720mBX);
            }
            simpleDraweeView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
        }
    }

    public static void bindImage(SimpleDraweeView simpleDraweeView, Uri uri, int i, int i2, boolean z, Postprocessor postprocessor, Bitmap.Config config, BaseControllerListener<ImageInfo> baseControllerListener, RequestListener requestListener, AbstractC1390720mBX abstractC1390720mBX) {
        bindImage(simpleDraweeView, uri, i, i2, z, false, postprocessor, config, baseControllerListener, requestListener, abstractC1390720mBX);
    }
}
