package com.ss.android.ugc.aweme.teen.host;

import X.C1324440kSd;
import com.bytedance.retrofit2.http.GET;
import com.ss.android.ugc.aweme.teen.api.responsebean.SidebarBalanceEntranceResponse;
import io.reactivex.Observable;

/* loaded from: classes22.dex */
public interface TeenGoldBalanceApi {
    public static final C1324440kSd LIZ = C1324440kSd.LIZ;

    @GET("/luckycat/aweme/v1/wallet/sidebar_take_cash_entrance")
    Observable<SidebarBalanceEntranceResponse> getTeenGoldPermissionInfo();
}
