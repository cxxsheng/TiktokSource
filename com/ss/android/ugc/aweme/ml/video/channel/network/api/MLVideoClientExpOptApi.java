package com.ss.android.ugc.aweme.ml.video.channel.network.api;

import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.ExtraInfo;
import retrofit2.http.GET;

/* loaded from: classes18.dex */
public interface MLVideoClientExpOptApi {
    @GET("android_test.json")
    Call<Object> getExpFromTOS(@ExtraInfo Object obj);
}
