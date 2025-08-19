package com.ss.android.ugc.aweme.feed.api;

import X.C21400218iD;
import X.C788050Uoy;
import androidx.core.util.Pair;
import com.bytedance.scene.Scene;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.DeleteItemResp;
import com.ss.android.ugc.aweme.feed.model.DiggItemResponse;
import com.ss.android.ugc.aweme.feed.model.longvideo.VideoHighLightIds;
import com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider;
import com.ss.android.ugc.aweme.national_task_impl.NationalTaskServiceImpl;
import com.ss.android.ugc.aweme.services.RetrofitService;
import java.util.concurrent.ExecutionException;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes18.dex */
public final class FeedActionApi {
    public static final RetrofitApi LIZ = (RetrofitApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(CommonConstants.LIZIZ).create(RetrofitApi.class);

    public interface RetrofitApi {
        @GET("/aweme/v1/aweme/delete/")
        ListenableFuture<DeleteItemResp> deleteItem(@Query("aweme_id") String str, @Query("is_soft_delete") Integer num);

        @GET("/aweme/v1/aweme/delete/")
        ListenableFuture<DeleteItemResp> deleteItem(@Query("aweme_id") String str, @Query(Scene.SCENE_SERVICE) String str2, @Query("is_soft_delete") Integer num);

        @GET("/aweme/v1/commit/item/digg/")
        ListenableFuture<DiggItemResponse> diggItem(@Query("aweme_id") String str, @Query("type") int i, @Query("channel_id") int i2, @Query("filter_warn") int i3, @Query("is_commerce") String str2);

        @GET("/aweme/v1/commit/item/digg/")
        ListenableFuture<DiggItemResponse> diggItem(@Query("aweme_id") String str, @Query("type") int i, @Query("channel_id") int i2, @Query("city") String str2, @Query("activity") int i3, @Query("item_type") int i4, @Query("is_commerce") String str3, @Query("channel_obj_id") String str4, @Query("friend_recommend") int i5, @Query("recommend_uids") String str5, @Query("channel_ext") String str6, @Query("super_like_action_type") int i6, @Query("highlight_item_id") String str7, @Query("highlight_auth_token") String str8, @Query("highlight_type") int i7, @Query("enter_from") String str9, @Query("previous_page") String str10, @Query("homepage_user_id") String str11, @Query("tab_name") String str12, @Query("biz_scene") String str13, @Query("nearby_life_video_like_info") String str14, @Query("launch_url") String str15);

        @GET("/aweme/v1/commit/item/digg/")
        ListenableFuture<DiggItemResponse> diggItem(@Query("aweme_id") String str, @Query("type") int i, @Query("channel_id") int i2, @Query("city") String str2, @Query("activity") int i3, @Query("is_commerce") String str3, @Query("channel_ext") String str4, @Query("nearby_life_video_like_info") String str5);

        @GET("/aweme/v1/commit/item/digg/")
        ListenableFuture<DiggItemResponse> diggItem(@Query("aweme_id") String str, @Query("type") Integer num, @Query("channel_id") Integer num2, @Query("city") String str2, @Query("origin_aweme_id") String str3, @Query("activity") Integer num3, @Query("emoji") Integer num4, @Query("is_commerce") String str4);

        @GET("/aweme/v1/commit/item/digg/")
        ListenableFuture<DiggItemResponse> diggItem(@Query("aweme_id") String str, @Query("origin_aweme_id") String str2, @Query("type") int i, @Query("channel_id") int i2, @Query("city") String str3, @Query("activity") int i3, @Query("item_type") int i4, @Query("is_commerce") String str4, @Query("channel_obj_id") String str5, @Query("friend_recommend") int i5, @Query("recommend_uids") String str6, @Query("channel_ext") String str7, @Query("super_like_action_type") int i6, @Query("highlight_item_id") String str8, @Query("highlight_auth_token") String str9, @Query("highlight_type") int i7, @Query("enter_from") String str10, @Query("previous_page") String str11, @Query("homepage_user_id") String str12, @Query("tab_name") String str13, @Query("nearby_life_video_like_info") String str14, @Query("launch_url") String str15);

        @GET("/aweme/v1/commit/item/digg/")
        ListenableFuture<DiggItemResponse> diggItem(@Query("aweme_id") String str, @Query("origin_aweme_id") String str2, @Query("type") int i, @Query("channel_id") int i2, @Query("city") String str3, @Query("activity") int i3, @Query("is_commerce") String str4);
    }

    public static void LIZ(String str) {
        LIZ.deleteItem(str, LJIIIIZZ(str)).get();
    }

    public static void LIZIZ(String str) throws ExecutionException, InterruptedException {
        LIZ.deleteItem(str, "fast_forward", LJIIIIZZ(str)).get();
    }

    public static Integer LJIIIIZZ(String str) {
        Aweme awemeById;
        IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
        if (iAwemeServiceLJIJI != null && (awemeById = iAwemeServiceLJIJI.getAwemeById(str)) != null) {
            return Integer.valueOf(awemeById.getStatus().getEnableSoftDelete());
        }
        return 0;
    }

    public static Pair LIZJ(int i, int i2, String str, String str2) {
        LIZ.diggItem(str, i, i2, str2, 0, C21400218iD.LJ().LIZ(str), (String) null, (String) null).get();
        return Pair.create(str, Integer.valueOf(i));
    }

    public static void LJII(int i, int i2, String str, String str2) {
        LIZ.diggItem(str, i, -1, str2, 0, i2, ((C788050Uoy) C21400218iD.LJ()).LIZ(str), NationalTaskServiceImpl.LJJIIJZLJL().LJIJ(-1), 0, "", (String) null, 0, (String) null, (String) null, 0, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null).get();
        Pair.create(str, Integer.valueOf(i));
    }

    public static Pair LIZLLL(int i, int i2, String str, String str2, String str3) throws ExecutionException, InterruptedException {
        LIZ.diggItem(str, i, i2, str2, 0, ((C788050Uoy) C21400218iD.LJ()).LIZ(str), (String) null, str3).get();
        return Pair.create(str, Integer.valueOf(i));
    }

    public static Pair LJFF(String str, int i, int i2, String str2, int i3, int i4, String str3, String str4, VideoHighLightIds videoHighLightIds, String str5) {
        return LJ(str, i, i2, str2, 0, i3, i4, str3, str4, 0, videoHighLightIds, str5, null, null, null, null, null, null);
    }

    public static Pair<String, Integer> LJI(String str, String str2, int i, int i2, String str3, int i3, int i4, int i5, String str4, int i6, VideoHighLightIds videoHighLightIds, String str5, String str6, String str7, String str8, IIMAwemeIdProvider.ImDiggInfo imDiggInfo, String str9, String str10) {
        String str11;
        int highlightType;
        String highlightAuthToken;
        String parentAid;
        int i7 = i2;
        String str12 = str;
        String highlightItemId = null;
        if (imDiggInfo != null) {
            i7 = Integer.parseInt(imDiggInfo.LIZIZ);
            str12 = imDiggInfo.LIZ;
            str11 = imDiggInfo.LIZJ;
        } else {
            str11 = null;
        }
        if (videoHighLightIds != null) {
            parentAid = videoHighLightIds.getParentAid();
            highlightItemId = videoHighLightIds.getHighlightItemId();
            highlightAuthToken = videoHighLightIds.getHighlightAuthToken();
            highlightType = videoHighLightIds.getHighlightType();
        } else {
            highlightType = 0;
            highlightAuthToken = null;
            parentAid = str12;
        }
        LIZ.diggItem(parentAid, str2, i, i7, str3, i3, i4, ((C788050Uoy) C21400218iD.LJ()).LIZ(str12), NationalTaskServiceImpl.LJJIIJZLJL().LJIJ(i7), i5, str4, str11, i6, highlightItemId, highlightAuthToken, highlightType, str5, str6, str7, str8, str9, str10).get();
        return Pair.create(str12, Integer.valueOf(i));
    }

    public static Pair<String, Integer> LJ(String str, int i, int i2, String str2, int i3, int i4, int i5, String str3, String str4, int i6, VideoHighLightIds videoHighLightIds, String str5, String str6, String str7, String str8, IIMAwemeIdProvider.ImDiggInfo imDiggInfo, String str9, String str10) {
        String highlightItemId;
        String highlightAuthToken;
        int highlightType;
        String parentAid;
        String str11 = str4;
        String str12 = str;
        int i7 = i2;
        if (imDiggInfo != null) {
            i7 = Integer.parseInt(imDiggInfo.LIZIZ);
            str12 = imDiggInfo.LIZ;
            str11 = imDiggInfo.LIZJ;
        }
        String str13 = null;
        if (videoHighLightIds != null) {
            parentAid = videoHighLightIds.getParentAid();
            highlightItemId = videoHighLightIds.getHighlightItemId();
            highlightAuthToken = videoHighLightIds.getHighlightAuthToken();
            highlightType = videoHighLightIds.getHighlightType();
        } else {
            highlightItemId = null;
            highlightAuthToken = null;
            highlightType = 0;
            parentAid = str12;
        }
        if ("homepage_mediumvideo".equals(str5) || "homepage_mediumvideo_landscape_mode".equals(str5)) {
            str13 = "mid_chan";
        }
        LIZ.diggItem(parentAid, i, i7, str2, i3, i4, ((C788050Uoy) C21400218iD.LJ()).LIZ(str12), NationalTaskServiceImpl.LJJIIJZLJL().LJIJ(i7), i5, str3, str11, i6, highlightItemId, highlightAuthToken, highlightType, str5, str6, str7, str8, str13, str9, str10).get();
        return Pair.create(str12, Integer.valueOf(i));
    }
}
