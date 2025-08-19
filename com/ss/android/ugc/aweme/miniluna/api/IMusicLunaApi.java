package com.ss.android.ugc.aweme.miniluna.api;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Path;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.scene.Scene;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.miniluna.idl.album.AlbumDetailResponse;
import com.ss.android.ugc.aweme.miniluna.idl.artist.ArtistTrackResponse;
import com.ss.android.ugc.aweme.miniluna.idl.base.LunaBaseResponse;
import com.ss.android.ugc.aweme.miniluna.idl.listenlater.AddSongToListenLaterResponse;
import com.ss.android.ugc.aweme.miniluna.idl.media.CollectMediaResponse;
import com.ss.android.ugc.aweme.miniluna.idl.media.DeleteCollectedMediaResponse;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetAction;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMedia;
import com.ss.android.ugc.aweme.miniluna.idl.media.ReportActionsResponse;
import com.ss.android.ugc.aweme.miniluna.idl.playlist.AppendPlaylistMediaResponse;
import com.ss.android.ugc.aweme.miniluna.idl.playlist.AutoPlaylistDetailResponse;
import com.ss.android.ugc.aweme.miniluna.idl.playlist.CheckSensitiveWordResponse;
import com.ss.android.ugc.aweme.miniluna.idl.playlist.CreatePlaylistResponse;
import com.ss.android.ugc.aweme.miniluna.idl.playlist.DeletePlaylistMediaResponse;
import com.ss.android.ugc.aweme.miniluna.idl.playlist.GetCreatedPlaylistsResponse;
import com.ss.android.ugc.aweme.miniluna.idl.playlist.GetMixCollectionResponse;
import com.ss.android.ugc.aweme.miniluna.idl.playlist.GetRecommendPlaylistResponse;
import com.ss.android.ugc.aweme.miniluna.idl.playlist.PlaylistDetailResponse;
import com.ss.android.ugc.aweme.miniluna.idl.playlist.SortPlaylistTracksResponse;
import com.ss.android.ugc.aweme.miniluna.idl.playlist.UpdatePlaylistResponse;
import com.ss.android.ugc.aweme.miniluna.idl.search.SearchResponse;
import com.ss.android.ugc.aweme.miniluna.idl.user.GetMySubscriptionsResponse;
import com.ss.android.ugc.aweme.miniluna.idl.vip.UpsellResponse;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public interface IMusicLunaApi {
    @POST("/luna/me/playlist/media/append")
    Observable<AppendPlaylistMediaResponse> addMediaToPlaylist(@Body AppMediaToPlaylistRequest appMediaToPlaylistRequest);

    @POST("/luna/me/later-listen/append")
    Observable<AddSongToListenLaterResponse> appendListenLater(@Body MediaParam mediaParam);

    @GET("/luna/me/playlist/wordcheck")
    Observable<CheckSensitiveWordResponse> checkSensitiveWord(@Query(MiPushMessage.KEY_CONTENT) String str, @Query("type") String str2);

    @POST("/luna/me/collection/media")
    Observable<CollectMediaResponse> collectMedia(@Body MediaParam mediaParam);

    @POST("/luna/me/collection/playlist")
    Observable<BaseResponse> collectPlaylists(@Body PlaylistsParam playlistsParam);

    @GET("/luna/commerce/me/subscription")
    Observable<GetMySubscriptionsResponse> commerceMeSubscription();

    @GET("/luna/commerce/upsells")
    Observable<UpsellResponse> commerceUpsell(@Query(Scene.SCENE_SERVICE) int i);

    @FormUrlEncoded
    @POST("/luna/me/playlist")
    Observable<CreatePlaylistResponse> createPlaylist(@Field("name") String str, @Field("is_private") boolean z, @Field("track_ids") Collection<String> collection);

    @POST("/luna/me/collection/playlist/delete")
    Observable<BaseResponse> deleteCollectPlaylists(@Body PlaylistsParam playlistsParam);

    @POST("/luna/me/collection/media/delete")
    Observable<DeleteCollectedMediaResponse> deleteCollectedMedia(@Body MediaParam mediaParam);

    @POST("/luna/me/playlist/media/delete")
    Observable<DeletePlaylistMediaResponse> deleteMediaFromPlaylist(@Body DeleteMediaFromPlaylistRequest deleteMediaFromPlaylistRequest);

    @FormUrlEncoded
    @POST("/luna/me/playlist/delete")
    Observable<LunaBaseResponse> deletePlaylist(@Field("playlist_ids") Collection<String> collection);

    @GET("/luna/albums/{album_id}")
    Observable<AlbumDetailResponse> getAlbumDetail(@Path("album_id") String str);

    @GET("/luna/artists/{artist_id}/tracks")
    ListenableFuture<ArtistTrackResponse> getArtistTracks(@Path("artist_id") String str, @Query("cursor") String str2, @Query("count") Integer num, @Query("sort_type") Integer num2);

    @GET("/luna/me/autoplay")
    Observable<AutoPlaylistDetailResponse> getAutoPlayListDetail();

    @GET("/luna/me/playlist")
    Observable<GetCreatedPlaylistsResponse> getMyCreatedPlaylists(@Query("cursor") String str, @Query("count") int i);

    @GET("/luna/me/collection/mixed")
    Observable<GetMixCollectionResponse> getMyMixedCollections(@Query("cursor") String str, @Query("count") int i);

    @POST("/luna/playlist/detail")
    Observable<PlaylistDetailResponse> getPlaylistDetail(@Body GetPlaylistDetailRequest getPlaylistDetailRequest);

    @GET("/luna/me/playlist/recommend")
    Observable<GetRecommendPlaylistResponse> getRecommendPlayList();

    @POST("/luna/action")
    Observable<ReportActionsResponse> getReportActionsResponse(@Body ActionParams actionParams);

    @GET("/luna/search/track")
    Observable<SearchResponse> getSearchResponse(@Query("q") String str, @Query("cursor") String str2, @Query("search_id") String str3, @Query("search_method") String str4, @Query("from_search_id") String str5, @Query("search_scene") String str6);

    @GET("/luna/user/playlist")
    Observable<GetCreatedPlaylistsResponse> getUserCreatedPlaylists(@Query("sec_uid") String str, @Query("cursor") String str2, @Query("count") int i);

    @GET("/luna/user/collection/mixed")
    Observable<GetMixCollectionResponse> getUserMixedCollections(@Query("sec_uid") String str, @Query("cursor") String str2, @Query("count") int i);

    @POST("/luna/register_mini_luna")
    Observable<BaseResponse> registerLunaUser();

    @FormUrlEncoded
    @POST("/luna/me/playlist/update")
    Observable<UpdatePlaylistResponse> updatePlaylistInfo(@Field("playlist_id") String str, @Field("name") String str2, @Field(MiPushMessage.KEY_DESC) String str3, @Field("is_private") Boolean bool, @Field("cover_uri") String str4);

    @POST("/luna/me/playlist/media/sort")
    Observable<SortPlaylistTracksResponse> updatePlaylistSort(@Body UpdatePlaylistSortRequest updatePlaylistSortRequest);

    /* loaded from: classes2.dex */
    public static final class ActionParams {

        @SerializedName("actions")
        public final List<NetAction> actions;

        public final ActionParams copy(List<NetAction> list) {
            return new ActionParams(list);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof ActionParams) && Intrinsics.areEqual(this.actions, ((ActionParams) obj).actions);
        }

        public int hashCode() {
            List<NetAction> list = this.actions;
            if (list == null) {
                return 0;
            }
            return list.hashCode();
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ActionParams(actions=");
            sb.append(this.actions);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final List<NetAction> getActions() {
            return this.actions;
        }

        public ActionParams(List<NetAction> list) {
            this.actions = list;
        }
    }

    /* loaded from: classes2.dex */
    public static final class AppMediaToPlaylistRequest {

        @SerializedName("media")
        public final List<NetMedia> media;

        @SerializedName("playlist_id")
        public final String playlistId;

        public final List<NetMedia> getMedia() {
            return this.media;
        }

        public final String getPlaylistId() {
            return this.playlistId;
        }

        public AppMediaToPlaylistRequest(String str, List<NetMedia> list) {
            this.playlistId = str;
            this.media = list;
        }
    }

    /* loaded from: classes2.dex */
    public static final class DeleteMediaFromPlaylistRequest {

        @SerializedName("media")
        public final List<NetMedia> media;

        @SerializedName("playlist_id")
        public final String playlistId;

        public final List<NetMedia> getMedia() {
            return this.media;
        }

        public final String getPlaylistId() {
            return this.playlistId;
        }

        public DeleteMediaFromPlaylistRequest(String str, List<NetMedia> list) {
            this.playlistId = str;
            this.media = list;
        }
    }

    /* loaded from: classes2.dex */
    public static final class FeedPlaylistTrigger {

        @SerializedName("trigger_media")
        public final List<NetMedia> triggerMedia;

        public final FeedPlaylistTrigger copy(List<NetMedia> list) {
            return new FeedPlaylistTrigger(list);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof FeedPlaylistTrigger) && Intrinsics.areEqual(this.triggerMedia, ((FeedPlaylistTrigger) obj).triggerMedia);
        }

        public int hashCode() {
            List<NetMedia> list = this.triggerMedia;
            if (list == null) {
                return 0;
            }
            return list.hashCode();
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("FeedPlaylistTrigger(triggerMedia=");
            sb.append(this.triggerMedia);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final List<NetMedia> getTriggerMedia() {
            return this.triggerMedia;
        }

        public FeedPlaylistTrigger() {
            this(null);
        }

        public FeedPlaylistTrigger(List<NetMedia> list) {
            this.triggerMedia = list;
        }
    }

    /* loaded from: classes2.dex */
    public static final class GetPlaylistDetailRequest {

        @SerializedName("count")
        public final Integer count;

        @SerializedName("cursor")
        public final String cursor;

        @SerializedName("feed_playlist_trigger")
        public final FeedPlaylistTrigger feedPlaylistTrigger;

        @SerializedName("media")
        public final List<NetMedia> media;

        @SerializedName("only_need_media")
        public final boolean onlyNeedMedia;

        @SerializedName("only_need_media_id")
        public final boolean onlyNeedMediaId;

        @SerializedName("playlist_id")
        public final String playlistId;

        @SerializedName(Scene.SCENE_SERVICE)
        public final int scene;

        @SerializedName("sec_uid")
        public final String secUID;

        @SerializedName("type")
        public final Integer type;

        public final Integer getCount() {
            return this.count;
        }

        public final String getCursor() {
            return this.cursor;
        }

        public final FeedPlaylistTrigger getFeedPlaylistTrigger() {
            return this.feedPlaylistTrigger;
        }

        public final List<NetMedia> getMedia() {
            return this.media;
        }

        public final boolean getOnlyNeedMedia() {
            return this.onlyNeedMedia;
        }

        public final boolean getOnlyNeedMediaId() {
            return this.onlyNeedMediaId;
        }

        public final String getPlaylistId() {
            return this.playlistId;
        }

        public final int getScene() {
            return this.scene;
        }

        public final String getSecUID() {
            return this.secUID;
        }

        public final Integer getType() {
            return this.type;
        }

        public GetPlaylistDetailRequest() {
            this(null, "0", 0, false, null, null, false, null, 0, null);
        }

        public GetPlaylistDetailRequest(String str, String str2, Integer num, boolean z, String str3, Integer num2, boolean z2, FeedPlaylistTrigger feedPlaylistTrigger, int i, List<NetMedia> list) {
            this.playlistId = str;
            this.cursor = str2;
            this.count = num;
            this.onlyNeedMedia = z;
            this.secUID = str3;
            this.type = num2;
            this.onlyNeedMediaId = z2;
            this.feedPlaylistTrigger = feedPlaylistTrigger;
            this.scene = i;
            this.media = list;
        }
    }

    /* loaded from: classes2.dex */
    public static final class MediaParam {

        @SerializedName("media")
        public final Collection<NetMedia> media;

        public final Collection<NetMedia> getMedia() {
            return this.media;
        }

        public MediaParam(Collection<NetMedia> media) {
            Intrinsics.checkNotNullParameter(media, "media");
            this.media = media;
        }
    }

    public static final class PlaylistsParam {

        @SerializedName("playlist_ids")
        public final Collection<String> playlistIds;

        public final Collection<String> getPlaylistIds() {
            return this.playlistIds;
        }

        public PlaylistsParam(Collection<String> collection) {
            this.playlistIds = collection;
        }
    }

    public static final class UpdatePlaylistSortRequest {
        public final List<NetMedia> media;
        public final String playlistId;

        public final List<NetMedia> getMedia() {
            return this.media;
        }

        public final String getPlaylistId() {
            return this.playlistId;
        }

        public UpdatePlaylistSortRequest(String playlistId, List<NetMedia> media) {
            Intrinsics.checkNotNullParameter(playlistId, "playlistId");
            Intrinsics.checkNotNullParameter(media, "media");
            this.playlistId = playlistId;
            this.media = media;
        }
    }
}
