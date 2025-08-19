package com.ss.android.ugc.aweme.covode.upload;

import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.Headers;
import com.bytedance.retrofit2.http.POST;
import okhttp3.RequestBody;

/* loaded from: classes21.dex */
public interface RecordUploadService {
    @Headers({"Content-Type: application/json"})
    @POST("/api/v1/session/code_coloring_report")
    Call<UploadResponse> uploadFile(@Body RequestBody requestBody);
}
