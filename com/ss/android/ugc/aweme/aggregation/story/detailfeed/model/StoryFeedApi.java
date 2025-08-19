package com.ss.android.ugc.aweme.aggregation.story.detailfeed.model;

import com.bytedance.retrofit2.http.GET;
import com.google.common.util.concurrent.ListenableFuture;
import retrofit2.http.Query;

/* loaded from: classes17.dex */
public interface StoryFeedApi {
    @GET("/aweme/v1/story/feed/")
    ListenableFuture<StoryFeedResponse> getStoryFeedList(@Query("to_uid") String str, @Query("max_timestamp") Long l, @Query("min_timestamp") Long l2, @Query("count") Integer num, @Query("source") Integer num2, @Query("insert_ids") String str2, @Query("recent_gids") String str3, @Query("pull_type") Integer num3, @Query("level") Integer num4, @Query("moment_version") Integer num5, @Query("cf_boarding_timestamp") Long l3, @Query("last_author_id") String str4);
}
