package com.ss.android.ugc.aweme.ml.video.ab;

import X.C1697760uAl;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;

@ABKey("related_payment_ui_exp")
/* loaded from: classes45.dex */
public final class RelatedPaymentNewUIExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(760));

    public static boolean LIZ(Aweme aweme) {
        if (C1697760uAl.LIZIZ.LJIIJ(aweme) && !((Boolean) LIZ.getValue()).booleanValue()) {
            return true;
        }
        return false;
    }
}
