package com.bytedance.bdp.appbase.network;

import android.net.Uri;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.serviceapi.defaults.network.BdpNetHeaders;
import com.bytedance.bdp.serviceapi.defaults.network.BdpRequestBody;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class BdpNetRequest {
    public final boolean addBdpCommonParams;
    public final boolean addHostCommonParams;
    public final boolean addHostMd5Stub;
    public final boolean addHostSecurityParams;
    public final String appId;
    public final IAppInfo appInfo;
    public final String cacheAppId;
    public final long connectTimeOut;
    public final Boolean dyeTagType;
    public final boolean enableHttp2;
    public final Map<String, Object> extraInfo;
    public final BdpFromSource from;
    public final Boolean fromWebView;
    public final BdpNetHeaders headers;
    public final boolean httpDns;
    public final String method;
    public final String priority;
    public final long progressInterval;
    public final long readTimeOut;
    public final boolean reportMonitor;
    public final BdpRequestBody requestBody;
    public final BdpRequestType requestLibType;
    public final boolean responseStreaming;
    public final String uniqueId;
    public Uri uriCache;
    public final String url;
    public final boolean withRequestEncrypt;
    public final long writeTimeOut;

    public final boolean getAddBdpCommonParams() {
        return this.addBdpCommonParams;
    }

    public final boolean getAddHostCommonParams() {
        return this.addHostCommonParams;
    }

    public final boolean getAddHostMd5Stub() {
        return this.addHostMd5Stub;
    }

    public final boolean getAddHostSecurityParams() {
        return this.addHostSecurityParams;
    }

    public final String getAppId() {
        return this.appId;
    }

    public final IAppInfo getAppInfo() {
        return this.appInfo;
    }

    public final String getCacheAppId() {
        return this.cacheAppId;
    }

    public final long getConnectTimeOut() {
        return this.connectTimeOut;
    }

    public final Boolean getDyeTagType() {
        return this.dyeTagType;
    }

    public final boolean getEnableHttp2() {
        return this.enableHttp2;
    }

    public final Map<String, Object> getExtraInfo() {
        return this.extraInfo;
    }

    public final BdpFromSource getFrom() {
        return this.from;
    }

    public final Boolean getFromWebView() {
        return this.fromWebView;
    }

    public final BdpNetHeaders getHeaders() {
        return this.headers;
    }

    public final boolean getHttpDns() {
        return this.httpDns;
    }

    public final String getMethod() {
        return this.method;
    }

    public final String getPriority() {
        return this.priority;
    }

    public final long getProgressInterval() {
        return this.progressInterval;
    }

    public final long getReadTimeOut() {
        return this.readTimeOut;
    }

    public final boolean getReportMonitor() {
        return this.reportMonitor;
    }

    public final BdpRequestBody getRequestBody() {
        return this.requestBody;
    }

    public final BdpRequestType getRequestLibType() {
        return this.requestLibType;
    }

    public final boolean getResponseStreaming() {
        return this.responseStreaming;
    }

    public final String getUniqueId() {
        return this.uniqueId;
    }

    public final String getUrl() {
        return this.url;
    }

    public final boolean getWithRequestEncrypt() {
        return this.withRequestEncrypt;
    }

    public final long getWriteTimeOut() {
        return this.writeTimeOut;
    }

    public static final class Builder {
        public final String LIZ;
        public final String LIZIZ;
        public final IAppInfo LIZJ;
        public String LIZLLL;
        public String LJ;
        public final BdpFromSource LJFF;
        public boolean LJI;
        public boolean LJII;
        public boolean LJIIIIZZ;
        public boolean LJIIIZ;
        public boolean LJIIJ;
        public boolean LJIIJJI;
        public boolean LJIIL;
        public long LJIILIIL;
        public long LJIILJJIL;
        public long LJIILL;
        public BdpNetHeaders.Builder LJIILLIIL;
        public boolean LJIIZILJ;
        public BdpRequestType LJIJ;
        public BdpRequestBody LJIJI;
        public String LJIJJ;
        public boolean LJIJJLI;
        public Boolean LJIL;
        public Boolean LJJ;
        public String LJJI;
        public final Map<String, Object> LJJIFFI;
        public long LJJII;

        public final Builder get() {
            method("GET", null);
            return this;
        }

        public final Builder head() {
            method("HEAD", null);
            return this;
        }

        public final BdpNetRequest build() {
            return new BdpNetRequest(this.LIZ, this.LJ, this.LJFF, this.LJI, this.LJIIIIZZ, this.LJIIIZ, this.LJIIJ, this.LJIIJJI, this.LJIIL, this.LJIILLIIL.build(), this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJIIZILJ, this.LJIJ, this.LJIJI, this.LJIILIIL, this.LJIILL, this.LJIILJJIL, this.LJII, this.LJIJJ, this.LJIJJLI, this.LJIL, this.LJJ, this.LJJI, this.LJJIFFI, this.LJJII);
        }

        public final Builder addBdpCommonParams(boolean z) {
            this.LJIIJJI = z;
            return this;
        }

        public final Builder addHostCommonParams(boolean z) {
            this.LJIIIZ = z;
            return this;
        }

        public final Builder addHostMd5Stub(boolean z) {
            this.LJIIJ = z;
            return this;
        }

        public final Builder addHostSecurityParams(boolean z) {
            this.LJIIIIZZ = z;
            return this;
        }

        public final Builder cacheControl(String str) {
            this.LJIJJ = str;
            return this;
        }

        public final Builder connectTimeOut(long j) {
            this.LJIILIIL = j;
            return this;
        }

        public final Builder dyeTagType(Boolean bool) {
            this.LJIL = bool;
            return this;
        }

        public final Builder enableHttp2(boolean z) {
            this.LJIJJLI = z;
            return this;
        }

        public final Builder httpDns(boolean z) {
            this.LJII = z;
            return this;
        }

        public final Builder priority(String str) {
            this.LJJI = str;
            return this;
        }

        public final Builder readTimeOut(long j) {
            this.LJIILL = j;
            return this;
        }

        public final Builder reportMonitor(boolean z) {
            this.LJIIZILJ = z;
            return this;
        }

        public final Builder responseStreaming(boolean z) {
            this.LJI = z;
            return this;
        }

        public final Builder withRequestEncrypt(boolean z) {
            this.LJIIL = z;
            return this;
        }

        public final Builder writeTimeOut(long j) {
            this.LJIILJJIL = j;
            return this;
        }

        public final Builder appId(String appId) {
            Intrinsics.checkNotNullParameter(appId, "appId");
            this.LIZLLL = appId;
            return this;
        }

        public final Builder delete(BdpRequestBody bdpRequestBody) {
            method("DELETE", bdpRequestBody);
            return this;
        }

        public final Builder requestLibType(BdpRequestType libType) {
            Intrinsics.checkNotNullParameter(libType, "libType");
            this.LJIJ = libType;
            return this;
        }

        public final Builder post(BdpRequestBody body) {
            Intrinsics.checkNotNullParameter(body, "body");
            method("POST", body);
            return this;
        }

        public final Builder put(BdpRequestBody body) {
            Intrinsics.checkNotNullParameter(body, "body");
            method("PUT", body);
            return this;
        }

        public final Builder setHeaders(BdpNetHeaders headers) {
            Intrinsics.checkNotNullParameter(headers, "headers");
            this.LJIILLIIL = new BdpNetHeaders.Builder(headers);
            return this;
        }

        public final Builder setHeaders(Map<String, String> headers) {
            Intrinsics.checkNotNullParameter(headers, "headers");
            this.LJIILLIIL.setHeaders(headers);
            return this;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Builder(BdpNetRequest request) {
            this(null, request.getUrl(), request.getFrom());
            Intrinsics.checkNotNullParameter(request, "request");
            this.LIZ = request.getUrl();
            this.LJ = request.getMethod();
            this.LJJI = request.getPriority();
            this.LJFF = request.getFrom();
            this.LJIILIIL = request.getConnectTimeOut();
            this.LJIILJJIL = request.getWriteTimeOut();
            this.LJIILL = request.getReadTimeOut();
            this.LJI = request.getResponseStreaming();
            this.LJII = request.getHttpDns();
            this.LJIIIIZZ = request.getAddHostSecurityParams();
            this.LJIIIZ = request.getAddHostCommonParams();
            this.LJIIJ = request.getAddHostMd5Stub();
            this.LJIIJJI = request.getAddBdpCommonParams();
            this.LJIIL = request.getWithRequestEncrypt();
            this.LJIILLIIL = new BdpNetHeaders.Builder(request.getHeaders());
            this.LJIIZILJ = request.getReportMonitor();
            this.LJIJ = request.getRequestLibType();
            this.LJIJI = request.getRequestBody();
            this.LJIJJ = request.getCacheAppId();
            this.LJIJJLI = request.getEnableHttp2();
            this.LJJII = request.getProgressInterval();
            this.LJIL = null;
            this.LJJ = Boolean.FALSE;
            this.LJJIFFI = new HashMap(request.getExtraInfo());
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Builder(String httpUrl, BdpFromSource fromSource) {
            this(null, httpUrl, fromSource);
            Intrinsics.checkNotNullParameter(httpUrl, "httpUrl");
            Intrinsics.checkNotNullParameter(fromSource, "fromSource");
        }

        public final Builder method(String method, BdpRequestBody bdpRequestBody) {
            Intrinsics.checkNotNullParameter(method, "method");
            this.LJ = method;
            this.LJIJI = bdpRequestBody;
            return this;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public Builder(BdpAppContext bdpAppContext, String httpUrl, BdpFromSource fromSource) {
            String uniqueId;
            Intrinsics.checkNotNullParameter(httpUrl, "httpUrl");
            Intrinsics.checkNotNullParameter(fromSource, "fromSource");
            IAppInfo appInfo = null;
            if (bdpAppContext != null) {
                uniqueId = bdpAppContext.getUniqueId();
                appInfo = bdpAppContext.getAppInfo();
            } else {
                uniqueId = null;
            }
            this(httpUrl, fromSource, uniqueId, appInfo);
        }

        public Builder(String httpUrl, BdpFromSource fromSource, String str, IAppInfo iAppInfo) {
            String appId;
            Intrinsics.checkNotNullParameter(httpUrl, "httpUrl");
            Intrinsics.checkNotNullParameter(fromSource, "fromSource");
            this.LIZIZ = str;
            this.LIZJ = iAppInfo;
            if (iAppInfo != null) {
                appId = iAppInfo.getAppId();
            } else {
                appId = null;
            }
            this.LIZLLL = appId;
            this.LIZ = httpUrl;
            this.LJFF = fromSource;
            this.LJ = "GET";
            this.LJIILIIL = 60000L;
            this.LJIILJJIL = 60000L;
            this.LJIILL = 60000L;
            this.LJI = false;
            this.LJII = true;
            this.LJIIIIZZ = true;
            this.LJIIIZ = false;
            this.LJIIJ = false;
            this.LJIIJJI = false;
            this.LJIIL = false;
            this.LJIILLIIL = new BdpNetHeaders.Builder();
            this.LJIIZILJ = true;
            this.LJIJ = BdpRequestType.HOST;
            this.LJIJI = null;
            this.LJIJJ = null;
            this.LJIJJLI = false;
            this.LJIL = null;
            this.LJJ = Boolean.FALSE;
            this.LJJI = null;
            this.LJJIFFI = new HashMap();
            this.LJJII = 100L;
        }
    }

    public final Uri getUri() {
        Uri uri = this.uriCache;
        if (uri == null) {
            Uri uri2 = Uri.parse(this.url);
            this.uriCache = uri2;
            Intrinsics.checkNotNullExpressionValue(uri2, "parse(url).also { uriCache = it }");
            return uri2;
        }
        return uri;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("BdpRequest(url='");
        sb.append(this.url);
        sb.append("', method='");
        sb.append(this.method);
        sb.append("', from=");
        sb.append(this.from);
        sb.append(", priority=");
        sb.append(this.priority);
        sb.append("responseStreaming=");
        sb.append(this.responseStreaming);
        sb.append(", addHostSecurityParams=");
        sb.append(this.addHostSecurityParams);
        sb.append(", addHostCommonParams=");
        sb.append(this.addHostCommonParams);
        sb.append(", addHostMd5Stub=");
        sb.append(this.addHostMd5Stub);
        sb.append(", addBdpCommonParams=");
        sb.append(this.addBdpCommonParams);
        sb.append(", withRequestEncrypt=");
        sb.append(this.withRequestEncrypt);
        sb.append(", headers=");
        sb.append(this.headers);
        sb.append(", reportMonitor=");
        sb.append(this.reportMonitor);
        sb.append(", requestLibType=");
        sb.append(this.requestLibType);
        sb.append(", requestBody=");
        sb.append(this.requestBody);
        sb.append(", connectTimeOut=");
        sb.append(this.connectTimeOut);
        sb.append(", readTimeOut=");
        sb.append(this.readTimeOut);
        sb.append(", writeTimeOut=");
        sb.append(this.writeTimeOut);
        sb.append(", httpDns=");
        sb.append(this.httpDns);
        sb.append(", cacheAppId=");
        sb.append(this.cacheAppId);
        sb.append(", enableHttp2=");
        sb.append(this.enableHttp2);
        sb.append(", dyeTagType=");
        sb.append(this.dyeTagType);
        sb.append(", fromWebView=");
        sb.append(this.fromWebView);
        sb.append(", context=(");
        sb.append(this.uniqueId);
        sb.append(", ");
        String appId = this.appId;
        if (appId == null) {
            IAppInfo iAppInfo = this.appInfo;
            if (iAppInfo != null) {
                appId = iAppInfo.getAppId();
            } else {
                appId = null;
            }
        }
        sb.append(appId);
        sb.append(")extraInfo=");
        sb.append(this.extraInfo);
        sb.append(')');
        return sb.toString();
    }

    public final void setUri(Uri uri) {
        this.uriCache = uri;
    }

    public BdpNetRequest(String url, String method, BdpFromSource from, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, BdpNetHeaders headers, String str, IAppInfo iAppInfo, String str2, boolean z7, BdpRequestType requestLibType, BdpRequestBody bdpRequestBody, long j, long j2, long j3, boolean z8, String str3, boolean z9, Boolean bool, Boolean bool2, String str4, Map<String, ? extends Object> extraInfo, long j4) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(requestLibType, "requestLibType");
        Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
        this.url = url;
        this.method = method;
        this.from = from;
        this.responseStreaming = z;
        this.addHostSecurityParams = z2;
        this.addHostCommonParams = z3;
        this.addHostMd5Stub = z4;
        this.addBdpCommonParams = z5;
        this.withRequestEncrypt = z6;
        this.headers = headers;
        this.uniqueId = str;
        this.appInfo = iAppInfo;
        this.appId = str2;
        this.reportMonitor = z7;
        this.requestLibType = requestLibType;
        this.requestBody = bdpRequestBody;
        this.connectTimeOut = j;
        this.readTimeOut = j2;
        this.writeTimeOut = j3;
        this.httpDns = z8;
        this.cacheAppId = str3;
        this.enableHttp2 = z9;
        this.dyeTagType = bool;
        this.fromWebView = bool2;
        this.priority = str4;
        this.extraInfo = extraInfo;
        this.progressInterval = j4;
    }
}
