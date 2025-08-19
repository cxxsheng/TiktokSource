package com.bytedance.android.monitorV2.entity;

import com.bytedance.android.monitorV2.HybridMultiMonitor;
import com.bytedance.android.monitorV2.webview.IHybridMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public class CustomInfo {
    public String bid;
    public int canSample;
    public JSONObject category;
    public JSONObject common;
    public String eventName;
    public JSONObject extra;
    public JSONObject metric;
    public IHybridMonitor monitor;
    public String monitorId;
    public Map<String, Object> tagsMap;
    public JSONObject timing;
    public String url;
    public String vid;

    public String getBid() {
        return this.bid;
    }

    public int getCanSample() {
        return this.canSample;
    }

    public JSONObject getCategory() {
        return this.category;
    }

    public JSONObject getCommon() {
        return this.common;
    }

    public String getEventName() {
        return this.eventName;
    }

    public JSONObject getExtra() {
        return this.extra;
    }

    public JSONObject getMetric() {
        return this.metric;
    }

    public IHybridMonitor getMonitor() {
        return this.monitor;
    }

    public String getMonitorId() {
        return this.monitorId;
    }

    public Map<String, Object> getTags() {
        return this.tagsMap;
    }

    public JSONObject getTiming() {
        return this.timing;
    }

    public String getUrl() {
        return this.url;
    }

    public String getVid() {
        return this.vid;
    }

    public CustomInfo() {
        this.tagsMap = new HashMap();
    }

    public static class Builder {
        public String bid;
        public JSONObject bidInfo;
        public int canSample;
        public JSONObject category;
        public JSONObject common;
        public String eventName;
        public JSONObject extra;
        public JSONObject metric;
        public IHybridMonitor monitor;
        public String monitorId;
        public JSONObject timing;
        public String url;
        public String vid;

        public CustomInfo build() {
            CustomInfo customInfo = new CustomInfo();
            customInfo.eventName = this.eventName;
            String str = this.url;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            customInfo.url = str;
            String str3 = this.bid;
            if (str3 != null) {
                str2 = str3;
            }
            customInfo.bid = str2;
            JSONObject jSONObject = this.category;
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            customInfo.category = jSONObject;
            JSONObject jSONObject2 = this.metric;
            if (jSONObject2 == null) {
                jSONObject2 = new JSONObject();
            }
            customInfo.metric = jSONObject2;
            JSONObject jSONObject3 = this.extra;
            if (jSONObject3 == null) {
                jSONObject3 = new JSONObject();
            }
            customInfo.extra = jSONObject3;
            customInfo.canSample = this.canSample;
            JSONObject jSONObject4 = this.timing;
            if (jSONObject4 == null) {
                jSONObject4 = new JSONObject();
            }
            this.timing = jSONObject4;
            customInfo.timing = jSONObject4;
            JSONObject jSONObject5 = this.common;
            if (jSONObject5 == null) {
                jSONObject5 = new JSONObject();
            }
            customInfo.common = jSONObject5;
            customInfo.vid = this.vid;
            customInfo.monitorId = this.monitorId;
            IHybridMonitor iHybridMonitor = this.monitor;
            if (iHybridMonitor == null) {
                iHybridMonitor = HybridMultiMonitor.getInstance().LJI.LIZ;
            }
            customInfo.monitor = iHybridMonitor;
            return customInfo;
        }

        public Builder setBid(String str) {
            this.bid = str;
            return this;
        }

        public Builder setBidInfo(JSONObject jSONObject) {
            this.bidInfo = jSONObject;
            return this;
        }

        public Builder setCategory(JSONObject jSONObject) {
            this.category = jSONObject;
            return this;
        }

        public Builder setCommon(JSONObject jSONObject) {
            this.common = jSONObject;
            return this;
        }

        public Builder setExtra(JSONObject jSONObject) {
            this.extra = jSONObject;
            return this;
        }

        public Builder setMetric(JSONObject jSONObject) {
            this.metric = jSONObject;
            return this;
        }

        public Builder setMonitor(IHybridMonitor iHybridMonitor) {
            this.monitor = iHybridMonitor;
            return this;
        }

        public Builder setMonitorId(String str) {
            this.monitorId = str;
            return this;
        }

        public Builder setTiming(JSONObject jSONObject) {
            this.timing = jSONObject;
            return this;
        }

        public Builder setUrl(String str) {
            this.url = str;
            return this;
        }

        public Builder setVirtualAID(String str) {
            this.vid = str;
            return this;
        }

        public Builder(String str) {
            this.eventName = str;
        }

        public Builder setSample(int i) {
            if (i < 0 || i > 8) {
                i = 8;
            }
            this.canSample = i;
            return this;
        }
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CustomInfo{url='");
        sb.append(this.url);
        sb.append('\'');
        sb.append(", bid='");
        sb.append(this.bid);
        sb.append('\'');
        sb.append(", eventName='");
        sb.append(this.eventName);
        sb.append('\'');
        sb.append(", vid='");
        sb.append(this.vid);
        sb.append('\'');
        sb.append(", canSample=");
        sb.append(this.canSample);
        sb.append(", monitorId=");
        sb.append(this.monitorId);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setBid(String str) {
        this.bid = str;
    }

    public void setMonitor(IHybridMonitor iHybridMonitor) {
        this.monitor = iHybridMonitor;
    }

    public void setMonitorId(String str) {
        this.monitorId = str;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public void setVid(String str) {
        this.vid = str;
    }

    public void addTag(String str, Object obj) {
        this.tagsMap.put(str, obj);
    }
}
