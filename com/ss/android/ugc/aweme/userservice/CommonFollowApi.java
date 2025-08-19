package com.ss.android.ugc.aweme.userservice;

import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.QueryMap;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.aweme.userservice.api.RemoveFollowerModel;
import io.reactivex.Observable;
import java.util.Map;

/* loaded from: classes33.dex */
public final class CommonFollowApi {
    public static final FollowService LIZ = (FollowService) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(FollowService.class);
    public static final FollowService LIZIZ = (FollowService) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit("https://hotsoon.snssdk.com").create(FollowService.class);

    public interface FollowService {
        @GET("/aweme/v3/f2f/follow/")
        ListenableFuture<FollowStatus> face2FaceFollow(@Query("user_id") String str, @Query("action_type") int i, @Query("from") int i2, @Query("from_pre") int i3, @Query("no_notice") int i4, @Query("is_24h") boolean z, @Query("user_type") int i5);

        @GET("/aweme/v1/commit/follow/user/")
        ListenableFuture<FollowStatus> follow(@QueryMap Map<String, String> map);

        @GET("/aweme/v1/remove/follower/")
        Observable<RemoveFollowerModel> remove(@Query("user_id") String str, @Query("sec_user_id") String str2);

        @GET("/aweme/v1/remove/hotsoon_follower/")
        Observable<RemoveFollowerModel> removeHtsFollower(@Query("user_id") String str, @Query("sec_user_id") String str2);
    }
}
