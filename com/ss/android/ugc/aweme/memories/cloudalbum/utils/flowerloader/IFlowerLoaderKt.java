package com.ss.android.ugc.aweme.memories.cloudalbum.utils.flowerloader;

import com.GlobalProxyLancet;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.Flower;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* loaded from: classes5.dex */
public final class IFlowerLoaderKt {
    public static final void LIZ(LightenImageRequestBuilder lightenImageRequestBuilder, Flower flower) {
        CoroutineContext coroutineContextPlus;
        Intrinsics.checkNotNullParameter(lightenImageRequestBuilder, "<this>");
        Intrinsics.checkNotNullParameter(flower, "flower");
        if (flower.getImageLoadJob() == null) {
            coroutineContextPlus = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
        } else {
            Job imageLoadJob = flower.getImageLoadJob();
            Intrinsics.checkNotNull(imageLoadJob);
            coroutineContextPlus = imageLoadJob.plus(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO());
        }
        BuildersKt__Builders_commonKt.launch$default(flower.getScope(), coroutineContextPlus, null, new IFlowerLoaderKt$flower$1(lightenImageRequestBuilder, flower, null), 2, null);
    }
}
