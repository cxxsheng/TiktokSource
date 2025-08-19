package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("string_cache_opt")
/* loaded from: classes.dex */
public final class StringCacheOptV1 {

    @Group(english = "disable", isDefault = true, value = "关闭")
    public static final StringCacheConfig LIZ = new StringCacheConfig();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((StringCacheOptV1$config$2) new Function0<StringCacheConfig>() { // from class: com.ss.android.ugc.aweme.experiment.StringCacheOptV1$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ StringCacheConfig invoke() {
            return (StringCacheConfig) ABManager.getInstance().getValueSafely(true, "string_cache_opt", 31744, StringCacheConfig.class, StringCacheOptV1.LIZ);
        }
    });
}
