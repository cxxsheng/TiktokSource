package com.ss.android.ugc.gamora.editor.effectsticker.davinci;

import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.http.AddCommonParam;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.HeaderList;
import com.bytedance.retrofit2.http.MaxLength;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.retrofit2.http.Streaming;
import com.bytedance.retrofit2.http.Url;
import com.bytedance.retrofit2.mime.TypedInput;
import java.util.LinkedHashMap;
import java.util.List;
import okhttp3.RequestBody;

/* loaded from: classes3.dex */
public interface ITemplateDavNetworkApi {
    @GET
    @Streaming
    Call<TypedInput> davResourceGet(@AddCommonParam boolean z, @MaxLength int i, @Url String str, @QueryMap(encode = true) LinkedHashMap<String, String> linkedHashMap, @HeaderList List<Header> list);

    @POST
    @Streaming
    Call<TypedInput> davResourcePost(@AddCommonParam boolean z, @MaxLength int i, @Url String str, @Body RequestBody requestBody, @HeaderList List<Header> list);
}
