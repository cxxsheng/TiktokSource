package com.ss.android.ugc.aweme.national_task_impl.retrofit;

import X.C19779812Kj;
import X.C19EB;
import X.InterfaceC1572150quA;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.google.common.util.concurrent.ListenableFuture;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes40.dex */
public final class LightMissionNetApi {
    public static final LightMissionApi LIZ;

    public interface LightMissionApi {
        @GET("/ad/mission/openapi/check_idle")
        ListenableFuture<C19EB> checkIdle(@Query("mission_id") String str, @Query("requirement_id") String str2, @Query("requirement_type") int i);

        @POST("/ad/mission/openapi/report_event")
        ListenableFuture<String> reportEvent(@Query("event_type") int i, @Body TypedOutput typedOutput);
    }

    static {
        LightMissionApi lightMissionApi;
        InterfaceC1572150quA interfaceC1572150quALIZ = C19779812Kj.LIZ.LIZ();
        if (interfaceC1572150quALIZ != null) {
            lightMissionApi = (LightMissionApi) interfaceC1572150quALIZ.LIZ(LightMissionApi.class);
        } else {
            lightMissionApi = null;
        }
        LIZ = lightMissionApi;
    }
}
