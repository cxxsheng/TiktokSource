package com.ss.android.ugc.aweme.im.sdk.common;

import X.AbstractC1606960roJ;
import X.C0G0D;
import X.C1745420vPd;
import X.C1746130vQm;
import X.C1746200vQt;
import X.C1754050vdY;
import X.C1754270vdu;
import X.C1848800y6N;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C1892540zEv;
import X.C1893130zFs;
import X.C473780IbF;
import X.C555440Ljf;
import X.C562910Lvi;
import X.InterfaceC1877430yqY;
import X.InterfaceC1877440yqZ;
import Y.AConsumerS121S0100000_34;
import Y.AFunctionS466S0100000_34;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.common.utility.io.FileUtils;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.core.listener.ImageLoadListener;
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
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.DraweeView;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.cache.DefaultCacheKeyFactory;
import com.facebook.imagepipeline.common.ImageDecodeOptionsBuilder;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.common.RotationOptions;
import com.facebook.imagepipeline.core.ImagePipeline;
import com.facebook.imagepipeline.core.ImagePipelineFactory;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.listener.BaseRequestListener;
import com.facebook.imagepipeline.listener.RequestListener;
import com.facebook.imagepipeline.postprocessors.IterativeBoxBlurPostProcessor;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.facebook.imagepipeline.request.Postprocessor;
import com.im.platform.PlatformAbility;
import com.ss.android.image.BaseImageManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.AppImageUri;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.emoji.utils.LoadParams;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImFrescoImagePreloadExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImPictureCacheCleanSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.monitor.ImImageLoaderMonitorVM;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.android.ugc.exview.ImAvatarImageView;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS510S0200000_37;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes32.dex */
public final class ImFrescoHelper {
    public static final ImFrescoHelper LIZ = new ImFrescoHelper();

    @JvmStatic
    public static final boolean LJJJJIZL() {
        return LJIJJLI().LIZ;
    }

    @JvmStatic
    public static final C1746130vQm LJIJJLI() {
        C1746130vQm c1746130vQmUserFrescoImCache = C1754270vdu.LIZ().getProxy().userFrescoImCache();
        Intrinsics.checkNotNullExpressionValue(c1746130vQmUserFrescoImCache, "userFrescoImCache(...)");
        return c1746130vQmUserFrescoImCache;
    }

