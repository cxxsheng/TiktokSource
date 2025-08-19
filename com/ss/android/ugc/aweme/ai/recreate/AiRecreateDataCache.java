package com.ss.android.ugc.aweme.ai.recreate;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class AiRecreateDataCache {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((AiRecreateDataCache$cacheRepo$2) new Function0<Keva>() { // from class: com.ss.android.ugc.aweme.ai.recreate.AiRecreateDataCache$cacheRepo$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Keva invoke() {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ec_ai_search_recreate", 0);
        }
    });

    public static Keva LIZ() {
        return (Keva) LIZ.getValue();
    }

    public static String LIZIZ(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append("_response");
        return StringBuilderCache.release(sb);
    }
}
