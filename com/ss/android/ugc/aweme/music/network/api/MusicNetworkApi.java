package com.ss.android.ugc.aweme.music.network.api;

import com.bytedance.retrofit2.http.Field;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.music.model.CollectedMusicList;
import com.ss.android.ugc.aweme.music.model.MusicChartListResponse;
import com.ss.android.ugc.aweme.music.model.MusicDetailList;
import com.ss.android.ugc.aweme.music.model.SimpleMusicDetail;
import com.ss.android.ugc.aweme.music.network.bean.MusicCollection;
import com.ss.android.ugc.aweme.music.network.bean.MusicCollectionFeedResponse;
import com.ss.android.ugc.aweme.music.network.bean.MusicList;
import com.ss.android.ugc.aweme.music.network.bean.MusicListRequestParams;
import com.ss.android.ugc.aweme.music.network.bean.MusicPickResponse;
import io.reactivex.Observable;
import java.util.Map;
import retrofit2.http.FieldMap;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;
import retrofit2.http.QueryMap;

/* loaded from: classes44.dex */
public interface MusicNetworkApi {
    @GET("/aweme/v1/music/collect/")
    Observable<BaseResponse> collectMusic(@Query("music_id") String str, @Query("action") int i);

    @GET("/aweme/v1/commerce/music/collection/feed/")
    Observable<MusicCollectionFeedResponse> commerceMusicCollectionFeed(@Query("cursor") Integer num, @Query("count") Integer num2);

    @GET("/aweme/v1/commerce/music/choices/")
    Observable<MusicList> commerceMusicList();

    @GET("/aweme/v1/commerce/music/list/")
    Observable<MusicList> commerceMusicList(@Query("mc_id") String str, @Query("cursor") int i, @Query("count") int i2);

    @GET("/aweme/v1/commerce/music/pick/")
    Observable<MusicPickResponse> commerceMusicPick(@Query("radio_cursor") Integer num, @Query("extra_music_ids") String str, @Query("is_commerce_music") Boolean bool);

    @POST("/aweme/v1/commit/dislike/music/")
    Observable<BaseResponse> dislikeMusic(@Query("channel_id") Integer num, @Query("music_id") String str);

    @GET("/aweme/v1/music/recommend/by/video/")
    Observable<MusicList> getHotMusicList(@QueryMap MusicListRequestParams musicListRequestParams);

    @FormUrlEncoded
    @POST("/aweme/v1/chart/music/list/v3/")
    Observable<MusicChartListResponse> getMusicChartList(@Field("chart_id") String str, @Field("cursor") String str2, @Field("count") int i, @Field("item_count") Integer num, @Field("with_detail_url") Boolean bool, @Field("version") String str3, @Field("with_chart_meta") Boolean bool2);

    @GET("/aweme/v1/music/collection/")
    Observable<MusicCollection> getMusicSheet(@Query("cursor") int i, @Query("count") int i2, @Query("video_duration") Integer num, @Query("shoot_mode") Integer num2);

    @GET("/aweme/v1/music/recommend/by/video/")
    Observable<MusicList> getRecommendLyricMusicListFromAI(@Query("cursor") int i, @Query("count") int i2, @Query("from") String str, @Query("zip_uri") String str2, @Query("music_ailab_ab") String str3, @Query("creation_id") String str4, @Query(Scene.SCENE_SERVICE) String str5, @Query("video_duration") long j, @Query("lab_extra") String str6);

    @GET("/aweme/v1/music/recommend/by/video/")
    Observable<MusicList> getRecommendMusicListFromAI(@Query("cursor") int i, @Query("count") int i2, @Query("from") String str, @Query("zip_uri") String str2, @Query("music_ailab_ab") String str3, @Query("creation_id") String str4, @Query("micro_app_id") String str5, @Query("video_duration") long j, @Query("lab_extra") String str6, @Query("content_type") String str7, @Query("channel_id") int i3, @Query("panel_source") Integer num, @Query("recommend_extra") String str8);

    @GET("/aweme/v1/music/collection/feed/")
    Observable<MusicCollectionFeedResponse> musicCollectionFeed(@Query("cursor") Integer num, @Query("count") Integer num2, @Query("video_duration") Integer num3, @Query("shoot_mode") Integer num4);

    @GET("/aweme/v1/music/list/")
    Observable<MusicList> musicList(@Query("mc_id") String str, @Query("cursor") int i, @Query("count") int i2, @Query("video_duration") Integer num, @Query("shoot_mode") Integer num2);

    @GET("/aweme/v1/music/pick/")
    Observable<MusicPickResponse> musicPick(@Query("radio_cursor") Integer num, @Query("extra_music_ids") String str, @Query("is_commerce_music") boolean z, @Query("video_duration") Integer num2, @Query("shoot_mode") Integer num3, @Query("playlist_id") String str2, @Query("content_type") String str3, @Query("channel_id") Integer num4, @Query("creation_id") String str4);

    @FormUrlEncoded
    @POST("/aweme/v1/music/detail_list/")
    Observable<MusicDetailList> queryMusicList(@FieldMap Map<String, String> map);

    @GET("/aweme/v1/music/detail/")
    Observable<SimpleMusicDetail> queryMusicWithScene(@Query("music_id") String str, @Query(Scene.SCENE_SERVICE) int i);

    @GET("/aweme/v1/music/list/")
    Observable<MusicList> secondLevelMusicList(@Query("mc_id") String str, @Query("cursor") int i, @Query("count") int i2, @Query("level") int i3, @Query("video_duration") Integer num, @Query("shoot_mode") Integer num2);

    @GET("/aweme/v1/user/music/collect/")
    Observable<CollectedMusicList> userCollectedMusicList(@Query("cursor") int i, @Query("count") int i2, @Query(Scene.SCENE_SERVICE) String str, @Query("channel_id") int i3, @Query("cursor_new") String str2);
}
