package com.ss.android.ugc.aweme.profile.model;

import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import kotlinx.coroutines.Deferred;

/* loaded from: classes2.dex */
public interface BeautyMeAccountRequestApi {

    public static final class DefaultImpls {
    }

    @GET("/aweme/v1/invitation/auth/info/")
    Deferred<PublishPageServerConfigResponse> getConfig(@Query("source") String str, @Query("scope") String str2);
}
