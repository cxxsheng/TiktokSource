package com.ss.android.ugc.pendant_base.playlet_incentive;

import X.C963490b4S;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.Headers;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Url;
import io.reactivex.Observable;
import okhttp3.RequestBody;

/* loaded from: classes19.dex */
public interface IPlayletIncentiveNetApi {
    @Headers({"Content-Type:application/json; charset=utf-8"})
    @POST
    Observable<C963490b4S> getPlayletIncentivePendantInfo(@Url String str, @Body RequestBody requestBody);
}
