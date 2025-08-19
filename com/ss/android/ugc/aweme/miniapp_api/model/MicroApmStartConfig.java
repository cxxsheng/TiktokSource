package com.ss.android.ugc.aweme.miniapp_api.model;

import com.ss.android.ugc.aweme.miniapp_api.listener.MicroApmStartListener;
import org.json.JSONObject;

/* loaded from: classes50.dex */
public class MicroApmStartConfig {
    public int aid;
    public String appVersion;
    public String channel;
    public String deviceId;
    public JSONObject extra;
    public MicroApmStartListener startListener;
    public String updateVersionCode;

    public int getAid() {
        return this.aid;
    }

    public String getAppVersion() {
        return this.appVersion;
    }

    public String getChannel() {
        return this.channel;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public JSONObject getExtra() {
        return this.extra;
    }

    public MicroApmStartListener getStartListener() {
        return this.startListener;
    }

    public String getUpdateVersionCode() {
        return this.updateVersionCode;
    }

    public static class Builder {
        public int aid;
        public String appVersion;
        public String channel;
        public String deviceId;
        public JSONObject extra;
        public MicroApmStartListener startListener;
        public String updateVersion;

        public MicroApmStartConfig build() {
            return new MicroApmStartConfig(this);
        }

        public Builder aid(int i) {
            this.aid = i;
            return this;
        }

        public Builder appVersion(String str) {
            this.appVersion = str;
            return this;
        }

        public Builder channel(String str) {
            this.channel = str;
            return this;
        }

        public Builder deviceId(String str) {
            this.deviceId = str;
            return this;
        }

        public Builder extra(JSONObject jSONObject) {
            this.extra = jSONObject;
            return this;
        }

        public Builder startListener(MicroApmStartListener microApmStartListener) {
            this.startListener = microApmStartListener;
            return this;
        }

        public Builder updateVersion(String str) {
            this.updateVersion = str;
            return this;
        }
    }

    public MicroApmStartConfig(Builder builder) {
        this.aid = builder.aid;
        this.deviceId = builder.deviceId;
        this.channel = builder.channel;
        this.appVersion = builder.appVersion;
        this.updateVersionCode = builder.updateVersion;
        this.extra = builder.extra;
        this.startListener = builder.startListener;
    }
}
