package com.huawei.searchabilitymanager.client;

import X.C463080Hz5;
import X.C463110Hz8;
import com.huawei.nb.searchmanager.client.model.IndexData;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class BDSearchServiceAbilityKt {
    public static final List<IndexData> deleteById(SearchServiceAbility searchServiceAbility, List<? extends IndexData> indexDataList) throws Throwable {
        Intrinsics.checkNotNullParameter(searchServiceAbility, "<this>");
        Intrinsics.checkNotNullParameter(indexDataList, "indexDataList");
        long jCurrentTimeMillis = System.currentTimeMillis();
        List<IndexData> deleteResult = searchServiceAbility.delete("defaultGroup", C463110Hz8.LIZIZ().getPackageName(), indexDataList);
        C463080Hz5.LIZ("SearchServiceAbility", Intrinsics.stringPlus("deleteById time cost:", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis)));
        Intrinsics.checkNotNullExpressionValue(deleteResult, "deleteResult");
        return deleteResult;
    }
}
