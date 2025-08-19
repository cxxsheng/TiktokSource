package com.ss.android.ugc.aweme.horizon.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;

@ABKey("preload_image_config")
/* loaded from: classes28.dex */
public final class SlidesPreloadConfigExperiment {

    @Group(isDefault = true, value = "默认配置(竖方向前1个,竖方向后2个,横方向前2个,横方向后2)")
    public static final PreloadConfig LIZ = new PreloadConfig();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(444));

    public static PreloadConfig LIZ() {
        return (PreloadConfig) LIZIZ.getValue();
    }
}
