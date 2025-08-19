package com.ss.android.ugc.aweme.goldbooster.api;

import X.C1139710feg;
import X.C415420GAn;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;

/* loaded from: classes21.dex */
public interface ILuckAuthAccountRequest {
    @POST("/luckycat/aweme/v1/wallet/bind_alipay_oauth_account")
    Observable<C1139710feg<Object>> getLuckAuthAccount(@Body C415420GAn c415420GAn);
}
