package com.ss.android.ugc.aweme.setting.newprivacylist;

import kotlin.coroutines.Continuation;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes2.dex */
public interface PrivacyListApi {
    @GET("/aweme/v1/user/block/story/list/")
    Object getBlockList(@Query("type") int i, @Query("cursor") long j, @Query("count") int i2, Continuation<? super PrivacyListResponse> continuation);
}
