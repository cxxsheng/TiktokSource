package com.ss.android.ugc.gamora.editor.nle.http;

import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.AddCommonParam;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.HeaderMap;
import com.bytedance.retrofit2.http.MaxLength;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.retrofit2.http.Url;
import com.bytedance.retrofit2.mime.TypedInput;
import java.util.Map;
import okhttp3.RequestBody;

/* loaded from: classes3.dex */
public interface NLERequestApi {
    @GET
    Call<TypedInput> doGet(@AddCommonParam boolean z, @MaxLength int i, @Url String str, @QueryMap(encode = true) Map<String, String> map, @HeaderMap Map<String, String> map2);

    @POST
    Call<TypedInput> postBody(@MaxLength int i, @Url String str, @Body RequestBody requestBody, @HeaderMap Map<String, String> map);
}
