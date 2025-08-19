package com.bytedance.ug.sdk.luckydog.api.task.resource;

import X.C151X;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import com.google.gson.JsonObject;
import java.util.Map;

/* loaded from: classes2.dex */
public interface ILuckyDogResourceRequestApi {
    @POST("/luckycat/activity/i/api/v:version/resource/gcall/launch/")
    Call<C151X<JsonObject>> getResourceLaunch(@Body Map<String, Object> map);
}
