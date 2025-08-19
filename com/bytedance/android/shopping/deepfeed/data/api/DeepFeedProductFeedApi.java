package com.bytedance.android.shopping.deepfeed.data.api;

import X.C20622715g6;
import com.bytedance.android.shopping.infeed.data.idl.InFeedProductResponse;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.QueryMap;
import io.reactivex.Single;
import java.util.Map;

/* loaded from: classes38.dex */
public interface DeepFeedProductFeedApi {
    public static final C20622715g6 LIZ = C20622715g6.LIZ;

    @GET("/aweme/v2/commerce/deep/feed")
    Single<InFeedProductResponse> loadInflowFeed(@QueryMap Map<String, String> map);
}
