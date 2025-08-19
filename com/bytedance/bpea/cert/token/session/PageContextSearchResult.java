package com.bytedance.bpea.cert.token.session;

import com.bytedance.bpea.cert.token.PageContext;

/* loaded from: classes21.dex */
public final class PageContextSearchResult {
    public final PageContext context;
    public final String msg;

    public final PageContext getContext() {
        return this.context;
    }

    public final String getMsg() {
        return this.msg;
    }

    public PageContextSearchResult() {
        this(null, "empty msg");
    }

    public PageContextSearchResult(PageContext pageContext, String str) {
        this.context = pageContext;
        this.msg = str;
    }
}
