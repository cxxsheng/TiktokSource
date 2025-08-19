package com.ss.android.ugc.aweme.dsp.common.api;

import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.Url;
import com.bytedance.retrofit2.mime.MultipartTypedOutput;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.apibean.AddToPlaylistResponse;
import com.ss.android.ugc.aweme.apibean.BannerListResponse;
import com.ss.android.ugc.aweme.apibean.DiversionMusicianDetailResponse;
import com.ss.android.ugc.aweme.apibean.EncryptedDidResponse;
import com.ss.android.ugc.aweme.apibean.GuideUseLunaDialogInfoResponse;
import com.ss.android.ugc.aweme.apibean.LunaDownloadInfoResponse;
import com.ss.android.ugc.aweme.apibean.MusicChartDetailResponse;
import com.ss.android.ugc.aweme.apibean.MusicChartListResponse;
import com.ss.android.ugc.aweme.apibean.MusicDiversionObjectCollectResponse;
import com.ss.android.ugc.aweme.apibean.PublishAnchorRecommandResponse;
import com.ss.android.ugc.aweme.apibean.PublishAnchorSearchResponse;
import com.ss.android.ugc.aweme.apibean.ShareIdResponse;
import com.ss.android.ugc.aweme.apibean.StarAnchorInfoResponse;
import com.ss.android.ugc.aweme.apibean.UploadImageResponse;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.dsp.common.api.bean.DspSearchMusicResponse;
import com.ss.android.ugc.aweme.dsp.common.api.bean.MDBaseResponse;
import com.ss.android.ugc.aweme.dsp.common.api.bean.MusicCollectListResponse;
import com.ss.android.ugc.aweme.dsp.common.api.bean.MusicDetailResponse;
import com.ss.android.ugc.aweme.dsp.common.api.bean.MusicMixedCollectionsResponse;
import com.ss.android.ugc.aweme.dsp.common.api.bean.MusicPlaylistSortResponse;
import com.ss.android.ugc.aweme.dsp.common.api.bean.MusicPlaylistVideoDownloadResponse;
import com.ss.android.ugc.aweme.dsp.common.api.bean.dataextra.FetchDataSourceExtraResponse;
import com.ss.android.ugc.aweme.dsp.common.api.bean.dsp.SimpleMusicBean;
import com.ss.android.ugc.aweme.dsp.playlist.addsong.DspMusicItemStruct;
import com.ss.android.ugc.aweme.dsp.playlist.create.MusicPlaylistCreateResponse;
import com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistDetailResponse;
import com.ss.android.ugc.aweme.dsp.playlist.edit.MusicCheckDirtyWordResponse;
import com.ss.android.ugc.aweme.dsp.playlist.edit.MusicPlaylistEditResponse;
import com.ss.android.ugc.aweme.miniluna.idl.base.LunaBaseResponse;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;

/* loaded from: classes42.dex */
public interface IMusicDspApi {
    @FormUrlEncoded
    @POST("aweme/v1/dsp/playlist/create/")
    Observable<MusicPlaylistCreateResponse> addPlaylist(@Field(MiPushMessage.KEY_TITLE) String str, @Field("privacy_status") int i, @Field("music_info") DspMusicItemStruct dspMusicItemStruct, @Field("music_infos") String str2, @Field("pic_url") String str3, @Field("desc") String str4);

    @FormUrlEncoded
    @POST("aweme/v1/dsp/playlist/aod_music/")
    Observable<AddToPlaylistResponse> aodMusic(@Field("playlist_id") String str, @Field("action") int i, @Field("music_info") String str2, @Field(Scene.SCENE_SERVICE) int i2);

    @POST("https://music.amemv.com/aweme/music/rn/artist/console/api/v1/batch_upload/cover")
    Observable<UploadImageResponse> batchUploadImage(@Body MultipartTypedOutput multipartTypedOutput);

    @GET("aweme/v1/dsp/playlist/video/cancel/")
    Observable<MusicPlaylistVideoDownloadResponse> cancelPlaylistVideo(@Query("task_id") String str);

