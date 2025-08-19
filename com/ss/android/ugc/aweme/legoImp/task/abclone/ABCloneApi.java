package com.ss.android.ugc.aweme.legoImp.task.abclone;

import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import okhttp3.RequestBody;

/* loaded from: classes16.dex */
public interface ABCloneApi {
    @POST("/aweme/v1/config/clone/invoke/updateTask/")
    Call<ABCloneResponse> upload(@Body RequestBody requestBody);
}
