package com.ss.android.ugc.aweme.ml.video.panel;

import com.ss.android.ugc.aweme.lvideo.AwemeListResp;
import com.ss.android.ugc.aweme.lvideo.EpisodeListResp;
import com.ss.android.ugc.aweme.lvideo.MetaInfo2;
import io.reactivex.Observable;
import kotlin.coroutines.Continuation;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes14.dex */
public interface LongVideoPlusApi {
    @GET("/aweme/v1/long/video/meta/detail")
    Object queryAlbumMeta(@Query("album_id") String str, @Query("cursor") int i, @Query("count") int i2, Continuation<? super MetaInfo2> continuation);

    @GET("/aweme/v1/long/video/aweme/list")
    Observable<AwemeListResp> queryAwemeList(@Query("album_id") String str, @Query("cursor") int i, @Query("count") int i2, @Query("request_source") String str2);

    @GET("/aweme/v1/long/video/aweme/list")
    Object queryAwemeList(@Query("album_id") String str, @Query("series_id") String str2, @Query("cursor") int i, @Query("count") int i2, Continuation<? super AwemeListResp> continuation);

    @GET("/aweme/v1/long/video/episode/list")
    Object queryEpiSeqList(@Query("album_id") String str, @Query("cursor") int i, @Query("count") int i2, Continuation<? super EpisodeListResp> continuation);
}
