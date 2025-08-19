package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@ABKey("feed_mini_game_anchor_style_config")
/* loaded from: classes17.dex */
public final class AdMiniGameFeedsAnchorAB {

    @Group(isDefault = true, value = "default")
    public static final AdMiniGameFeedsAnchorExpConfig LIZ = new AdMiniGameFeedsAnchorExpConfig(10, false, false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(454));

    public static int LIZ() {
        return ((AdMiniGameFeedsAnchorExpConfig) LIZIZ.getValue()).getChangeTime();
    }

    public static boolean LIZIZ() {
        return ((AdMiniGameFeedsAnchorExpConfig) LIZIZ.getValue()).getFirstLineTitleChange();
    }

    public static boolean LIZJ() {
        return ((AdMiniGameFeedsAnchorExpConfig) LIZIZ.getValue()).getOnlySingleLine();
    }
}
