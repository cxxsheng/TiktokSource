package com.ss.android.ugc.aweme.c2recommend.experiment;

import X.C14HV;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.setting.services.C2PreviewSettingImpl;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;

@ABKey("c2_feed_bottom_move_guide_config")
/* loaded from: classes36.dex */
public final class C2PreviewEntryMoveGuideExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(171));

    public static C14HV LIZ() {
        Lazy lazy = LIZ;
        if (lazy.getValue() != null) {
            C2RecommendPreRenderAb.LIZ.getClass();
            if (C2RecommendPreRenderAb.LJI() && C2FeedSwitchPreviewEntry.LIZIZ()) {
                if (C2PreviewSettingImpl.LJ().isOpen() || C2PreviewSettingImpl.LJ().LIZ()) {
                    return (C14HV) lazy.getValue();
                }
                return null;
            }
            return null;
        }
        return null;
    }
}
