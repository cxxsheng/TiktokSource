package com.ss.android.ugc.aweme.slide.api;

import X.C854060XVp;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes14.dex */
public interface WalletSubApi {
    public static final C854060XVp LIZ = C854060XVp.LIZ;

    @GET("/caijing/wallet_api/get_wallet_sub_title/")
    Observable<WalletSubInfoRes> getWalletSubInfo(@Query("sub_title_location") String str, @Query("user_mode") int i);

    @GET("/caijing/wallet/core/v1/entrance/personal_sidebar/sub_title/")
    Observable<WalletSubInfoRes> getWalletSubInfoNew(@Query("sub_title_location") String str, @Query("user_mode") int i);
}
