package com.ss.android.ugc.aweme.teen.protection.api;

import X.C1311860k8L;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.teen.protection.model.RecordResponse;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import org.json.JSONArray;
import org.json.JSONObject;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes22.dex */
public interface TimeLockApi {
    public static final C1311860k8L LIZ = C1311860k8L.LIZ;

    @GET("/aweme/v1/guardian/platform/verify/password/")
    Observable<BaseResponse> dynamicCodeCheck(@Query("password") String str);

    @FormUrlEncoded
    @POST("/aweme/v1/minor/user/check/password/")
    Observable<BaseResponse> normalPasswordCheck(@Field("password") String str);

    @FormUrlEncoded
    @POST("/aweme/v1/minor/user_event/report/")
    Observable<BaseResponse> reportUserEvent(@Field("event_name") String str, @Field("event_type") String str2, @Field(MiPushMessage.KEY_EXTRA) JSONObject jSONObject);

    @FormUrlEncoded
    @POST("/aweme/v1/minor/screentime/record/")
    Observable<RecordResponse> updateServerRecord(@Field(Scene.SCENE_SERVICE) int i, @Field("client_use_duration") long j, @Field("add_duration") long j2, @Field("use_client_time_zone") boolean z, @Field("time_zone_offset") int i2, @Field("time_brackets") JSONArray jSONArray, @Field("from_local_system") boolean z2);
}
