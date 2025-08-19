package com.ss.android.ugc.aweme.exp;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;

@ABKey("search_long_video_container_style")
/* loaded from: classes18.dex */
public final class SearchLVContainerExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(299));

    public static boolean LIZ() {
        if (((Number) LIZ.getValue()).intValue() == 2 && ComplianceBusinessServiceImpl.LIZ().isPersonalRecommendOn()) {
            return true;
        }
        return false;
    }
}
