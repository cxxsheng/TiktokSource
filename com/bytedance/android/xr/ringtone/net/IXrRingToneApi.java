package com.bytedance.android.xr.ringtone.net;

import X.C370510EXu;
import X.C408060FsX;
import com.bytedance.android.xr.ringtone.net.data.response.XrRingToneBaseResponse;
import com.bytedance.android.xr.ringtone.net.data.response.XrRingToneHistoryResponse;
import com.bytedance.android.xr.ringtone.net.data.response.XrRingToneRecommendResponse;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.music.model.CollectedMusicList;
import com.ss.android.ugc.aweme.music.model.MusicChartListResponse;
import com.ss.android.ugc.aweme.music.model.MusicDetailList;
import com.ss.android.ugc.aweme.music.network.bean.AwemeSearchMusicList;
import java.util.Map;
import kotlin.coroutines.Continuation;
import retrofit2.http.Field;
import retrofit2.http.FieldMap;
import retrofit2.http.FormUrlEncoded;

/* loaded from: classes5.dex */
public interface IXrRingToneApi {
    @POST("/im/voip/ringtone/digg/")
    Object diggRingTone(@Body C408060FsX c408060FsX, Continuation<? super XrRingToneBaseResponse> continuation);

    @GET("/im/voip/ringtone/history/list/")
    Object getHistoryList(@Query("cursor") int i, @Query("count") int i2, Continuation<? super XrRingToneHistoryResponse> continuation);

    @GET("/aweme/v1/user/music/collect/")
    Object getRingToneCollectList(@Query("cursor") int i, @Query("count") int i2, @Query("user_id") String str, @Query("sec_user_id") String str2, @Query("collect_scene") int i3, @Query(Scene.SCENE_SERVICE) String str3, Continuation<? super CollectedMusicList> continuation);

    @FormUrlEncoded
    @POST("/aweme/v1/chart/music/list/v3/")
    Object getRingToneHotList(@Field("chart_id") String str, @Field("cursor") String str2, @Field("count") int i, @Field("version") String str3, @Field(Scene.SCENE_SERVICE) String str4, Continuation<? super MusicChartListResponse> continuation);

    @GET("im/voip/ringtone/recommend/")
    Object getRingToneRecommendList(@Query("cursor") int i, @Query("count") int i2, @Query("creation_id") String str, Continuation<? super XrRingToneRecommendResponse> continuation);

    @FormUrlEncoded
    @POST("/aweme/v1/music/detail_list/")
    Object queryMusicList(@FieldMap Map<String, String> map, Continuation<? super MusicDetailList> continuation);

    @FormUrlEncoded
    @POST("/aweme/v1/music/search/")
    Object searchMusic(@Field("cursor") int i, @Field("count") int i2, @Field("keyword") String str, @Field("search_channel") String str2, Continuation<? super AwemeSearchMusicList> continuation);

    @POST("im/voip/ringtone/set/")
    Object setRingTone(@Body C370510EXu c370510EXu, Continuation<? super XrRingToneBaseResponse> continuation);

    @GET("/aweme/v1/music/collect/")
    Object updateRingToneCollect(@Query("music_id") String str, @Query("action") int i, Continuation<? super XrRingToneBaseResponse> continuation);
}
