package com.bytedance.android.shopping.store.tabkit.ssr;

import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.HeaderMap;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.retrofit2.http.Streaming;
import com.bytedance.retrofit2.http.Url;
import com.bytedance.retrofit2.mime.TypedInput;
import java.util.Map;

/* loaded from: classes2.dex */
public interface SSRApiStream {
    @POST
    @Streaming
    Call<TypedInput> post(@Url String str, @QueryMap Map<String, String> map, @HeaderMap Map<String, String> map2, @Body SSRRequestBody sSRRequestBody);
}
