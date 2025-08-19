package com.ss.android.ugc.aweme.im.compatible;

import X.C407270FrG;
import com.bd.im.model.group.join.GetGroupNormalRecommendResponse;
import com.bd.im.model.group.join.NormalGroupRecommendUpdateResponse;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.im.sdk.model.BirthdayVerifyResponse;
import com.ss.android.ugc.aweme.im.sdk.model.StrangerMessageSettingResponse;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendUserResponse;
import com.ss.android.ugc.aweme.im.service.Cacheable;
import io.reactivex.Observable;
import retrofit2.http.Body;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes31.dex */
public interface MessageTabApi {
    @GET("/aweme/v1/im/group_v2/normal/recommend/")
    Observable<GetGroupNormalRecommendResponse> getGroupNormalRecommend(@Header("x-tt-request-tag") String str);

    @Cacheable(cacheTime = 3600, desc = "获取推荐朋友列表1")
    @GET("im/user/friend/recommend/")
    Observable<RecommendUserResponse> getRecommendUserFriend(@Header("x-tt-request-tag") String str, @Query("source") String str2, @Query("last_update_active_timestamp") Long l, @Query("location_permission") Boolean bool, @Query("need_recommend_info") Boolean bool2, @Query("is_fetch_school_info_only") Integer num, @Query("ignore_tasks") String str3, @Query("cf_uids") String str4, @Query("need_live_watch_together") Boolean bool3, @Query("need_birthday_show") Boolean bool4, @Query("need_reduce_recommend_list") Boolean bool5, @Query("recent_cfs") String str5, @Query("recent_gids") String str6, @Query("moment_version") Integer num2, @Query("boarding_timestamp") Long l2, @Query("optimize_color_ring") Long l3, @Query("uc_color_ring") String str7, @Query("friend_rebrand_enable") Boolean bool6, @Query("is_complete_cf_obd") Boolean bool7, @Query("wished_user_list") String str8);

    @GET("/aweme/v1/im/get/stranger_priv/")
    Observable<StrangerMessageSettingResponse> getStrangerMessageSetting();

    @GET("im/user/active/popups/")
    Observable<BaseResponse> reportUserActivePopups();

    @FormUrlEncoded
    @POST("/aweme/v1/im/set/stranger_priv/")
    Observable<StrangerMessageSettingResponse> setStrangerMessageSetting(@Field("open") int i, @Field("protect_days") int i2);

    @POST("/aweme/v1/im/group_v2/normal/recommend/update/")
    Observable<NormalGroupRecommendUpdateResponse> updateGroupNormalRecommend(@Body C407270FrG c407270FrG);

    @GET("/aweme/v1/im/user/birthday_verify/")
    Observable<BirthdayVerifyResponse> verifyBirthday(@Query("to_sec_uid") String str, @Query("birthday") String str2);
}
