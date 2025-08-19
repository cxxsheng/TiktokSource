package com.bytedance.android.shopping.infeed.data.api;

import X.C20622915g8;
import com.bytedance.android.shopping.infeed.data.idl.InFeedProductResponse;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.QueryMap;
import io.reactivex.Single;
import java.util.Map;

/* loaded from: classes38.dex */
public interface InFeedProductFeedApi {
    public static final C20622915g8 LIZ = C20622915g8.LIZ;

    @GET("/aweme/v2/commerce/inner/product/feed")
    Single<InFeedProductResponse> loadInflowFeed(@QueryMap Map<String, String> map);
}
