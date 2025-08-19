package com.ss.android.ugc.aweme.socialnotice.fans;

import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.services.RetrofitService;
import io.reactivex.Observable;

/* loaded from: classes26.dex */
public final class FollowRequestApiManager {
    public static final FollowRequestApi LIZ = (FollowRequestApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(FollowRequestApi.class);

    public interface FollowRequestApi {
        @FormUrlEncoded
        @POST("/aweme/v1/commit/follow/request/approve/")
        ListenableFuture<ApproveResponse> approveRequest(@Field("from_user_id") String str);

        @FormUrlEncoded
        @POST("/aweme/v1/commit/follow/request/approve/")
        Observable<ApproveResponse> approveRequestAsync(@Field("from_user_id") String str);

        @FormUrlEncoded
        @POST("/aweme/v1/commit/follow/request/reject/")
        ListenableFuture<RejectResponse> rejectRequest(@Field("from_user_id") String str);
    }
}
