package com.bytedance.services.apm.api;

import org.json.JSONObject;

/* loaded from: classes21.dex */
public class EventConfig {
    public JSONObject category;
    public JSONObject extraLog;
    public boolean isUploadImmediate;
    public JSONObject metric;
    public String serviceName;
    public int status;

    public JSONObject getCategory() {
        return this.category;
    }

    public JSONObject getExtraLog() {
        return this.extraLog;
    }

    public JSONObject getMetric() {
        return this.metric;
    }

    public String getServiceName() {
        return this.serviceName;
    }

    public int getStatus() {
        return this.status;
    }

    public boolean isUploadImmediate() {
        return this.isUploadImmediate;
    }

    public static final class Builder {
        public JSONObject category;
        public JSONObject extraLog;
        public boolean isUploadImmediate;
        public JSONObject metric;
        public String serviceName;
        public int status;

        public Builder() {
        }

        public EventConfig build() {
            return new EventConfig(this);
        }

        public Builder isUploadImmediate(boolean z) {
            this.isUploadImmediate = z;
            return this;
        }

        public Builder setCategory(JSONObject jSONObject) {
            this.category = jSONObject;
            return this;
        }

        public Builder setExtraLog(JSONObject jSONObject) {
            this.extraLog = jSONObject;
            return this;
        }

        public Builder setMetric(JSONObject jSONObject) {
            this.metric = jSONObject;
            return this;
        }

        public Builder setServiceName(String str) {
            this.serviceName = str;
            return this;
        }

        public Builder setStatus(int i) {
            this.status = i;
            return this;
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public EventConfig(Builder builder) {
        this.serviceName = builder.serviceName;
        this.status = builder.status;
        this.category = builder.category;
        this.metric = builder.metric;
        this.extraLog = builder.extraLog;
        this.isUploadImmediate = builder.isUploadImmediate;
    }
}
