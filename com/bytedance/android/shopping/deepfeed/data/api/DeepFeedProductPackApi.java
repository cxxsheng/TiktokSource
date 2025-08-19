package com.bytedance.android.shopping.deepfeed.data.api;

import X.C20619315fY;
import X.C20622815g7;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.QueryMap;
import io.reactivex.Single;
import java.util.Map;

/* loaded from: classes38.dex */
public interface DeepFeedProductPackApi {
    public static final C20622815g7 LIZ = C20622815g7.LIZ;

    @GET("/aweme/v2/commerce/deep/feed/pack")
    Single<C20619315fY> loadProductPack(@QueryMap Map<String, String> map);
}
