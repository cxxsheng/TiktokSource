package com.ss.android.ugc.aweme.shortvideo.videosync.data.api;

import X.C02MX;
import X.C368501Om;
import X.C404060Fm5;
import com.bytedance.retrofit2.http.Headers;
import io.reactivex.Observable;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* loaded from: classes11.dex */
public interface VideoSyncApi {
    @POST("/aweme/v1/open/publish/limit_app_groups/")
    Observable<C02MX> getLimitAppGroups();

    @Headers({"Content-Type: application/json"})
    @POST("/aweme/v1/open/publish/auth/update/")
    Observable<C368501Om> updateAuth(@Body C404060Fm5 c404060Fm5);
}
