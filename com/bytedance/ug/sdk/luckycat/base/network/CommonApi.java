package com.bytedance.ug.sdk.luckycat.base.network;

import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.http.AddCommonParam;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.HeaderList;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.retrofit2.http.Url;
import com.bytedance.retrofit2.mime.TypedOutput;
import java.util.List;
import java.util.Map;

/* loaded from: classes19.dex */
public interface CommonApi {
    @GET
    Call<String> getDataForGet(@Url String str, @HeaderList List<Header> list, @AddCommonParam boolean z);

    @POST
    Call<String> getDataForPost(@Url String str, @Body TypedOutput typedOutput);

    @POST
    Call<String> getDataForPost(@Url String str, @Body TypedOutput typedOutput, @HeaderList List<Header> list);

    @POST
    Call<String> getDataForPost(@Url String str, @Body Map<String, String> map);

    @POST
    Call<String> getDataForPost(@Url String str, @QueryMap Map<String, String> map, @Body TypedOutput typedOutput);
}
