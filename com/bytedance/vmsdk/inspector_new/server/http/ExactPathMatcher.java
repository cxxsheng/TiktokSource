package com.bytedance.vmsdk.inspector_new.server.http;

/* loaded from: classes40.dex */
public class ExactPathMatcher implements PathMatcher {
    public final String mPath;

    public ExactPathMatcher(String str) {
        this.mPath = str;
    }

    @Override // com.bytedance.vmsdk.inspector_new.server.http.PathMatcher
    public boolean match(String str) {
        return this.mPath.equals(str);
    }
}
