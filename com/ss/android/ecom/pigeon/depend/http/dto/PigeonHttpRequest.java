package com.ss.android.ecom.pigeon.depend.http.dto;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class PigeonHttpRequest {
    public byte[] LJ;
    public String LIZ = "";
    public final Map<String, String> LIZIZ = new LinkedHashMap();
    public String LIZJ = "";
    public String LIZLLL = "";
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(150));

    public static final class Builder {
        public final PigeonHttpRequest LIZ = new PigeonHttpRequest();

        public final PigeonHttpRequest build() {
            return this.LIZ;
        }

        public final Builder setBody(byte[] bArr) {
            this.LIZ.LJ = bArr;
            return this;
        }

        public final Builder setContentType(String contentType) {
            Intrinsics.checkNotNullParameter(contentType, "contentType");
            this.LIZ.LIZJ = contentType;
            return this;
        }

        public final Builder setMethod(String method) {
            Intrinsics.checkNotNullParameter(method, "method");
            this.LIZ.LIZLLL = method;
            return this;
        }

        public final Builder setUrl(String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            this.LIZ.LIZ = url;
            return this;
        }

        public final Builder addHeader(String key, String value) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            this.LIZ.getHeader().put(key, value);
            return this;
        }
    }

    public final byte[] getBody() {
        return this.LJ;
    }

    public final String getContentType() {
        return this.LIZJ;
    }

    public final Map<String, String> getHeader() {
        return this.LIZIZ;
    }

    public final String getMethod() {
        return this.LIZLLL;
    }

    public final String getUrl() {
        return this.LIZ;
    }

    public final Map<String, String> getExtra() {
        return (Map) this.LJFF.getValue();
    }
}
