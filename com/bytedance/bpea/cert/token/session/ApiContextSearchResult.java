package com.bytedance.bpea.cert.token.session;

import com.bytedance.bpea.cert.token.ApiContext;

/* loaded from: classes21.dex */
public final class ApiContextSearchResult {
    public final ApiContext context;
    public final String msg;

    public final ApiContext getContext() {
        return this.context;
    }

    public final String getMsg() {
        return this.msg;
    }

    public ApiContextSearchResult() {
        this(null, "empty msg");
    }

    public ApiContextSearchResult(ApiContext apiContext, String str) {
        this.context = apiContext;
        this.msg = str;
    }
}
