package com.ss.android.ugc.aweme.welfare.api;

import X.C1104570ek0;
import X.C898803Wl;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.Header;
import com.bytedance.retrofit2.http.POST;
import com.ss.android.ugc.aweme.welfare.model.WelfareSunlightResponse;
import io.reactivex.Observable;

/* loaded from: classes19.dex */
public interface WelfareSunlightApi {
    public static final C1104570ek0 LIZ = C1104570ek0.LIZ;

    @POST("/v3/video/task/finish/report")
    Observable<WelfareSunlightResponse> uploadSunlightValue(@Header("Welfare-Session") String str, @Body C898803Wl c898803Wl);
}
