package com.bytedance.android.shopping.anchorv3.auction.data.remote;

import X.C104B;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes33.dex */
public interface AuctionApi {
    public static final C104B LIZ = C104B.LIZ;

    @GET("/aweme/v2/shop/promotion/auction/hisrecord/")
    Observable<AuctionOfferRecordsResponse> getAuctionOfferRecords(@Query("auction_id") String str, @Query("offset") String str2, @Query("meta_param") String str3);
}
