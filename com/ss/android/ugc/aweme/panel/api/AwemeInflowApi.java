package com.ss.android.ugc.aweme.panel.api;

import X.C2125108Ec;
import X.C939300aRR;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes22.dex */
public interface AwemeInflowApi {
    public static final C939300aRR LIZ = C939300aRR.LIZ;

    @GET("/aweme/v1/schema/inflow/")
    Observable<C2125108Ec> getAwemeInflowSchema(@Query("inflow_type") int i, @Query("material") String str, @Query("activity_mob_map") String str2, @Query("extra_info") String str3);
}
