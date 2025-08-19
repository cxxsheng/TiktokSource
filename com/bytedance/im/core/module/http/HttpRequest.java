package com.bytedance.im.core.module.http;

import com.bytedance.im.core.proto.Request;
import java.util.Map;

/* loaded from: classes37.dex */
public final class HttpRequest {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public byte[] LIZLLL;
    public Request LJ;
    public String LJFF;
    public Map<String, String> LJI;
    public Map<String, String> LJII;

    public static class Builder {
        public final HttpRequest LIZ = new HttpRequest();
    }

    public HttpRequest() {
    }

    public byte[] getData() {
        return this.LIZLLL;
    }

    public String getMediaType() {
        return this.LIZJ;
    }

    public String getPath() {
        return this.LIZIZ;
    }

    public String getUrl() {
        return this.LIZ;
    }
}
