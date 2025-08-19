package com.ss.android.ugc.aweme.commercialize.api.selfhelpads;

import com.google.common.util.concurrent.ListenableFuture;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes45.dex */
public interface SelfHelpAdApi {
    @GET("https://aweme.snssdk.com/aweme/v2/ads/entry/check")
    ListenableFuture<SelfHelpAdCheckResp> checkSelfHelpAdEntrance(@Query("enter_from") String str, @Query("item_id") String str2);
}
