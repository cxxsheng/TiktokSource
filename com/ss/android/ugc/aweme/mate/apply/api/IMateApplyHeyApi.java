package com.ss.android.ugc.aweme.mate.apply.api;

import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import kotlin.coroutines.Continuation;

/* loaded from: classes54.dex */
public interface IMateApplyHeyApi {
    @GET("/aweme/v1/mate/apply/hey/stats/")
    Object reportSayHello(@Query("mate_apply_id") String str, Continuation<? super BaseResponse> continuation);
}
