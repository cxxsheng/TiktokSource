package com.ss.android.ugc.aweme.goldbooster.api;

import X.C025W;
import X.C21029085o;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;

/* loaded from: classes21.dex */
public interface ILuckAutoWithDraw {
    @POST("/luckycat/aweme/v1/wallet/auto_withdraw")
    Observable<C21029085o> getLuckAutoWithDraw(@Body C025W c025w);
}
