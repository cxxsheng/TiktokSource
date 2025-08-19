package com.bytedance.android.shopping.feed.repository.api;

import X.C0DGQ;
import com.bytedance.android.shopping.feed.model.SaveMoneyCardMarketingInfoResponse;
import com.bytedance.retrofit2.http.GET;
import io.reactivex.Observable;

/* loaded from: classes53.dex */
public interface InnerAdditionalApi {
    public static final C0DGQ LIZ = C0DGQ.LIZ;

    @GET("https://ecom.snssdk.com/marketing/member/marketing_info")
    Observable<SaveMoneyCardMarketingInfoResponse> fetchMarketingMember();
}
