package com.ss.android.ugc.aweme.specact.undertake;

import X.C411810Fya;
import com.ss.android.ugc.aweme.services.RetrofitService;
import io.reactivex.Observable;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

/* loaded from: classes2.dex */
public final class AckTimeApi {
    public static final Api LIZ = (Api) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(com.ss.android.ugc.aweme.app.api.Api.LIZIZ).create(Api.class);

    public interface Api {
        @FormUrlEncoded
        @POST("/aweme/ughun/incentive/diversion/ack_time/")
        Observable<C411810Fya> report(@Field("cross_token") String str, @Field("record_time") Long l);
    }
}
