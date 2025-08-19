package com.ss.android.ugc.aweme.promote;

import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.services.RetrofitService;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes13.dex */
public final class PromoteProgramRequestApiManager {
    public static final PromoteProgramRequestApi LIZ = (PromoteProgramRequestApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(PromoteProgramRequestApi.class);

    public interface PromoteProgramRequestApi {
        @GET("/aweme/v1/creatorlicense/cancel/")
        ListenableFuture<BaseResponse> cancelPromoteProgram();

        @GET("/aweme/v1/creatorlicense/confirm/")
        ListenableFuture<PromoteProgramResponse> confirmPromoteProgram(@Query("license_version") String str);
    }
}
