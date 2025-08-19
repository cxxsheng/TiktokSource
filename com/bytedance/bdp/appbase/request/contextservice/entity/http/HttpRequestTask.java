package com.bytedance.bdp.appbase.request.contextservice.entity.http;

import android.net.Uri;
import com.bytedance.bdp.appbase.network.BdpFromSource;
import com.bytedance.bdp.appbase.network.IBdpNetCall;
import com.bytedance.bdp.appbase.request.contextservice.entity.RequestData;
import com.bytedance.bdp.appbase.request.contextservice.entity.RequestHeaders;
import com.bytedance.bdp.serviceapi.defaults.network.BdpRequest;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class HttpRequestTask {
    public IBdpNetCall call;
    public long clientEnd;
    public long clientStart;
    public final ExtraParam extraParam;
    public final RequestHeaders header;
    public final boolean isPrefetchRequest;
    public final String method;
    public long networkEnd;
    public long networkStart;
    public final String pluginId;
    public final String prefetchId;
    public final String priority;
    public final String reqRuntimeType;
    public final RequestData requestData;
    public final String responseType;
    public int status;
    public long taskCreate;
    public final int taskId;
    public Uri uriCache;
    public final String url;

    public static final class ExtraParam {
        public static final ExtraParam DEFAULT = new ExtraParam(false, false, false, false, false, false, true, false, false, -1L, true, BdpRequest.FromSource.empty.getValue(), Long.MAX_VALUE, false, false);
        public Long allowMaxFileSize;
        public final boolean appendHostCookie;
        public final boolean enableCache;
        public final String fromSource;
        public String innerMiniAppHostCookie = "";
        public final boolean isDeveloperRequest;
        public boolean skipAddHostDomainCookie;
        public boolean skipAddHostLoginCookie;
        public Long timeout;
        public final boolean useCloud;
        public final boolean useDouyinCloud;
        public final boolean usePrefetchCache;
        public final boolean useTTNetWithHostParams;
        public final boolean withCommonParams;
        public final boolean withHttpDns;
        public final boolean withRequestEncrypt;

        public static final class Builder {
            public boolean appendHostCookie;
            public boolean enableCache;
            public String fromSource;
            public boolean isDeveloperRequest;
            public Long timeout;
            public boolean useCloud;
            public boolean useDouyinCloud;
            public boolean usePrefetchCache;
            public boolean useTTNetWithHostParams;
            public boolean withCommonParams;
            public boolean withHttpDns;
            public boolean withRequestEncrypt;
            public Long allowMaxFileSize = Long.MAX_VALUE;
            public boolean skipAddHostDomainCookie = false;
            public boolean skipAddHostLoginCookie = false;

            public static Builder create() {
                return new Builder();
            }

            public ExtraParam build() {
                return new ExtraParam(this.isDeveloperRequest, this.usePrefetchCache, this.useCloud, this.useDouyinCloud, this.withCommonParams, this.withHttpDns, this.appendHostCookie, this.useTTNetWithHostParams, this.withRequestEncrypt, this.timeout, this.enableCache, this.fromSource, this.allowMaxFileSize, this.skipAddHostDomainCookie, this.skipAddHostLoginCookie);
            }

            public Builder allowMaxFileSize(Long l) {
                this.allowMaxFileSize = l;
                return this;
            }

            public Builder appendHostCookie(boolean z) {
                this.appendHostCookie = z;
                return this;
            }

            public Builder enableCache(boolean z) {
                this.enableCache = z;
                return this;
            }

            public Builder isDeveloperRequest(boolean z) {
                this.isDeveloperRequest = z;
                return this;
            }

            public Builder skipAddHostDomainCookie(boolean z) {
                this.skipAddHostDomainCookie = z;
                return this;
            }

            public Builder skipAddHostLoginCookie(boolean z) {
                this.skipAddHostLoginCookie = z;
                return this;
            }

            public Builder timeout(Long l) {
                this.timeout = l;
                return this;
            }

            public Builder useCloud(boolean z) {
                this.useCloud = z;
                return this;
            }

            public Builder useDouyinCloud(boolean z) {
                this.useDouyinCloud = z;
                return this;
            }

            public Builder usePrefetchCache(boolean z) {
                this.usePrefetchCache = z;
                return this;
            }

            public Builder useTTNetWithHostParams(boolean z) {
                this.useTTNetWithHostParams = z;
                return this;
            }

            public Builder withCommonParams(boolean z) {
                this.withCommonParams = z;
                return this;
            }

            public Builder withHttpDns(boolean z) {
                this.withHttpDns = z;
                return this;
            }

            public Builder withRequestEncrypt(boolean z) {
                this.withRequestEncrypt = z;
                return this;
            }

            public Builder fromSource(BdpFromSource bdpFromSource) {
                this.fromSource = bdpFromSource.getFrom();
                return this;
            }
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("{isDeveloperRequest: ");
            sb.append(this.isDeveloperRequest);
            sb.append(", usePrefetchCache: ");
            sb.append(this.usePrefetchCache);
            sb.append(", appendHostCookie: ");
            sb.append(this.appendHostCookie);
            sb.append(", useCloud: ");
            sb.append(this.useCloud);
            sb.append(", withCommonParams: ");
            sb.append(this.withCommonParams);
            sb.append(", withHttpDns: ");
            sb.append(this.withHttpDns);
            sb.append(", useTTNetWithHostParams: ");
            sb.append(this.useTTNetWithHostParams);
            sb.append(", timeout: ");
            sb.append(this.timeout);
            sb.append(", enableCache: ");
            sb.append(this.enableCache);
            sb.append(", from: ");
            sb.append(this.fromSource);
            sb.append(", allowMaxFileSize: ");
            sb.append(this.allowMaxFileSize);
            sb.append(", skipAddHostDomainCookie: ");
            sb.append(this.skipAddHostDomainCookie);
            sb.append(", skipAddHostLoginCookie: ");
            sb.append(this.skipAddHostLoginCookie);
            sb.append("}");
            return StringBuilderCache.release(sb);
        }

        public ExtraParam(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, Long l, boolean z10, String str, Long l2, boolean z11, boolean z12) {
            this.isDeveloperRequest = z;
            this.usePrefetchCache = z2;
            this.useCloud = z3;
            this.useDouyinCloud = z4;
            this.withCommonParams = z5;
            this.withHttpDns = z6;
            this.appendHostCookie = z7;
            this.useTTNetWithHostParams = z8;
            this.withRequestEncrypt = z9;
            this.timeout = l;
            this.enableCache = z10;
            this.fromSource = str;
            this.allowMaxFileSize = l2;
            this.skipAddHostDomainCookie = z11;
            this.skipAddHostLoginCookie = z12;
        }
    }

    public final ExtraParam getExtraParam() {
        ExtraParam extraParam = this.extraParam;
        if (extraParam == null) {
            return ExtraParam.DEFAULT;
        }
        return extraParam;
    }

    public boolean isCancel() {
        if (this.status == 1) {
            return true;
        }
        return false;
    }

    public boolean finish() {
        if (this.status != 0) {
            return false;
        }
        this.status = 2;
        return true;
    }

    public Uri getUri() {
        if (this.uriCache == null) {
            this.uriCache = Uri.parse(this.url);
        }
        return this.uriCache;
    }

    public static final class Builder {
        public String LIZ;
        public boolean LIZIZ;
        public String LIZJ;
        public final String LIZLLL;
        public final String LJ;
        public int LJFF;
        public String LJI;
        public RequestHeaders LJII;
        public RequestData LJIIIIZZ;
        public String LJIIIZ;
        public String LJIIJ;
        public ExtraParam extraParam;

        public HttpRequestTask build() {
            return new HttpRequestTask(this.LJFF, this.LIZLLL, this.LJ, this.LJI, this.LJII, this.LJIIIIZZ, this.extraParam, this.LIZ, this.LIZIZ, this.LJIIIZ, this.LJIIJ, this.LIZJ);
        }

        public Builder data(RequestData requestData) {
            this.LJIIIIZZ = requestData;
            return this;
        }

        public Builder extraParam(ExtraParam extraParam) {
            this.extraParam = extraParam;
            return this;
        }

        public Builder headers(RequestHeaders requestHeaders) {
            this.LJII = requestHeaders;
            return this;
        }

        public Builder isPrefetchRequest(boolean z) {
            this.LIZIZ = z;
            return this;
        }

        public Builder pluginId(String str) {
            this.LJIIJ = str;
            return this;
        }

        public Builder prefetchId(String str) {
            this.LIZ = str;
            return this;
        }

        public Builder priority(String str) {
            this.LJIIIZ = str;
            return this;
        }

        public Builder reqRuntimeType(String str) {
            this.LIZJ = str;
            return this;
        }

        public Builder responseType(String str) {
            this.LJI = str;
            return this;
        }

        public Builder taskId(int i) {
            this.LJFF = i;
            return this;
        }

        public Builder(String str, String str2) {
            this.LIZLLL = str;
            this.LJ = str2;
        }

        public static Builder create(String str, String str2) {
            return new Builder(str, str2);
        }
    }

    public boolean cancel() {
        if (this.status != 0) {
            return false;
        }
        this.status = 1;
        IBdpNetCall iBdpNetCall = this.call;
        if (iBdpNetCall != null) {
            iBdpNetCall.cancel();
        }
        return true;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{taskId: ");
        sb.append(this.taskId);
        sb.append(", url: ");
        sb.append(this.url);
        sb.append(", method: ");
        sb.append(this.method);
        sb.append(", data: ");
        sb.append(this.requestData);
        sb.append(", header: ");
        sb.append(this.header);
        sb.append(", responseType: ");
        sb.append(this.responseType);
        sb.append(", extraParam: ");
        sb.append(this.extraParam);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setCall(IBdpNetCall iBdpNetCall) {
        this.call = iBdpNetCall;
    }

    public HttpRequestTask setUri(Uri uri) {
        this.uriCache = uri;
        return this;
    }

    public void fillProfileFields(JSONObject jSONObject) {
        try {
            jSONObject.put("clientStart", this.clientStart);
            jSONObject.put("taskCreate", this.taskCreate);
            jSONObject.put("networkStart", this.networkStart);
            jSONObject.put("networkEnd", this.networkEnd);
            jSONObject.put("clientEnd", this.clientEnd);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.app.req1.con8.ent1.ht.htt7", "fil1profie1", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public HttpRequestTask(int i, String str, String str2, String str3, RequestHeaders requestHeaders, RequestData requestData, ExtraParam extraParam, String str4, boolean z, String str5, String str6, String str7) {
        this.taskId = i;
        this.url = str;
        this.method = str2;
        this.responseType = str3;
        if (requestHeaders == null) {
            this.header = new RequestHeaders("");
        } else {
            this.header = requestHeaders;
        }
        this.requestData = requestData;
        this.extraParam = extraParam;
        this.prefetchId = str4;
        this.isPrefetchRequest = z;
        this.priority = str5;
        this.pluginId = str6;
        this.reqRuntimeType = str7;
    }
}
