package com.ss.android.ugc.aweme.discovery.api;

import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.discovery.model.DiscoveryFeedResponse;
import java.util.List;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

/* loaded from: classes2.dex */
public interface IDiscoveryFeedApi {
    @FormUrlEncoded
    @POST("/aweme/v1/duoshan/feed/")
    ListenableFuture<DiscoveryFeedResponse> getDiscoveryFeedList(@Field("location_permission") boolean z, @Field("friend_watch_extra") String str, @Field("need_personal_recommend") int i, @Field("recommend_strategy") int i2, @Field("insert_aweme_ids") List<Long> list);

    @FormUrlEncoded
    @POST("/aweme/v1/duoshan/feed/discovery/")
    ListenableFuture<DiscoveryFeedResponse> getDiscoveryUserList(@Field("need_personal_recommend") int i, @Field("insert_aweme_ids") List<Long> list);
}
