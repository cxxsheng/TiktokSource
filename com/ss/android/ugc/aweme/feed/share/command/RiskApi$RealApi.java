package com.ss.android.ugc.aweme.feed.share.command;

import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.feed.share.bean.RiskUrl;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes2.dex */
public interface RiskApi$RealApi {
    @GET("/aweme/v2/risk/url/")
    ListenableFuture<RiskUrl> getRiskUrlModel(@Query("request_url") String str);
}
