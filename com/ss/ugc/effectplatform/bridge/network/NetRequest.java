package com.ss.ugc.effectplatform.bridge.network;

import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class NetRequest {
    public final List<String> LIZ;
    public final Map<String, Object> LIZIZ;
    public final Map<String, Object> bodyParams;
    public final String contentType;
    public final Map<String, String> headers;
    public final HTTPMethod method;
    public final String url;
    public final boolean useCommParam;

    public NetRequest() {
        throw null;
    }

    public final Map<String, Object> getBodyParams() {
        return this.bodyParams;
    }

    public final String getContentType() {
        return this.contentType;
    }

    public final Map<String, String> getHeaders() {
        return this.headers;
    }

    public final HTTPMethod getMethod() {
        return this.method;
    }

    public final String getUrl() {
        return this.url;
    }

    public final boolean getUseCommParam() {
        return this.useCommParam;
    }

    public NetRequest(String url, List list, HTTPMethod method, Map map, Map map2, String contentType, Map map3, int i) {
        boolean z;
        list = (i & 2) != 0 ? null : list;
        method = (i & 4) != 0 ? HTTPMethod.GET : method;
        map = (i & 8) != 0 ? null : map;
        map2 = (i & 16) != 0 ? null : map2;
        contentType = (i & 32) != 0 ? "application/x-www-form-urlencoded" : contentType;
        if ((i & 64) != 0) {
            z = true;
        } else {
            z = false;
        }
        map3 = (i & 128) != 0 ? null : map3;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        this.url = url;
        this.LIZ = list;
        this.method = method;
        this.headers = map;
        this.bodyParams = map2;
        this.contentType = contentType;
        this.useCommParam = z;
        this.LIZIZ = map3;
    }
}
