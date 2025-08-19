package com.bytedance.android.livesdk.livematrix;

import X.C2430209Xl;
import X.C941030aUE;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes34.dex */
public interface LiveMatrixApi {
    @GET("/webcast/linkmic_audience/live_matrix/check_entrance/")
    Observable<C941030aUE<C2430209Xl>> checkLiveMatrixEntrance();

    @GET("/webcast/linkmic_audience/live_matrix/join/")
    Observable<C941030aUE<Object>> joinLiveMatrix(@Query("invite_token") String str);
}
