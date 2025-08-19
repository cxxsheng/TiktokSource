package com.ss.android.ugc.aweme.xigua.lvideopay;

import kotlin.coroutines.Continuation;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes45.dex */
public interface ILVideoPayDiversionAPI {
    @GET("/aweme/v1/long/video/xigua_guide/pay")
    Object querySinglePayDiversion(@Query("album_id") String str, @Query("episode_id") String str2, Continuation<Object> continuation);
}
