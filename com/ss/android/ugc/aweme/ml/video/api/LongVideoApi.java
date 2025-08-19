package com.ss.android.ugc.aweme.ml.video.api;

import com.bytedance.retrofit2.Call;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.longvideo.MetaInfo;
import com.ss.android.ugc.aweme.ml.video.model.FeedItemListV2;
import com.ss.android.ugc.aweme.model.AwemeDetail;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes45.dex */
public final class LongVideoApi {
    public static final LongVideoApi LIZ = new LongVideoApi();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS300S0000000_4.get$arr$(761));

    public interface Api {
        @GET("/aweme/v1/long/video/screencast/uisetting")
        Observable<String> fetchCastUiConfig(@Query("album_id") String str, @Query("episode_id") String str2, @Query("episode_aweme_id") String str3, @Query("album_type") int i, @Query("album_label") int i2);

        @GET("/aweme/v1/aweme/detail/")
        Call<AwemeDetail> queryAlbumByAid(@Query("aweme_id") String str, @Query("origin_type") String str2, @Query("request_source") int i, @Query("is_story") int i2, @Query("tab_index") String str3, @Query("location_permission") int i3, @Query("aweme_type") String str4, @Query("recommend_collect_feedback") int i4, @Query("from_push") int i5, @Query("item_level") int i6);

        @GET("/aweme/v1/long/video/aweme/")
        Observable<FeedItemListV2> queryLVideo(@Query("album_id") String str, @Query("episode_id") String str2, @Query("cursor") int i, @Query("count") int i2, @Query("action_type") int i3, @Query("last_album_id") String str3, @Query("last_episode_id") String str4, @Query("aweme_ids") String str5, @Query("need_history") boolean z, @Query("highlight_episode_id") String str6, @Query("previous_page") String str7, @Query("enter_method") String str8, @Query("entrance") String str9);

        @GET("/aweme/v1/long/video/aweme/")
        Object queryLVideoCoroutine(@Query("album_id") String str, @Query("episode_id") String str2, @Query("cursor") int i, @Query("count") int i2, @Query("action_type") int i3, @Query("last_album_id") String str3, @Query("last_episode_id") String str4, @Query("aweme_ids") String str5, @Query("need_history") boolean z, @Query("highlight_episode_id") String str6, @Query("highlight_item_id") String str7, @Query("previous_page") String str8, @Query("enter_method") String str9, @Query("entrance") String str10, Continuation<? super FeedItemList> continuation);

        @GET("/aweme/v1/long/video/meta/")
        Observable<MetaInfo> queryLVideoMeta(@Query("album_id") String str, @Query("aweme_id_current") String str2, @Query("episode_id_current") String str3, @Query("from_theater") int i, @Query("req_from") int i2);

        @GET("/aweme/v1/long/video/meta/")
        Object queryLVideoMetaCoroutine(@Query("album_id") String str, @Query("aweme_id_current") String str2, @Query("episode_id_current") String str3, @Query("req_from") int i, Continuation<? super MetaInfo> continuation);

        @FormUrlEncoded
        @POST("/aweme/v1/lvideo/submit/history/")
        Observable<BaseResponse> submitHistory(@Field("album_id") String str, @Field("episode_id") String str2, @Field("seq") int i, @Field("msec") int i2, @Field("total_msec") int i3, @Field("start_time") int i4, @Field("episode_id_highlight") String str3, @Field("enter_from") String str4);

        @FormUrlEncoded
        @POST("/aweme/v1/lvideo/submit/history/")
        Object submitHistoryCoroutine(@Field("album_id") String str, @Field("episode_id") String str2, @Field("seq") int i, @Field("msec") int i2, @Field("total_msec") int i3, @Field("start_time") int i4, @Field("episode_id_highlight") String str3, @Field("enter_from") String str4, Continuation<? super BaseResponse> continuation);
    }

    public static Api LIZ() {
        Api api = (Api) LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(api, "<get-feedApi>(...)");
        return api;
    }

    public final Object LIZIZ(String str, String str2, int i, int i2, int i3, int i4, String str3, String str4, Continuation<? super BaseResponse> continuation) {
        return ((Api) LIZIZ.getValue()).submitHistoryCoroutine(str, str2, i, i2, i3, i4, str3, str4, continuation);
    }
}
