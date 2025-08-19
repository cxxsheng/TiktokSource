package com.ss.android.ugc.aweme.horizon.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;

@ABKey("preload_slides_config")
/* loaded from: classes28.dex */
public final class SlidesPreloadSetting {

    @Group(isDefault = true, value = "默认配置 全0")
    public static final SlidesPreloadConfig LIZ = new SlidesPreloadConfig();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(445));
    public static final boolean LIZJ;

    public static SlidesPreloadConfig LIZ() {
        return (SlidesPreloadConfig) LIZIZ.getValue();
    }

    static {
        boolean z;
        if (LIZ().getVideoPreloadSize() > 0) {
            z = true;
        } else {
            z = false;
        }
        LIZJ = z;
    }
}
