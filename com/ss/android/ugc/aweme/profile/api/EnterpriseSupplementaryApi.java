package com.ss.android.ugc.aweme.profile.api;

import X.C01N1;
import X.C411330Fxo;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Headers;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import io.reactivex.Observable;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* loaded from: classes48.dex */
public interface EnterpriseSupplementaryApi {
    public static final C411330Fxo LIZ = C411330Fxo.LIZ;

    @GET("/aweme/v1/saiyan/support/audit/extra-info/")
    Observable<AuditExtraInfoResponse> getAuditExtraInfo(@Query(Scene.SCENE_SERVICE) int i);

    @Headers({"Content-Type:application/json; charset=utf-8"})
    @POST("/aweme/v1/saiyan/support/audit/extra-info/submit/")
    Observable<BaseResponse> submitAuditExtraInfo(@Body C01N1 c01n1);
}
