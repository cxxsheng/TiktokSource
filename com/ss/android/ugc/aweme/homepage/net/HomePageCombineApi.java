package com.ss.android.ugc.aweme.homepage.net;

import X.C0XPR;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.Header;
import com.bytedance.retrofit2.http.POST;
import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: classes14.dex */
public final class HomePageCombineApi {
    public static final /* synthetic */ int LIZ = 0;

    public interface Api {
        @POST("/aweme/homepage/combine/")
        ListenableFuture<String> postHomepageCombineData(@Header("x-tt-request-tag") String str, @Body C0XPR c0xpr);
    }
}
