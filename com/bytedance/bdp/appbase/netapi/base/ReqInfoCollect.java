package com.bytedance.bdp.appbase.netapi.base;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class ReqInfoCollect {
    public final String apiName;
    public int connectDuration;
    public long createTime;
    public int dnsDuration;
    public int estimateNetLevel;
    public String host;
    public int httpClientType;
    public boolean isCancel;
    public String method;
    public int metricDuration;
    public boolean netAvailable;
    public Integer netCode;
    public String netLib;
    public String netMsg;
    public String netType;
    public String path;
    public String postData;
    public String protocol;
    public Map<String, String> queries;
    public Integer quicRaceResult;
    public int receiveDuration;
    public String redirectUrl;
    public Map<String, String> reqHeaders;
    public Map<String, String> respHeaders;
    public String respResult;
    public String scheme;
    public int sendDuration;
    public boolean socketReused;
    public int sslDuration;
    public long startUpTime;
    public Integer throughputKbps;
    public String trace;
    public String url;
    public int waitDuration;
    public String xTTLogId;

    public ReqInfoCollect(String apiName) {
        Intrinsics.checkNotNullParameter(apiName, "apiName");
        this.apiName = apiName;
        this.netLib = "unknown";
        this.netType = "unknown";
        this.netAvailable = true;
        this.httpClientType = -1;
    }
}
