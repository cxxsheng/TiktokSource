package com.bytedance.geckox.settings.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;

/* loaded from: classes26.dex */
public class GlobalConfigSettings {

    @SerializedName("req_meta")
    public ReqMeta reqMeta;

    @SerializedName("resource_meta")
    public ResourceMeta resourceMeta;

    @SerializedName("settings_config")
    public SettingsConfig settingsConfig;

    @SerializedName("version")
    public String version;

    public static class AccessKeyMetaInfo {

        @SerializedName("channels")
        public Map<String, ChannelMetaInfo> channels;

        @SerializedName("config")
        public CurrentLevelConfig config;

        public Map<String, ChannelMetaInfo> getChannels() {
            return this.channels;
        }

        public CurrentLevelConfig getConfig() {
            return this.config;
        }
    }

    public static class CDNFallBackConfig {

        @SerializedName("domains")
        public List<String> domains;

        @SerializedName("max_attempts")
        public int maxAttempts;

        @SerializedName("shuffle")
        public int shuffle;

        public List<String> getDomains() {
            return this.domains;
        }

        public int getMaxAttempts() {
            return this.maxAttempts;
        }

        public int getShuffle() {
            return this.shuffle;
        }
    }

    public static class CDNMultiVersion {

        @SerializedName("domains")
        public List<String> domains;

        public List<String> getDomains() {
            return this.domains;
        }
    }

    public static class ChannelMetaInfo {

        @SerializedName("config")
        public CurrentLevelConfig config;

        public CurrentLevelConfig getConfig() {
            return this.config;
        }
    }

    public static class CurrentLevelConfig {

        @SerializedName("cdn_fallback")
        public CDNFallBackConfig cdnFallback;

        @SerializedName("cdn_multi_version")
        public CDNMultiVersion cdnMultiVersion;

        @SerializedName("pipeline")
        public List<PipelineStep> pipeline;

        @SerializedName("prefix_2_ak")
        public Map<String, String> prefix2AccessKey;

        public CDNMultiVersion getCDNMultiVersion() {
            return this.cdnMultiVersion;
        }

        public CDNFallBackConfig getCdnFallback() {
            return this.cdnFallback;
        }

        public List<PipelineStep> getPipeline() {
            return this.pipeline;
        }

        public Map<String, String> getPrefix2AccessKey() {
            return this.prefix2AccessKey;
        }
    }

    public static class PipelineStep {

        @SerializedName("no_cache")
        public int noCache;

        @SerializedName("type")
        public int type;

        @SerializedName("update")
        public int update;

        public int getNoCache() {
            return this.noCache;
        }

        public int getType() {
            return this.type;
        }

        public int getUpdate() {
            return this.update;
        }
    }

    public static class ReqMeta {

        @SerializedName("aks")
        public List<String> aks;

        @SerializedName("enable")
        public boolean enable;

        @SerializedName("polling_interval")
        public int pollingInterval;

        public List<String> getAks() {
            return this.aks;
        }

        public boolean getEnable() {
            return this.enable;
        }

        public int getPollingInterval() {
            return this.pollingInterval;
        }
    }

    /* loaded from: classes7.dex */
    public static class ResourceMeta {

        @SerializedName("access_keys")
        public Map<String, AccessKeyMetaInfo> accessKeys;

        @SerializedName("config")
        public CurrentLevelConfig config;

        public Map<String, AccessKeyMetaInfo> getAccessKeys() {
            return this.accessKeys;
        }

        public CurrentLevelConfig getConfig() {
            return this.config;
        }

        public void setAccessKeys(Map<String, AccessKeyMetaInfo> map) {
            this.accessKeys = map;
        }
    }

    public static class SettingsConfig {

        @SerializedName("polling_interval")
        public long polling_interval;

        public long getPollingInterval() {
            return this.polling_interval;
        }
    }

    public ReqMeta getReqMeta() {
        return this.reqMeta;
    }

    public ResourceMeta getResourceMeta() {
        return this.resourceMeta;
    }

    public SettingsConfig getSettingsConfig() {
        return this.settingsConfig;
    }

    public String getVersion() {
        return this.version;
    }

    public void setReqMeta(ReqMeta reqMeta) {
        this.reqMeta = reqMeta;
    }
}
