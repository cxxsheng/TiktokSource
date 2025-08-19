package com.ss.android.ugc.aweme.discovery.api;

import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.discovery.model.DiscoveryUserResponse;
import java.util.List;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

/* loaded from: classes2.dex */
public interface IDiscoveryUserApi {
    @FormUrlEncoded
    @POST("/aweme/v1/duoshan/feed/discovery/")
    ListenableFuture<DiscoveryUserResponse> getDiscoveryUserList(@Field("need_personal_recommend") int i, @Field("insert_aweme_ids") List<Long> list);
}
