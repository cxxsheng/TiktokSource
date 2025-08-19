package com.bytedance.bdp.appbase.network.download;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.network.BdpFromSource;
import com.bytedance.bdp.appbase.network.BdpRequestType;
import com.bytedance.bdp.serviceapi.defaults.network.BdpNetHeaders;
import com.bytedance.bdp.serviceapi.defaults.network.BdpRequestBody;
import java.io.File;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class BdpDownloadRequest {
    public final boolean addBdpCommonParams;
    public final boolean addHostCommonParams;
    public final boolean addHostSecurityParams;
    public final IAppInfo appInfo;
    public final BdpRequestBody body;
    public final boolean enableHttp2;
    public final BdpFromSource from;
    public final BdpNetHeaders headers;
    public final boolean httpDns;
    public final boolean isPreload;
    public final long maxLength;
    public final String md5;
    public final int priority;
    public final long progressInterval;
    public final BdpRequestType requestLibType;
    public final File targetFile;
    public final long timeout;
    public final String uniqueId;
    public final String url;
    public final boolean verifyHttpCode;

    public final boolean getAddBdpCommonParams() {
        return this.addBdpCommonParams;
    }

    public final boolean getAddHostCommonParams() {
        return this.addHostCommonParams;
    }

    public final boolean getAddHostSecurityParams() {
        return this.addHostSecurityParams;
    }

    public final IAppInfo getAppInfo() {
        return this.appInfo;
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

    public final boolean getHttpDns() {
        return this.httpDns;
    }

    public final long getMaxLength() {
        return this.maxLength;
    }

    public final String getMd5() {
        return this.md5;
    }

    public final int getPriority() {
        return this.priority;
    }

    public final long getProgressInterval() {
        return this.progressInterval;
    }

    public final BdpRequestType getRequestLibType() {
        return this.requestLibType;
    }

    public final File getTargetFile() {
        return this.targetFile;
    }

    public final long getTimeout() {
        return this.timeout;
    }

    public final String getUniqueId() {
        return this.uniqueId;
    }

    public final String getUrl() {
        return this.url;
    }

    public final boolean getVerifyHttpCode() {
        return this.verifyHttpCode;
    }

    public final boolean isPreload() {
        return this.isPreload;
    }

    public static final class Builder {
        public final BdpAppContext LIZ;
        public final BdpFromSource LIZIZ;
        public boolean LIZJ;
        public String LIZLLL;
        public BdpRequestBody LJ;
        public boolean LJFF;
        public boolean LJI;
        public boolean LJII;
        public BdpRequestType LJIIIIZZ;
        public BdpNetHeaders.Builder LJIIIZ;
        public long LJIIJ;
        public File LJIIJJI;
        public long LJIIL;
        public boolean LJIILIIL;
        public boolean LJIILJJIL;
        public long LJIILL;
        public boolean LJIILLIIL;

        public final BdpDownloadRequest build() {
            IAppInfo appInfo;
            BdpAppContext bdpAppContext = this.LIZ;
            String uniqueId = null;
            if (bdpAppContext != null) {
                appInfo = bdpAppContext.getAppInfo();
            } else {
                appInfo = null;
            }
            BdpAppContext bdpAppContext2 = this.LIZ;
            if (bdpAppContext2 != null) {
                uniqueId = bdpAppContext2.getUniqueId();
            }
            return new BdpDownloadRequest(appInfo, uniqueId, this.LIZLLL, this.LJIIJJI, this.LIZIZ, this.LJ, this.LJIIIZ.build(), this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ, this.LJIIJ, this.LJIIL, null, this.LJIILIIL, this.LJIILJJIL, 0, this.LJIILL, this.LJIILLIIL, this.LIZJ);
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
            this.LJIILJJIL = z;
            return this;
        }

        public final Builder httpDns(boolean z) {
            this.LJIILLIIL = z;
            return this;
        }

        public final Builder maxLength(long j) {
            this.LJIIL = j;
            return this;
        }

        public final Builder progressInterval(long j) {
            this.LJIILL = j;
            return this;
        }

        public final Builder timeout(long j) {
            this.LJIIJ = j;
            return this;
        }

        public final Builder verifyHttpCode(boolean z) {
            this.LJIILIIL = z;
            return this;
        }

        public final Builder requestBody(BdpRequestBody requestBody) {
            Intrinsics.checkNotNullParameter(requestBody, "requestBody");
            this.LJ = requestBody;
            return this;
        }

        public final Builder requestLibType(BdpRequestType requestLibType) {
            Intrinsics.checkNotNullParameter(requestLibType, "requestLibType");
            this.LJIIIIZZ = requestLibType;
            return this;
        }

        public final Builder targetFile(File targetFile) {
            Intrinsics.checkNotNullParameter(targetFile, "targetFile");
            this.LJIIJJI = targetFile;
            return this;
        }

        public final Builder url(String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            this.LIZLLL = url;
            return this;
        }

        public final Builder setHeaders(BdpNetHeaders headers) {
            Intrinsics.checkNotNullParameter(headers, "headers");
            this.LJIIIZ = new BdpNetHeaders.Builder(headers);
            return this;
        }

        public final Builder setHeaders(Map<String, String> headers) {
            Intrinsics.checkNotNullParameter(headers, "headers");
            this.LJIIIZ.setHeaders(headers);
            return this;
        }

        public Builder(BdpAppContext bdpAppContext, BdpFromSource from) {
            Intrinsics.checkNotNullParameter(from, "from");
            this.LIZ = bdpAppContext;
            this.LIZIZ = from;
            this.LIZLLL = "";
            this.LJIIIIZZ = BdpRequestType.HOST;
            this.LJIIIZ = new BdpNetHeaders.Builder();
            this.LJIIJ = 60000L;
            this.LJIILIIL = true;
            this.LJIILJJIL = true;
            this.LJIILL = 100L;
            this.LJIILLIIL = true;
        }
    }

    public String toString() {
        String appId;
        StringBuilder sb = new StringBuilder("BdpDownloadRequest(appInfo=");
        IAppInfo iAppInfo = this.appInfo;
        if (iAppInfo != null) {
            appId = iAppInfo.getAppId();
        } else {
            appId = null;
        }
        sb.append(appId);
        sb.append(", uniqueId=");
        sb.append(this.uniqueId);
        sb.append(", url='");
        sb.append(this.url);
        sb.append("', targetFile=");
        sb.append(this.targetFile);
        sb.append(", from=");
        sb.append(this.from);
        sb.append(", body=");
        sb.append(this.body);
        sb.append(", headers=");
        sb.append(this.headers);
        sb.append(", addHostSecurityParams=");
        sb.append(this.addHostSecurityParams);
        sb.append(", addHostCommonParams=");
        sb.append(this.addHostCommonParams);
        sb.append(", addBdpCommonParams=");
        sb.append(this.addBdpCommonParams);
        sb.append(", requestLibType=");
        sb.append(this.requestLibType);
        sb.append(", timeout=");
        sb.append(this.timeout);
        sb.append(", maxLength=");
        sb.append(this.maxLength);
        sb.append(", md5=");
        sb.append(this.md5);
        sb.append(", verifyHttpCode=");
        sb.append(this.verifyHttpCode);
        sb.append(", priority=");
        sb.append(this.priority);
        sb.append(')');
        return sb.toString();
    }

    public BdpDownloadRequest(IAppInfo iAppInfo, String str, String str2, File file, BdpFromSource bdpFromSource, BdpRequestBody bdpRequestBody, BdpNetHeaders bdpNetHeaders, boolean z, boolean z2, boolean z3, BdpRequestType bdpRequestType, long j, long j2, String str3, boolean z4, boolean z5, int i, long j3, boolean z6, boolean z7) {
        this.appInfo = iAppInfo;
        this.uniqueId = str;
        this.url = str2;
        this.targetFile = file;
        this.from = bdpFromSource;
        this.body = bdpRequestBody;
        this.headers = bdpNetHeaders;
        this.addHostSecurityParams = z;
        this.addHostCommonParams = z2;
        this.addBdpCommonParams = z3;
        this.requestLibType = bdpRequestType;
        this.timeout = j;
        this.maxLength = j2;
        this.md5 = str3;
        this.verifyHttpCode = z4;
        this.enableHttp2 = z5;
        this.priority = i;
        this.progressInterval = j3;
        this.httpDns = z6;
        this.isPreload = z7;
    }
}
