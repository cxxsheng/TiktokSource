package com.ss.android.ugc.aweme.goldbooster.api;

import X.C1139710feg;
import com.bytedance.retrofit2.http.GET;
import io.reactivex.Observable;

/* loaded from: classes.dex */
public interface IDyliteBackIncentiveTaskApi {
    @GET("/luckycat/aweme/v1/widget/exit_retain")
    Observable<C1139710feg<Object>> getIncentiveTaskContent();
}
