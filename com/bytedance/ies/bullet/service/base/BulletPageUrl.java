package com.bytedance.ies.bullet.service.base;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class BulletPageUrl {
    public final String url;

    public final String getUrl() {
        return this.url;
    }

    public BulletPageUrl(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.url = url;
    }
}
