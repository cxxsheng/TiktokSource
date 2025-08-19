package com.ss.android.ugc.aweme.payment.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonService;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.Intrinsics;

@ABKey("playlet_inner_use_anniex_card")
/* loaded from: classes28.dex */
public final class PlayletInnerUseAnniexCardExperment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(647));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(648));

    public static boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }

    public static boolean LIZIZ(String eventType) {
        IPadCommonService iPadCommonServiceLIZJ;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (!LIZ() || !Intrinsics.areEqual(eventType, "playlet") || ((iPadCommonServiceLIZJ = PadCommonServiceImpl.LIZJ()) != null && iPadCommonServiceLIZJ.isPad())) {
            return false;
        }
        return true;
    }
}
