package com.ss.android.ugc.aweme.experiment;

import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("abmock_cache_with_vid")
/* loaded from: classes.dex */
public final class ABMockCacheWithVid {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ABMockCacheWithVid$enabled$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.experiment.ABMockCacheWithVid$enabled$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ab_mock_experiment", 1).getBoolean("abmock_cache_with_vid", false));
        }
    });
}
