package com.ss.android.ugc.aweme.aigc;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;

@ABKey("tools_aigc_ugc_fusion_video_support_multi_slot")
/* loaded from: classes2.dex */
public final class AigcFusionVideoSupportMutilSlot {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(70));

    @JvmStatic
    public static final boolean LIZ() {
        if (((Boolean) LIZ.getValue()).booleanValue() && AigcUgcFusionMainConfig.LIZ()) {
            return true;
        }
        return false;
    }
}
