package com.ss.android.ugc.aweme.setting.api;

import X.C413420G2v;
import com.ss.android.ugc.aweme.setting.model.AuthAppListResponse;
import io.reactivex.Observable;
import retrofit2.http.GET;

/* loaded from: classes2.dex */
public interface AuthListApi {
    public static final C413420G2v LIZ = C413420G2v.LIZ;

    @GET("/aweme/v1/openapi/authorized/app/list")
    Observable<AuthAppListResponse> getAuthInfoList();
}
