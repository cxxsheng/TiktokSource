package com.ss.android.ugc.aweme.dylite_homepage_setting.net;

import X.C943370aY0;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.Headers;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Url;
import io.reactivex.Observable;
import okhttp3.RequestBody;

/* loaded from: classes16.dex */
public interface LuckyBagPositionApi {
    @Headers({"Content-Type:application/json; charset=utf-8"})
    @POST
    Observable<C943370aY0> doPost(@Url String str, @Body RequestBody requestBody);
}
