package com.bytedance.bdp.netapi.apt.meta.service;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class MetaParams {
    public Map<String, String> LIZ;
    public String LIZIZ;
    public String LIZJ;
    public Map<String, String> headers;
    public String hostUrl;
    public String path;
    public final String queryAppid;
    public String queryEnterfrommerge;
    public String queryEnterposition;
    public String queryEntranceform;
    public String queryIdetoken;
    public String queryLaunchfrom;
    public String queryLocation;
    public String queryMultitestversion;
    public String queryScene;
    public String queryToken;
    public final String queryVersion;

    public MetaParams(String queryVersion, String queryAppid) {
        Intrinsics.checkNotNullParameter(queryVersion, "queryVersion");
        Intrinsics.checkNotNullParameter(queryAppid, "queryAppid");
        this.queryVersion = queryVersion;
        this.queryAppid = queryAppid;
    }
}
