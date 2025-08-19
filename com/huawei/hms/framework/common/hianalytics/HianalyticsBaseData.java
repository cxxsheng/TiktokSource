package com.huawei.hms.framework.common.hianalytics;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.hms.framework.common.Logger;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public abstract class HianalyticsBaseData {
    public LinkedHashMap<String, String> data;

    public LinkedHashMap<String, String> get() {
        return this.data;
    }

    public HianalyticsBaseData() {
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<>();
        this.data = linkedHashMap;
        linkedHashMap.put("sdk_type", "UxPP");
        this.data.put("sdk_name", "networkkit");
    }

    public String toString() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            for (Map.Entry<String, String> entry : get().entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
        } catch (JSONException e) {
            Logger.w("HianalyticsBaseData", "catch JSONException", e);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }

    public HianalyticsBaseData put(LinkedHashMap<String, String> linkedHashMap) {
        if (linkedHashMap != null && !linkedHashMap.isEmpty()) {
            this.data.putAll(linkedHashMap);
            return this;
        }
        Logger.v("HianalyticsBaseData", "data is null");
        return this;
    }

    public HianalyticsBaseData put(String str, String str2) {
        if (str != null && str2 != null) {
            this.data.put(str, str2);
            return this;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key = ");
        sb.append(str);
        sb.append(" : value = ");
        sb.append(str2);
        Logger.v("HianalyticsBaseData", StringBuilderCache.release(sb));
        return this;
    }

    public HianalyticsBaseData put(String str, long j) {
        if (str == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("key = null : value = ");
            sb.append(j);
            Logger.v("HianalyticsBaseData", StringBuilderCache.release(sb));
            return this;
        }
        LinkedHashMap<String, String> linkedHashMap = this.data;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("");
        sb2.append(j);
        linkedHashMap.put(str, StringBuilderCache.release(sb2));
        return this;
    }

    public HianalyticsBaseData putIfNotDefault(String str, long j, long j2) {
        if (j == j2) {
            return this;
        }
        put(str, j);
        return this;
    }
}
