package com.ss.android.ugc.aweme.sidebar.component.wallet.api;

import X.C0X5A;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import io.reactivex.Observable;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

/* loaded from: classes14.dex */
public interface SideBarWalletApi {
    public static final C0X5A LIZ = C0X5A.LIZ;

    @FormUrlEncoded
    @POST("/caijing/wallet/core/v1/asset/state/")
    Observable<BaseResponse> updateWalletAssetState(@Field("is_show") boolean z);
}
