package com.ss.android.ugc.aweme.payment.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonService;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;

@ABKey("is_use_popup_inject")
/* loaded from: classes26.dex */
public final class PlayletInnerEntBillUsePopupInject {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(346));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(347));

    public static boolean LIZIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }

    public static boolean LIZ(String eventType) {
        IPadCommonService iPadCommonServiceLIZJ;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (!LIZIZ() || ((iPadCommonServiceLIZJ = PadCommonServiceImpl.LIZJ()) != null && iPadCommonServiceLIZJ.isPad())) {
            return false;
        }
        return true;
    }
}
