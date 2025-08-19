package com.ss.android.ugc.aweme.discover.absettings;

import X.C886670Yje;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;

@ABKey("search_dul_recom_card_config")
/* loaded from: classes15.dex */
public final class SearchDulRecommendCardConfigExp {

    @Group(isDefault = true, value = "线上")
    public static final C886670Yje LIZ = new C886670Yje();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(117));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(116));

    public static boolean LIZ() {
        return ((Boolean) LIZJ.getValue()).booleanValue();
    }

    public static C886670Yje LIZIZ() {
        return (C886670Yje) LIZIZ.getValue();
    }
}
