package com.ss.android.ugc.aweme.profile.tab.api;

import X.C084A;
import kotlin.coroutines.Continuation;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes45.dex */
public interface CollectAwemeRepo {
    @GET("/aweme/v1/aweme/cancel/collect/multi/")
    Object cancelCollect(@Query("aweme_ids") String str, @Query("aweme_type_map") String str2, Continuation<? super C084A> continuation);
}
