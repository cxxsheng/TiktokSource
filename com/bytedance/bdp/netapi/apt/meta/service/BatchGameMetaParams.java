package com.bytedance.bdp.netapi.apt.meta.service;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class BatchGameMetaParams {
    public final String LIZ;
    public final String LIZIZ;

    public BatchGameMetaParams(String queryVersion, String queryAppidList) {
        Intrinsics.checkNotNullParameter(queryVersion, "queryVersion");
        Intrinsics.checkNotNullParameter(queryAppidList, "queryAppidList");
        this.LIZ = queryVersion;
        this.LIZIZ = queryAppidList;
    }
}
