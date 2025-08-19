package com.bytedance.android.monitorV2.entity;

import com.bytedance.android.monitorV2.util.JsonUtils;
import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class FetchError {
    public int LIZ;
    public String LIZIZ;
    public int errorCode;
    public String errorMessage;
    public String method;
    public int requestErrorCode;
    public String requestErrorMsg;
    public String url;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FetchError{method='");
        sb.append(this.method);
        sb.append('\'');
        sb.append(", url='");
        sb.append(this.url);
        sb.append('\'');
        sb.append(", errorMessage='");
        sb.append(this.errorMessage);
        sb.append('\'');
        sb.append(", errorCode=");
        sb.append(this.errorCode);
        sb.append(", statusCode=");
        sb.append(this.LIZ);
        sb.append(", requestErrorCode=");
        sb.append(this.requestErrorCode);
        sb.append(", requestErrorMsg='");
        sb.append(this.requestErrorMsg);
        sb.append('\'');
        sb.append(", jsbReturn=");
        sb.append(0);
        sb.append(", hitPrefetch=");
        sb.append(0);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void LIZ(JSONObject jSONObject) throws JSONException {
        JsonUtils.safePut(jSONObject, "event_type", "fetchError");
        JsonUtils.safePut(jSONObject, "error_no", this.errorCode);
        JsonUtils.safePut(jSONObject, "error_msg", this.errorMessage);
        JsonUtils.safePut(jSONObject, "method", this.method);
        JsonUtils.safePut(jSONObject, "url", this.url);
        JsonUtils.safePut(jSONObject, "status_code", this.LIZ);
        JsonUtils.safePut(jSONObject, "request_error_code", this.requestErrorCode);
        JsonUtils.safePut(jSONObject, "request_error_msg", this.requestErrorMsg);
        JsonUtils.safePut(jSONObject, "jsb_ret", 0);
        JsonUtils.safePut(jSONObject, "hit_prefetch", 0);
        JsonUtils.safePut(jSONObject, "tt_log_id", this.LIZIZ);
    }
}
