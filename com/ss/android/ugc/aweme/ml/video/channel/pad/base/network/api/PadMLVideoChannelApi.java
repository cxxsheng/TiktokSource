package com.ss.android.ugc.aweme.ml.video.channel.pad.base.network.api;

import X.C20293514Ly;
import com.bytedance.retrofit2.Call;
import com.ss.android.ugc.aweme.ml.video.channel.network.response.MLViewChannelResponse;
import com.ss.android.ugc.aweme.ml.video.channel.pad.base.network.response.PadMLRecommendUserResponse;
import com.ss.android.ugc.aweme.ml.video.channel.pad.base.network.response.PadMLWatchHistoryResponse;
import java.util.Map;
import retrofit2.http.FieldMap;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;
import retrofit2.http.QueryMap;

/* loaded from: classes42.dex */
public interface PadMLVideoChannelApi {
    public static final C20293514Ly LIZ = C20293514Ly.LIZ;

    @FormUrlEncoded
    @POST("/aweme/v2/pad/child/feed/")
    Call<MLViewChannelResponse> getChildFeed(@QueryMap Map<String, String> map, @FieldMap Map<String, String> map2);

    @FormUrlEncoded
    @POST("/aweme/v1/pad/game/feed/")
    Call<MLViewChannelResponse> getGameFeed(@QueryMap Map<String, String> map, @FieldMap Map<String, String> map2);

    @FormUrlEncoded
    @POST("/aweme/v2/pad/medium_channel/feed/")
    Call<MLViewChannelResponse> getMediumFeed(@QueryMap Map<String, String> map, @FieldMap Map<String, String> map2);

    @GET("/aweme/v2/mid_video/recommend/authors/")
    Call<PadMLRecommendUserResponse> getRecommendUser(@Query("offset") long j, @Query("count") int i);

    @GET("/aweme/v2/mid_video/history/list/")
    Call<PadMLWatchHistoryResponse> getWatchHistory(@Query("offset") long j, @Query("count") int i);
}
