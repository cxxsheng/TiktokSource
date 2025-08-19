package com.ss.android.ugc.aweme.discover.absettings;

import X.C885850YiK;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;

@ABKey("single_recom_wind_vane_config")
/* loaded from: classes15.dex */
public final class PopularRecommendImageExp {

    @Group(isDefault = true, value = "线上")
    public static final C885850YiK LIZ = new C885850YiK();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(91));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(90));

    public static C885850YiK LIZ() {
        return (C885850YiK) LIZIZ.getValue();
    }
}
