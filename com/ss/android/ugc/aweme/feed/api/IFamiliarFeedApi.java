package com.ss.android.ugc.aweme.feed.api;

import com.bytedance.scene.Scene;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList;
import java.util.Map;
import retrofit2.http.Field;
import retrofit2.http.FieldMap;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

/* loaded from: classes17.dex */
public interface IFamiliarFeedApi {
    @FormUrlEncoded
    @POST("/aweme/v1/familiar/feed/")
    ListenableFuture<FamiliarFeedList> getFamiliarFeedList(@Field("cursor") long j, @Field("level") int i, @Field("pull_type") int i2, @Field("address_book_access") int i3, @Field("gps_access") int i4, @Field("aweme_ids") String str, @Field("push_params") String str2, @Field("recent_gids") String str3, @Field("recent_stories") String str4, @Field("recent_cfs") String str5, @Field("recent_impr_mask_gids") String str6, @Field("client_unread_gids") String str7, @Field("enter_time") long j2, @Field("rec_impr_users") String str8, @Field("recommend_user_cursor") int i5, @Field("auto_pull_count") int i6, @Field("location_permission") Boolean bool, @Field("create_aweme_id") Long l, @Field("yellow_point_gids") String str9, @Field("yellow_point_count") int i7, @Field("enter_from") String str10, @Field("cached_ids") String str11, @Field("preload_ids") String str12, @Field("from_push") int i8, @Field(Scene.SCENE_SERVICE) String str13, @Field("familiar_count_context") String str14, @Field("client_filtered_gids") String str15, @Field("refresh_id") String str16, @Field("effect_icon_type") Integer num, @Field("story2_style") Integer num2, @Field("familiar_tab_position") Integer num3, @Field("is_preload") Integer num4, @Field("preload_count") Integer num5, @Field("feed_card_enable") Boolean bool2, @Field("previous_aweme_count") Integer num6, @Field("card_biz_location") String str17);

    @FormUrlEncoded
    @POST("/aweme/v1/familiar/feed/")
    ListenableFuture<FamiliarFeedList> getFamiliarFeedList(@FieldMap Map<String, String> map);
}
