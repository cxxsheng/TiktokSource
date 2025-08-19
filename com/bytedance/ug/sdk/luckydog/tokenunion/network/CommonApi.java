package com.bytedance.ug.sdk.luckydog.tokenunion.network;

import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.HeaderList;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Url;
import java.util.List;
import java.util.Map;

/* loaded from: classes53.dex */
public interface CommonApi {
    @POST
    Call<String> getDataForPost(@Url String str, @Body Map<String, String> map, @HeaderList List<Header> list);
}
