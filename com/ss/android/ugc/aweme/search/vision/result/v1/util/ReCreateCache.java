package com.ss.android.ugc.aweme.search.vision.result.v1.util;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class ReCreateCache {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ReCreateCache$cacheRepo$2) new Function0<Keva>() { // from class: com.ss.android.ugc.aweme.search.vision.result.v1.util.ReCreateCache$cacheRepo$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Keva invoke() {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("photo_search_recreate", 0);
        }
    });
}
