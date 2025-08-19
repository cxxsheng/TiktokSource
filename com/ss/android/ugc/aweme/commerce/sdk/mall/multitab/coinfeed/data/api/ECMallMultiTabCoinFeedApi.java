package com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.coinfeed.data.api;

import X.C19252510Do;
import com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.coinfeed.data.idl.ECMallMultiTabCoinFeedStruct;
import com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.coinfeed.data.idl.MallCoinFeedReq;
import io.reactivex.Observable;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* loaded from: classes33.dex */
public interface ECMallMultiTabCoinFeedApi {
    public static final C19252510Do LIZ = C19252510Do.LIZ;

    @POST("/ecom/growth/incentive/recommand_tab/feed")
    Observable<ECMallMultiTabCoinFeedStruct> fetchMallCoinFeed(@Body MallCoinFeedReq mallCoinFeedReq);
}
