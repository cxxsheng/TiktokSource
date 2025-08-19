package com.ss.android.ugc.aweme.im.sdk.chat.location.utils;

import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.im.sdk.chat.location.impoi.IMSearchPoiResponse;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes33.dex */
public interface LocationApi {
    @GET("/aweme/v1/im_communication/poi/search")
    ListenableFuture<IMSearchPoiResponse> searchPoi(@Query("keywords") String str, @Query("lode") String str2, @Query("lade") String str3, @Query("search_type") int i, @Query("page") int i2, @Query("count") int i3, @Query("candidate_loc_base") String str4);
}
