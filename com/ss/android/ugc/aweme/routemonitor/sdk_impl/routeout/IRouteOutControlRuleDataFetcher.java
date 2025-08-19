package com.ss.android.ugc.aweme.routemonitor.sdk_impl.routeout;

import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.scene.Scene;
import retrofit2.http.Header;
import retrofit2.http.Query;

/* loaded from: classes54.dex */
public interface IRouteOutControlRuleDataFetcher {
    @GET("/aweme/growth/get_customs_certs/")
    Call<String> requestUndertakeBizList(@Header("x-tt-request-tag") String str, @Query("cur_hook_version") long j, @Query("cur_cert_version") long j2, @Query(Scene.SCENE_SERVICE) String str2);
}
