package com.ss.android.ugc.aweme.ad.search.experiment;

import X.C1186210grg;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

@ABKey("search_ad_har_service_control")
/* loaded from: classes20.dex */
public final class SearchAdHAREnableExperiment {

    @Group(isDefault = true, value = "对照组")
    public static final C1186210grg LIZ = new C1186210grg(true, true, true);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(21));

    @JvmStatic
    public static final C1186210grg LIZ() {
        return (C1186210grg) LIZIZ.getValue();
    }
}
