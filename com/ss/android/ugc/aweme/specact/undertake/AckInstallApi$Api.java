package com.ss.android.ugc.aweme.specact.undertake;

import com.ss.android.ugc.aweme.base.api.BaseResponse;
import io.reactivex.Observable;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.Header;
import retrofit2.http.POST;

/* loaded from: classes54.dex */
public interface AckInstallApi$Api {
    @FormUrlEncoded
    @POST("/aweme/ughun/incentive/diversion/ack_install/")
    Observable<BaseResponse> report(@Field("act_ctx") String str, @Header("x-tt-request-tag") String str2);
}
