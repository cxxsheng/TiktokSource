package com.ss.android.ugc.aweme.memories.cloudalbum.utils.flowerloader;

import X.C0KOE;
import X.InterfaceC528770Khk;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.Flower;
import com.ss.android.ugc.aweme.utils.Md5Utils;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes5.dex */
public final class FlowerDecryptLoader implements InterfaceC528770Khk, C0KOE {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(303));

    static {
        Reflection.getOrCreateKotlinClass(FlowerDecryptLoader.class).getSimpleName();
    }

    @Override // X.InterfaceC528770Khk
    public final void LIZIZ() {
        ((FlowerLruCache) this.LIZ.getValue()).LIZIZ();
    }

    @Override // X.C0KOE
    public final Object LIZ(Flower flower, Continuation<? super Boolean> continuation) {
        String url;
        String str;
        if (flower.getDescriptor() != null && (url = flower.getUrl()) != null && url.length() != 0) {
            String key = Md5Utils.hexDigest(flower.getUrl());
            FlowerLruCache flowerLruCache = (FlowerLruCache) this.LIZ.getValue();
            Intrinsics.checkNotNull(key);
            flowerLruCache.getClass();
            Intrinsics.checkNotNullParameter(key, "key");
            Object obj = flowerLruCache.LIZJ().get(key);
            if ((obj instanceof String) && (str = (String) obj) != null && str.length() != 0 && new File(str).exists()) {
                LightenImageRequestBuilder lightenImageRequestBuilderLIZJ = Lighten.LIZJ(FileAdapterUtils.LJII(str));
                Intrinsics.checkNotNullExpressionValue(lightenImageRequestBuilderLIZJ, "load(...)");
                IFlowerLoaderKt.LIZ(lightenImageRequestBuilderLIZJ, flower);
                return Boxing.boxBoolean(true);
            }
            return Boxing.boxBoolean(false);
        }
        return Boxing.boxBoolean(false);
    }
}
