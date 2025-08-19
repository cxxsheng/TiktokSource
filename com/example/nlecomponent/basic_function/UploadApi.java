package com.example.nlecomponent.basic_function;

import X.C19928712rS;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import com.google.gson.JsonObject;
import io.reactivex.Observable;

/* loaded from: classes8.dex */
public interface UploadApi {
    @POST("/material/resource/api/ugc_video_template/token")
    Observable<C19928712rS> requestToken(@Body JsonObject jsonObject);
}
