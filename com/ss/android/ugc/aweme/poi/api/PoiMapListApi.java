package com.ss.android.ugc.aweme.poi.api;

import bolts.Task;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.poi.nearby.bean.PoiAroundHotAwemeResponse;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes2.dex */
public final class PoiMapListApi {
    public static final PoiNewsRetrofitApi LIZ = (PoiNewsRetrofitApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(CommonConstants.LIZIZ).create(PoiNewsRetrofitApi.class);

    public interface PoiNewsRetrofitApi {
        @GET("/aweme/v1/poi/around/hot_aweme/")
        Task<PoiAroundHotAwemeResponse> getPoiAroundHotAwemeList(@Query("location_permission") int i, @Query("poi_id") String str, @Query("page") int i2, @Query("page_size") int i3, @Query("scene_type") int i4);
    }
}
