package com.ss.android.ugc.aweme.specact.undertake;

import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.services.RetrofitService;
import io.reactivex.Observable;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

/* loaded from: classes2.dex */
public final class ReAckInstallApi {
    public static final Api LIZ = (Api) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(com.ss.android.ugc.aweme.app.api.Api.LIZIZ).create(Api.class);

    public interface Api {
        @FormUrlEncoded
        @POST("/aweme/ughun/incentive/diversion/reack_install/")
        Observable<BaseResponse> report(@Field("cross_token") String str);
    }
}
