package com.ss.android.ugc.aweme.setting.api;

import X.C413350G2o;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import io.reactivex.Observable;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

/* loaded from: classes2.dex */
public interface AuthDeleteApi {
    public static final C413350G2o LIZ = C413350G2o.LIZ;

    @FormUrlEncoded
    @POST("/aweme/v1/openapi/authorized/app/remove")
    Observable<BaseResponse> deleteAuthInfoApp(@Field("client_key") String str);
}
