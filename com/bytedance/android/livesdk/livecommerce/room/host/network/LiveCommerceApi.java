package com.bytedance.android.livesdk.livecommerce.room.host.network;

import X.C19884112kG;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.HeaderMap;
import com.bytedance.retrofit2.http.Multipart;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Part;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.retrofit2.http.Url;
import java.util.Map;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;

/* loaded from: classes35.dex */
public interface LiveCommerceApi {
    public static final C19884112kG LIZ = C19884112kG.LIZ;

    @GET
    Call<String> get(@Url String str, @QueryMap Map<String, String> map);

    @GET
    Call<String> getWithCustomHeader(@Url String str, @QueryMap Map<String, String> map, @HeaderMap Map<String, String> map2);

    @FormUrlEncoded
    @POST
    Call<String> post(@Url String str, @FieldMap Map<String, String> map);

    @POST
    Call<String> postBody(@Url String str, @Body RequestBody requestBody);

    @Multipart
    @POST
    Call<String> postMultipart(@Url String str, @QueryMap Map<String, String> map, @Part MultipartBody.Part part);

    @Multipart
    @POST
    Call<String> postMultipartWithHeader(@Url String str, @QueryMap Map<String, String> map, @Part MultipartBody.Part part, @HeaderMap Map<String, String> map2);

    @FormUrlEncoded
    @POST
    Call<String> postWithCustomHeader(@Url String str, @FieldMap Map<String, String> map, @HeaderMap Map<String, String> map2);
}
