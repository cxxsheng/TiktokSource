package com.bytedance.ies.ugc.aweme.commercialize.splash.api;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Header;
import com.bytedance.retrofit2.http.MaxLength;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.retrofit2.http.ServiceType;
import com.bytedance.retrofit2.http.Url;
import com.bytedance.retrofit2.mime.TypedOutput;
import java.util.Map;

/* loaded from: classes21.dex */
public interface SplashAdApi {
    public static final String LIZ;

    @ServiceType("vas_ad_track")
    @GET
    Call<String> executeGet(@MaxLength int i, @Url String str, @Header("User-Agent") String str2);

    @GET
    Call<String> executeGet(@Url String str, @QueryMap Map<String, String> map, @Header("x-tt-request-tag") String str2);

    @GET
    Call<String> executeGetWithTag(@MaxLength int i, @Url String str, @Header("x-tt-request-tag") String str2);

    @POST
    Call<String> executePost(@MaxLength int i, @Url String str, @Body TypedOutput typedOutput, @Header("x-tt-request-tag") String str2);

    @FormUrlEncoded
    @POST
    Call<String> executePost(@MaxLength int i, @Url String str, @Field("ad_status") String str2, @Header("x-tt-request-tag") String str3);

    @FormUrlEncoded
    @POST
    Call<String> executePost(@MaxLength int i, @Url String str, @FieldMap Map<String, String> map, @Header("x-tt-request-tag") String str2);

    static {
        String str = AppContextManager.getApiHost().API_HOST_I_SNSSDK;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(str);
        LIZ = StringBuilderCache.release(sb);
    }
}
