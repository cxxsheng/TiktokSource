package com.ss.android.ugc.aweme.pad;

import com.ss.android.ugc.aweme.decoupling.service.PadBaseAbilityServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class PadBaseAbilityServiceKt {
    public static final PadBaseAbilityService getPadBaseAbilityService() {
        PadBaseAbilityService padBaseAbilityServiceLIZJ = PadBaseAbilityServiceImpl.LIZJ();
        Intrinsics.checkNotNullExpressionValue(padBaseAbilityServiceLIZJ, "getService(...)");
        return padBaseAbilityServiceLIZJ;
    }
}
