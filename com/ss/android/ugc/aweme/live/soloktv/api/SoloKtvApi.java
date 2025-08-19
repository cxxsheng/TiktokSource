package com.ss.android.ugc.aweme.live.soloktv.api;

import X.C1332160kf5;
import X.C1342470kvi;
import X.C950510ajW;
import X.C950520ajX;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.live.response.Response;
import io.reactivex.Observable;
import kotlin.Unit;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes16.dex */
public interface SoloKtvApi {
    public static final C950520ajX LIZ = C950520ajX.LIZ;

    @GET("/webcast/ktv_profit/personal_karaoke_anchor_add_favorite/")
    ListenableFuture<Response<Unit>> addFavorite(@Query("song_id") long j, @Query("song_type") int i, @Query("action_type") long j2);

    @GET("/webcast/ktv_profit/personal_karaoke_anchor_get_item_list/")
    ListenableFuture<C1332160kf5> anchorGetItemList(@Query("song_id") long j, @Query("offset") long j2, @Query("count") long j3);

    @GET("/webcast/ktv_profit/personal_karaoke_anchor_get_song_info/")
    ListenableFuture<C1342470kvi> anchorGetSongInfo(@Query("song_id") long j);

    @FormUrlEncoded
    @POST("/webcast/ktv_profit/im_card_builder/")
    Observable<Response<C950510ajW>> getIMCardData(@Field("card_type") int i, @Field("schema") String str, @Field("song_id") Long l, @Field("video_id") Long l2, @Field("video_schema") String str2);
}
