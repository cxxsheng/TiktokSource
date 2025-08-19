package com.ss.android.ugc.aweme.poi.api;

import X.C16XG;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.scene.Scene;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.monitor.network.PoiConnectMonitorInterceptor;
import com.ss.android.ugc.aweme.poi.model.SearchPOI;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Map;

/* loaded from: classes32.dex */
public final class PoiSearchApiManager {
    public static final PoiSearchApi LIZ = (PoiSearchApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).addInterceptor(new PoiConnectMonitorInterceptor()).build().create(PoiSearchApi.class);

    /* loaded from: classes38.dex */
    public interface PoiSearchApi {
        @GET("/aweme/v1/poi/search/")
        ListenableFuture<SearchPOI> searchPoi(@Query("keywords") String str, @Query("lode") String str2, @Query("lade") String str3, @Query("search_type") int i, @Query("page") int i2, @Query("count") int i3, @Query("get_current_loc") int i4, @Query("candidate_loc_base") String str4, @Query("aweme_id") String str5, @Query("is_inputtips") boolean z, @Query("top_ids_by_video") String str6, @Query(Constants.EXTRA_KEY_TOPICS) String str7, @Query("creation_id") String str8, @Query("last_need_guide") boolean z2, @Query("shoot_way") String str9, @Query("poi_anchor_tab") int i5, @Query("creation_mark") boolean z3, @Query("last_select_poi_id") String str10);

        @GET("/aweme/v1/poi/search/")
        Call<String> searchPoiForPrefetch(@QueryMap Map<String, Object> map);

        @GET("/aweme/v1/life/video_api/post/permission/")
        Call<C16XG> speedPoiPostPermission(@Query("shoot_way") String str, @Query("is_image_album_style") int i);

        @GET("/aweme/v1/poi/recommend/")
        Call<SearchPOI> speedRecommendPoi(@Query("lode") String str, @Query("lade") String str2, @Query("city_code") int i, @Query("top_ids") String str3, @Query("candidate_loc_base") String str4, @Query("top_ids_by_video") String str5, @Query(Constants.EXTRA_KEY_TOPICS) String str6, @Query("challenge_ids") String str7, @Query("micro_app_id") String str8, @Query("activity_type") int i2, @Query("creation_id") String str9, @Query("shoot_way") String str10, @Query("is_image_album_style") int i3, @Query("life_scene_type") String str11, @Query("life_add_method") String str12, @Query("life_enter_method") String str13, @Query("poi_auto_open_spu") String str14, @Query(Scene.SCENE_SERVICE) String str15, @Query("life_anchor_params") String str16);
    }
}
