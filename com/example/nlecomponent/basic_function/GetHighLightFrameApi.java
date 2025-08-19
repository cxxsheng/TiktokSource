package com.example.nlecomponent.basic_function;

import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;
import retrofit2.http.Headers;

/* loaded from: classes19.dex */
public interface GetHighLightFrameApi {
    @Headers({"content-type:multipart/form-data"})
    @POST("/media/api/pic/afr")
    Observable<Object> requestHighLightFrame(@Query("algorithms") String str, @Query("conf") String str2);
}
