package com.bytedance.bdp.appbase.request.contextservice;

import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.request.contextservice.entity.RequestData;
import com.bytedance.bdp.appbase.request.contextservice.entity.http.HttpRequestCallback;
import com.bytedance.bdp.appbase.request.contextservice.entity.http.HttpRequestResult;
import com.bytedance.bdp.appbase.request.contextservice.entity.http.HttpRequestTask;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.Deprecated;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public abstract class CpRequestService extends ContextService<BdpAppContext> {
    public static final Companion Companion = new Companion();

    @JvmStatic
    public static final HttpRequestResult certificateError(int i, HttpRequestResult.ExtraParam extraParam, JSONObject jSONObject) {
        return Companion.certificateError(i, extraParam, jSONObject);
    }

    @JvmStatic
    public static final HttpRequestResult connectionError(int i, HttpRequestResult.ExtraParam extraParam, JSONObject jSONObject) {
        return Companion.connectionError(i, extraParam, jSONObject);
    }

    @JvmStatic
    public static final HttpRequestResult dnsError(int i, HttpRequestResult.ExtraParam extraParam, JSONObject jSONObject) {
        return Companion.dnsError(i, extraParam, jSONObject);
    }

    @JvmStatic
    public static final HttpRequestResult exceedMaxRequestSize(int i, HttpRequestResult.ExtraParam extraParam, JSONObject jSONObject) {
        return Companion.exceedMaxRequestSize(i, extraParam, jSONObject);
    }

    @JvmStatic
    public static final HttpRequestResult innerError(int i, String str, Throwable th, HttpRequestResult.ExtraParam extraParam, JSONObject jSONObject) {
        return Companion.innerError(i, str, th, extraParam, jSONObject);
    }

    @JvmStatic
    public static final HttpRequestResult interrupted(int i, HttpRequestResult.ExtraParam extraParam, JSONObject jSONObject) {
        return Companion.interrupted(i, extraParam, jSONObject);
    }

    @JvmStatic
    public static final HttpRequestResult networkChanged(int i, HttpRequestResult.ExtraParam extraParam, JSONObject jSONObject) {
        return Companion.networkChanged(i, extraParam, jSONObject);
    }

    @JvmStatic
    public static final HttpRequestResult networkNotAvailable(int i, HttpRequestResult.ExtraParam extraParam, JSONObject jSONObject) {
        return Companion.networkNotAvailable(i, extraParam, jSONObject);
    }

    @JvmStatic
    public static final HttpRequestResult sslError(int i, HttpRequestResult.ExtraParam extraParam, JSONObject jSONObject) {
        return Companion.sslError(i, extraParam, jSONObject);
    }

    @JvmStatic
    public static final HttpRequestResult timeout(int i, HttpRequestResult.ExtraParam extraParam, JSONObject jSONObject) {
        return Companion.timeout(i, extraParam, jSONObject);
    }

    @JvmStatic
    public static final HttpRequestResult urlError(int i, HttpRequestResult.ExtraParam extraParam, JSONObject jSONObject) {
        return Companion.urlError(i, extraParam, jSONObject);
    }

    public abstract Chain<HttpRequestResult> asyncRequest(HttpRequestTask httpRequestTask);

    @Deprecated(message = "优先使用[asyncRequest(requestTask: HttpRequestTask)]")
    public abstract void asyncRequest(HttpRequestTask httpRequestTask, HttpRequestCallback httpRequestCallback);

    public void clearPrefetchCache(List<String> prefetchIds) {
        Intrinsics.checkNotNullParameter(prefetchIds, "prefetchIds");
    }

    public JSONObject getPrefetchStatistics(long j) {
        return null;
    }

    public abstract void operateRequest(int i, String str);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CpRequestService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final class Companion {
        @JvmStatic
        public final HttpRequestResult certificateError(int i, HttpRequestResult.ExtraParam ext, JSONObject info) {
            Intrinsics.checkNotNullParameter(ext, "ext");
            Intrinsics.checkNotNullParameter(info, "info");
            HttpRequestResult httpRequestResult = new HttpRequestResult(i);
            httpRequestResult.success = false;
            httpRequestResult.statusCode = 10401;
            httpRequestResult.setExtraParam(ext);
            httpRequestResult.data = new RequestData("");
            httpRequestResult.message = "certificate error";
            httpRequestResult.errCode = 28;
            httpRequestResult.errType = "D";
            httpRequestResult.setNetworkInfo(info);
            return httpRequestResult;
        }

        @JvmStatic
        public final HttpRequestResult connectionError(int i, HttpRequestResult.ExtraParam ext, JSONObject info) {
            Intrinsics.checkNotNullParameter(ext, "ext");
            Intrinsics.checkNotNullParameter(info, "info");
            HttpRequestResult httpRequestResult = new HttpRequestResult(i);
            httpRequestResult.success = false;
            httpRequestResult.statusCode = 10401;
            httpRequestResult.setExtraParam(ext);
            httpRequestResult.data = new RequestData("");
            httpRequestResult.message = "connection error";
            httpRequestResult.errCode = 26;
            httpRequestResult.errType = "U";
            httpRequestResult.setNetworkInfo(info);
            return httpRequestResult;
        }

        @JvmStatic
        public final HttpRequestResult dnsError(int i, HttpRequestResult.ExtraParam ext, JSONObject info) {
            Intrinsics.checkNotNullParameter(ext, "ext");
            Intrinsics.checkNotNullParameter(info, "info");
            HttpRequestResult httpRequestResult = new HttpRequestResult(i);
            httpRequestResult.success = false;
            httpRequestResult.statusCode = 10401;
            httpRequestResult.setExtraParam(ext);
            httpRequestResult.data = new RequestData("");
            httpRequestResult.message = "dns error";
            httpRequestResult.errCode = 24;
            httpRequestResult.errType = "U";
            httpRequestResult.setNetworkInfo(info);
            return httpRequestResult;
        }

        @JvmStatic
        public final HttpRequestResult exceedMaxRequestSize(int i, HttpRequestResult.ExtraParam ext, JSONObject info) {
            Intrinsics.checkNotNullParameter(ext, "ext");
            Intrinsics.checkNotNullParameter(info, "info");
            HttpRequestResult httpRequestResult = new HttpRequestResult(i);
            httpRequestResult.success = false;
            httpRequestResult.statusCode = 21104;
            httpRequestResult.setExtraParam(ext);
            httpRequestResult.data = new RequestData("");
            httpRequestResult.message = "native buffer exceed size limit";
            httpRequestResult.errCode = 21;
            httpRequestResult.errType = "D";
            httpRequestResult.setNetworkInfo(info);
            return httpRequestResult;
        }

        @JvmStatic
        public final HttpRequestResult interrupted(int i, HttpRequestResult.ExtraParam ext, JSONObject info) {
            Intrinsics.checkNotNullParameter(ext, "ext");
            Intrinsics.checkNotNullParameter(info, "info");
            HttpRequestResult httpRequestResult = new HttpRequestResult(i);
            httpRequestResult.success = false;
            httpRequestResult.statusCode = 10401;
            httpRequestResult.setExtraParam(ext);
            httpRequestResult.data = new RequestData("");
            httpRequestResult.message = "interrupted";
            httpRequestResult.errCode = 27;
            httpRequestResult.errType = "U";
            httpRequestResult.setNetworkInfo(info);
            return httpRequestResult;
        }

        @JvmStatic
        public final HttpRequestResult networkChanged(int i, HttpRequestResult.ExtraParam ext, JSONObject info) {
            Intrinsics.checkNotNullParameter(ext, "ext");
            Intrinsics.checkNotNullParameter(info, "info");
            HttpRequestResult httpRequestResult = new HttpRequestResult(i);
            httpRequestResult.success = false;
            httpRequestResult.statusCode = 10401;
            httpRequestResult.setExtraParam(ext);
            httpRequestResult.data = new RequestData("");
            httpRequestResult.message = "network changed";
            httpRequestResult.errCode = 23;
            httpRequestResult.errType = "U";
            httpRequestResult.setNetworkInfo(info);
            return httpRequestResult;
        }

        @JvmStatic
        public final HttpRequestResult networkNotAvailable(int i, HttpRequestResult.ExtraParam ext, JSONObject info) {
            Intrinsics.checkNotNullParameter(ext, "ext");
            Intrinsics.checkNotNullParameter(info, "info");
            HttpRequestResult httpRequestResult = new HttpRequestResult(i);
            httpRequestResult.success = false;
            httpRequestResult.statusCode = 10401;
            httpRequestResult.setExtraParam(ext);
            httpRequestResult.data = new RequestData("");
            httpRequestResult.message = "network not available";
            httpRequestResult.errCode = 85;
            httpRequestResult.errType = "U";
            httpRequestResult.setNetworkInfo(info);
            return httpRequestResult;
        }

        @JvmStatic
        public final HttpRequestResult sslError(int i, HttpRequestResult.ExtraParam ext, JSONObject info) {
            Intrinsics.checkNotNullParameter(ext, "ext");
            Intrinsics.checkNotNullParameter(info, "info");
            HttpRequestResult httpRequestResult = new HttpRequestResult(i);
            httpRequestResult.success = false;
            httpRequestResult.statusCode = 10401;
            httpRequestResult.setExtraParam(ext);
            httpRequestResult.data = new RequestData("");
            httpRequestResult.message = "ssl error";
            httpRequestResult.errCode = 25;
            httpRequestResult.errType = "U";
            httpRequestResult.setNetworkInfo(info);
            return httpRequestResult;
        }

        @JvmStatic
        public final HttpRequestResult timeout(int i, HttpRequestResult.ExtraParam ext, JSONObject info) {
            Intrinsics.checkNotNullParameter(ext, "ext");
            Intrinsics.checkNotNullParameter(info, "info");
            HttpRequestResult httpRequestResult = new HttpRequestResult(i);
            httpRequestResult.success = false;
            httpRequestResult.statusCode = 21103;
            httpRequestResult.setExtraParam(ext);
            httpRequestResult.data = new RequestData("");
            httpRequestResult.message = "request time out";
            httpRequestResult.errCode = 20;
            httpRequestResult.errType = "D";
            httpRequestResult.setNetworkInfo(info);
            return httpRequestResult;
        }

        @JvmStatic
        public final HttpRequestResult urlError(int i, HttpRequestResult.ExtraParam ext, JSONObject info) {
            Intrinsics.checkNotNullParameter(ext, "ext");
            Intrinsics.checkNotNullParameter(info, "info");
            HttpRequestResult httpRequestResult = new HttpRequestResult(i);
            httpRequestResult.success = false;
            httpRequestResult.statusCode = 10401;
            httpRequestResult.setExtraParam(ext);
            httpRequestResult.data = new RequestData("");
            httpRequestResult.message = "url error";
            httpRequestResult.errCode = 29;
            httpRequestResult.errType = "D";
            httpRequestResult.setNetworkInfo(info);
            return httpRequestResult;
        }

        @JvmStatic
        public final HttpRequestResult innerError(int i, String str, Throwable th, HttpRequestResult.ExtraParam ext, JSONObject info) {
            String strRelease;
            Intrinsics.checkNotNullParameter(ext, "ext");
            Intrinsics.checkNotNullParameter(info, "info");
            HttpRequestResult httpRequestResult = new HttpRequestResult(i);
            httpRequestResult.success = false;
            httpRequestResult.statusCode = 10401;
            httpRequestResult.failThrowable = th;
            httpRequestResult.setExtraParam(ext);
            httpRequestResult.data = new RequestData("");
            if (str != null && str.length() > 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("server error : ");
                sb.append(str);
                strRelease = StringBuilderCache.release(sb);
            } else {
                strRelease = "server error";
            }
            httpRequestResult.message = strRelease;
            httpRequestResult.errCode = 91;
            httpRequestResult.errType = "F";
            httpRequestResult.setNetworkInfo(info);
            return httpRequestResult;
        }
    }
}
