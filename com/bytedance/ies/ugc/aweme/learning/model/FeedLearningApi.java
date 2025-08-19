package com.bytedance.ies.ugc.aweme.learning.model;

import X.AnonymousClass1047;
import bolts.Task;
import com.bytedance.android.chunkstreamprediction.network.ChunkDataStream;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.coroutines.Continuation;
import retrofit2.http.Field;
import retrofit2.http.FieldMap;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;
import retrofit2.http.Streaming;

/* loaded from: classes33.dex */
public interface FeedLearningApi {
    public static final AnonymousClass1047 LIZ = AnonymousClass1047.LIZ;

    @GET("/aweme/v1/book/feed/")
    Object fetchBookDetailVideo(@Query("from_book_id") String str, @Query("from_item_id") String str2, @Query("watch_book_id") String str3, @Query("book_offset") int i, @Query("watch_offset") int i2, @Query("count") int i3, Continuation<? super BookDetailRespose> continuation);

    @GET("/aweme/v1/learn/label/")
    Observable<InterestLabelFetchResponse> fetchInterestLabel();

    @Deprecated(message = "使用chunk了")
    @GET("/aweme/v1/learn/assemble/")
    ListenableFuture<LearnAssembleResponse> fetchLearningAssembleFeed(@Query("count") int i, @Query("is_external_flow") int i2, @Query("external_clicked_gid") String str, @Query("is_internal_feed_first_request") boolean z, @Query("req_type") int i3, @Query("column_mode") int i4, @Query("is_first_feed") Integer num, @Query("channel_id") Integer num2, @Query("insert_interest") Boolean bool, @Query("request_num") Integer num3);

    @Streaming
    @GET("/aweme/v1/learn/assemble/")
    Task<ChunkDataStream<LearnAssembleResponse>> fetchLearningAssembleFeedWithChunk(@Query("count") int i, @Query("is_external_flow") int i2, @Query("external_clicked_gid") String str, @Query("is_internal_feed_first_request") boolean z, @Query("req_type") int i3, @Query("column_mode") int i4, @Query("is_first_feed") Integer num, @Query("channel_id") Integer num2, @Query("insert_interest") Boolean bool, @Query("request_num") Integer num3, @Query("open_speed_opt") Integer num4);

    @GET("/aweme/v1/learn/feed/")
    Observable<FeedLearningResponse> fetchLearningFeed(@Query("count") int i, @Query("is_external_flow") int i2, @Query("external_clicked_gid") String str, @Query("is_internal_feed_first_request") boolean z, @Query("req_type") int i3, @Query("column_mode") int i4, @Query("is_first_feed") Integer num, @Query("channel_id") Integer num2, @Query("insert_interest") Boolean bool, @Query("request_num") Integer num3);

    @GET("/aweme/v1/learn/feed/")
    ListenableFuture<FeedLearningResponse> fetchLearningFeedResponse(@Query("count") int i, @Query("is_external_flow") int i2, @Query("external_clicked_gid") String str, @Query("is_internal_feed_first_request") boolean z, @Query("req_type") int i3, @Query("column_mode") int i4, @Query("is_first_feed") Integer num, @Query("channel_id") Integer num2, @Query("insert_interest") Boolean bool, @Query("request_num") Integer num3);

    @GET("/aweme/v1/learn/feed/")
    Object fetchLearningFeedSuspend(@Query("count") int i, @Query("is_external_flow") int i2, @Query("external_clicked_gid") String str, @Query("is_internal_feed_first_request") boolean z, @Query("req_type") int i3, @Query("column_mode") int i4, @Query("is_first_feed") Integer num, @Query("channel_id") Integer num2, @Query("insert_interest") Boolean bool, @Query("request_num") Integer num3, Continuation<? super FeedLearningResponse> continuation);

    @Streaming
    @GET("/aweme/v1/learn/feed_opt")
    Task<ChunkDataStream<FeedLearningResponse>> fetchLearningFeedWithChunk(@Query("count") int i, @Query("is_external_flow") int i2, @Query("external_clicked_gid") String str, @Query("is_internal_feed_first_request") boolean z, @Query("req_type") int i3, @Query("column_mode") int i4, @Query("is_first_feed") Integer num, @Query("channel_id") Integer num2, @Query("insert_interest") Boolean bool, @Query("request_num") Integer num3, @Query("open_speed_opt") Integer num4);

    @GET("/aweme/v1/learn/previous/selection/")
    ListenableFuture<DailySelectionResponse> fetchLearningSelectionFeed(@Query("is_first_feed") int i, @Query("timestamp") String str);

    @GET("/aweme/v1/learn/daily/selection/")
    Observable<DailyDelectionResponse> fetchTopCardList(@Query("is_first_feed") int i);

    @FormUrlEncoded
    @POST("/aweme/v1/book/comment/publish/")
    Observable<BookCommentResp> publishBookComment(@FieldMap Map<String, Object> map);

    @FormUrlEncoded
    @POST("/aweme/v1/learn/interest/save/")
    Observable<BaseResponse> saveInterestLabel(@Field("labels") String str);

    @GET("/aweme/v1/familiar/activity/trigger/")
    Observable<CommonResponse> triggerActivity(@Query("activity_id") String str, @Query(MiPushMessage.KEY_TOPIC) String str2, @Query("duration") long j, @Query("item_id") String str3);
}
