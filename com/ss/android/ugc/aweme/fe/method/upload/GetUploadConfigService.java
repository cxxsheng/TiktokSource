package com.ss.android.ugc.aweme.fe.method.upload;

import bolts.Task;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.ugc.aweme.fe.method.upload.config.UploadAuthConfig;
import com.ss.android.ugc.aweme.fe.method.upload.response.UploadPlayUrlResponse;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes5.dex */
public final class GetUploadConfigService {
    public final UploadConfigService LIZ;

    public interface UploadConfigService {
        @GET("common/upload_settings")
        Task<UploadAuthConfig> getUploadAuthConfig();

        @GET("common/play_url")
        Task<UploadPlayUrlResponse> getUploadPlayUrlResponse(@Query("video_id") String str);
    }

    public GetUploadConfigService() {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create("https://ec.snssdk.com/").create(UploadConfigService.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        this.LIZ = (UploadConfigService) objCreate;
    }
}
