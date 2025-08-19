package com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.sticker;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance_protection_business.teen_mode.service.TeenModeBusinessServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;

@ABKey("feed_sticker_reverse_type")
/* loaded from: classes17.dex */
public final class FeedStickerReverseExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(539));

    public static int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }

    public static boolean LIZIZ(Aweme aweme) {
        List<InteractStickerStruct> interactStickerStructs;
        if (LIZ() != 2 || !Intrinsics.areEqual("homepage_hot", "homepage_hot") || aweme == null || aweme.isAd() || (interactStickerStructs = aweme.getInteractStickerStructs()) == null || !(!interactStickerStructs.isEmpty())) {
            return false;
        }
        return true;
    }

    public static boolean LIZJ(Aweme aweme, String str, boolean z) {
        if (TeenModeBusinessServiceImpl.LIZLLL().isTeenModeOn() || ComplianceServiceProvider.businessService().isGuestMode() || LIZ() != 1 || !Intrinsics.areEqual(str, "homepage_hot") || (aweme != null && aweme.isAd())) {
            return false;
        }
        return z;
    }
}
