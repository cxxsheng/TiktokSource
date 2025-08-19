package com.bytedance.im.core.module.http;

import com.bytedance.im.core.proto.Response;

/* loaded from: classes37.dex */
public final class HttpResponse {
    public int LIZ;
    public String LIZIZ;
    public byte[] LIZJ;
    public Response LIZLLL;

    public static class Builder {
        public final HttpResponse LIZ = new HttpResponse();

        public HttpResponse build() {
            return this.LIZ;
        }

        public Builder code(int i) {
            this.LIZ.LIZ = i;
            return this;
        }

        public Builder data(byte[] bArr) {
            this.LIZ.LIZJ = bArr;
            return this;
        }

        public Builder msg(String str) {
            this.LIZ.LIZIZ = str;
            return this;
        }
    }

    public HttpResponse() {
    }
}
