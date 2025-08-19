package com.ss.android.ugc.flow.impl.auth;

import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.ExtraInfo;
import com.bytedance.retrofit2.http.HeaderMap;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.retrofit2.http.Url;
import com.bytedance.retrofit2.mime.TypedOutput;
import java.util.Map;

/* loaded from: classes3.dex */
public interface CommonApi {
    @POST
    Call<String> doPost(@Url String str, @QueryMap Map<String, String> map, @Body TypedOutput typedOutput, @HeaderMap Map<String, String> map2, @ExtraInfo Object obj);
}
