package com.ss.android.ugc.aweme.ad.lynx.card.api;

import X.AbstractC1573420qwD;
import X.C1566260qkf;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;

/* loaded from: classes26.dex */
public final class AdLynxCardServiceProvider {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(242));

    @JvmStatic
    public static final AbstractC1573420qwD<C1566260qkf> LIZ() {
        IAdLynxCardService iAdLynxCardService = (IAdLynxCardService) LIZ.getValue();
        if (iAdLynxCardService != null) {
            return iAdLynxCardService.LIZIZ();
        }
        return null;
    }
}
