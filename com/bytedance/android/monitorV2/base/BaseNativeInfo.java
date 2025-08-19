package com.bytedance.android.monitorV2.base;

import com.bytedance.android.monitorV2.util.JsonUtils;
import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public abstract class BaseNativeInfo extends BaseMonitorData {
    public String eventType;

    @Override // com.bytedance.android.monitorV2.base.BaseMonitorData, com.bytedance.android.monitorV2.base.IMonitorData
    public JSONObject toJsonObject() throws JSONException {
        JSONObject jsonObject = super.toJsonObject();
        JsonUtils.safePut(jsonObject, "event_type", this.eventType);
        return jsonObject;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BaseNativeInfo{eventType='");
        sb.append(this.eventType);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public BaseNativeInfo(String str) {
        this.eventType = str;
    }
}
