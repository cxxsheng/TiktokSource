package com.ss.android.ugc.aweme.setting.api;

import bolts.Task;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.Header;
import com.bytedance.retrofit2.http.POST;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.aweme.setting.model.PushPermissionGuideResponse;

/* loaded from: classes45.dex */
public final class PushPermissionGuidePuller {
    public static final PushPermissionInterface LIZ = (PushPermissionInterface) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(PushPermissionInterface.class);

    public interface PushPermissionInterface {
        @FormUrlEncoded
        @POST("/cloudpush/pull/psort/v2/")
        Task<PushPermissionGuideResponse> getPushPermissionGuideData(@Header("x-tt-request-tag") String str, @Field("push_type") String str2, @Field("permission_scene") String str3, @Field("permission_type") String str4, @Field("trigger_extra") String str5);
    }
}
