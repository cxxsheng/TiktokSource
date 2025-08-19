package com.bytedance.bdp.netapi.apt.meta.service;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class LiveMetaParams {
    public String hostUrl;
    public String path;
    public final String queryAppid;
    public String queryToken;
    public final String queryVersion;

    public LiveMetaParams(String queryVersion, String queryAppid) {
        Intrinsics.checkNotNullParameter(queryVersion, "queryVersion");
        Intrinsics.checkNotNullParameter(queryAppid, "queryAppid");
        this.queryVersion = queryVersion;
        this.queryAppid = queryAppid;
    }
}
