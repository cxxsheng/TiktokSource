package com.bytedance.android.shopping.store.hybrid.jsbcheck;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public final class JSB {
    public int invocationCount;
    public String securityConfigVersion;
    public final List<SecurityIntercept> securityIntercept = new ArrayList();

    public final int getInvocationCount() {
        return this.invocationCount;
    }

    public final String getSecurityConfigVersion() {
        return this.securityConfigVersion;
    }

    public final List<SecurityIntercept> getSecurityIntercept() {
        return this.securityIntercept;
    }

    public final void setInvocationCount(int i) {
        this.invocationCount = i;
    }

    public final void setSecurityConfigVersion(String str) {
        this.securityConfigVersion = str;
    }
}
