package com.bytedance.im.core.module.http;

/* loaded from: classes37.dex */
public interface HttpCallback {
    void onFailure(Exception exc, String str, String str2, int i);

    void onResponse(HttpResponse httpResponse, String str, String str2, int i);
}
