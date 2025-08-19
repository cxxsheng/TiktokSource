package com.ss.android.ugc.aweme.familiar.sticker.card.creation;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.common.circle.CircleManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;

@ABKey("creation_feed_card_local_debug_tool")
/* loaded from: classes22.dex */
public final class CreationFeedCardLocalDebugTool {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(296));

    @JvmStatic
    public static final void LIZ() {
        if (CreationFeedCardCommonExperiment.LIZ.LIZ() || CreationFriendsFeedCardCommonExperiment.LIZ.LIZ()) {
            Lazy lazy = CircleManager.LIZ;
            CircleManager.LIZ();
        }
    }
}
