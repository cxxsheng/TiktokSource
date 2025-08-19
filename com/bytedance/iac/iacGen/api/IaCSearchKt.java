package com.bytedance.iac.iacGen.api;

import com.bytedance.iac.iacGen.impl.SearchImpl;
import com.ss.android.ugc.MonsterSingleTon;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class IaCSearchKt {
    public static final SearchApi getSearch(IaC iaC) {
        SearchApi searchApiLIZIZ;
        Intrinsics.checkNotNullParameter(iaC, "<this>");
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(SearchApi.class, false);
        if (serviceFromMap != null) {
            searchApiLIZIZ = (SearchApi) serviceFromMap;
        } else {
            searchApiLIZIZ = SearchImpl.LIZIZ();
        }
        Intrinsics.checkNotNullExpressionValue(searchApiLIZIZ, "getService(...)");
        return searchApiLIZIZ;
    }
}
