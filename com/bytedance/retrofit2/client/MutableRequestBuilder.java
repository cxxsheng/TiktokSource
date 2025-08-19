package com.bytedance.retrofit2.client;

import com.bytedance.retrofit2.client.Request;
import okhttp3.RequestBody;

/* loaded from: classes21.dex */
public final class MutableRequestBuilder {
    public void setBuilderRequestBody(Request.Builder builder, RequestBody requestBody) {
        builder.requestBody = requestBody;
    }
}
