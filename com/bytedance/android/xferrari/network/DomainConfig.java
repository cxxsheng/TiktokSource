package com.bytedance.android.xferrari.network;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class DomainConfig {
    public final String domain;
    public final boolean isHttp;

    public final String getDomain() {
        return this.domain;
    }

    public final boolean isHttp() {
        return this.isHttp;
    }

    public DomainConfig(boolean z, String domain) {
        Intrinsics.checkNotNullParameter(domain, "domain");
        this.isHttp = z;
        this.domain = domain;
    }
}
