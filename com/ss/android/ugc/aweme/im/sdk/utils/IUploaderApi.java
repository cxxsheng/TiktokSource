package com.ss.android.ugc.aweme.im.sdk.utils;

import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.ExtraInfo;
import com.bytedance.retrofit2.http.Header;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Url;
import com.bytedance.retrofit2.mime.TypedOutput;

/* loaded from: classes3.dex */
public interface IUploaderApi {
    @POST
    Call<String> upload(@Url String str, @Body TypedOutput typedOutput, @ExtraInfo Object obj, @Header("x-tt-request-tag") String str2);

    @POST
    Call<String> upload(@Url String str, @Header("Host") String str2, @Body TypedOutput typedOutput);
}
