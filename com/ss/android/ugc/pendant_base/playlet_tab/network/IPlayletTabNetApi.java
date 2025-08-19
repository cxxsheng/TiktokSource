package com.ss.android.ugc.pendant_base.playlet_tab.network;

import X.C943390aY2;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.Headers;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Url;
import io.reactivex.Observable;
import okhttp3.RequestBody;

/* loaded from: classes16.dex */
public interface IPlayletTabNetApi {
    @Headers({"Content-Type:application/json; charset=utf-8"})
    @POST
    Observable<C943390aY2> getPlayletTabTaskInfo(@Url String str, @Body RequestBody requestBody);
}
