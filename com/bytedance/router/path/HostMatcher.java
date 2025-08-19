package com.bytedance.router.path;

/* loaded from: classes41.dex */
public class HostMatcher implements IMatcher {
    public final String matchHost;

    public HostMatcher(String str) {
        this.matchHost = str;
    }

    @Override // com.bytedance.router.path.IMatcher
    public boolean match(String str) {
        if (str == null) {
            if (this.matchHost == null) {
                return true;
            }
            return false;
        }
        return str.equals(this.matchHost);
    }
}
