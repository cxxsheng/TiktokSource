package com.tt.miniapp.manager.basebundle.prettrequest;

import com.bytedance.bdp.bdpbase.util.JsonUtils;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public enum PrefetchDetail {
    DEFAULT(-1, null),
    NO_PREFETCH_CACHE(9, "no prefetch cache"),
    NO_PREFETCH(0, "response is null or expired"),
    DIFF_HOST(6, "host mismatch"),
    DIFF_PATH(7, "path mismatch"),
    DIFF_QUERY(8, "query mismatch"),
    DIFF_METHOD(1, "method mismatch"),
    DIFF_DATA(4, "data mismatch"),
    DIFF_COOKIE(5, "cookie mismatch"),
    DIFF_HEADER(2, "header mismatch"),
    DIFF_RESPONSE_TYPE(3, "responseType mismatch"),
    PREFETCH_EXPIRED(10, "response is expired"),
    PREFETCH_NO_REQUEST(20, "no request"),
    PREFETCH_NO_RESPONSE(21, "no response"),
    PREFETCH_FAIL(22, "prefetch net error"),
    SUCCESS(100, null),
    WAIT_RESPONSE_SUCCESS(101, null),
    WAIT_RESPONSE_FAIL(102, null);

    public Object actualValue;
    public Object configurationValue;
    public final int detail;
    public String mismatchReason;

    public boolean isSuccess() {
        int i = this.detail;
        if (i >= 100 && i < 200) {
            return true;
        }
        return false;
    }

    public JSONObject getInfoOrNull() {
        if (this.mismatchReason == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        JsonUtils.safePutObj(jSONObject, "mismatchReason", this.mismatchReason);
        Object obj = this.configurationValue;
        if (obj != null) {
            JsonUtils.safePutObj(jSONObject, "configurationValue", obj);
        }
        Object obj2 = this.actualValue;
        if (obj2 != null) {
            JsonUtils.safePutObj(jSONObject, "actualValue", obj2);
        }
        return jSONObject;
    }

    public PrefetchDetail setActualValue(Object obj) {
        this.actualValue = obj;
        return this;
    }

    public PrefetchDetail setConfigurationValue(Object obj) {
        this.configurationValue = obj;
        return this;
    }

    public PrefetchDetail setMismatchReason(String str) {
        this.mismatchReason = str;
        return this;
    }

    public static PrefetchDetail maxOf(PrefetchDetail prefetchDetail, PrefetchDetail prefetchDetail2) {
        if (prefetchDetail.ordinal() < prefetchDetail2.ordinal()) {
            return prefetchDetail2;
        }
        return prefetchDetail;
    }

    PrefetchDetail(int i, String str) {
        this.detail = i;
        this.mismatchReason = str;
    }
}
