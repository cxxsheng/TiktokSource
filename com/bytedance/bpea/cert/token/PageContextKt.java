package com.bytedance.bpea.cert.token;

/* loaded from: classes21.dex */
public final class PageContextKt {
    public static final boolean isOutOfDate(PageContext pageContext) {
        if (System.currentTimeMillis() > pageContext.getEndTime()) {
            return true;
        }
        return false;
    }
}