    public static void LJIILJJIL() {
        if (ImPictureCacheCleanSetting.LIZIZ < 0) {
            ImPictureCacheCleanSetting.LIZIZ = C1754050vdY.LJ().LIZIZ.getInt("key_clean_im_fresco_cache", 0);
        }
        if (((Number) ImPictureCacheCleanSetting.LIZ.getValue()).intValue() > ImPictureCacheCleanSetting.LIZIZ) {
            try {
                IMLog2.LJIIJ(IMModuleTag.INIT, "start checkAndCleanFrescoCache", null);
                ArrayList arrayList = new ArrayList();
                if (!C1754270vdu.LIZ().getProxy().userFrescoImEncryptCache()) {
                    if (C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache()) {
                        arrayList.add(new File(FileHelper.LJIIJ(), "im_encrypt_fresco_cache"));
                        arrayList.add(new File(FileHelper.LJIIJ(), "im_fresco_cache"));
                    } else {
                        arrayList.add(new File(FileHelper.LJIILIIL(), "im_private_fresco_cache"));
                        arrayList.add(new File(FileHelper.LJIIJ(), "im_encrypt_fresco_cache"));
                    }
                } else {
                    arrayList.add(new File(FileHelper.LJIILIIL(), "im_private_fresco_cache"));
                    arrayList.add(new File(FileHelper.LJIIJ(), "im_fresco_cache"));
                }
                if (C1754270vdu.LIZ().getProxy().useImHighFrequencyFrescoCache()) {
                    arrayList.add(new File(FileHelper.LJIILIIL(), "im_high_frequency_fresco_cache"));
                }
                Iterator it = arrayList.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    Object next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    File file = (File) next;
                    if (file.exists()) {
                        FileUtils.clearDir(file.getAbsolutePath());
                    }
                }
                int iIntValue = ((Number) ImPictureCacheCleanSetting.LIZ.getValue()).intValue();
                C1754050vdY.LJ().LIZIZ.storeInt("key_clean_im_fresco_cache", iIntValue);
                ImPictureCacheCleanSetting.LIZIZ = iIntValue;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.com.imf3", "chandcle1fre4ca", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("clean im_fresco_cache exception: ");
                sb.append(e);
                IMLog.e("ImFrescoHelper", StringBuilderCache.release(sb));
            }
        }
    }

    public static void LJJJI(Uri uri) {
        if (uri == null) {
            return;
        }
        Fresco.getImagePipeline().evictFromCache(uri);
    }

    public static String LJIILIIL(String callerId) {
        Intrinsics.checkNotNullParameter(callerId, "callerId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(callerId);
        sb.append("%%from=im");
        return StringBuilderCache.release(sb);
    }

    public static CacheKey LJIJJ(ImageRequest imageRequest) {
        PlatformAbility.LIZIZ.getHostEnv().LIZIZ();
        CacheKey encodedCacheKey = DefaultCacheKeyFactory.getInstance().getEncodedCacheKey(imageRequest, null);
        Intrinsics.checkNotNull(encodedCacheKey);
        return encodedCacheKey;
    }

    @JvmStatic
    public static final boolean LJJIIJZLJL(UrlModel urlModel) {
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

    public static C555440Ljf LJIJI(AvatarImageView avatarImageView) {
        if (SettingsManager.getInstance().getBooleanValue("im_fresco_skylight_params_opt_url_model", false)) {
            C555440Ljf c555440Ljf = new C555440Ljf(avatarImageView);
            c555440Ljf.LIZ.setUsePrivate(C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache());
            FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
            frescoLoadParams.LJIJJ = true;
            frescoLoadParams.LJJI = true;
            frescoLoadParams.LJJIJIL = true;
            return c555440Ljf;
        }
        C555440Ljf c555440Ljf2 = new C555440Ljf(avatarImageView);
        c555440Ljf2.LIZ.setConfig(Bitmap.Config.ARGB_8888);
        c555440Ljf2.LIZ.setUsePrivate(C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache());
        FrescoLoadParams frescoLoadParams2 = c555440Ljf2.LIZ;
        frescoLoadParams2.LJIJJ = true;
        frescoLoadParams2.LJJI = true;
        frescoLoadParams2.LJJIJIL = true;
        return c555440Ljf2;
    }

    public static Rect LJJIII(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.nativeOrder());
        if (byteBufferOrder.get() == 0) {
            return null;
        }
        byteBufferOrder.get();
        byteBufferOrder.get();
        byteBufferOrder.get();
        byteBufferOrder.getInt();
        byteBufferOrder.getInt();
        Rect rect = new Rect();
        rect.left = byteBufferOrder.getInt();
        rect.right = byteBufferOrder.getInt();
        rect.top = byteBufferOrder.getInt();
        rect.bottom = byteBufferOrder.getInt();
        return rect;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:57:? A[RETURN, SYNTHETIC] */
    @kotlin.Deprecated(message = "loadLighten已经不维护", replaceWith = @kotlin.ReplaceWith(expression = "loadFresco", imports = {}))
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJJIJIIJI(final com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams r5) {
        /*
            Method dump skipped, instructions count: 237
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper.LJJIJIIJI(com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams):void");
    }

    @JvmStatic
    public static final LoadParams LJJJJI(FrescoLoadParams params) {
        boolean z;
        BaseRequestListener baseRequestListener;
        Intrinsics.checkNotNullParameter(params, "params");
        ImageView imageView = params.LIZ;
        if (imageView == null) {
            z = true;
        } else {
            z = imageView instanceof RemoteImageView;
        }
        if (!z) {
            return null;
        }
        LoadParams.Builder builder = new LoadParams.Builder((RemoteImageView) imageView);
        boolean z2 = params.LJJIFFI;
        LoadParams loadParams = builder.LIZIZ;
        loadParams.LJI = z2;
        loadParams.LJIIJJI = true;
        loadParams.LIZJ = params.LIZLLL;
        loadParams.LIZIZ = params.LIZJ;
        loadParams.LJIIL = params.LJIIJJI;
        loadParams.LJIIJ = params.LJIJJLI;
        Bitmap.Config config = params.LJIIJ;
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        builder.LIZJ(config);
        builder.LIZIZ(LJJJJIZL());
        boolean z3 = params.LJJIJIL;
        LoadParams loadParams2 = builder.LIZIZ;
        loadParams2.LJIILJJIL = z3;
        loadParams2.LJIILL = params.LJJIJL;
        loadParams2.LJ = params.LJI;
        loadParams2.LIZLLL = params.LJFF;
        loadParams2.LJIJI = params.LJJIIZ;
        loadParams2.LJIJJ = params.LJJIIZI;
        loadParams2.LJJ = params.LJJIJIIJIL;
        loadParams2.LJIJJLI = params.LJJIJ;
        loadParams2.LJIL = params.LJJIJIIJI;
        loadParams2.LJIIZILJ = params.LJJIIJ;
        loadParams2.LJIJ = params.LJJIIJZLJL;
        RequestListener requestListener = params.LJIILIIL;
        if ((requestListener instanceof BaseRequestListener) && (baseRequestListener = (BaseRequestListener) requestListener) != null) {
            builder.LIZIZ.LJFF = baseRequestListener;
        }
        return builder.LIZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00f3  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void loadFresco(final com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams r34) {
        /*
            Method dump skipped, instructions count: 894
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper.loadFresco(com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams):void");
    }

    public static void LJIJ(PipelineDraweeControllerBuilder pipelineDraweeControllerBuilder, final FrescoLoadParams frescoLoadParams) {
        if (TextUtils.isEmpty(frescoLoadParams.LJIJJLI)) {
            if (pipelineDraweeControllerBuilder != null) {
                pipelineDraweeControllerBuilder.setControllerListener(frescoLoadParams.LJIIJJI);
            }
        } else if (pipelineDraweeControllerBuilder != null) {
            pipelineDraweeControllerBuilder.setControllerListener(new BaseControllerListener<ImageInfo>() { // from class: X.0zFt
                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onRelease(String str) {
                    BaseControllerListener<ImageInfo> baseControllerListener = frescoLoadParams.LJIIJJI;
                    if (baseControllerListener != null) {
                        baseControllerListener.onRelease(str);
                    }
                }

                @Override // com.facebook.drawee.controller.BaseControllerListener
                public final void onControllerStart(ImageRequest imageRequest, long j) {
                    BaseControllerListener<ImageInfo> baseControllerListener = frescoLoadParams.LJIIJJI;
                    if (baseControllerListener != null) {
                        baseControllerListener.onControllerStart(imageRequest, j);
                    }
                }

                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onIntermediateImageFailed(String str, Throwable th) {
                    BaseControllerListener<ImageInfo> baseControllerListener = frescoLoadParams.LJIIJJI;
                    if (baseControllerListener != null) {
                        baseControllerListener.onIntermediateImageFailed(str, th);
                    }
                }

                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFailure(String str, Throwable th) {
                    BaseControllerListener<ImageInfo> baseControllerListener = frescoLoadParams.LJIIJJI;
                    if (baseControllerListener != null) {
                        baseControllerListener.onFailure(str, th);
                    }
                    ImImageLoaderMonitorVM imImageLoaderMonitorVMLIZ = C1866540yYz.LIZ();
                    if (imImageLoaderMonitorVMLIZ != null) {
                        imImageLoaderMonitorVMLIZ.bl1(str, frescoLoadParams.LJIJJLI, th);
                    }
                }

                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onIntermediateImageSet(String str, Object obj) {
                    BaseControllerListener<ImageInfo> baseControllerListener = frescoLoadParams.LJIIJJI;
                    if (baseControllerListener != null) {
                        baseControllerListener.onIntermediateImageSet(str, obj);
                    }
                }

                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onSubmit(String str, Object obj) {
                    BaseControllerListener<ImageInfo> baseControllerListener = frescoLoadParams.LJIIJJI;
                    if (baseControllerListener != null) {
                        baseControllerListener.onSubmit(str, obj);
                    }
                    ImImageLoaderMonitorVM imImageLoaderMonitorVMLIZ = C1866540yYz.LIZ();
                    if (imImageLoaderMonitorVMLIZ != null) {
                        imImageLoaderMonitorVMLIZ.dl1(str);
                    }
                }

                @Override // com.facebook.drawee.controller.BaseControllerListener
                public final void onIntermediateImageSet(String str, ImageInfo imageInfo, Animatable animatable) {
                    BaseControllerListener<ImageInfo> baseControllerListener = frescoLoadParams.LJIIJJI;
                    if (baseControllerListener != null) {
                        baseControllerListener.onIntermediateImageSet(str, imageInfo, animatable);
                    }
                }

                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFinalImageSet(String str, ImageInfo imageInfo, Animatable animatable) {
                    int height;
                    BaseControllerListener<ImageInfo> baseControllerListener = frescoLoadParams.LJIIJJI;
                    if (baseControllerListener != null) {
                        baseControllerListener.onFinalImageSet(str, imageInfo, animatable);
                    }
                    int width = 0;
                    if (imageInfo != null) {
                        height = imageInfo.getHeight();
                        width = imageInfo.getWidth();
                    } else {
                        height = 0;
                    }
                    int i = height * width;
                    ImImageLoaderMonitorVM imImageLoaderMonitorVMLIZ = C1866540yYz.LIZ();
                    if (imImageLoaderMonitorVMLIZ != null) {
                        imImageLoaderMonitorVMLIZ.al1(i, str, frescoLoadParams.LJIJJLI);
                    }
                }

                @Override // com.facebook.drawee.controller.BaseControllerListener
                public final void onFinalImageSet(String str, ImageInfo imageInfo, Animatable animatable, ImageRequest imageRequest, Map map) {
                    onFinalImageSet(str, imageInfo, animatable);
                }
            });
        }
    }

    public static void LJJJ(final String str, final ImageRequest imageRequest) {
        if (!Fresco.hasBeenInitialized()) {
            return;
        }
        Fresco.getImagePipeline().isInDiskCache(imageRequest).subscribe(new AbstractC1606960roJ() { // from class: X.0roK
            @Override // X.AbstractC1606960roJ
            public final void LIZ(DataSource<Boolean> dataSource) {
                Fresco.getImagePipeline().prefetchToDiskCache(imageRequest, str);
                C1848800y6N.LJJJJJL(str, true);
            }

            @Override // X.AbstractC1606960roJ
            public final void LIZIZ(boolean z) {
                if (!z) {
                    Fresco.getImagePipeline().prefetchToDiskCache(imageRequest, str);
                    C1848800y6N.LJJJJJL(str, true);
                }
            }
        }, ImThreadManager.LJFF());
    }

    public static void LJJIL(String callerId, String extra) {
        Intrinsics.checkNotNullParameter(callerId, "callerId");
        Intrinsics.checkNotNullParameter(extra, "extra");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("scene_tag", callerId);
        c1849320y7D.LJJIFFI(MiPushMessage.KEY_EXTRA, extra);
        C1866710yZG.LJFF("rd_im_image_render_empty_source", c1849320y7D.builder());
    }

    @Deprecated(message = "回调的onSuccess不靠谱，建议使用loadBitmapLighten()")
    @JvmStatic
    public static final void LJJJIL(UrlModel urlModel, final InterfaceC1877440yqZ callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ImFrescoHelper imFrescoHelper = LIZ;
        Priority priority = Priority.MEDIUM;
        Bitmap.Config config = Bitmap.Config.RGB_565;
        imFrescoHelper.getClass();
        final ImageRequest[] imageRequestArrLJJI = LJJI(urlModel, priority, config, null, null, false, false, null, false);
        final ImagePipeline imagePipeline = Fresco.getImagePipeline();
        BaseDataSubscriber<CloseableReference<CloseableImage>> baseDataSubscriber = new BaseDataSubscriber<CloseableReference<CloseableImage>>() { // from class: X.0yqa
            public int LIZ = 1;

            @Override // com.facebook.datasource.BaseDataSubscriber
            public final void onNewResultImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
                Intrinsics.checkNotNullParameter(dataSource, "dataSource");
                callback.onSuccess(dataSource);
            }

            @Override // com.facebook.datasource.BaseDataSubscriber
            public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
                Throwable failureCause;
                if (dataSource != null) {
                    failureCause = dataSource.getFailureCause();
                } else {
                    failureCause = null;
                }
                ImFrescoHelper imFrescoHelper2 = ImFrescoHelper.LIZ;
                ImagePipeline imagePipeline2 = imagePipeline;
                Intrinsics.checkNotNull(imagePipeline2);
                ImageRequest[] imageRequestArr = imageRequestArrLJJI;
                int i = this.LIZ;
                this.LIZ = i + 1;
                imFrescoHelper2.getClass();
                if (!ImFrescoHelper.LJIILLIIL(imagePipeline2, imageRequestArr, i, this)) {
                    callback.onFailure(new RuntimeException(failureCause));
                }
            }
        };
        Intrinsics.checkNotNull(imagePipeline);
        LJIILLIIL(imagePipeline, imageRequestArrLJJI, 0, baseDataSubscriber);
    }

    @JvmStatic
    public static final void LJJJJ(SimpleDraweeView simpleDraweeView, CircleOptions circleOptions) {
        RoundingParams roundingParams;
        RoundingParams.RoundingMethod roundingMethod;
        if (circleOptions != null && simpleDraweeView != null) {
            GenericDraweeHierarchy hierarchy = simpleDraweeView.getHierarchy();
            if (hierarchy != null) {
                roundingParams = hierarchy.getRoundingParams();
            } else {
                roundingParams = null;
            }
            GenericDraweeHierarchy hierarchy2 = simpleDraweeView.getHierarchy();
            if (hierarchy2 != null) {
                if (roundingParams == null) {
                    roundingParams = new RoundingParams();
                }
                C1892540zEv c1892540zEv = circleOptions.LJFF;
                if (c1892540zEv != null) {
                    roundingParams.setCornersRadii(c1892540zEv.LIZ, c1892540zEv.LIZIZ, c1892540zEv.LIZJ, c1892540zEv.LIZLLL);
                } else {
                    float f = circleOptions.LIZLLL;
                    if (f > 0.0f) {
                        roundingParams.setCornersRadius(f);
                    }
                }
                roundingParams.setRoundAsCircle(circleOptions.LIZJ);
                roundingParams.setBorderWidth(circleOptions.LIZ);
                roundingParams.setBorderColor(circleOptions.LIZIZ);
                roundingParams.setOverlayColor(0);
                roundingParams.setPadding(circleOptions.LJ);
                if (circleOptions.LJI == CircleOptions.RoundingMethod.OVERLAY_COLOR) {
                    roundingMethod = RoundingParams.RoundingMethod.OVERLAY_COLOR;
                } else {
                    roundingMethod = RoundingParams.RoundingMethod.BITMAP_ONLY;
                }
                roundingParams.setRoundingMethod(roundingMethod);
                hierarchy2.setRoundingParams(roundingParams);
            }
        }
    }

    public static void LJIIZILJ(ImageView imageView, FrescoLoadParams frescoLoadParams) {
        RoundingParams roundingParams;
        int i;
        C1892540zEv c1892540zEv;
        if (imageView instanceof SimpleDraweeView) {
            DraweeView draweeView = (DraweeView) imageView;
            GenericDraweeHierarchy genericDraweeHierarchy = (GenericDraweeHierarchy) draweeView.getHierarchy();
            Drawable drawable = frescoLoadParams.LJJIIJ;
            if (drawable != null) {
                ScalingUtils.ScaleType scaleType = frescoLoadParams.LJJIIJZLJL;
                if (scaleType != null) {
                    genericDraweeHierarchy.setPlaceholderImage(drawable, scaleType);
                } else {
                    genericDraweeHierarchy.setPlaceholderImage(drawable);
                }
            }
            Drawable drawable2 = frescoLoadParams.LJJIIZ;
            if (drawable2 != null) {
                ScalingUtils.ScaleType scaleType2 = frescoLoadParams.LJJIIZI;
                if (scaleType2 != null) {
                    genericDraweeHierarchy.setFailureImage(drawable2, scaleType2);
                } else {
                    genericDraweeHierarchy.setFailureImage(drawable2);
                }
            }
            ScalingUtils.ScaleType scaleType3 = frescoLoadParams.LJJIJIIJIL;
            if (scaleType3 != null) {
                genericDraweeHierarchy.setActualImageScaleType(scaleType3);
            }
            Drawable drawable3 = frescoLoadParams.LJJIJ;
            if (drawable3 != null) {
                ScalingUtils.ScaleType scaleType4 = frescoLoadParams.LJJIJIIJI;
                if (scaleType4 != null) {
                    genericDraweeHierarchy.setRetryImage(drawable3, scaleType4);
                } else {
                    genericDraweeHierarchy.setRetryImage(drawable3);
                }
            }
            if (frescoLoadParams.LJJIIZ == null) {
                if (frescoLoadParams.LJJI) {
                    genericDraweeHierarchy.setFailureImage(ContextCompat.getDrawable(draweeView.getContext(), R.drawable.im_ic_img_signin_defaultavatar));
                } else {
                    genericDraweeHierarchy.setFailureImage(ContextCompat.getDrawable(draweeView.getContext(), R.color.__res_0x7f060040));
                }
            }
            if (frescoLoadParams.LJJ != null) {
                if (genericDraweeHierarchy == null || (roundingParams = genericDraweeHierarchy.getRoundingParams()) == null) {
                    roundingParams = new RoundingParams();
                }
                CircleOptions circleOptions = frescoLoadParams.LJJ;
                if (circleOptions != null && circleOptions.LIZJ) {
                    roundingParams.setRoundAsCircle(true);
                }
                CircleOptions circleOptions2 = frescoLoadParams.LJJ;
                if (circleOptions2 != null) {
                    float f = circleOptions2.LIZLLL;
                    if (f > 0.0f) {
                        roundingParams = RoundingParams.fromCornersRadius(f);
                    }
                }
                CircleOptions circleOptions3 = frescoLoadParams.LJJ;
                if (circleOptions3 != null && (c1892540zEv = circleOptions3.LJFF) != null) {
                    roundingParams = RoundingParams.fromCornersRadii(c1892540zEv.LIZ, c1892540zEv.LIZIZ, c1892540zEv.LIZJ, c1892540zEv.LIZLLL);
                }
                CircleOptions circleOptions4 = frescoLoadParams.LJJ;
                if (circleOptions4 != null) {
                    float f2 = circleOptions4.LIZ;
                    if (f2 > 0.0f && roundingParams != null) {
                        if (circleOptions4 != null) {
                            i = circleOptions4.LIZIZ;
                        } else {
                            i = -65536;
                        }
                        roundingParams.setBorder(i, f2);
                    }
                }
                if (genericDraweeHierarchy != null) {
                    genericDraweeHierarchy.setRoundingParams(roundingParams);
                }
            }
        }
    }

    @JvmStatic
    public static final void LIZIZ(SimpleDraweeView simpleDraweeView, String str, String str2) {
        if (simpleDraweeView != null) {
            C555440Ljf c555440Ljf = new C555440Ljf(simpleDraweeView);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cause_");
            sb.append(str2);
            c555440Ljf.LIZ(StringBuilderCache.release(sb));
            c555440Ljf.LIZ.setConfig(Bitmap.Config.ARGB_8888);
            c555440Ljf.LIZ.setUsePrivate(C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache());
            FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
            frescoLoadParams.LJIJJ = true;
            frescoLoadParams.LJJI = true;
            frescoLoadParams.LIZLLL = str;
            loadFresco(frescoLoadParams);
        }
    }

    public static UrlModel LJIILL(String str, String str2, String str3) {
        EncryptUrlModel encryptUrlModel = new EncryptUrlModel();
        encryptUrlModel.setOriginUrlList(CollectionsKt__CollectionsKt.mutableListOf(str));
        encryptUrlModel.setSkey(str2);
        encryptUrlModel.setMd5(str3);
        UrlModel urlModelConvert = EncryptUrlModel.convert(encryptUrlModel);
        Intrinsics.checkNotNullExpressionValue(urlModelConvert, "convert(...)");
        return urlModelConvert;
    }

    @JvmStatic
    public static final void LIZ(SimpleDraweeView simpleDraweeView, UrlModel urlModel, String str) {
        if (simpleDraweeView == null) {
            return;
        }
        if (C562910Lvi.LIZ(urlModel)) {
            LIZ.getClass();
            LJI(simpleDraweeView, str, -1, -1);
            return;
        }
        C555440Ljf c555440Ljf = new C555440Ljf(simpleDraweeView);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cause_");
        sb.append(str);
        c555440Ljf.LIZ(StringBuilderCache.release(sb));
        c555440Ljf.LIZ.setUrlModel(urlModel);
        c555440Ljf.LIZ.setUsePrivate(C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache());
        FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
        frescoLoadParams.LJIJJ = true;
        frescoLoadParams.LJJI = true;
        loadFresco(frescoLoadParams);
    }

    @JvmStatic
    public static final String LJJII(UrlModel urlModel, boolean z, boolean z2) {
        boolean z3;
        if (urlModel != null) {
            try {
                if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState(), "mounted")) {
                    List listLIZIZ = C0G0D.LIZIZ(urlModel.getUrlList());
                    if (listLIZIZ.isEmpty()) {
                        return "";
                    }
                    int size = listLIZIZ.size();
                    for (int i = 0; i < size; i++) {
                        if (listLIZIZ.get(i) != null) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (z3) {
                            Uri uri = Uri.parse((String) listLIZIZ.get(i));
                            LIZ.getClass();
                            if (LJJIIJ(uri, z, z2)) {
                                return (String) listLIZIZ.get(i);
                            }
                        }
                    }
                    return "";
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.com.imf3", "gimur", "java/lang/Exception", ProfileManager.VERSION);
                IMLog.e(e);
            }
        }
        return "";
    }

    public static boolean LJJIIJ(Uri uri, boolean z, boolean z2) {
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
        } else if (LJJJJIZL()) {
            imageRequestBuilderNewBuilderWithSource.setCustomCacheName("im_fresco_cache");
        } else {
            imageRequestBuilderNewBuilderWithSource.setCacheChoice(ImageRequest.CacheChoice.DEFAULT);
        }
        ImageRequest imageRequestBuild = imageRequestBuilderNewBuilderWithSource.build();
        Intrinsics.checkNotNull(imageRequestBuild);
        CacheKey cacheKeyLJIJJ = LJIJJ(imageRequestBuild);
        if (imageRequestBuilderNewBuilderWithSource.getCacheChoice() == cacheChoice) {
            FileCache fileCache = ImagePipelineFactory.getInstance().getCustomImageFileCacheMap().get(imageRequestBuild.getCustomCacheName());
            if (fileCache == null) {
                return false;
            }
            return fileCache.hasKey(cacheKeyLJIJJ);
        }
        return ImagePipelineFactory.getInstance().getMainFileCache().hasKey(cacheKeyLJIJJ);
    }

    public static void LJJIZ(ImFrescoHelper imFrescoHelper, ImageRequest imageRequest, String callerId) {
        imFrescoHelper.getClass();
        Intrinsics.checkNotNullParameter(imageRequest, "imageRequest");
        Intrinsics.checkNotNullParameter(callerId, "callerId");
        if (Fresco.hasBeenInitialized()) {
            boolean zIsInBitmapMemoryCache = Fresco.getImagePipeline().isInBitmapMemoryCache(imageRequest);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("preLoadToMemoryCache inBitmapMemoryCache:");
            sb.append(zIsInBitmapMemoryCache);
            IMLog.LIZ(StringBuilderCache.release(sb));
            if (!zIsInBitmapMemoryCache) {
                Fresco.getImagePipeline().prefetchToBitmapCache(imageRequest, callerId).subscribe(new DataSubscriber<Void>() { // from class: X.0L1z
                    @Override // com.facebook.datasource.DataSubscriber
                    public final void onCancellation(DataSource<Void> dataSource) {
                    }

                    @Override // com.facebook.datasource.DataSubscriber
                    public final void onProgressUpdate(DataSource<Void> dataSource) {
                    }

                    @Override // com.facebook.datasource.DataSubscriber
                    public final void onFailure(DataSource<Void> dataSource) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onFailure dataSource:");
                        sb2.append(dataSource);
                        sb2.append(' ');
                        IMLog.LIZ(StringBuilderCache.release(sb2));
                    }

                    @Override // com.facebook.datasource.DataSubscriber
                    public final void onNewResult(DataSource<Void> dataSource) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onNewResult dataSource:");
                        sb2.append(dataSource);
                        sb2.append(' ');
                        IMLog.LIZ(StringBuilderCache.release(sb2));
                    }
                }, ImThreadManager.LIZ());
                C1848800y6N.LJJJJJL(callerId, false);
            } else {
                RequestListener requestListener = imageRequest.getRequestListener();
                if (requestListener == null) {
                    return;
                }
                requestListener.onProducerFinishWithSuccess("preLoadToMemoryCache1", "preLoadToMemoryCache1", null);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0092  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJIIJJI(com.ss.android.ugc.aweme.base.ui.AvatarImageView r5, X.AbstractC1859050yMu r6, int r7) {
        /*
            java.lang.String r0 = "session"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams r2 = new com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams
            r2.<init>(r5)
            java.lang.String r0 = "ImFrescoHelper.bindSessionAvatar"
            r2.setCallerId(r0)
            r4 = 1
            r2.LJJIJIL = r4
            r2.LJJI = r4
            com.ss.android.ugc.aweme.im.internal.IAccessService r0 = X.C1754270vdu.LIZ()
            com.ss.android.ugc.aweme.im.service.IIMMainProxy r0 = r0.getProxy()
            boolean r0 = r0.userFrescoImPrivateCache()
            r2.setUsePrivate(r0)
            com.ss.android.ugc.aweme.base.model.AppImageUri r3 = r6.LIZJ()
            if (r3 == 0) goto L95
            com.ss.android.ugc.aweme.base.model.AppImageUri$Type r0 = r3.LIZIZ()
            if (r0 == 0) goto L92
            int[] r1 = X.C1893130zFs.LIZ
            int r0 = r0.ordinal()
            r1 = r1[r0]
            if (r1 == r4) goto L8b
            r0 = 2
            if (r1 == r0) goto L65
            r0 = 3
            if (r1 != r0) goto L92
            java.lang.String r0 = r3.LIZJ()
            r2.LIZLLL = r0
        L45:
            if (r7 <= 0) goto L54
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            android.content.Context r0 = r5.getContext()
            android.graphics.drawable.Drawable r0 = androidx.core.content.ContextCompat.getDrawable(r0, r7)
            r2.LJJIIZ = r0
        L54:
            loadFresco(r2)
            java.lang.String r1 = r6.LJIIIZ()
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L64
            X.C1435805cv.LIZIZ(r5, r1)
        L64:
            return
        L65:
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r3.LIZLLL()
            java.util.List r0 = r0.getUrlList()
            if (r0 == 0) goto L88
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r3.LIZLLL()
            java.util.List r0 = r0.getUrlList()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r0 = r0.size()
            if (r0 == 0) goto L88
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r3.LIZLLL()
            r2.setUrlModel(r0)
            goto L45
        L88:
            r2.LJ = r7
            goto L45
        L8b:
            int r0 = r3.LIZ()
            r2.LJ = r0
            goto L45
        L92:
            r2.LJ = r7
            goto L45
        L95:
            r2.LJ = r7
            goto L45
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper.LJIIJJI(com.ss.android.ugc.aweme.base.ui.AvatarImageView, X.0yMu, int):void");
    }

    @JvmStatic
    public static final void LJJIIZ(SimpleDraweeView simpleDraweeView, AppImageUri appImageUri, String str) {
        int i;
        if (simpleDraweeView != null && appImageUri != null) {
            AppImageUri.Type typeLIZIZ = appImageUri.LIZIZ();
            if (typeLIZIZ == null) {
                i = -1;
            } else {
                i = C1893130zFs.LIZ[typeLIZIZ.ordinal()];
            }
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        C555440Ljf c555440Ljf = new C555440Ljf(simpleDraweeView);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("cause_");
                        sb.append(str);
                        c555440Ljf.LIZ(StringBuilderCache.release(sb));
                        String strLIZJ = appImageUri.LIZJ();
                        FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
                        frescoLoadParams.LIZLLL = strLIZJ;
                        frescoLoadParams.setConfig(Bitmap.Config.ARGB_8888);
                        loadFresco(c555440Ljf.LIZ);
                        return;
                    }
                    return;
                }
                C555440Ljf c555440Ljf2 = new C555440Ljf(simpleDraweeView);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("cause_");
                sb2.append(str);
                c555440Ljf2.LIZ(StringBuilderCache.release(sb2));
                c555440Ljf2.LIZ.setUrlModel(appImageUri.LIZLLL());
                loadFresco(c555440Ljf2.LIZ);
                return;
            }
            C555440Ljf c555440Ljf3 = new C555440Ljf(simpleDraweeView);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("cause_");
            sb3.append(str);
            c555440Ljf3.LIZ(StringBuilderCache.release(sb3));
            int iLIZ = appImageUri.LIZ();
            FrescoLoadParams frescoLoadParams2 = c555440Ljf3.LIZ;
            frescoLoadParams2.LJ = iLIZ;
            loadFresco(frescoLoadParams2);
        }
    }

    @JvmStatic
    public static final void LJFF(AvatarImageView avatarImageView, UrlModel urlModel, Drawable drawable, String str) {
        if (avatarImageView != null) {
            C555440Ljf c555440Ljf = new C555440Ljf(avatarImageView);
            c555440Ljf.LIZ.setUsePrivate(C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache());
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cause_");
            sb.append(str);
            c555440Ljf.LIZ(StringBuilderCache.release(sb));
            FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
            frescoLoadParams.LJJIIZ = drawable;
            frescoLoadParams.LJJI = true;
            frescoLoadParams.LJIJJ = true;
            frescoLoadParams.setUrlModel(urlModel);
            loadFresco(c555440Ljf.LIZ);
        }
    }

    public static boolean LJIILLIIL(ImagePipeline imagePipeline, ImageRequest[] imageRequestArray, int i, DataSubscriber dataSubscriber) {
        Intrinsics.checkNotNullParameter(imagePipeline, "imagePipeline");
        Intrinsics.checkNotNullParameter(imageRequestArray, "imageRequestArray");
        Intrinsics.checkNotNullParameter(dataSubscriber, "dataSubscriber");
        if (i >= imageRequestArray.length) {
            return false;
        }
        imagePipeline.fetchDecodedImage(imageRequestArray[i], null).subscribe(dataSubscriber, UiThreadImmediateExecutorService.getInstance());
        return true;
    }

    public static void LJJIJIIJIL(final SimpleDraweeView simpleDraweeView, String str, String callerId, final InterfaceC1877430yqY interfaceC1877430yqY) {
        Intrinsics.checkNotNullParameter(callerId, "callerId");
        if (str == null) {
            if (interfaceC1877430yqY != null) {
                interfaceC1877430yqY.onFail("url is null");
            }
        } else {
            Fresco.getImagePipeline().fetchEncodedImage(ImageRequestBuilder.newBuilderWithSource(Uri.parse(str)).build(), LJIILIIL(callerId)).subscribe(new BaseDataSubscriber<CloseableReference<PooledByteBuffer>>() { // from class: com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper$loadNinePatchDrawable$2
                @Override // com.facebook.datasource.BaseDataSubscriber
                public final void onFailureImpl(DataSource<CloseableReference<PooledByteBuffer>> dataSource) {
                    InterfaceC1877430yqY interfaceC1877430yqY2 = interfaceC1877430yqY;
                    if (interfaceC1877430yqY2 != null) {
                        interfaceC1877430yqY2.onFail("onFailureImpl");
                    }
                }

                @Override // com.facebook.datasource.BaseDataSubscriber
                public final void onNewResultImpl(DataSource<CloseableReference<PooledByteBuffer>> dataSource) {
                    CloseableReference<PooledByteBuffer> result;
                    if (dataSource != null && dataSource.isFinished() && dataSource.getResult() != null && (result = dataSource.getResult()) != null && result.get() != null) {
                        CloseableReference<PooledByteBuffer> result2 = dataSource.getResult();
                        Intrinsics.checkNotNull(result2);
                        Observable.just(result2.get()).subscribeOn(Schedulers.io()).map(new AFunctionS466S0100000_34(AFLambdaS365S0000000_12.get$arr$(407), 15)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS121S0100000_34(new ALambdaS510S0200000_37(interfaceC1877430yqY, simpleDraweeView, 58), 97), new AConsumerS121S0100000_34(new ALambdaS921S0100000_37(interfaceC1877430yqY, 370), 97));
                    } else {
                        InterfaceC1877430yqY interfaceC1877430yqY2 = interfaceC1877430yqY;
                        if (interfaceC1877430yqY2 != null) {
                            interfaceC1877430yqY2.onFail("dataSource is not ready");
                        }
                    }
                }
            }, UiThreadImmediateExecutorService.getInstance());
        }
    }

    public static void LJI(SimpleDraweeView simpleDraweeView, String str, int i, int i2) {
        if (simpleDraweeView != null) {
            C555440Ljf c555440Ljf = new C555440Ljf(simpleDraweeView);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cause_");
            sb.append(str);
            sb.append("-default");
            c555440Ljf.LIZ(StringBuilderCache.release(sb));
            FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
            frescoLoadParams.LJ = R.drawable.__res_0x7f082893;
            frescoLoadParams.LJFF = i;
            frescoLoadParams.LJI = i2;
            c555440Ljf.LIZ.setUsePrivate(C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache());
            FrescoLoadParams frescoLoadParams2 = c555440Ljf.LIZ;
            frescoLoadParams2.LJJI = true;
            loadFresco(frescoLoadParams2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIIIZZ(com.bytedance.im.core.model.Conversation r4, com.ss.android.ugc.aweme.base.ui.AvatarImageView r5, java.lang.String r6, boolean r7) {
        /*
            java.lang.String r0 = "conversation"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "avatar"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "callerId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LLLFF(r4)
            if (r0 == 0) goto L6c
            if (r7 != 0) goto L6c
            X.0xko r0 = X.C1838770xqC.LIZ
            r0.getClass()
            java.lang.String r3 = X.C1835430xko.LIZ(r4)
        L20:
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LLLFF(r4)
            r2 = 0
            if (r0 != 0) goto L6a
            com.bytedance.im.core.model.ConversationCoreInfo r0 = r4.getCoreInfo()
            if (r0 == 0) goto L68
            java.lang.String r0 = r0.getIcon()
        L31:
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L6a
            r1 = 1
        L38:
            com.facebook.drawee.interfaces.DraweeHierarchy r0 = r5.getHierarchy()
            com.facebook.drawee.generic.GenericDraweeHierarchy r0 = (com.facebook.drawee.generic.GenericDraweeHierarchy) r0
            if (r0 == 0) goto L49
            com.facebook.drawee.generic.RoundingParams r2 = r0.getRoundingParams()
            if (r2 == 0) goto L49
            r2.setRoundAsCircle(r1)
        L49:
            com.facebook.drawee.interfaces.DraweeHierarchy r0 = r5.getHierarchy()
            com.facebook.drawee.generic.GenericDraweeHierarchy r0 = (com.facebook.drawee.generic.GenericDraweeHierarchy) r0
            if (r0 == 0) goto L54
            r0.setRoundingParams(r2)
        L54:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "cause_-"
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            LIZIZ(r5, r3, r0)
            return
        L68:
            r0 = r2
            goto L31
        L6a:
            r1 = 0
            goto L38
        L6c:
            com.bytedance.im.core.model.ConversationCoreInfo r0 = r4.getCoreInfo()
            if (r0 == 0) goto L78
            java.lang.String r3 = r0.getIcon()
            if (r3 != 0) goto L20
        L78:
            X.0xko r0 = X.C1838770xqC.LIZ
            r0.getClass()
            java.lang.String r3 = X.C1835430xko.LIZ(r4)
            goto L20
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper.LJIIIIZZ(com.bytedance.im.core.model.Conversation, com.ss.android.ugc.aweme.base.ui.AvatarImageView, java.lang.String, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x008f  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJIIL(com.ss.android.ugc.aweme.base.ui.AvatarImageView r4, com.ss.android.ugc.aweme.base.model.AppImageUri r5, java.lang.String r6, int r7) {
        /*
            java.lang.String r0 = "accessibilityName"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams r2 = new com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams
            r2.<init>(r4)
            java.lang.String r0 = "ImFrescoHelper.bindSessionAvatar2"
            r2.setCallerId(r0)
            r3 = 1
            r2.LJJIJIL = r3
            r2.LJJI = r3
            com.ss.android.ugc.aweme.im.internal.IAccessService r0 = X.C1754270vdu.LIZ()
            com.ss.android.ugc.aweme.im.service.IIMMainProxy r0 = r0.getProxy()
            boolean r0 = r0.userFrescoImPrivateCache()
            r2.setUsePrivate(r0)
            r2.LJIJJ = r3
            if (r5 == 0) goto L92
            com.ss.android.ugc.aweme.base.model.AppImageUri$Type r0 = r5.LIZIZ()
            if (r0 == 0) goto L8f
            int[] r1 = X.C1893130zFs.LIZ
            int r0 = r0.ordinal()
            r1 = r1[r0]
            if (r1 == r3) goto L88
            r0 = 2
            if (r1 == r0) goto L5f
            r0 = 3
            if (r1 != r0) goto L8f
            java.lang.String r0 = r5.LIZJ()
            r2.LIZLLL = r0
        L43:
            if (r7 <= 0) goto L52
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            android.content.Context r0 = r4.getContext()
            android.graphics.drawable.Drawable r0 = androidx.core.content.ContextCompat.getDrawable(r0, r7)
            r2.LJJIIZ = r0
        L52:
            loadFresco(r2)
            boolean r0 = android.text.TextUtils.isEmpty(r6)
            if (r0 != 0) goto L5e
            X.C1435805cv.LIZIZ(r4, r6)
        L5e:
            return
        L5f:
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r5.LIZLLL()
            if (r0 == 0) goto L7d
            java.util.List r0 = r0.getUrlList()
            if (r0 == 0) goto L7d
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r5.LIZLLL()
            if (r0 == 0) goto L80
            java.util.List r0 = r0.getUrlList()
            if (r0 == 0) goto L80
            int r0 = r0.size()
            if (r0 != 0) goto L80
        L7d:
            r2.LJ = r7
            goto L43
        L80:
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r5.LIZLLL()
            r2.setUrlModel(r0)
            goto L43
        L88:
            int r0 = r5.LIZ()
            r2.LJ = r0
            goto L43
        L8f:
            r2.LJ = r7
            goto L43
        L92:
            r2.LJ = r7
            goto L43
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper.LJIIL(com.ss.android.ugc.aweme.base.ui.AvatarImageView, com.ss.android.ugc.aweme.base.model.AppImageUri, java.lang.String, int):void");
    }

    @JvmStatic
    public static final String LJIL(Context context, String str, boolean z, boolean z2) {
        BinaryResource resource;
        FileBinaryResource fileBinaryResource;
        File file;
        if (context != null && str != null && str.length() != 0) {
            Uri uri = Uri.parse(str);
            LIZ.getClass();
            if (LJJIIJ(uri, z, z2)) {
                ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(str));
                ImageRequest.CacheChoice cacheChoice = ImageRequest.CacheChoice.CUSTOM;
                imageRequestBuilderNewBuilderWithSource.setCacheChoice(cacheChoice);
                if (z2) {
                    imageRequestBuilderNewBuilderWithSource.setCustomCacheName("im_encrypt_fresco_cache");
                } else if (z) {
                    imageRequestBuilderNewBuilderWithSource.setCustomCacheName("im_private_fresco_cache");
                } else if (LJJJJIZL()) {
                    imageRequestBuilderNewBuilderWithSource.setCustomCacheName("im_fresco_cache");
                } else {
                    imageRequestBuilderNewBuilderWithSource.setCacheChoice(ImageRequest.CacheChoice.DEFAULT);
                }
                ImageRequest imageRequestBuild = imageRequestBuilderNewBuilderWithSource.build();
                Intrinsics.checkNotNull(imageRequestBuild);
                CacheKey cacheKeyLJIJJ = LJIJJ(imageRequestBuild);
                if (imageRequestBuilderNewBuilderWithSource.getCacheChoice() == cacheChoice) {
                    FileCache fileCache = ImagePipelineFactory.getInstance().getCustomImageFileCacheMap().get(imageRequestBuild.getCustomCacheName());
                    if (fileCache != null) {
                        resource = fileCache.getResource(cacheKeyLJIJJ);
                    } else {
                        return "";
                    }
                } else {
                    resource = ImagePipelineFactory.getInstance().getMainFileCache().getResource(cacheKeyLJIJJ);
                }
                if (resource != null && (resource instanceof FileBinaryResource) && (fileBinaryResource = (FileBinaryResource) resource) != null && (file = fileBinaryResource.getFile()) != null) {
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
                return "";
            }
            return "";
        }
        return "";
    }

    @JvmStatic
    public static final List<Pair<String, Long>> LJJ(Context context, String str, boolean z, boolean z2) {
        BinaryResource resource;
        FileBinaryResource fileBinaryResource;
        File file;
        if (context != null && str != null && str.length() != 0) {
            Uri uri = Uri.parse(str);
            LIZ.getClass();
            if (LJJIIJ(uri, z, z2)) {
                ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(str));
                ImageRequest.CacheChoice cacheChoice = ImageRequest.CacheChoice.CUSTOM;
                imageRequestBuilderNewBuilderWithSource.setCacheChoice(cacheChoice);
                if (z2) {
                    imageRequestBuilderNewBuilderWithSource.setCustomCacheName("im_encrypt_fresco_cache");
                } else if (z) {
                    imageRequestBuilderNewBuilderWithSource.setCustomCacheName("im_private_fresco_cache");
                } else if (LJJJJIZL()) {
                    imageRequestBuilderNewBuilderWithSource.setCustomCacheName("im_fresco_cache");
                } else {
                    imageRequestBuilderNewBuilderWithSource.setCacheChoice(ImageRequest.CacheChoice.DEFAULT);
                }
                ImageRequest imageRequestBuild = imageRequestBuilderNewBuilderWithSource.build();
                CacheKey encodedCacheKey = DefaultCacheKeyFactory.getInstance().getEncodedCacheKey(imageRequestBuild, null);
                if (imageRequestBuilderNewBuilderWithSource.getCacheChoice() == cacheChoice) {
                    FileCache fileCache = ImagePipelineFactory.getInstance().getCustomImageFileCacheMap().get(imageRequestBuild.getCustomCacheName());
                    if (fileCache != null) {
                        resource = fileCache.getResource(encodedCacheKey);
                    }
                    return CollectionsKt__CollectionsKt.emptyList();
                }
                resource = ImagePipelineFactory.getInstance().getMainFileCache().getResource(encodedCacheKey);
                if (resource != null) {
                    ArrayList arrayList = new ArrayList();
                    if ((resource instanceof FileBinaryResource) && (fileBinaryResource = (FileBinaryResource) resource) != null && (file = fileBinaryResource.getFile()) != null) {
                        String absolutePath = file.getAbsolutePath();
                        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                        long jLIZIZ = C473780IbF.LIZIZ(file);
                        File file2 = new File(new BaseImageManager(context).getTmpDir(), DigestUtils.md5Hex(file.getName()));
                        if (file2.exists()) {
                            arrayList.add(new Pair(file2.getAbsolutePath(), Long.valueOf(C473780IbF.LIZIZ(file2))));
                        }
                        arrayList.add(new Pair(absolutePath, Long.valueOf(jLIZIZ)));
                        return arrayList;
                    }
                }
                return CollectionsKt__CollectionsKt.emptyList();
            }
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @JvmStatic
    public static final void LJ(ImAvatarImageView imAvatarImageView, UrlModel urlModel, boolean z, int i, String str) {
        Bitmap.Config config;
        if (imAvatarImageView == null) {
            return;
        }
        if (C562910Lvi.LIZ(urlModel)) {
            LIZ.getClass();
            LJI(imAvatarImageView, str, -1, -1);
            return;
        }
        C555440Ljf c555440Ljf = new C555440Ljf(imAvatarImageView);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cause_");
        sb.append(str);
        c555440Ljf.LIZ(StringBuilderCache.release(sb));
        c555440Ljf.LIZ.setUrlModel(urlModel);
        c555440Ljf.LIZ.setUsePrivate(C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache());
        FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
        frescoLoadParams.LJIJJ = true;
        frescoLoadParams.LJJI = false;
        IterativeBoxBlurPostProcessor iterativeBoxBlurPostProcessor = null;
        if (z) {
            config = Bitmap.Config.ARGB_8888;
        } else {
            config = null;
        }
        frescoLoadParams.setConfig(config);
        if (z) {
            iterativeBoxBlurPostProcessor = new IterativeBoxBlurPostProcessor(i);
        }
        c555440Ljf.LIZ.setPostprocessor(iterativeBoxBlurPostProcessor);
        loadFresco(c555440Ljf.LIZ);
    }

    @JvmStatic
    public static final void LJJIIZI(Context context, UrlModel urlModel, ImageLoadListener imageLoadListener, int i, int i2, String callerId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(urlModel, "urlModel");
        Intrinsics.checkNotNullParameter(imageLoadListener, "imageLoadListener");
        Intrinsics.checkNotNullParameter(callerId, "callerId");
        LightenImageRequestBuilder lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_im_LightenLancet_load(new BaseImageUrlModel(urlModel.getUrlList()));
        lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load.with(context);
        lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load.resize(i, i2);
        LIZ.getClass();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_im_LightenLancet_callerId(lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load, LJIILIIL(callerId));
        lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load.loadBitmap(imageLoadListener);
    }

    @JvmStatic
    public static final void LJJIJIL(UrlModel urlModel, Bitmap.Config config, boolean z, boolean z2, boolean z3, String str) {
        C555440Ljf c555440Ljf = new C555440Ljf(null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cause_");
        sb.append(str);
        c555440Ljf.LIZ(StringBuilderCache.release(sb));
        if (config == null) {
            config = Bitmap.Config.RGB_565;
        }
        c555440Ljf.LIZ.setConfig(config);
        c555440Ljf.LIZ.setUsePrivate(z);
        c555440Ljf.LIZ.setUseEncrypt(z2);
        FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
        frescoLoadParams.LJJIJIL = true;
        frescoLoadParams.LJJIJL = z3;
        frescoLoadParams.setUrlModel(urlModel);
        loadFresco(c555440Ljf.LIZ);
    }

    @JvmStatic
    public static final void LJIIIZ(C1746200vQt c1746200vQt, SimpleDraweeView simpleDraweeView, FrescoLoadParams frescoLoadParams, Drawable drawable, Drawable drawable2, boolean z) {
        FrescoLoadParams frescoLoadParams2;
        int iIntValue;
        UrlModel urlModel;
        CircleOptions circleOptions;
        if (c1746200vQt == null || simpleDraweeView == null) {
            return;
        }
        if (frescoLoadParams == null) {
            frescoLoadParams2 = new FrescoLoadParams(simpleDraweeView);
        } else {
            frescoLoadParams2 = frescoLoadParams;
        }
        Integer num = c1746200vQt.LIZJ;
        int iIntValue2 = -1;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -1;
        }
        frescoLoadParams2.LJFF = iIntValue;
        Integer num2 = c1746200vQt.LIZLLL;
        if (num2 != null) {
            iIntValue2 = num2.intValue();
        }
        frescoLoadParams2.LJI = iIntValue2;
        Postprocessor postprocessor = c1746200vQt.LJIIIIZZ;
        if (postprocessor != null) {
            frescoLoadParams2.setPostprocessor(postprocessor);
        }
        frescoLoadParams2.setConfig(c1746200vQt.LJ);
        if (frescoLoadParams == null || (urlModel = frescoLoadParams.LIZJ) == null) {
            urlModel = c1746200vQt.LIZ;
        }
        frescoLoadParams2.setUrlModel(urlModel);
        if (frescoLoadParams == null || (circleOptions = frescoLoadParams.LJJ) == null) {
            circleOptions = c1746200vQt.LJIIJJI;
        }
        frescoLoadParams2.LJJ = circleOptions;
        if (C1745420vPd.LJIJ(c1746200vQt.LIZIZ) || C1745420vPd.LJIJJ(c1746200vQt.LIZIZ)) {
            frescoLoadParams2.LJJIII = true;
        }
        if (drawable != null) {
            frescoLoadParams2.LJJIIZ = drawable;
        }
        if (drawable2 != null) {
            frescoLoadParams2.LJJIIJ = drawable2;
        }
        CircleOptions circleOptions2 = frescoLoadParams2.LJJ;
        if (circleOptions2 != null) {
            LJJJJ(simpleDraweeView, circleOptions2);
        }
        if (c1746200vQt.LJIIIZ) {
            LoadParams loadParamsLJJJJI = LJJJJI(frescoLoadParams2);
            if (loadParamsLJJJJI != null) {
                EmojiServiceProxy.get().LJIJI(loadParamsLJJJJI);
                return;
            }
            return;
        }
        if (z) {
            LJJIJIIJI(frescoLoadParams2);
        } else {
            loadFresco(frescoLoadParams2);
        }
    }

    public static void LJJIJLIJ(ImFrescoHelper imFrescoHelper, C1746200vQt picData, boolean z, boolean z2, String str, int i) {
        int iIntValue;
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        if ((i & 16) != 0) {
            str = "ImFrescoHelper.loadUrlModelWithPreCache";
        }
        imFrescoHelper.getClass();
        Intrinsics.checkNotNullParameter(picData, "picData");
        C555440Ljf c555440Ljf = new C555440Ljf(null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cause_");
        sb.append(str);
        c555440Ljf.LIZ(StringBuilderCache.release(sb));
        Bitmap.Config config = picData.LJ;
        if (config == null) {
            config = Bitmap.Config.RGB_565;
        }
        c555440Ljf.LIZ.setConfig(config);
        Integer num = picData.LIZJ;
        int iIntValue2 = -1;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -1;
        }
        c555440Ljf.LIZ.LJFF = iIntValue;
        Integer num2 = picData.LIZLLL;
        if (num2 != null) {
            iIntValue2 = num2.intValue();
        }
        FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
        frescoLoadParams.LJI = iIntValue2;
        frescoLoadParams.LJIILIIL = null;
        frescoLoadParams.LJJII = z;
        frescoLoadParams.setPostprocessor(picData.LJIIIIZZ);
        c555440Ljf.LIZ.setUsePrivate(picData.LJFF);
        c555440Ljf.LIZ.setUseEncrypt(picData.LJI);
        c555440Ljf.LIZ.setAutoPlayAnimations(z);
        FrescoLoadParams frescoLoadParams2 = c555440Ljf.LIZ;
        frescoLoadParams2.LJJIJIL = true;
        frescoLoadParams2.LJJIJL = z2;
        frescoLoadParams2.setUrlModel(picData.LIZ);
        String str2 = picData.LJIIJ;
        if (str2 != null) {
            c555440Ljf.LIZ(str2);
        }
        String str3 = picData.LJIIL;
        if (str3 != null) {
            c555440Ljf.LIZ.LJIL = str3;
        }
        FrescoLoadParams frescoLoadParams3 = c555440Ljf.LIZ;
        if (picData.LJIIIZ) {
            LoadParams loadParamsLJJJJI = LJJJJI(frescoLoadParams3);
            if (loadParamsLJJJJI != null) {
                EmojiServiceProxy.get().LJIJI(loadParamsLJJJJI);
                return;
            }
            return;
        }
        loadFresco(frescoLoadParams3);
    }

    public static ImageRequest[] LJJI(UrlModel urlModel, Priority priority, Bitmap.Config config, ResizeOptions resizeOptions, Postprocessor postprocessor, boolean z, boolean z2, RequestListener requestListener, boolean z3) {
        List<String> urlList;
        ImageRequest imageRequestBuild;
        ArrayList arrayList = null;
        if (urlModel != null && (urlList = urlModel.getUrlList()) != null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it = urlList.iterator();
            while (it.hasNext()) {
                ImageRequestBuilder imageRequestBuilderLJJIFFI = LJJIFFI(LIZ, (String) it.next(), priority, config, resizeOptions, postprocessor, z, false, z3, z2, requestListener, null, 1088);
                if (imageRequestBuilderLJJIFFI != null && (imageRequestBuild = imageRequestBuilderLJJIFFI.build()) != null) {
                    arrayList2.add(imageRequestBuild);
                }
            }
            arrayList = arrayList2;
        }
        if (arrayList != null && !arrayList.isEmpty()) {
            return (ImageRequest[]) arrayList.toArray(new ImageRequest[0]);
        }
        return new ImageRequest[0];
    }

    public static ImageRequestBuilder LJJIFFI(ImFrescoHelper imFrescoHelper, String str, Priority priority, Bitmap.Config config, ResizeOptions resizeOptions, Postprocessor postprocessor, boolean z, boolean z2, boolean z3, boolean z4, RequestListener requestListener, String str2, int i) {
        Uri uriFromFile;
        if ((i & 32) != 0) {
            z = false;
        }
        if ((i & 64) != 0) {
            z2 = false;
        }
        if ((i & 128) != 0) {
            z3 = false;
        }
        if ((i & 256) != 0) {
            z4 = false;
        }
        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = null;
        if ((i & 512) != 0) {
            requestListener = null;
        }
        if ((i & 1024) != 0) {
            str2 = null;
        }
        imFrescoHelper.getClass();
        if (str != null && str.length() != 0) {
            if (StringsKt__StringsJVMKt.startsWith$default(str, "/", false, 2, null)) {
                uriFromFile = Uri.fromFile(new File(str));
            } else {
                uriFromFile = Uri.parse(str);
            }
            if (uriFromFile != null) {
                imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(uriFromFile);
                if (priority != null) {
                    imageRequestBuilderNewBuilderWithSource.setRequestPriority(priority);
                }
                ImageDecodeOptionsBuilder imageDecodeOptionsBuilder = new ImageDecodeOptionsBuilder();
                imageDecodeOptionsBuilder.setPreDecodeFrameCount(1);
                imageDecodeOptionsBuilder.setDecodeAllFrames(false);
                imageDecodeOptionsBuilder.setForceStaticImage(z4);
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
                if (((Boolean) ImFrescoImagePreloadExp.LIZ.getValue()).booleanValue()) {
                    imageRequestBuilderNewBuilderWithSource.setRotationOptions(RotationOptions.autoRotateAtRenderTime());
                }
                if (str2 != null) {
                    imageRequestBuilderNewBuilderWithSource.setMimeType(str2);
                }
                if (requestListener != null) {
                    imageRequestBuilderNewBuilderWithSource.setRequestListener(requestListener);
                }
                imageRequestBuilderNewBuilderWithSource.setCacheChoice(ImageRequest.CacheChoice.CUSTOM);
                if (z3 && C1754270vdu.LIZ().getProxy().useImHighFrequencyFrescoCache()) {
                    imageRequestBuilderNewBuilderWithSource.setCustomCacheName("im_high_frequency_fresco_cache");
                } else {
                    if (z2) {
                        imageRequestBuilderNewBuilderWithSource.setCustomCacheName("im_encrypt_fresco_cache");
                        return imageRequestBuilderNewBuilderWithSource;
                    }
                    if (z) {
                        imageRequestBuilderNewBuilderWithSource.setCustomCacheName("im_private_fresco_cache");
                        return imageRequestBuilderNewBuilderWithSource;
                    }
                    if (LJJJJIZL()) {
                        imageRequestBuilderNewBuilderWithSource.setCustomCacheName("im_fresco_cache");
                        return imageRequestBuilderNewBuilderWithSource;
                    }
                    imageRequestBuilderNewBuilderWithSource.setCacheChoice(ImageRequest.CacheChoice.DEFAULT);
                    return imageRequestBuilderNewBuilderWithSource;
                }
            }
        }
        return imageRequestBuilderNewBuilderWithSource;
    }
}
