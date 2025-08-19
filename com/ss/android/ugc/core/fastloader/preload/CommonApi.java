package com.ss.android.ugc.core.fastloader.preload;

import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.HeaderList;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.retrofit2.http.Streaming;
import com.bytedance.retrofit2.http.Url;
import com.bytedance.retrofit2.mime.TypedInput;
import java.util.List;
import java.util.Map;

/* loaded from: classes53.dex */
public interface CommonApi {
    @GET
    @Streaming
    Call<TypedInput> doGet(@Url String str, @QueryMap Map<String, String> map, @HeaderList List<Header> list);

    @FormUrlEncoded
    @POST
    @Streaming
    Call<TypedInput> doPost(@Url String str, @FieldMap Map<String, String> map, @HeaderList List<Header> list);
}
