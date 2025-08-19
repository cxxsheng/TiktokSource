package com.ss.android.ugc.aweme.bullet.business;

import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Url;
import com.google.gson.JsonObject;

/* loaded from: classes2.dex */
public interface PassBackApi {
    @POST
    Call<String> executePost(@Url String str, @Body JsonObject jsonObject);
}
