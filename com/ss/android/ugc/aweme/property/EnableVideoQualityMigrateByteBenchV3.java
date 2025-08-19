package com.ss.android.ugc.aweme.property;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;

@ABKey("enable_video_quality_migrate_bytebench_v3")
/* loaded from: classes9.dex */
public final class EnableVideoQualityMigrateByteBenchV3 {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(304));

    @JvmStatic
    public static final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "enable_video_quality_migrate_bytebench_v3", 31744, false);
    }
}
