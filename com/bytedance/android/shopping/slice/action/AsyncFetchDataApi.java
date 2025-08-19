package com.bytedance.android.shopping.slice.action;

import X.C329070CoQ;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.retrofit2.http.Url;
import java.util.Map;

/* loaded from: classes53.dex */
public interface AsyncFetchDataApi {
    public static final C329070CoQ LIZ = C329070CoQ.LIZ;

    @GET
    Call<String> fetchGet(@Url String str, @QueryMap Map<String, String> map);

    @POST
    Call<String> fetchPost(@Url String str, @QueryMap Map<String, String> map);
}
