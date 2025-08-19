package com.ss.android.ugc.aweme.effectplatform;

import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Streaming;
import com.bytedance.retrofit2.mime.TypedInput;

/* loaded from: classes53.dex */
public interface EffectClickNetworkAPI {
    @GET
    @Streaming
    Call<TypedInput> createGetRequest();
}
