package com.ss.android.ugc.aweme.fastbot;

import com.bytedance.retrofit2.Call;
import okhttp3.RequestBody;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* loaded from: classes21.dex */
public interface Upload2CoCoApi {
    @POST("/api/coco/receive_ui_test_activity_callback")
    Call<Object> uploadPageInfo(@Body RequestBody requestBody);
}
