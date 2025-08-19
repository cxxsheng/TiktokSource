package com.ss.android.ugc.aweme.teen.homepage.bottomview.api;

import X.C1308150k2M;
import X.C1308160k2N;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import io.reactivex.Observable;

/* loaded from: classes22.dex */
public interface TabGuideApi {
    public static final C1308160k2N LIZ = C1308160k2N.LIZ;

    @FormUrlEncoded
    @POST("/aweme/v1/minor/config/nav/clear/")
    Observable<BaseResponse> clearGuideNav(@Field("clear_icon") boolean z, @Field("clear_dot") boolean z2);

    @GET("/aweme/v1/minor/config/nav/")
    Observable<C1308150k2M> getGuideNav();
}
