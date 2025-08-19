package com.ss.android.ugc.aweme.ad.base.settings;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.xiaomi.camera.sdk.BuildConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;

@ABKey("base_feed_lifecycle_changed_exp")
/* loaded from: classes37.dex */
public final class BaseFeedLifecycleExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(BuildConfig.VERSION_CODE));

    public static int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }
}
