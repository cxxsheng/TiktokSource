package com.bytedance.imc.resource.utils;

import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import okhttp3.RequestBody;

/* loaded from: classes6.dex */
public interface IMCResourceService {
    @POST("/api/v2/resource/asset-sdk")
    Call<String> onRequestResourceFromResourceId(@Body RequestBody requestBody);
}
