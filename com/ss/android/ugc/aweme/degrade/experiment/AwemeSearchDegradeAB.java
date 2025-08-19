package com.ss.android.ugc.aweme.degrade.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

@ABKey("aweme_search_degrade")
/* loaded from: classes21.dex */
public final class AwemeSearchDegradeAB {

    @Group(isDefault = true)
    public static final SearchDegradeConfig LIZ = new SearchDegradeConfig();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(535));

    @JvmStatic
    public static final boolean LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return ((Set) LIZIZ.getValue()).contains(key);
    }
}
