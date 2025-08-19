package com.bytedance.android.livesdk.skin;

import X.C289910BHu;
import Y.AConsumerS117S0100000_30;
import android.net.Uri;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.core.ImagePipeline;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import io.reactivex.schedulers.Schedulers;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class SkinPreloader {
    public static final SkinPreloader LIZ = new SkinPreloader();

    @JvmStatic
    public static final void loadImg(Collection<IImageModel> images) {
        Intrinsics.checkNotNullParameter(images, "images");
        ImagePipeline imagePipeline = Fresco.getImagePipeline();
        Intrinsics.checkNotNullExpressionValue(imagePipeline, "getImagePipeline(...)");
        Iterator<T> it = images.iterator();
        while (it.hasNext()) {
            ImageRequest imageRequestFromUri = ImageRequest.fromUri(((IImageModel) it.next()).getUrls().get(0));
            Intrinsics.checkNotNullExpressionValue(imageRequestFromUri, "fromUri(...)");
            imagePipeline.fetchDecodedImage(imageRequestFromUri, null);
        }
    }

    @JvmStatic
    public static final boolean isImgDownload(Collection<IImageModel> images) {
        Intrinsics.checkNotNullParameter(images, "images");
        for (IImageModel imageModel : images) {
            Intrinsics.checkNotNullParameter(imageModel, "imageModel");
            if (imageModel.getUrls() != null && !imageModel.getUrls().isEmpty()) {
                ImagePipeline imagePipeline = Fresco.getImagePipeline();
                Intrinsics.checkNotNullExpressionValue(imagePipeline, "getImagePipeline(...)");
                if (!imagePipeline.isInDiskCacheSync(Uri.parse(imageModel.getUrls().get(0)))) {
                }
            }
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final void fetchSkinList(boolean z, boolean z2) {
        LIZ.getClass();
        if (new SettingKey<Integer>() { // from class: X.0Unt
        }.getValue().intValue() != 0) {
            PluginProperty<Long> pluginProperty = LiveInfraPluginProperties.LJFF;
            Long lLIZ = pluginProperty.LIZ();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (!z) {
                Intrinsics.checkNotNull(lLIZ);
                if (jCurrentTimeMillis - lLIZ.longValue() < 3600000) {
                    return;
                }
            }
            C289910BHu.LJ(pluginProperty, Long.valueOf(jCurrentTimeMillis));
            Object second = BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.bytedance.android.livesdk.skin.SkinPreloader.fetchSkinList.1
                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                public final int triggerType() {
                    return 0;
                }
            }).second;
            Intrinsics.checkNotNullExpressionValue(second, "second");
            ((SkinApi) LiveClient.get().getService(SkinApi.class)).fetchSkinList((String) second).subscribeOn(Schedulers.io()).subscribe(new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(332), 555), new AConsumerS117S0100000_30((Function1) AFLambdaS369S0000000_15.get$arr$(267), 555));
        }
    }
}
