package com.ss.android.ugc.aweme.commerce.sdk.aiguide.api;

import X.C19853712fM;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.ExtraInfo;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Streaming;
import com.bytedance.retrofit2.http.Url;
import com.bytedance.retrofit2.mime.TypedInput;
import okhttp3.RequestBody;

/* loaded from: classes35.dex */
public interface IAIGuideAPI {
    public static final C19853712fM LIZ = C19853712fM.LIZ;

    @POST
    @Streaming
    Call<TypedInput> postStreamBody(@Url String str, @Body RequestBody requestBody, @ExtraInfo Object obj);
}
