package com.ss.android.ugc.aweme.trade.goods.net.dynamic;

import X.C1908590zeo;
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
    public static final C1908590zeo LIZ = C1908590zeo.LIZ;

    @GET
    Single<Object> getDynamicApiData(@Url String str, @QueryMap Map<String, String> map);

    @Headers({"Content-Type:application/json; charset=utf-8"})
    @POST
    Single<Object> postDynamicApiData(@Url String str, @Body TypedOutput typedOutput);

    @Headers({"Content-Type:application/json; charset=utf-8"})
    @POST
    Single<Object> postDynamicApiData(@Url String str, @Body RequestBody requestBody);
}
