package com.bytedance.android.shopping.slice.action;

import X.C328040Cml;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.retrofit2.http.Url;
import java.util.Map;

/* loaded from: classes53.dex */
public interface PDPFetchDataApi {
    public static final C328040Cml LIZ = C328040Cml.LIZ;

    @GET
    Call<String> fetchGet(@Url String str, @QueryMap Map<String, String> map);

    @FormUrlEncoded
    @POST
    Call<String> fetchPost(@Url String str, @FieldMap Map<String, String> map);
}
