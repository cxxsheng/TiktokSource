package com.bytedance.locallife.aweme.groupon.container.impl.preload.activity_resource;

import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.POST;
import java.util.Map;
import retrofit2.http.FieldMap;
import retrofit2.http.FormUrlEncoded;

/* loaded from: classes17.dex */
public final class NearbyResourcePreloadApi {
    public static final /* synthetic */ int LIZ = 0;

    public interface IResourcePreloadApi {
        @FormUrlEncoded
        @POST("/aweme/v2/life/mall/preload/")
        Call<PreloadDataResponse> request(@FieldMap Map<String, Object> map);
    }
}
