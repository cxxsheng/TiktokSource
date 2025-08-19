package com.ss.android.ugc.aweme.face2face.v2.api;

import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.face2face.v2.api.model.InstantShareResponse;
import kotlin.coroutines.Continuation;

/* loaded from: classes45.dex */
public interface IInstantShareApi {
    @GET("/aweme/v2/instant-share/apply/")
    Object apply(@Query("obj_type") int i, @Query("obj_id") String str, @Query("uid") String str2, Continuation<? super InstantShareResponse> continuation);

    @GET("/aweme/v2/instant-share/cancel/")
    Object cancel(@Query("share_id") String str, Continuation<? super InstantShareResponse> continuation);

    @GET("/aweme/v2/instant-share/reply/")
    Object reply(@Query("share_id") String str, @Query("reply_opt") int i, Continuation<? super InstantShareResponse> continuation);
}
