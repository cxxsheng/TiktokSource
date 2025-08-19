package com.ss.android.ugc.aweme.teen.host;

import X.C1324450kSe;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.teen.api.responsebean.SidebarTakeCashEntranceResponse;
import io.reactivex.Observable;

/* loaded from: classes22.dex */
public interface TeenWalletApi {
    public static final C1324450kSe LIZ = C1324450kSe.LIZ;

    @GET("/webcast/wallet_api/sidebar_entrance")
    Observable<SidebarTakeCashEntranceResponse> getTeenCashOutInfo(@Query("user_mode") int i);
}
