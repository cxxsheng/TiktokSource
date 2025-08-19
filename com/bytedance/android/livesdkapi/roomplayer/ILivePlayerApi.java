package com.bytedance.android.livesdkapi.roomplayer;

import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.HeaderMap;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Url;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.retrofit2.mime.TypedInput;
import java.util.Map;

/* loaded from: classes3.dex */
public interface ILivePlayerApi {
    @GET
    Call<TypedInput> get(@Url String str, @HeaderMap Map<String, String> map);

    @POST
    Call<TypedInput> post(@Url String str, @Body TypedByteArray typedByteArray, @HeaderMap Map<String, String> map);
}
