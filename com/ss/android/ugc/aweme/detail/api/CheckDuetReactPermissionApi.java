package com.ss.android.ugc.aweme.detail.api;

import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.shortvideo.duet.CheckDuetReactPermissionResponse;

/* loaded from: classes11.dex */
public final class CheckDuetReactPermissionApi {
    public static final /* synthetic */ int LIZ = 0;

    public interface CheckDuetReactPermissionRequest {
        @GET("/aweme/v1/permission/check/")
        Call<CheckDuetReactPermissionResponse> checkDuetReactPermission(@Query("aweme_id") String str, @Query("check_type") int i);
    }
}
