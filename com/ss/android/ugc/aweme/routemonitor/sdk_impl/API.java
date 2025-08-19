package com.ss.android.ugc.aweme.routemonitor.sdk_impl;

import com.google.gson.JsonObject;
import kotlin.coroutines.Continuation;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* loaded from: classes45.dex */
public interface API {
    @POST("/api/check_launch_params")
    Object checkParams(@Body JsonObject jsonObject, Continuation<Object> continuation);
}
