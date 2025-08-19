package com.ss.android.downloadlib.addownload.model;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.downloadlib.utils.ToolUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class OrderItem {
    public String bizType;
    public AdDownloadModel downloadModel;
    public boolean eventV3;
    public long lastRequestTime;
    public long nextRequestInterval;
    public String orderId;
    public long orderTime;
    public String orderUrl;

    public String getKey() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.bizType);
        sb.append(this.orderId);
        return StringBuilderCache.release(sb);
    }

    public String toString() throws JSONException {
        int i;
        JSONObject json;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("next_interval", this.nextRequestInterval);
            jSONObject.put("last_time", this.lastRequestTime);
            jSONObject.put("order_id", this.orderId);
            jSONObject.put("biz_type", this.bizType);
            jSONObject.put("order_url", this.orderUrl);
            if (this.eventV3) {
                i = 1;
            } else {
                i = 0;
            }
            jSONObject.put("event_v3", i);
            AdDownloadModel adDownloadModel = this.downloadModel;
            if (adDownloadModel == null) {
                json = null;
            } else {
                json = adDownloadModel.toJson();
            }
            jSONObject.put("download_model", json);
            jSONObject.put("order_time", this.orderTime);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.mo.OrderItem", "tstr", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }

    public static OrderItem fromString(String str) {
        OrderItem orderItem = new OrderItem();
        if (TextUtils.isEmpty(str)) {
            return orderItem;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            orderItem.nextRequestInterval = ToolUtils.optLong(jSONObject, "next_interval");
            orderItem.lastRequestTime = ToolUtils.optLong(jSONObject, "last_time");
            orderItem.orderId = jSONObject.optString("order_id");
            orderItem.bizType = jSONObject.optString("biz_type");
            orderItem.orderUrl = jSONObject.optString("order_url");
            boolean z = true;
            if (jSONObject.optInt("event_v3", 1) != 1) {
                z = false;
            }
            orderItem.eventV3 = z;
            orderItem.downloadModel = AdDownloadModel.fromJson(jSONObject.optJSONObject("download_model"));
            orderItem.orderTime = ToolUtils.optLong(jSONObject, "order_time");
            return orderItem;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.mo.OrderItem", "fstr", "org/json/JSONException", ProfileManager.VERSION);
            return orderItem;
        }
    }
}
