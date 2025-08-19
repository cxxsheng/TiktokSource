package com.bytedance.android.livesdk.test.network;

import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.retrofit2.http.Url;
import io.reactivex.Observable;
import java.util.Map;
import okhttp3.RequestBody;

/* loaded from: classes53.dex */
public interface IHttpApi {
    @GET
    Observable<String> get(@Url String str);

    @GET
    Observable<String> get(@Url String str, @QueryMap Map<String, String> map);

    @POST
    Observable<String> post(@Url String str);

    @POST
    Observable<String> post(@Url String str, @Body RequestBody requestBody);
}
