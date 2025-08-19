package com.bytedance.bdp.appbase.request.contextservice.entity.http;

import com.bytedance.bdp.appbase.request.contextservice.entity.RequestData;
import com.bytedance.bdp.appbase.request.contextservice.entity.RequestHeaders;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.IOException;
import java.io.InputStream;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class HttpRequestResult {
    public JSONObject LIZ;
    public ExtraParam LIZIZ;
    public JSONObject LIZJ;
    public InputStream body;
    public long contentLength;
    public RequestData data;
    public int errCode;
    public String errType;
    public Throwable failThrowable;
    public RequestHeaders headers;
    public String message;
    public int requestId;
    public String responseType;
    public int statusCode;
    public boolean success;

    public final ExtraParam getExtraParam() {
        ExtraParam extraParam = this.LIZIZ;
        if (extraParam == null) {
            return ExtraParam.DEFAULT;
        }
        return extraParam;
    }

    public final JSONObject getNetworkInfo() {
        if (this.LIZJ == null) {
            this.LIZJ = new JSONObject();
        }
        return this.LIZJ;
    }

    public final JSONObject getProfile() {
        if (this.LIZ == null) {
            this.LIZ = new JSONObject();
        }
        return this.LIZ;
    }

    public boolean isExceedMaxSize() {
        if (this.statusCode != -2 && !(this.failThrowable instanceof OutOfMemoryError)) {
            return false;
        }
        return true;
    }

    public boolean isNetworkError() {
        if (this.statusCode != -4 && !(this.failThrowable instanceof IOException)) {
            return false;
        }
        return true;
    }

    public boolean isRequestSuccessful() {
        int i = this.statusCode;
        if (i >= 200 && i < 300) {
            return true;
        }
        return false;
    }

    public boolean isRequestTimeout() {
        if (this.statusCode != -3 && !LIZIZ(this.failThrowable)) {
            return false;
        }
        return true;
    }

    public static final class ExtraParam {
        public static final ExtraParam DEFAULT = new ExtraParam(-1, -1, null);
        public int prefetchDetail;
        public JSONObject prefetchInfo;
        public int prefetchStatus;

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("{prefetchStatus: ");
            sb.append(this.prefetchStatus);
            sb.append(", prefetchDetail: ");
            sb.append(this.prefetchDetail);
            sb.append("}");
            return StringBuilderCache.release(sb);
        }

        public ExtraParam(int i, int i2, JSONObject jSONObject) {
            this.prefetchStatus = i;
            this.prefetchDetail = i2;
            this.prefetchInfo = jSONObject;
        }
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{success: ");
        sb.append(this.success);
        sb.append(", requestId: ");
        sb.append(this.requestId);
        sb.append(", statusCode: ");
        sb.append(this.statusCode);
        sb.append(", data: ");
        sb.append(this.data);
        sb.append(", header: ");
        sb.append(this.headers);
        sb.append(", responseType: ");
        sb.append(this.responseType);
        sb.append(", message: ");
        sb.append(this.message);
        sb.append(", failThrowable: ");
        sb.append(this.failThrowable);
        sb.append(", extraParam: ");
        sb.append(this.LIZIZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setExtraParam(ExtraParam extraParam) {
        this.LIZIZ = extraParam;
    }

    public final void setNetworkInfo(JSONObject jSONObject) {
        this.LIZJ = jSONObject;
    }

    public final void setProfile(JSONObject jSONObject) {
        this.LIZ = jSONObject;
    }

    public HttpRequestResult(int i) {
        this.requestId = i;
    }

    public static boolean LIZ(String str) {
        if (str != null && str.toLowerCase().contains("time") && str.toLowerCase().contains("out")) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ(Throwable th) {
        if (th != null) {
            if (LIZ(th.toString()) || LIZ(th.getMessage()) || LIZIZ(th.getCause())) {
                return true;
            }
            return false;
        }
        return false;
    }

    public HttpRequestResult(int i, boolean z, int i2, RequestHeaders requestHeaders, RequestData requestData, String str) {
        this.requestId = i;
        this.success = z;
        this.statusCode = i2;
        this.data = requestData;
        this.headers = requestHeaders;
        this.responseType = str;
    }
}