    @GET("aweme/v1/dsp/playlist/dirtyword_check/ ")
    Observable<MusicCheckDirtyWordResponse> checkDirtyWord(@Query(MiPushMessage.KEY_CONTENT) String str);

    @FormUrlEncoded
    @POST("aweme/v1/dsp/playlist/collect/")
    Observable<BaseResponse> collectPlaylist(@Field("playlist_id") String str, @Field("action") int i);

    @GET("aweme/v1/dsp/music/collect_recommend/")
    Observable<MusicCollectListResponse> collectRecommend(@Query("cursor") int i, @Query("count") int i2, @Query("sec_user_id") String str, @Query("is_only_recommend") boolean z, @Query("recommend_count") int i3);

    @GET("/aweme/v1/music/diversion/object/collect/")
    Observable<MusicDiversionObjectCollectResponse> collectToLuna(@Query("object_id") String str, @Query("object_type") int i, @Query("action") int i2);

    @FormUrlEncoded
    @POST("aweme/v1/dsp/playlist/confirm/")
    Observable<BaseResponse> confirmPlaylistStatus(@Field("playlist_id") String str);

    @GET("aweme/v1/dsp/playlist/video/create/")
    Observable<MusicPlaylistVideoDownloadResponse> createPlaylistVideo(@Query("playlist_id") String str);

    @FormUrlEncoded
    @POST("aweme/v1/dsp/playlist/delete/")
    Observable<LunaBaseResponse> delPlaylist(@Field("playlist_ids") String str);

    @GET("/aweme/v1/music/extra/")
    Observable<FetchDataSourceExtraResponse> fetchMusicExtra(@Query("object_id") String str, @Query("object_type") int i, @Query("extra_types") String str2);

    @GET("/aweme/v1/diversion/musician/detail/")
    Observable<DiversionMusicianDetailResponse> getArtistInfo(@Query("user_id") String str);

    @GET("/aweme/v1/music/banner/list/")
    Observable<BannerListResponse> getBannerList(@Query("cursor") String str, @Query("count") Integer num, @Query(Scene.SCENE_SERVICE) Integer num2);

    @GET("/aweme/v1/music/diversion_user/")
    Observable<EncryptedDidResponse> getEncryptedDid();

    @GET("/aweme/v1/music/diversion/song/info/")
    Observable<GuideUseLunaDialogInfoResponse> getGuideUseDialogInfo(@Query("luna_song_id") String str, @Query("media_type") String str2, @Query(Scene.SCENE_SERVICE) String str3, @Query("includes") int i);

    @GET("/aweme/v1/music/get/download/info/by/zlink/")
    Observable<LunaDownloadInfoResponse> getLunaDownloadInfo(@Query("zlink") String str, @Query("channel_name") String str2, @Query("cdn_opt") String str3);

    @GET("/aweme/v1/dsp/playlist/mixed/")
    Observable<MusicMixedCollectionsResponse> getMixedSongList(@Query("to_sec_uid") String str, @Query("my_count") int i, @Query("my_cursor") Long l, @Query("count") int i2, @Query("cursor") Long l2, @Query(Scene.SCENE_SERVICE) int i3);

    @GET("/aweme/v1/chart/music/detail/")
    Observable<MusicChartDetailResponse> getMusicChartDetail(@Query("chart_id") String str, @Query("music_id") String str2, @Query("cursor") String str3, @Query("item_count") int i, @Query("with_music_rank") Boolean bool, @Query("need_music") Boolean bool2, @Query("version") String str4, @Query("with_chart_meta") Boolean bool3, @Query("item_id") Long l, @Query("load_type") Integer num);

    @FormUrlEncoded
    @POST("/aweme/v1/chart/music/list/v3/")
    Observable<MusicChartListResponse> getMusicChartList(@Field("chart_id") String str, @Field("cursor") String str2, @Field("count") int i, @Field("item_count") Integer num, @Field("with_detail_url") Boolean bool, @Field("version") String str3, @Field("with_chart_meta") Boolean bool2);

    @GET("/aweme/v1/dsp/user/music/collect/")
    Observable<MusicCollectListResponse> getMusicCollectList(@Query("cursor") int i, @Query("count") int i2, @Query(Scene.SCENE_SERVICE) int i3, @Query("sec_user_id") String str, @Query("playlist_id") String str2);

