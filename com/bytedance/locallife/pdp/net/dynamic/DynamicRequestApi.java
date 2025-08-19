package com.bytedance.locallife.pdp.net.dynamic;

import X.C1908310zeM;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.mime.TypedOutput;
import io.reactivex.Single;
import java.util.Map;
import okhttp3.RequestBody;
import retrofit2.http.GET;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.QueryMap;
import retrofit2.http.Url;

/* loaded from: classes38.dex */
public interface DynamicRequestApi {
    public static final C1908310zeM LIZ = C1908310zeM.LIZ;

    @GET
    Single<Object> getDynamicApiData(@Url String str, @QueryMap Map<String, String> map);

    @Headers({"Content-Type:application/json; charset=utf-8"})
    @POST
    Single<Object> postDynamicApiData(@Url String str, @Body TypedOutput typedOutput);

    @Headers({"Content-Type:application/json; charset=utf-8"})
    @POST
    Single<Object> postDynamicApiData(@Url String str, @Body RequestBody requestBody);
}
