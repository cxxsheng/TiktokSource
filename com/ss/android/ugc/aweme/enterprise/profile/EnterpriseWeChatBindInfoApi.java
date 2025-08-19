package com.ss.android.ugc.aweme.enterprise.profile;

import X.C1270750j42;
import io.reactivex.Observable;
import retrofit2.http.GET;

/* loaded from: classes21.dex */
public interface EnterpriseWeChatBindInfoApi {
    public static final C1270750j42 LIZ = C1270750j42.LIZ;

    @GET("/aweme/v1/saiyan/wechat/bind/info/")
    Observable<EnterpriseWeChatBindInfo> getWeChatBindResponse();
}
