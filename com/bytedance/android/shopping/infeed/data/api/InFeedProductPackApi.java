package com.bytedance.android.shopping.infeed.data.api;

import X.C20619315fY;
import X.C20623015g9;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.QueryMap;
import io.reactivex.Single;
import java.util.Map;

/* loaded from: classes38.dex */
public interface InFeedProductPackApi {
    public static final C20623015g9 LIZ = C20623015g9.LIZ;

    @GET("/aweme/v2/commerce/inner/product/pack")
    Single<C20619315fY> loadAnchorPack(@QueryMap Map<String, String> map);
}
