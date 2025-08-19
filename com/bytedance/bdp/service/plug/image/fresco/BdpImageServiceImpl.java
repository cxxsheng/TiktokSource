package com.bytedance.bdp.service.plug.image.fresco;

import X.C1892710zFC;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.serviceapi.defaults.network.BdpNetHeaders;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.executors.CallerThreadExecutor;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.core.ImagePipeline;
import com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;

/* loaded from: classes30.dex */
public class BdpImageServiceImpl implements BdpImageService {
    @Override // com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService
    public final void preload(Context context) {
        C1892710zFC.LIZIZ(context);
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService
    public final void loadImage(Context context, BdpLoadImageOptions bdpLoadImageOptions) throws Exception {
        C1892710zFC.LIZJ(context, bdpLoadImageOptions);
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService
    public final void getBitmap(final String str, final BdpImageService.GetBitmapListener getBitmapListener) {
        if (!C1892710zFC.LIZ.get()) {
            C1892710zFC.LIZIZ(BdpBaseApp.getApplication());
        }
        Fresco.getImagePipeline().fetchDecodedImage(ImageRequestBuilder.newBuilderWithSource(Uri.parse(str)).build(), BdpBaseApp.getApplication()).subscribe(new BaseBitmapDataSubscriber() { // from class: X.0wub
            @Override // com.facebook.datasource.BaseDataSubscriber, com.facebook.datasource.DataSubscriber
            public final void onCancellation(DataSource<CloseableReference<CloseableImage>> dataSource) {
                super.onCancellation(dataSource);
                BdpLogger.w("frescoImageLoader", "#onCancellation", str);
                getBitmapListener.consume(str, null);
            }

            @Override // com.facebook.datasource.BaseDataSubscriber
            public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
                BdpLogger.e("frescoImageLoader", "#onFailureImpl", str);
                getBitmapListener.consume(str, null);
            }

            @Override // com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber
            public final void onNewResultImpl(Bitmap bitmap) {
                try {
                    try {
                        Bitmap.Config config = bitmap.getConfig();
                        if (config == null) {
                            config = Bitmap.Config.ARGB_8888;
                        }
                        getBitmapListener.consume(str, bitmap.copy(config, true));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.bd.se.plu1.ima.fre.ImageLoadHelper$3", "oneresimp", "java/lang/Exception", ProfileManager.VERSION);
                        BdpLogger.e("frescoImageLoader", "#onNewResultImpl catch err", str, e);
                        getBitmapListener.consume(str, null);
                    }
                } catch (Throwable th) {
                    getBitmapListener.consume(str, null);
                    throw th;
                }
            }
        }, CallerThreadExecutor.getInstance());
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService
    public final void prefetchImage(Context context, BdpLoadImageOptions bdpLoadImageOptions) {
        ImageRequest imageRequestFromUri;
        if (context != null && bdpLoadImageOptions != null) {
            C1892710zFC.LIZIZ(context);
            String str = bdpLoadImageOptions.url;
            if (str != null) {
                imageRequestFromUri = ImageRequest.fromUri(str);
            } else {
                File file = bdpLoadImageOptions.file;
                if (file != null) {
                    imageRequestFromUri = ImageRequest.fromFile(file);
                } else if (bdpLoadImageOptions.drawableResId != 0) {
                    imageRequestFromUri = ImageRequest.fromUri(new Uri.Builder().scheme("res").path(String.valueOf(bdpLoadImageOptions.drawableResId)).build());
                } else {
                    Uri uri = bdpLoadImageOptions.uri;
                    if (uri != null) {
                        imageRequestFromUri = ImageRequest.fromUri(uri);
                    } else {
                        throw new NullPointerException("no image to prefetch");
                    }
                }
            }
            ImagePipeline imagePipeline = Fresco.getImagePipeline();
            imagePipeline.prefetchToBitmapCache(imageRequestFromUri, context);
            imagePipeline.prefetchToDiskCache(imageRequestFromUri, context);
        }
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService
    public boolean startImagePreviewActivity(Activity activity, String str, List<Pair<String, BdpNetHeaders>> list, int i, BdpImageService.OnLongClickListener onLongClickListener) {
        if (list == null) {
            return false;
        }
        ArrayList<String> arrayList = new ArrayList<>();
        Iterator<Pair<String, BdpNetHeaders>> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getFirst());
        }
        Intent intent = new Intent(activity, (Class<?>) PreviewImageFrescoActivity.class);
        intent.putExtra("selectedIndex", i);
        intent.putExtra("params", str);
        intent.putStringArrayListExtra("images", arrayList);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
        return true;
    }
}
