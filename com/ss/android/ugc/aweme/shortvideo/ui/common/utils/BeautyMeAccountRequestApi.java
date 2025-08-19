package com.ss.android.ugc.aweme.shortvideo.ui.common.utils;

import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes.dex */
public interface BeautyMeAccountRequestApi {
    @GET("/aweme/v1/invitation/auth/info/")
    Observable<PublishPageServerConfigResponse> getConfig(@Query("source") String str, @Query("scope") String str2);
}
