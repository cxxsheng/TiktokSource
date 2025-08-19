package com.huawei.hms.activity.internal;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.JsonUtil;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class ForegroundInnerHeader {
    public String action;
    public int apkVersion;
    public String responseCallbackKey;

    public String getAction() {
        return this.action;
    }

    public int getApkVersion() {
        return this.apkVersion;
    }

    public String getResponseCallbackKey() {
        return this.responseCallbackKey;
    }

    public String toJson() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("apkVersion", this.apkVersion);
            jSONObject.put("action", this.action);
            jSONObject.put("responseCallbackKey", this.responseCallbackKey);
        } catch (JSONException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ForegroundInnerHeader toJson failed: ");
            sb.append(e.getMessage());
            HMSLog.e("ForegroundInnerHeader", StringBuilderCache.release(sb));
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("apkVersion:");
        sb.append(this.apkVersion);
        sb.append(", action:");
        sb.append(this.action);
        sb.append(", responseCallbackKey:");
        sb.append(this.responseCallbackKey);
        return StringBuilderCache.release(sb);
    }

    public void setAction(String str) {
        this.action = str;
    }

    public void setApkVersion(int i) {
        this.apkVersion = i;
    }

    public void setResponseCallbackKey(String str) {
        this.responseCallbackKey = str;
    }

    public void fromJson(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.apkVersion = JsonUtil.getIntValue(jSONObject, "apkVersion");
            this.action = JsonUtil.getStringValue(jSONObject, "action");
            this.responseCallbackKey = JsonUtil.getStringValue(jSONObject, "responseCallbackKey");
        } catch (JSONException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fromJson failed: ");
            sb.append(e.getMessage());
            HMSLog.e("ForegroundInnerHeader", StringBuilderCache.release(sb));
        }
    }
}
