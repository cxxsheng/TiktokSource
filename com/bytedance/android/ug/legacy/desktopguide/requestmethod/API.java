package com.bytedance.android.ug.legacy.desktopguide.requestmethod;

import com.bytedance.android.ug.legacy.api.desktopguide.SceneStrategyData;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import kotlin.coroutines.Continuation;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes13.dex */
public interface API {
    @FormUrlEncoded
    @POST("/aweme/v2/ug/desktop_guide/event/")
    Object pushDesktopGuideEvent(@Field("event") String str, @Field("scene_name") String str2, @Field("enter_from") String str3, Continuation<? super BaseResponse> continuation);

    @FormUrlEncoded
    @POST("/cloudpush/get_desktop_component/")
    Object requestSceneStrategyConfig(@Header("x-tt-request-tag") String str, @Field("business_id") String str2, @Field("data") String str3, @Query("brand_sys_version") int i, Continuation<? super SceneStrategyData> continuation);
}
