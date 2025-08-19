package com.ss.android.ecom.pigeon.depend.http;

import com.ss.android.ecom.pigeon.depend.http.dto.PigeonHttpResponse;

/* loaded from: classes19.dex */
public interface IPigeonHttpCallback {
    void onFail(int i, String str, Exception exc);

    void onSuccess(PigeonHttpResponse pigeonHttpResponse);
}
