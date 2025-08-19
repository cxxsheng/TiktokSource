package com.ss.android.ugc.aweme.music.api;

import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.scene.Scene;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.music.model.CollectedMusicList;
import com.ss.android.ugc.aweme.music.model.SimpleMusicDetail;
import com.ss.android.ugc.aweme.music.network.MusicAPIServiceImpl;
import com.ss.android.ugc.aweme.music.network.TeenMusicInterceptor;
import com.ss.android.ugc.aweme.shortvideo.model.MusicList;
import java.util.Collections;
import java.util.Map;

/* loaded from: classes38.dex */
public final class MusicApi {
    public static MusicService LIZ;

    /* loaded from: classes44.dex */
    public interface MusicService {
        @GET("/aweme/v1/commerce/music/beats/songs/")
        ListenableFuture<MusicList> fetchCommerceStickPointMusicList(@Query("cursor") int i, @Query("count") int i2, @Query("video_count") int i3, @Query("video_duration") String str);

        @GET("/aweme/v1/music/beats/songs/")
        ListenableFuture<MusicList> fetchStickPointMusicList(@Query("cursor") int i, @Query("count") int i2, @Query("video_count") int i3, @Query("video_duration") String str);

        @GET("/aweme/v1/music/beats/songs/")
        ListenableFuture<MusicList> fetchStickPointMusicList(@Query("cursor") int i, @Query("count") int i2, @Query("video_count") int i3, @Query("video_duration") String str, @Query("zip_uri") String str2, @Query("creation_id") String str3);

        @GET("/aweme/v1/user/music/collect/")
        ListenableFuture<CollectedMusicList> fetchUserCollectedMusicList(@Query("cursor") int i, @Query("count") int i2, @Query(Scene.SCENE_SERVICE) String str, @Query("user_id") String str2, @Query("sec_user_id") String str3, @Query("collect_scene") int i3);

        @GET("/aweme/v1/music/detail/")
        ListenableFuture<SimpleMusicDetail> queryMusic(@Query("music_id") String str, @Query("click_reason") int i, @Query(Scene.SCENE_SERVICE) int i2, @Query("show_prior_pgc_info") int i3);

        @GET("/aweme/v1/music/detail/")
        ListenableFuture<SimpleMusicDetail> queryMusicWithLyricType(@Query("music_id") String str, @Query("with_lyric") boolean z, @Query("lyric_type") int i, @Query("click_reason") int i2, @Query("show_prior_pgc_info") int i3);

        @FormUrlEncoded
        @POST("/aweme/v1/music/user/create/")
        Call<String> uploadLocalMusicInfo(@FieldMap Map<String, String> map);
    }

    public static MusicService LIZ() {
        if (LIZ == null) {
            LIZ = (MusicService) MusicAPIServiceImpl.LIZJ().LIZIZ(MusicService.class, Collections.singletonList(new TeenMusicInterceptor()));
        }
        return LIZ;
    }

    public static SimpleMusicDetail LIZIZ(int i, int i2, String str) {
        MusicService musicServiceLIZ = LIZ();
        if (str != null) {
            str = str.trim();
        }
        return musicServiceLIZ.queryMusic(str, i, i2, 1).get();
    }
}
