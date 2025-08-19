package com.bytedance.router.path;

import android.text.TextUtils;

/* loaded from: classes41.dex */
public class PathSegmentMatcher implements IDynamicMatcher {
    public final String dynamicKey;
    public final boolean isDynamicSegment;
    public final String matchPathSegment;

    @Override // com.bytedance.router.path.IDynamicMatcher
    public String getKey() {
        return this.dynamicKey;
    }

    @Override // com.bytedance.router.path.IDynamicMatcher
    public boolean isDynamic() {
        return this.isDynamicSegment;
    }

    public PathSegmentMatcher(String str) {
        this.matchPathSegment = str;
        this.isDynamicSegment = isDynamicSegment(str);
        this.dynamicKey = parseDynamicKey(str);
    }

    private boolean isDynamicSegment(String str) {
        if (str.startsWith("{") && str.endsWith("}")) {
            return true;
        }
        return false;
    }

    private String parseDynamicKey(String str) {
        if (TextUtils.isEmpty(str) || !this.isDynamicSegment) {
            return null;
        }
        return str.substring(1, str.length() - 1);
    }

    @Override // com.bytedance.router.path.IMatcher
    public boolean match(String str) {
        if (str == null) {
            if (this.matchPathSegment == null) {
                return true;
            }
            return false;
        }
        if (this.isDynamicSegment) {
            return true;
        }
        return str.equals(this.matchPathSegment);
    }
}
