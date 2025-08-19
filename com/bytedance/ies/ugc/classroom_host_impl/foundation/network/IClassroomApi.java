package com.bytedance.ies.ugc.classroom_host_impl.foundation.network;

import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.retrofit2.mime.TypedInput;
import java.util.Map;
import retrofit2.http.GET;
import retrofit2.http.HeaderMap;
import retrofit2.http.POST;
import retrofit2.http.Url;

/* loaded from: classes32.dex */
public interface IClassroomApi {
    @GET
    Call<TypedInput> get(@Url String str, @HeaderMap Map<String, String> map);

    @POST
    Call<TypedInput> post(@Url String str, @Body TypedByteArray typedByteArray, @HeaderMap Map<String, String> map);
}
