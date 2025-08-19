package com.bytedance.bdp.appbase.network.upload;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.network.BdpFromSource;
import com.bytedance.bdp.appbase.network.BdpRequestType;
import com.bytedance.bdp.appbase.network.mime.FormUrlEncodedRequestBody;
import com.bytedance.bdp.appbase.network.mime.MultipartRequestBody;
import com.bytedance.bdp.serviceapi.defaults.network.BdpNetHeaders;
import com.bytedance.bdp.serviceapi.defaults.network.BdpRequestBody;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class BdpUploadRequest {
    public final boolean addBdpCommonParams;
    public final boolean addHostCommonParams;
    public final boolean addHostSecurityParams;
    public final BdpAppContext appContext;
    public final BdpRequestBody body;
    public final boolean enableHttp2;
    public final BdpFromSource from;
    public final BdpNetHeaders headers;
    public final long maxLength;
    public final String method;
    public final int priority;
    public final BdpRequestType requestLibType;
    public final long timeout;
    public final String url;

    public final boolean getAddBdpCommonParams() {
        return this.addBdpCommonParams;
    }

    public final boolean getAddHostCommonParams() {
        return this.addHostCommonParams;
    }

    public final boolean getAddHostSecurityParams() {
        return this.addHostSecurityParams;
    }

    public final BdpAppContext getAppContext() {
        return this.appContext;
    }

    public final BdpRequestBody getBody() {
        return this.body;
    }

    public final boolean getEnableHttp2() {
        return this.enableHttp2;
    }

    public final BdpFromSource getFrom() {
        return this.from;
    }

    public final BdpNetHeaders getHeaders() {
        return this.headers;
    }

    public final long getMaxLength() {
        return this.maxLength;
    }

    public final String getMethod() {
        return this.method;
    }

    public final int getPriority() {
        return this.priority;
    }

    public final BdpRequestType getRequestLibType() {
        return this.requestLibType;
    }

    public final long getTimeout() {
        return this.timeout;
    }

    public final String getUrl() {
        return this.url;
    }

    public static final class Builder {
        public final BdpAppContext LIZ;
        public final BdpFromSource LIZIZ;
        public String LIZJ;
        public String LIZLLL;
        public BdpRequestBody LJ;
        public boolean LJFF;
        public boolean LJI;
        public boolean LJII;
        public BdpRequestType LJIIIIZZ;
        public BdpNetHeaders.Builder LJIIIZ;
        public long LJIIJ;
        public long LJIIJJI;
        public boolean LJIIL;

        public final BdpUploadRequest build() {
            return new BdpUploadRequest(this.LIZ, this.LIZJ, this.LIZLLL, this.LIZIZ, this.LJ, this.LJIIIZ.build(), this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ, this.LJIIJ, this.LJIIJJI, this.LJIIL, 0);
        }

        public final Builder addBdpCommonParams(boolean z) {
            this.LJII = z;
            return this;
        }

        public final Builder addHostCommonParams(boolean z) {
            this.LJI = z;
            return this;
        }

        public final Builder addHostSecurityParams(boolean z) {
            this.LJFF = z;
            return this;
        }

        public final Builder enableHttp2(boolean z) {
            this.LJIIL = z;
            return this;
        }

        public final Builder maxLength(long j) {
            this.LJIIJJI = j;
            return this;
        }

        public final Builder timeout(long j) {
            this.LJIIJ = j;
            return this;
        }

        public final Builder requestLibType(BdpRequestType requestLibType) {
            Intrinsics.checkNotNullParameter(requestLibType, "requestLibType");
            this.LJIIIIZZ = requestLibType;
            return this;
        }

        public final Builder url(String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            this.LIZJ = url;
            return this;
        }

        public final Builder post(MultipartRequestBody body) {
            Intrinsics.checkNotNullParameter(body, "body");
            this.LIZLLL = "POST";
            this.LJ = body;
            return this;
        }

        public final Builder put(BdpRequestBody body) {
            Intrinsics.checkNotNullParameter(body, "body");
            this.LIZLLL = "PUT";
            this.LJ = body;
            return this;
        }

        public final Builder setHeaders(BdpNetHeaders headers) {
            Intrinsics.checkNotNullParameter(headers, "headers");
            this.LJIIIZ = new BdpNetHeaders.Builder(headers);
            return this;
        }

        public Builder(BdpAppContext bdpAppContext, BdpFromSource from) {
            Intrinsics.checkNotNullParameter(from, "from");
            this.LIZ = bdpAppContext;
            this.LIZIZ = from;
            this.LIZJ = "";
            this.LIZLLL = "POST";
            this.LJ = new FormUrlEncodedRequestBody();
            this.LJIIIIZZ = BdpRequestType.HOST;
            this.LJIIIZ = new BdpNetHeaders.Builder();
            this.LJIIJ = 60000L;
            this.LJIIL = true;
        }
    }

    public String toString() {
        String uniqueId;
        IAppInfo appInfo;
        StringBuilder sb = new StringBuilder("BdpUploadRequest(url='");
        sb.append(this.url);
        sb.append("', method='");
        sb.append(this.method);
        sb.append("', from=");
        sb.append(this.from);
        sb.append(", addHostSecurityParams=");
        sb.append(this.addHostSecurityParams);
        sb.append(", addHostCommonParams=");
        sb.append(this.addHostCommonParams);
        sb.append(", addBdpCommonParams=");
        sb.append(this.addBdpCommonParams);
        sb.append(", headers=");
        sb.append(this.headers);
        sb.append(", requestLibType=");
        sb.append(this.requestLibType);
        sb.append(", requestBody=");
        sb.append(this.body);
        sb.append(", timeout=");
        sb.append(this.timeout);
        sb.append(", context=(");
        BdpAppContext bdpAppContext = this.appContext;
        String appId = null;
        if (bdpAppContext != null) {
            uniqueId = bdpAppContext.getUniqueId();
        } else {
            uniqueId = null;
        }
        sb.append(uniqueId);
        sb.append(", ");
        BdpAppContext bdpAppContext2 = this.appContext;
        if (bdpAppContext2 != null && (appInfo = bdpAppContext2.getAppInfo()) != null) {
            appId = appInfo.getAppId();
        }
        sb.append(appId);
        sb.append("), priority=");
        sb.append(this.priority);
        sb.append(", maxLength=");
        sb.append(this.maxLength);
        return sb.toString();
    }

    public BdpUploadRequest(BdpAppContext bdpAppContext, String str, String str2, BdpFromSource bdpFromSource, BdpRequestBody bdpRequestBody, BdpNetHeaders bdpNetHeaders, boolean z, boolean z2, boolean z3, BdpRequestType bdpRequestType, long j, long j2, boolean z4, int i) {
        this.appContext = bdpAppContext;
        this.url = str;
        this.method = str2;
        this.from = bdpFromSource;
        this.body = bdpRequestBody;
        this.headers = bdpNetHeaders;
        this.addHostSecurityParams = z;
        this.addHostCommonParams = z2;
        this.addBdpCommonParams = z3;
        this.requestLibType = bdpRequestType;
        this.timeout = j;
        this.maxLength = j2;
        this.enableHttp2 = z4;
        this.priority = i;
    }
}
