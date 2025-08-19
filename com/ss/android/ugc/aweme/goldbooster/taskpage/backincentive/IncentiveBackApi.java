package com.ss.android.ugc.aweme.goldbooster.taskpage.backincentive;

import X.C052Y;
import X.C1109760esN;
import X.C383001Ub;
import io.reactivex.Single;
import retrofit2.http.GET;

/* loaded from: classes19.dex */
public interface IncentiveBackApi {
    public static final C1109760esN LIZ = C1109760esN.LIZ;

    @GET("/aweme/ughun/incentive/retain")
    Single<C383001Ub<C052Y>> getIncentiveBackContent();
}
