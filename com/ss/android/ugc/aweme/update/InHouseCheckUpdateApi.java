package com.ss.android.ugc.aweme.update;

import com.google.gson.JsonObject;
import retrofit2.Call;
import retrofit2.http.GET;

/* loaded from: classes27.dex */
public interface InHouseCheckUpdateApi {
    @GET("/beta_check/v1")
    Call<JsonObject> getInHouseVersionUpdateInfo();
}
