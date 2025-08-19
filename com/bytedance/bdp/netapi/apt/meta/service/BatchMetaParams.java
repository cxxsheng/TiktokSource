package com.bytedance.bdp.netapi.apt.meta.service;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class BatchMetaParams {
    public final String LIZ;
    public final String LIZIZ;
    public Map<String, String> headers;
    public String hostUrl;
    public String path;

    public BatchMetaParams(String queryVersion, String queryAppidList) {
        Intrinsics.checkNotNullParameter(queryVersion, "queryVersion");
        Intrinsics.checkNotNullParameter(queryAppidList, "queryAppidList");
        this.LIZ = queryVersion;
        this.LIZIZ = queryAppidList;
    }
}
