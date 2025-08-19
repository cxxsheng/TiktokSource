package com.ss.android.ugc.aweme.familiar.sticker.card.creation;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.common.circle.CircleManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;

@ABKey("disable_feed_card_frequency_control_strategy")
/* loaded from: classes22.dex */
public final class DisableFrequencyControlStrategy {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(298));

    @JvmStatic
    public static final void LIZ() {
        if (CreationFeedCardCommonExperiment.LIZ.LIZ()) {
            Lazy lazy = CircleManager.LIZ;
            CircleManager.LIZ();
        }
    }
}
