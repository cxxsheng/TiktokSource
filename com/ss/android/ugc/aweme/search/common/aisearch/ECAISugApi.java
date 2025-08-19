package com.ss.android.ugc.aweme.search.common.aisearch;

import X.C1189360gwl;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchAISugResponse;

/* loaded from: classes20.dex */
public interface ECAISugApi {
    public static final C1189360gwl LIZ = C1189360gwl.LIZ;

    @POST("/ecom/search/ai/sug")
    ListenableFuture<ECSearchAISugResponse> getAISugs(@Query("query") String str);
}