    @GET("/aweme/v1/dsp/music/detail/")
    Observable<MusicDetailResponse> getMusicDetail(@Query("music_id") String str, @Query(Scene.SCENE_SERVICE) int i);

    @GET("/aweme/v1/dsp/music/feed/")
    Observable<MDBaseResponse> getMusicFeedList(@Query("count") Integer num, @Query(Scene.SCENE_SERVICE) int i, @Query("front_ids") String str, @Query("music_id") String str2, @Query("playlist_id") String str3);

    @GET("aweme/v1/dsp/playlist/detail/")
    Observable<MusicPlaylistDetailResponse> getPlaylistDetail(@Query("playlist_id") String str, @Query("cursor") long j, @Query("count") int i, @Query("need_playlist_info") boolean z, @Query(Scene.SCENE_SERVICE) int i2);

    @GET("aweme/v1/dsp/playlist/video/status/")
    Observable<MusicPlaylistVideoDownloadResponse> getPlaylistVideoStatus(@Query("task_id") String str, @Query("playlist_id") String str2);

    @GET("/aweme/v1/music/star/anchor/mapping/")
    Observable<PublishAnchorRecommandResponse> getPublishAnchorRecommendTrack(@Query("music_id") String str);

    @GET("/aweme/v1/music/get/open_anchor/share_id/")
    Observable<ShareIdResponse> getShareId(@Query("source_style_id") String str, @Query("track_id") String str2);

    @GET("/aweme/v1/dsp/playlist/list/")
    Observable<MusicCollectListResponse> getSongList(@Query("to_sec_uid") String str, @Query("count") int i, @Query("cursor") String str2, @Query("playlist_type") int i2, @Query(Scene.SCENE_SERVICE) int i3);

    @GET("/aweme/v1/music/star/anchor/info/")
    Observable<StarAnchorInfoResponse> getStarAnchorInfo(@Query("music_id") String str);

    @FormUrlEncoded
    @POST("/aweme/v2/music/collect/")
    Observable<BaseResponse> musicCollect(@Field("music_id") String str, @Field("item_id") String str2, @Field("action") int i, @Field(Scene.SCENE_SERVICE) int i2);

    @GET("/aweme/v1/music/collect/")
    Observable<BaseResponse> musicCollectV1(@Query("music_id") String str, @Query("action") int i, @Query("aweme_id") String str2, @Query(Scene.SCENE_SERVICE) int i2);

    @GET("/aweme/v1/music/detail/")
    Observable<SimpleMusicBean> queryMusic(@Query("music_id") String str, @Query("lyric_type") int i, @Query(Scene.SCENE_SERVICE) Integer num);

    @GET
    Observable<BaseResponse> requestZlink(@Url String str);

    @GET("aweme/v1/dsp/search/music/")
    Observable<DspSearchMusicResponse> searchPlaylist(@Query("query") String str, @Query("cursor") int i, @Query(Scene.SCENE_SERVICE) int i2, @Query("search_id") String str2, @Query("search_method") String str3, @Query("playlist_id") String str4);

    @GET("/aweme/v1/music/star/anchor/search/")
    Observable<PublishAnchorSearchResponse> searchTrackForPublishAnchor(@Query("query") String str, @Query("cursor") String str2, @Query("search_id") String str3, @Query("search_method") String str4, @Query("from_search_id") String str5, @Query("search_scene") String str6);

    @FormUrlEncoded
    @POST("aweme/v1/dsp/playlist/sort_music/")
    Observable<MusicPlaylistSortResponse> sortMusic(@Field("playlist_id") String str, @Field("original_music_ids") String str2);

    @FormUrlEncoded
    @POST("aweme/v1/dsp/playlist/update/")
    Observable<MusicPlaylistEditResponse> updatePlaylist(@Field("playlist_id") String str, @Field(MiPushMessage.KEY_TITLE) String str2, @Field("desc") String str3, @Field("pic_url") String str4, @Field("privacy_status") Integer num);
}
