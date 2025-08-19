package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

@ABKey("mgl_anchor_double_line_config")
/* loaded from: classes33.dex */
public final class MiniGameFeedsAnchorAB {

    @Group(isDefault = true, value = "default")
    public static final MiniGameFeedsAnchorExpConfig LIZ = new MiniGameFeedsAnchorExpConfig(false, false, false, 0, 0);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(197));

    public static int LIZ() {
        return ((MiniGameFeedsAnchorExpConfig) LIZIZ.getValue()).getAnimeTime();
    }

    public static boolean LIZIZ() {
        return ((MiniGameFeedsAnchorExpConfig) LIZIZ.getValue()).getBtnEnable();
    }

    public static boolean LIZJ() {
        return ((MiniGameFeedsAnchorExpConfig) LIZIZ.getValue()).getIconChange();
    }

    public static int LIZLLL() {
        return ((MiniGameFeedsAnchorExpConfig) LIZIZ.getValue()).getStyle();
    }
}
