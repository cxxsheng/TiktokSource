package com.ss.android.ugc.aweme.interceptor;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("prefetch_interceptor_settings")
/* loaded from: classes.dex */
public final class LocalLifePrefetchOptAB {

    @Group(isDefault = true, value = "对照组")
    public static final PrefetchInterceptorConfigs LIZ = new PrefetchInterceptorConfigs();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((LocalLifePrefetchOptAB$config$2) new Function0<PrefetchInterceptorConfigs>() { // from class: com.ss.android.ugc.aweme.interceptor.LocalLifePrefetchOptAB$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ PrefetchInterceptorConfigs invoke() {
            return (PrefetchInterceptorConfigs) ABManager.getInstance().getValueSafely(true, "prefetch_interceptor_settings", 31744, PrefetchInterceptorConfigs.class, LocalLifePrefetchOptAB.LIZ);
        }
    });
}
