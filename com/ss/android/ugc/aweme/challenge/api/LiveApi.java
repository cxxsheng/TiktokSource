package com.ss.android.ugc.aweme.challenge.api;

import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.challenge.model.LiveUserJoinedCircleListResponse;
import com.ss.android.ugc.aweme.services.RetrofitService;
import retrofit2.http.GET;

/* loaded from: classes22.dex */
public final class LiveApi {
    public static final RealLiveApi LIZ = (RealLiveApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit("https://webcast.amemv.com").create(RealLiveApi.class);

    public interface RealLiveApi {
        @GET("/webcast/circle/get_user_joined_circle_info/")
        ListenableFuture<LiveUserJoinedCircleListResponse> userJoinedCircleList();
    }

    public static LiveUserJoinedCircleListResponse LIZ() {
        return LIZ.userJoinedCircleList().get();
    }
}
