package com.ss.android.ugc.aweme.favorites.api;

import X.C1341780kub;
import X.C410140Fvt;
import bolts.Task;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.favorites.model.CollectsResponse;
import com.ss.android.ugc.aweme.services.RetrofitService;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes22.dex */
public final class UserFavoritesApi {
    public static final RetrofitApi LIZ = (RetrofitApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(CommonConstants.LIZIZ).create(RetrofitApi.class);

    public interface RetrofitApi {
        @GET("/aweme/v1/aweme/collect/")
        Task<BaseResponse> collectAweme(@Query("aweme_id") String str, @Query("action") int i, @Query("channel_id") int i2, @Query("channel_obj_id") String str2, @Query("enter_from") String str3);

        @GET("/aweme/v1/aweme/collect/")
        Task<BaseResponse> collectAwemeByAwemeType(@Query("aweme_id") String str, @Query("aweme_type") int i, @Query("action") int i2, @Query("channel_id") int i3, @Query("channel_obj_id") String str2, @Query("enter_from") String str3, @Query("author_id") String str4, @Query("item_duration") int i4, @Query("item_digg_count") long j, @Query("item_collect_count") long j2, @Query("item_share_count") long j3, @Query("nearby_life_video_collect_info") String str5);

        @GET("/aweme/v1/aweme/collect/")
        Task<CollectsResponse> collectAwemeByAwemeType(@Query("aweme_id") String str, @Query("aweme_type") int i, @Query("action") int i2, @Query("check_collects") Boolean bool, @Query("need_advice_tag") Boolean bool2, @Query("channel_id") int i3, @Query("channel_obj_id") String str2, @Query("enter_from") String str3, @Query("author_id") String str4, @Query("item_duration") int i4, @Query("item_digg_count") long j, @Query("item_collect_count") long j2, @Query("item_share_count") long j3, @Query("nearby_life_video_collect_info") String str5);

        @GET("/aweme/v1/challenge/collect/")
        Task<BaseResponse> collectChallenge(@Query("ch_id") String str, @Query("action") int i);

        @GET("/web/api/creator/school/collect/")
        Task<BaseResponse> collectCreatorAcademyAweme(@Query("collect_item_id") String str, @Query("action") int i);

        @POST("/aweme/v1/lvideo/collect/")
        Task<BaseResponse> collectLongVideo(@Query("album_id") String str, @Query("action") int i);

        @GET("/aweme/v1/mix/collect/")
        Task<BaseResponse> collectMix(@Query("mix_id") String str, @Query("action") int i, @Query("mix_ids") String str2);

        @GET("/aweme/v1/music/collect/")
        Task<BaseResponse> collectMusic(@Query("music_id") String str, @Query("action") int i, @Query("aweme_id") String str2);

        @POST("/aweme/v1/series/collect/")
        Task<BaseResponse> collectPlaylet(@Query("series_id") String str, @Query("action") int i);

        @GET("/aweme/v1/poi/collect/")
        Task<BaseResponse> collectPoi(@Query("poi_id") String str, @Query("action") int i, @Query("aweme_id") String str2);

        @GET("/aweme/v2/shop/seeding/collect/")
        Task<BaseResponse> collectSeeding(@Query("seed_id") String str, @Query("operate_type") int i);

        @GET("/aweme/v1/aweme/listcollection/")
        Task<BaseResponse> fetchCollectAwemeList(@Query("cursor") int i, @Query("count") int i2);

        @GET("/aweme/v1/challenge/listcollection/")
        Task<C410140Fvt> fetchCollectChallengeList(@Query("user_id") String str, @Query("sec_user_id") String str2, @Query("cursor") int i, @Query("count") int i2);

        @GET("/aweme/v1/music/listcollection/")
        Task<BaseResponse> fetchCollectMusicList(@Query("cursor") int i, @Query("count") int i2);

        @GET("/aweme/v1/poi/listcollection/")
        Task<Object> fetchCollectPoiList(@Query("location_permission") int i, @Query("cursor") int i2, @Query("count") int i3);

        @GET("/aweme/v1/sticker/listcollection/")
        Task<C1341780kub> fetchStickerList(@Query("user_id") String str, @Query("sec_user_id") String str2, @Query("cursor") int i, @Query("count") int i2);
    }
}
