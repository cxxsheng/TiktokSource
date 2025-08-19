package com.ss.android.ugc.aweme.teen.api;

import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchServiceEmptyImpl implements ICommonSearchService {
    @Override // com.ss.android.ugc.aweme.teen.api.ICommonSearchService
    public Map<String, String> getSearchNetQualityParams(Request request, SsResponse<?> response) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(response, "response");
        return MapsKt__MapsKt.emptyMap();
    }
}
