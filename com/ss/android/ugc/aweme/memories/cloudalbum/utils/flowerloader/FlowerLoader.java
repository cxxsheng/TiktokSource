package com.ss.android.ugc.aweme.memories.cloudalbum.utils.flowerloader;

import X.C0KOE;
import X.C501180JeL;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.memories.cloudalbum.utils.EcFileUtils;
import com.ss.android.ugc.aweme.memories.cloudalbum.utils.flowerloader.IFlowerLoaderKt;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.Flower;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.FlowerKt;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* loaded from: classes5.dex */
public final class FlowerLoader {
    public static final FlowerLoader LIZ = new FlowerLoader();
    public static final String LIZIZ;
    public static final List<? extends C0KOE> LIZJ;

    static {
        String simpleName = Reflection.getOrCreateKotlinClass(FlowerLoader.class).getSimpleName();
        LIZIZ = simpleName;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(simpleName);
        sb.append(" [init]: ");
        C501180JeL.LIZ(StringBuilderCache.release(sb));
        C0KOE c0koe = new C0KOE() { // from class: X.0Khg
            public static final String LIZ = Reflection.getOrCreateKotlinClass(C528730Khg.class).getSimpleName();

            @Override // X.C0KOE
            public final Object LIZ(Flower flower, Continuation<? super Boolean> continuation) {
                Intrinsics.checkNotNullParameter(flower, "flower");
                String path = flower.getPath();
                if (path != null && path.length() != 0 && EcFileUtils.LIZ(flower.getPath())) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(LIZ);
                    sb2.append(" loadBitmap");
                    C501180JeL.LIZ(StringBuilderCache.release(sb2));
                    LightenImageRequestBuilder lightenImageRequestBuilderLIZJ = Lighten.LIZJ(FileAdapterUtils.LJII(flower.getPath()));
                    Intrinsics.checkNotNullExpressionValue(lightenImageRequestBuilderLIZJ, "load(...)");
                    IFlowerLoaderKt.LIZ(lightenImageRequestBuilderLIZJ, flower);
                    return Boxing.boxBoolean(true);
                }
                return Boxing.boxBoolean(false);
            }
        };
        C0KOE c0koe2 = new C0KOE() { // from class: X.0Khe
            public static final String LIZ = Reflection.getOrCreateKotlinClass(C528710Khe.class).getSimpleName();

            @Override // X.C0KOE
            public final Object LIZ(Flower flower, Continuation<? super Boolean> continuation) {
                String url;
                if (flower.getDescriptor() == null && (url = flower.getUrl()) != null && url.length() != 0) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(LIZ);
                    sb2.append(" loadBitmap");
                    C501180JeL.LIZ(StringBuilderCache.release(sb2));
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) flower.getUrl());
                    Intrinsics.checkNotNullExpressionValue(lightenImageRequestBuilderLoad, "load(...)");
                    IFlowerLoaderKt.LIZ(lightenImageRequestBuilderLoad, flower);
                    return Boxing.boxBoolean(true);
                }
                return Boxing.boxBoolean(false);
            }
        };
        FlowerDecryptLoader flowerDecryptLoader = new FlowerDecryptLoader();
        LIZJ = CollectionsKt__CollectionsKt.listOf((Object[]) new C0KOE[]{c0koe, c0koe2, flowerDecryptLoader, new FlowerEncryptLoader(flowerDecryptLoader)});
    }

    public static Job LIZ(Flower flower) {
        boolean z;
        String path;
        Intrinsics.checkNotNullParameter(flower, "flower");
        String url = flower.getUrl();
        if (url != null && url.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z && ((path = flower.getPath()) == null || path.length() == 0)) {
            LIZIZ(flower);
            return null;
        }
        LIZIZ(flower);
        flower.setImageLoadJob(BuildersKt__Builders_commonKt.launch$default(flower.getScope(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new FlowerLoader$load$1(flower, null), 2, null));
        return flower.getImageLoadJob();
    }

    public static void LIZIZ(Flower flower) {
        if (flower.getPlaceholder() != 0) {
            ImageView imageView = flower.getImageView();
            if (imageView != null) {
                imageView.setScaleType(FlowerKt.toImageViewScaleType(flower.getPlaceholderScaleType()));
            }
            ImageView imageView2 = flower.getImageView();
            if (imageView2 != null) {
                imageView2.setImageDrawable(ContextCompat.getDrawable(flower.getContext(), flower.getPlaceholder()));
            }
            SmartImageView smartImageView = flower.getSmartImageView();
            if (smartImageView != null) {
                smartImageView.setScaleType(FlowerKt.toImageViewScaleType(flower.getPlaceholderScaleType()));
            }
            SmartImageView smartImageView2 = flower.getSmartImageView();
            if (smartImageView2 != null) {
                smartImageView2.setImageDrawable(ContextCompat.getDrawable(flower.getContext(), flower.getPlaceholder()));
            }
        }
    }
}
