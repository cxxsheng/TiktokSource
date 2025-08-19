package com.ss.android.ugc.aweme.commerce.sdk.feed.hybrid.api;

import X.C1030830cp4;
import X.C1047030dFC;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes18.dex */
public interface CommonPackApi {
    public static final C1047030dFC LIZ = C1047030dFC.LIZ;

    @GET("/aweme/v2/commerce/common/pack")
    Observable<C1030830cp4> requestData(@Query("scene_id") String str, @Query("block_name") String str2, @Query("page_name") String str3, @Query("ids") String str4);
}
