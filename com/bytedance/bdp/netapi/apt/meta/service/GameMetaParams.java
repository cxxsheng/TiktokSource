package com.bytedance.bdp.netapi.apt.meta.service;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class GameMetaParams {
    public final String LIZ;
    public final String LIZIZ;
    public String LIZJ;
    public long connectTimeOutMs;
    public Map<String, String> headers;
    public String hostUrl;
    public String path;
    public String queryIdetoken;
    public String queryToken;
    public long readTimeOutMs;
    public long writeTimeOutMs;

    public GameMetaParams(String queryVersion, String queryAppid) {
        Intrinsics.checkNotNullParameter(queryVersion, "queryVersion");
        Intrinsics.checkNotNullParameter(queryAppid, "queryAppid");
        this.LIZ = queryVersion;
        this.LIZIZ = queryAppid;
        this.writeTimeOutMs = 6000L;
        this.readTimeOutMs = 6000L;
        this.connectTimeOutMs = 6000L;
    }
}
