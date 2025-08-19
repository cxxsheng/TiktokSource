package com.bytedance.locallife.aweme.groupon.basicmodule.bytesync.msgupload.api;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.retrofit2.Call;
import com.ss.android.constants.CommonConstants;
import java.util.Map;
import okhttp3.RequestBody;
import retrofit2.http.Body;
import retrofit2.http.POST;
import retrofit2.http.QueryMap;

/* loaded from: classes13.dex */
public final class MsgUploadApi {
    public static final IMsgUploadRetrofitApi LIZ = (IMsgUploadRetrofitApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(CommonConstants.LIZIZ).create(IMsgUploadRetrofitApi.class);

    /* loaded from: classes6.dex */
    public interface IMsgUploadRetrofitApi {
        @POST("/aweme/v1/life/mall/impression/")
        Call<UploadResponse> newUpload(@Body RequestBody requestBody, @QueryMap Map<String, Object> map);

        @POST("/aweme/v1/life/reach/impression")
        Call<UploadResponse> upload(@Body RequestBody requestBody);
    }
}
