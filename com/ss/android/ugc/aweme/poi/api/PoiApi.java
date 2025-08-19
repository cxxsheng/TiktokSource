package com.ss.android.ugc.aweme.poi.api;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.poi.model.PoiAwemeList;
import com.ss.android.ugc.aweme.poi.model.PoiDetail;
import com.ss.android.ugc.aweme.poi.model.PoiSimpleInfo;
import io.reactivex.Observable;

/* loaded from: classes2.dex */
public final class PoiApi {
    public static final PoiService LIZ = (PoiService) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(CommonConstants.LIZIZ).create(PoiService.class);

    public interface PoiService {
        @GET("/aweme/v1/poi/aweme/")
        ListenableFuture<PoiAwemeList> queryPoiAwemeList(@Query("poiId") String str, @Query("count") int i, @Query("cursor") int i2, @Query("aweme_type") int i3);

        @GET("/aweme/v1/poi/detail/")
        Observable<PoiDetail> queryPoiDetailForLive(@Query("poi_id") String str, @Query("extensions") String str2, @Query("scene_type") int i, @Query("city_code") String str3, @Query("location_permission") int i2);

        @GET("/aweme/v1/bizcode/poi")
        Observable<PoiSimpleInfo> queryPoiSimpleInfo(@Query("poi_id") String str);
    }
}
