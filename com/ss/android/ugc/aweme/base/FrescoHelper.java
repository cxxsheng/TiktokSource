package com.ss.android.ugc.aweme.base;

import X.C1883810z0q;
import X.C1885690z3s;
import X.C1893120zFr;
import X.C2248991Cta;
import X.InterfaceC916550Zqk;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.binaryresource.BinaryResource;
import com.facebook.binaryresource.FileBinaryResource;
import com.facebook.cache.common.CacheKey;
import com.facebook.cache.common.SimpleCacheKey;
import com.facebook.common.executors.CallerThreadExecutor;
import com.facebook.common.executors.UiThreadImmediateExecutorService;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.BaseDataSubscriber;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.ControllerListener;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.bitmaps.PlatformBitmapFactory;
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
import com.facebook.imagepipeline.listener.BaseRequestListener;
import com.facebook.imagepipeline.nativecode.NativeRoundingFilter;
import com.facebook.imagepipeline.request.BasePostprocessor;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.facebook.imagepipeline.request.Postprocessor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.fp.compat.ConsumerC;
import com.ss.android.ugc.aweme.base.model.AppImageUri;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public class FrescoHelper {
    public static boolean LIZ;

    public static boolean isDownloaded(Uri uri) {
        if (uri == null) {
            return false;
        }
        return ImagePipelineFactory.getInstance().getMainFileCache().hasKey(DefaultCacheKeyFactory.getInstance().getEncodedCacheKey(ImageRequest.fromUri(uri), null));
    }

    public static String getImageFilePath(String str) {
        File file;
        if (str == null || str.isEmpty()) {
            return "";
        }
        Uri uri = Uri.parse(str);
        if (!isDownloaded(uri)) {
            return "";
        }
        BinaryResource resource = ImagePipelineFactory.getInstance().getMainFileCache().getResource(DefaultCacheKeyFactory.getInstance().getEncodedCacheKey(ImageRequest.fromUri(uri), null));
        if (resource == null || (file = ((FileBinaryResource) resource).getFile()) == null) {
            return "";
        }
        return file.getAbsolutePath();
    }

    public static String LJIILL(UrlModel urlModel) {
        List<String> urlList;
        if (urlModel != null) {
            try {
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState().equals("mounted") && (urlList = urlModel.getUrlList()) != null && !urlList.isEmpty()) {
                    int size = urlList.size();
                    for (int i = 0; i < size; i++) {
                        if (isDownloaded(Uri.parse(urlList.get(i)))) {
                            return urlList.get(i);
                        }
                    }
                }
                return "";
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.fre8", "gimur", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return "";
    }

    public static void LIZJ(SimpleDraweeView simpleDraweeView, UrlModel urlModel) {
        LIZLLL(simpleDraweeView, urlModel, -1, -1, null);
    }

    public static void LJIIJJI(UrlModel urlModel, RemoteImageView remoteImageView) {
        LIZLLL(remoteImageView, urlModel, -1, -1, null);
    }

    public static void bindImage(RemoteImageView remoteImageView, String str) {
        LJIILIIL(remoteImageView, str, -1, -1);
    }

    public static void bindImage(SimpleDraweeView simpleDraweeView, String str) {
        LJIIIZ(simpleDraweeView, str, -1, -1);
    }

    public static void bindDrawableResource(SimpleDraweeView simpleDraweeView, int i) {
        if (simpleDraweeView == null) {
            return;
        }
        simpleDraweeView.setImageURI(ImageRequestBuilder.newBuilderWithResourceId(i).build().getSourceUri());
    }

    public static void LIZ(SimpleDraweeView simpleDraweeView, String str) {
        if (simpleDraweeView == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            bindDrawableResource(simpleDraweeView, R.drawable.ic_img_signin_defaultavatar);
            return;
        }
        ImageRequest imageRequestBuild = ImageRequestBuilder.newBuilderWithSource(Uri.parse(str)).build();
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(simpleDraweeView.getController());
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setImageRequest(imageRequestBuild);
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
        simpleDraweeView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
    }

    public static void LJIJ(UrlModel urlModel, final InterfaceC916550Zqk interfaceC916550Zqk) {
        final ImageRequest[] imageRequestArrLJIILJJIL = LJIILJJIL(urlModel, null, Priority.MEDIUM, null, Bitmap.Config.RGB_565);
        final ImagePipeline imagePipeline = Fresco.getImagePipeline();
        BaseDataSubscriber<CloseableReference<CloseableImage>> baseDataSubscriber = new BaseDataSubscriber<CloseableReference<CloseableImage>>() { // from class: X.0adQ
            public int LIZ = 1;

            @Override // com.facebook.datasource.BaseDataSubscriber
            public final void onNewResultImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
                interfaceC916550Zqk.onSuccess(dataSource);
            }

            @Override // com.facebook.datasource.BaseDataSubscriber
            public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
                Throwable failureCause = dataSource.getFailureCause();
                ImagePipeline imagePipeline2 = imagePipeline;
                ImageRequest[] imageRequestArr = imageRequestArrLJIILJJIL;
                int i = this.LIZ;
                this.LIZ = i + 1;
                if (i >= imageRequestArr.length) {
                    interfaceC916550Zqk.onFailure(new RuntimeException(failureCause));
                } else {
                    imagePipeline2.fetchDecodedImage(imageRequestArr[i], null).subscribe(this, UiThreadImmediateExecutorService.getInstance());
                }
            }
        };
        if (imageRequestArrLJIILJJIL.length > 0) {
            imagePipeline.fetchDecodedImage(imageRequestArrLJIILJJIL[0], null).subscribe(baseDataSubscriber, UiThreadImmediateExecutorService.getInstance());
        }
    }

    public static void LJIJI(String str, BaseRequestListener baseRequestListener) {
        if (str == null || str.isEmpty() || isDownloaded(Uri.parse(str))) {
            return;
        }
        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(str));
        imageRequestBuilderNewBuilderWithSource.setRequestListener(baseRequestListener);
        ImagePipelineFactory.getInstance().getImagePipeline().prefetchToDiskCache(imageRequestBuilderNewBuilderWithSource.build(), null);
    }

    public static void LJIJJ(String str, String str2) {
        if (str == null || str.isEmpty() || isDownloaded(Uri.parse(str))) {
            return;
        }
        ImagePipelineFactory.getInstance().getImagePipeline().prefetchToDiskCache(ImageRequest.fromUri(str), str2);
    }

    public static void LJIIL(RemoteImageView remoteImageView, UrlModel urlModel, ControllerListener<ImageInfo> controllerListener) {
        LJII(remoteImageView, urlModel, Priority.MEDIUM, controllerListener);
    }

    public static void LIZIZ(SimpleDraweeView simpleDraweeView, AppImageUri appImageUri, String str) {
        if (appImageUri == null) {
            return;
        }
        int i = C1893120zFr.LIZ[appImageUri.LIZIZ().ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    LJIIJ(simpleDraweeView, appImageUri.LIZJ(), -1, -1, Bitmap.Config.ARGB_8888, str);
                    return;
                }
                return;
            }
            LJI(simpleDraweeView, appImageUri.LIZLLL(), -1, -1, str);
            return;
        }
        bindDrawableResource(simpleDraweeView, appImageUri.LIZ());
    }

    public static void bindGifImage(RemoteImageView remoteImageView, UrlModel urlModel, ControllerListener<ImageInfo> controllerListener, boolean z) {
        bindGifImage((SimpleDraweeView) remoteImageView, urlModel, controllerListener, z);
    }

    public static void loadBitmapSynchronized(UrlModel urlModel, int i, int i2, ConsumerC<Bitmap> consumerC) {
        LJIILLIIL(i, i2, consumerC, urlModel, null);
    }

    public static void LJIIIZ(SimpleDraweeView simpleDraweeView, String str, int i, int i2) {
        bindImage(simpleDraweeView, str, i, i2, Bitmap.Config.ARGB_8888, null);
    }

    public static void LJIILIIL(RemoteImageView remoteImageView, String str, int i, int i2) {
        bindImage(remoteImageView, str, i, i2, Bitmap.Config.ARGB_8888, null);
    }

    public static void LJII(SimpleDraweeView simpleDraweeView, UrlModel urlModel, Priority priority, ControllerListener<ImageInfo> controllerListener) {
        if (simpleDraweeView != null && urlModel != null && urlModel.getUrlList() != null && urlModel.getUrlList().size() != 0) {
            if (simpleDraweeView.getContext() != null) {
                simpleDraweeView.getContext().getApplicationContext();
            }
            ImageRequest[] imageRequestArrLJIILJJIL = LJIILJJIL(urlModel, null, priority, null, Bitmap.Config.RGB_565);
            if (imageRequestArrLJIILJJIL != null && imageRequestArrLJIILJJIL.length != 0) {
                PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(simpleDraweeView.getController());
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setFirstAvailableImageRequests(imageRequestArrLJIILJJIL);
                imageRequestArrLJIILJJIL[0].getSourceUri();
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new C1883810z0q(controllerListener));
                simpleDraweeView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
            }
        }
    }

    public static void bindGifImage(SimpleDraweeView simpleDraweeView, UrlModel urlModel, ControllerListener<ImageInfo> controllerListener, boolean z) {
        if (simpleDraweeView != null && urlModel != null && urlModel.getUrlList() != null && urlModel.getUrlList().size() != 0) {
            if (simpleDraweeView.getContext() != null) {
                simpleDraweeView.getContext().getApplicationContext();
            }
            ImageRequest[] imageRequestArrLJIILJJIL = LJIILJJIL(urlModel, null, Priority.MEDIUM, null, Bitmap.Config.RGB_565);
            if (imageRequestArrLJIILJJIL != null && imageRequestArrLJIILJJIL.length != 0) {
                PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(simpleDraweeView.getController());
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setFirstAvailableImageRequests(imageRequestArrLJIILJJIL);
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(z);
                imageRequestArrLJIILJJIL[0].getSourceUri();
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new C1883810z0q(controllerListener));
                simpleDraweeView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
            }
        }
    }

    public static void LJI(SimpleDraweeView simpleDraweeView, UrlModel urlModel, int i, int i2, String str) {
        ResizeOptions resizeOptions;
        if (i > 0 && i2 > 0) {
            resizeOptions = new ResizeOptions(i, i2);
        } else {
            resizeOptions = null;
        }
        LJIIIIZZ(simpleDraweeView, urlModel, resizeOptions, null, str);
    }

    public static void LIZLLL(SimpleDraweeView simpleDraweeView, UrlModel urlModel, int i, int i2, Postprocessor postprocessor) {
        ResizeOptions resizeOptions;
        if (i > 0 && i2 > 0) {
            resizeOptions = new ResizeOptions(i, i2);
        } else {
            resizeOptions = null;
        }
        LJIIIIZZ(simpleDraweeView, urlModel, resizeOptions, postprocessor, "");
    }

    public static void LJIIIIZZ(SimpleDraweeView simpleDraweeView, UrlModel urlModel, ResizeOptions resizeOptions, Postprocessor postprocessor, String str) {
        ImageRequest[] imageRequestArrLJIILJJIL;
        if (simpleDraweeView != null && urlModel != null && urlModel.getUrlList() != null && urlModel.getUrlList().size() != 0 && (imageRequestArrLJIILJJIL = LJIILJJIL(urlModel, resizeOptions, Priority.MEDIUM, postprocessor, Bitmap.Config.RGB_565)) != null && imageRequestArrLJIILJJIL.length != 0) {
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(simpleDraweeView.getController());
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setCallerContext((Object) str);
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setFirstAvailableImageRequests(imageRequestArrLJIILJJIL);
            simpleDraweeView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
        }
    }

    public static void LJIILLIIL(int i, int i2, final ConsumerC consumerC, UrlModel urlModel, String str) {
        ResizeOptions resizeOptions;
        ImagePipeline imagePipeline = ImagePipelineFactory.getInstance().getImagePipeline();
        if (i > 0 && i2 > 0) {
            resizeOptions = new ResizeOptions(i, i2);
        } else {
            resizeOptions = null;
        }
        ImageRequest[] imageRequestArrLJIILJJIL = LJIILJJIL(urlModel, resizeOptions, Priority.MEDIUM, null, Bitmap.Config.RGB_565);
        if (imageRequestArrLJIILJJIL.length == 0) {
            return;
        }
        final DataSource<CloseableReference<CloseableImage>> dataSourceFetchDecodedImage = imagePipeline.fetchDecodedImage(imageRequestArrLJIILJJIL[0], str);
        dataSourceFetchDecodedImage.subscribe(new BaseBitmapDataSubscriber() { // from class: X.0L3p
            @Override // com.facebook.datasource.BaseDataSubscriber
            public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
                if (dataSource != null) {
                    dataSource.close();
                }
                consumerC.accept(null);
            }

            @Override // com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber
            public final void onNewResultImpl(Bitmap bitmap) {
                if (dataSourceFetchDecodedImage.isFinished() && bitmap != null) {
                    consumerC.accept(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap));
                    dataSourceFetchDecodedImage.close();
                    return;
                }
                consumerC.accept(null);
            }
        }, CallerThreadExecutor.getInstance());
    }

    public static void LJIIZILJ(final int i, final int i2, final C2248991Cta c2248991Cta, UrlModel urlModel, String str) {
        ImagePipeline imagePipeline = ImagePipelineFactory.getInstance().getImagePipeline();
        ImageRequest[] imageRequestArrLJIILJJIL = LJIILJJIL(urlModel, null, Priority.MEDIUM, new BasePostprocessor(i, i2) { // from class: X.0wDz
            public final int LIZ;
            public final int LIZIZ;
            public SimpleCacheKey LIZJ;

            @Override // com.facebook.imagepipeline.request.BasePostprocessor, com.facebook.imagepipeline.request.Postprocessor
            public final CacheKey getPostprocessorCacheKey() {
                if (this.LIZJ == null) {
                    this.LIZJ = new SimpleCacheKey("RoundSizeAsCirclePostProcessor#AntiAliased");
                }
                return this.LIZJ;
            }

            {
                this.LIZ = i;
                this.LIZIZ = i2;
            }

            @Override // com.facebook.imagepipeline.request.BasePostprocessor, com.facebook.imagepipeline.request.Postprocessor
            public final CloseableReference<Bitmap> process(Bitmap bitmap, PlatformBitmapFactory platformBitmapFactory) {
                if (bitmap != null && platformBitmapFactory != null) {
                    CloseableReference<Bitmap> closeableReferenceCreateScaledBitmap = platformBitmapFactory.createScaledBitmap(bitmap, this.LIZ, this.LIZIZ, true);
                    if (closeableReferenceCreateScaledBitmap.get() != null) {
                        NativeRoundingFilter.toCircle(closeableReferenceCreateScaledBitmap.get(), true);
                    }
                    try {
                        CloseableReference<Bitmap> closeableReferenceCloneOrNull = CloseableReference.cloneOrNull(closeableReferenceCreateScaledBitmap);
                        if (closeableReferenceCloneOrNull == null) {
                            closeableReferenceCloneOrNull = super.process(bitmap, platformBitmapFactory);
                            Intrinsics.checkNotNullExpressionValue(closeableReferenceCloneOrNull, "process(...)");
                        }
                        return closeableReferenceCloneOrNull;
                    } finally {
                        CloseableReference.closeSafely(closeableReferenceCreateScaledBitmap);
                    }
                }
                CloseableReference<Bitmap> closeableReferenceProcess = super.process(bitmap, platformBitmapFactory);
                Intrinsics.checkNotNullExpressionValue(closeableReferenceProcess, "process(...)");
                return closeableReferenceProcess;
            }
        }, Bitmap.Config.ARGB_8888);
        if (imageRequestArrLJIILJJIL.length == 0) {
            return;
        }
        final DataSource<CloseableReference<CloseableImage>> dataSourceFetchDecodedImage = imagePipeline.fetchDecodedImage(imageRequestArrLJIILJJIL[0], str);
        dataSourceFetchDecodedImage.subscribe(new BaseBitmapDataSubscriber() { // from class: X.0L3w
            @Override // com.facebook.datasource.BaseDataSubscriber
            public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
                if (dataSource != null) {
                    dataSource.close();
                }
                c2248991Cta.accept(null);
            }

            @Override // com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber
            public final void onNewResultImpl(Bitmap bitmap) {
                if (dataSourceFetchDecodedImage.isFinished() && bitmap != null) {
                    c2248991Cta.accept(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap));
                    dataSourceFetchDecodedImage.close();
                    return;
                }
                c2248991Cta.accept(null);
            }
        }, UiThreadImmediateExecutorService.getInstance());
    }

    public static ImageRequest[] LJIILJJIL(UrlModel urlModel, ResizeOptions resizeOptions, Priority priority, Postprocessor postprocessor, Bitmap.Config config) {
        C1885690z3s c1885690z3s;
        if (urlModel != null && urlModel.getUrlList() != null && urlModel.getUrlList().size() != 0) {
            ArrayList arrayList = new ArrayList();
            if (!LIZ) {
                c1885690z3s = new C1885690z3s();
            } else {
                c1885690z3s = null;
            }
            for (String str : urlModel.getUrlList()) {
                if (!StringUtils.isEmpty(str)) {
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
                    if (c1885690z3s != null) {
                        c1885690z3s.LIZIZ++;
                        imageRequestBuilderNewBuilderWithSource.setRequestListener(c1885690z3s);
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

    public static void LJ(SimpleDraweeView simpleDraweeView, UrlModel urlModel, int i, int i2, Postprocessor postprocessor, ControllerListener<ImageInfo> controllerListener) {
        LJFF(simpleDraweeView, urlModel, i, i2, postprocessor, controllerListener, "");
    }

    public static void bindImage(SimpleDraweeView simpleDraweeView, String str, int i, int i2, Bitmap.Config config, ControllerListener<ImageInfo> controllerListener) {
        LJIIJ(simpleDraweeView, str, i, i2, config, null);
    }

    public static void LJIIJ(SimpleDraweeView simpleDraweeView, String str, int i, int i2, Bitmap.Config config, String str2) {
        ResizeOptions resizeOptions;
        if (simpleDraweeView == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            bindDrawableResource(simpleDraweeView, R.drawable.ic_img_signin_defaultavatar);
            return;
        }
        if (i > 0 && i2 > 0) {
            resizeOptions = new ResizeOptions(i, i2);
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
        ImageRequest imageRequestBuild = imageRequestBuilderNewBuilderWithSource.build();
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(simpleDraweeView.getController());
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(null);
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setCallerContext((Object) str2);
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setImageRequest(imageRequestBuild);
        simpleDraweeView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
    }

    public static void LJFF(SimpleDraweeView simpleDraweeView, UrlModel urlModel, int i, int i2, Postprocessor postprocessor, ControllerListener<ImageInfo> controllerListener, String str) {
        ResizeOptions resizeOptions;
        if (simpleDraweeView != null && urlModel != null && urlModel.getUrlList() != null && urlModel.getUrlList().size() != 0) {
            if (i > 0 && i2 > 0) {
                resizeOptions = new ResizeOptions(i, i2);
            } else {
                resizeOptions = null;
            }
            if (simpleDraweeView.getContext() != null) {
                simpleDraweeView.getContext().getApplicationContext();
            }
            ImageRequest[] imageRequestArrLJIILJJIL = LJIILJJIL(urlModel, resizeOptions, Priority.MEDIUM, postprocessor, Bitmap.Config.RGB_565);
            if (imageRequestArrLJIILJJIL != null && imageRequestArrLJIILJJIL.length != 0) {
                PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(simpleDraweeView.getController());
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setCallerContext((Object) str);
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setFirstAvailableImageRequests(imageRequestArrLJIILJJIL);
                imageRequestArrLJIILJJIL[0].getSourceUri();
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new C1883810z0q(controllerListener));
                simpleDraweeView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
            }
        }
    }
}
