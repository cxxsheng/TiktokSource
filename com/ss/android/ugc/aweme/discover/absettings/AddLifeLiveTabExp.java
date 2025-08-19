package com.ss.android.ugc.aweme.discover.absettings;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.Intrinsics;

@ABKey("life_service_search_live_tab_strategy")
/* loaded from: classes4.dex */
public final class AddLifeLiveTabExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(396));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(395));

    public static boolean LIZ(SearchEnterParam searchEnterParam) {
        if (!((Boolean) LIZIZ.getValue()).booleanValue()) {
            return false;
        }
        if (searchEnterParam != null && Intrinsics.areEqual(searchEnterParam.getDefaultLifeTab(), Boolean.TRUE)) {
            return false;
        }
        return true;
    }
}
