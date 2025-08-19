package com.ss.android.ugc.aweme.c2recommend.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.ugc.aweme.large_font_mode_impl.service.ElderModeServiceImpl;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;

@ABKey("c2_feed_switch_preview_entry")
/* loaded from: classes42.dex */
public final class C2FeedSwitchPreviewEntry {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(157));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(158));

    public static boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }

    public static boolean LIZIZ() {
        if (LIZ() && ComplianceServiceProvider.businessService().isPersonalRecommendOn() && !ComplianceServiceProvider.teenModeService().isTeenModeON() && !ElderModeServiceImpl.LJFF().isElderModeEnable()) {
            C2RecommendPreRenderAb.LIZ.getClass();
            if (C2RecommendPreRenderAb.LIZ()) {
                return true;
            }
            return false;
        }
        return false;
    }
}
