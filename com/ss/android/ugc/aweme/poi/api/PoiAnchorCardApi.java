package com.ss.android.ugc.aweme.poi.api;

import X.C1293810jfE;
import io.reactivex.Single;
import java.util.Map;
import retrofit2.http.GET;
import retrofit2.http.QueryMap;

/* loaded from: classes21.dex */
public interface PoiAnchorCardApi {
    public static final C1293810jfE LIZ = C1293810jfE.LIZ;

    @GET("/aweme/v1/life/video_anchor_api/card/ack/")
    Single<Map<String, Object>> closePoiAnchorCard(@QueryMap Map<String, Object> map);

    @GET("/aweme/v1/life/video_anchor_api/card/")
    Single<Map<String, Object>> getPoiAnchorCard(@QueryMap Map<String, Object> map);
}
