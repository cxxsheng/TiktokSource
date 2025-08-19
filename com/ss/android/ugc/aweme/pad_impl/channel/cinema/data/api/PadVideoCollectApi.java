package com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.api;

import X.C1830380xcf;
import kotlin.coroutines.Continuation;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

/* loaded from: classes22.dex */
public interface PadVideoCollectApi {
    @FormUrlEncoded
    @POST("/aweme/v1/lvideo/collect/")
    Object albumVideoCollect(@Field("album_id") String str, @Field("action") int i, Continuation<? super C1830380xcf> continuation);

    @FormUrlEncoded
    @POST("/aweme/v1/aweme/collect/")
    Object awemeVideoCollect(@Field("aweme_id") String str, @Field("action") int i, Continuation<? super C1830380xcf> continuation);

    @FormUrlEncoded
    @POST("/webcast/show/collect/")
    Object formatVideoCollect(@Field("episode_id") String str, @Field("season_id") String str2, @Field("action_type") int i, Continuation<? super C1830380xcf> continuation);

    @FormUrlEncoded
    @POST("/aweme/v1/series/collect/")
    Object seriesVideoCollect(@Field("series_id") String str, @Field("action") int i, Continuation<? super C1830380xcf> continuation);
}
