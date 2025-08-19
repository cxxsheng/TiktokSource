package com.bytedance.ies.bullet.service.base.resourceloader.config;

import android.webkit.WebResourceRequest;
import com.bytedance.ies.bullet.kit.resourceloader.config.TaskContext;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class TaskConfig {
    public String accessKey;
    public String bid;
    public String bundle;
    public boolean cdnNoCache;
    public String cdnUrl;
    public String channel;
    public Integer customMaxAge;
    public Integer dynamic;
    public boolean enableCached;
    public boolean enableNegotiation;
    public String engineUrl;
    public String engineViewHash;
    public List<String> fallbackDomains;
    public String group;
    public Map<String, String> injectedHttpHeaders;
    public String injectedUserAgent;
    public boolean isFromRemoteConfig;
    public boolean isPreload;
    public int loadRetryTimes;
    public long loadTimeOut;
    public boolean loadToMemory;
    public CustomLoaderConfig loaderConfig;
    public int maxAttempt;
    public String monitorBid;
    public boolean onlyLocal;
    public String pipelineInfo;
    public boolean preloadHighPriority;
    public String resTag;
    public String resourceLoaderSession;
    public int shuffle;
    public List<String> specifiedPrefix;
    public TaskContext taskContext;
    public boolean useAssetsLoader;
    public boolean useCdnLoader;
    public boolean useGeckoLoader;
    public int useInteraction;
    public WebResourceRequest webRequest;

    public final String getAccessKey() {
        return this.accessKey;
    }

    public final String getBid() {
        return this.bid;
    }

    public final String getBundle() {
        return this.bundle;
    }

    public final boolean getCdnNoCache() {
        return this.cdnNoCache;
    }

    public final String getCdnUrl() {
        return this.cdnUrl;
    }

    public final String getChannel() {
        return this.channel;
    }

    public final Integer getCustomMaxAge() {
        return this.customMaxAge;
    }

    public final Integer getDynamic() {
        return this.dynamic;
    }

    public final boolean getEnableCached() {
        return this.enableCached;
    }

    public final boolean getEnableNegotiation() {
        return this.enableNegotiation;
    }

    public final String getEngineUrl() {
        return this.engineUrl;
    }

    public final String getEngineViewHash() {
        return this.engineViewHash;
    }

    public final List<String> getFallbackDomains() {
        return this.fallbackDomains;
    }

    public final String getGroup() {
        return this.group;
    }

    public final Map<String, String> getInjectedHttpHeaders() {
        return this.injectedHttpHeaders;
    }

    public final String getInjectedUserAgent() {
        return this.injectedUserAgent;
    }

    public final int getLoadRetryTimes() {
        return this.loadRetryTimes;
    }

    public final long getLoadTimeOut() {
        return this.loadTimeOut;
    }

    public final boolean getLoadToMemory() {
        return this.loadToMemory;
    }

    public final CustomLoaderConfig getLoaderConfig() {
        return this.loaderConfig;
    }

    public final int getMaxAttempt() {
        return this.maxAttempt;
    }

    public final String getMonitorBid() {
        return this.monitorBid;
    }

    public final boolean getOnlyLocal() {
        return this.onlyLocal;
    }

    public final String getPipelineInfo() {
        return this.pipelineInfo;
    }

    public final boolean getPreloadHighPriority() {
        return this.preloadHighPriority;
    }

    public final String getResTag() {
        return this.resTag;
    }

    public final String getResourceLoaderSession() {
        return this.resourceLoaderSession;
    }

    public final int getShuffle() {
        return this.shuffle;
    }

    public final List<String> getSpecifiedPrefix() {
        return this.specifiedPrefix;
    }

    public final TaskContext getTaskContext() {
        return this.taskContext;
    }

    public final boolean getUseAssetsLoader() {
        return this.useAssetsLoader;
    }

    public final boolean getUseCdnLoader() {
        return this.useCdnLoader;
    }

    public final boolean getUseGeckoLoader() {
        return this.useGeckoLoader;
    }

    public final int getUseInteraction() {
        return this.useInteraction;
    }

    public final WebResourceRequest getWebRequest() {
        return this.webRequest;
    }

    public final boolean isFromRemoteConfig() {
        return this.isFromRemoteConfig;
    }

    public final boolean isPreload() {
        return this.isPreload;
    }

    public TaskConfig() {
        this("");
    }

    public String toString() {
        return "[accessKey=" + this.accessKey + ", loaderConfig=" + this.loaderConfig + ", dynamic=" + this.dynamic + ",onlyLocal=" + this.onlyLocal + ", channel=" + this.channel + ",bundle=" + this.bundle + ", group=" + this.group + ",cdnUrl=" + this.cdnUrl + ",enableCached:" + this.enableCached + "]\n[fallbackDomains=" + this.fallbackDomains + ",shuffle = " + this.shuffle + ",cdnNoCache=" + this.cdnNoCache + "，maxAttempt=" + this.maxAttempt + "，isRemote=" + this.isFromRemoteConfig + ",useInteraction = " + this.useInteraction + ']';
    }

    public final void setCdnNoCache(boolean z) {
        this.cdnNoCache = z;
    }

    public final void setCustomMaxAge(Integer num) {
        this.customMaxAge = num;
    }

    public final void setDynamic(Integer num) {
        this.dynamic = num;
    }

    public final void setEnableCached(boolean z) {
        this.enableCached = z;
    }

    public final void setEnableNegotiation(boolean z) {
        this.enableNegotiation = z;
    }

    public final void setEngineUrl(String str) {
        this.engineUrl = str;
    }

    public final void setEngineViewHash(String str) {
        this.engineViewHash = str;
    }

    public final void setFromRemoteConfig(boolean z) {
        this.isFromRemoteConfig = z;
    }

    public final void setGroup(String str) {
        this.group = str;
    }

    public final void setInjectedHttpHeaders(Map<String, String> map) {
        this.injectedHttpHeaders = map;
    }

    public final void setInjectedUserAgent(String str) {
        this.injectedUserAgent = str;
    }

    public final void setLoadRetryTimes(int i) {
        this.loadRetryTimes = i;
    }

    public final void setLoadTimeOut(long j) {
        this.loadTimeOut = j;
    }

    public final void setLoadToMemory(boolean z) {
        this.loadToMemory = z;
    }

    public final void setMaxAttempt(int i) {
        this.maxAttempt = i;
    }

    public final void setOnlyLocal(boolean z) {
        this.onlyLocal = z;
    }

    public final void setPreload(boolean z) {
        this.isPreload = z;
    }

    public final void setPreloadHighPriority(boolean z) {
        this.preloadHighPriority = z;
    }

    public final void setShuffle(int i) {
        this.shuffle = i;
    }

    public final void setTaskContext(TaskContext taskContext) {
        this.taskContext = taskContext;
    }

    public final void setUseAssetsLoader(boolean z) {
        this.useAssetsLoader = z;
    }

    public final void setUseCdnLoader(boolean z) {
        this.useCdnLoader = z;
    }

    public final void setUseGeckoLoader(boolean z) {
        this.useGeckoLoader = z;
    }

    public final void setUseInteraction(int i) {
        this.useInteraction = i;
    }

    public final void setWebRequest(WebResourceRequest webResourceRequest) {
        this.webRequest = webResourceRequest;
    }

    public final void setAccessKey(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.accessKey = str;
    }

    public final void setBid(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.bid = str;
    }

    public final void setBundle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.bundle = str;
    }

    public final void setCdnUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.cdnUrl = str;
    }

    public final void setChannel(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.channel = str;
    }

    public final void setFallbackDomains(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.fallbackDomains = list;
    }

    public final void setLoaderConfig(CustomLoaderConfig customLoaderConfig) {
        Intrinsics.checkNotNullParameter(customLoaderConfig, "<set-?>");
        this.loaderConfig = customLoaderConfig;
    }

    public final void setMonitorBid(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.monitorBid = str;
    }

    public final void setPipelineInfo(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.pipelineInfo = str;
    }

    public final void setResTag(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.resTag = str;
    }

    public final void setResourceLoaderSession(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.resourceLoaderSession = str;
    }

    public final void setSpecifiedPrefix(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.specifiedPrefix = list;
    }

    public TaskConfig(String accessKey) {
        Intrinsics.checkNotNullParameter(accessKey, "accessKey");
        this.accessKey = accessKey;
        this.loaderConfig = new CustomLoaderConfig(false);
        this.bid = "";
        this.loadTimeOut = 1000L;
        this.channel = "";
        this.bundle = "";
        this.cdnUrl = "";
        this.useCdnLoader = true;
        this.useAssetsLoader = true;
        this.useGeckoLoader = true;
        this.resTag = "";
        this.pipelineInfo = "";
        this.enableCached = true;
        this.fallbackDomains = new ArrayList();
        this.specifiedPrefix = CollectionsKt__CollectionsKt.emptyList();
        this.resourceLoaderSession = "";
        this.loadToMemory = true;
        this.monitorBid = "default_bid";
    }

    public TaskConfig from(TaskConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.bid = config.bid;
        this.loaderConfig = config.loaderConfig;
        this.loadTimeOut = config.loadTimeOut;
        this.dynamic = config.dynamic;
        this.onlyLocal = config.onlyLocal;
        this.channel = config.channel;
        this.bundle = config.bundle;
        this.group = config.group;
        this.cdnUrl = config.cdnUrl;
        this.enableNegotiation = config.enableNegotiation;
        this.enableCached = config.enableCached;
        this.resTag = config.resTag;
        this.useGeckoLoader = config.useGeckoLoader;
        this.useAssetsLoader = config.useAssetsLoader;
        this.useCdnLoader = config.useCdnLoader;
        this.isPreload = config.isPreload;
        this.fallbackDomains = config.fallbackDomains;
        this.shuffle = config.shuffle;
        this.cdnNoCache = config.cdnNoCache;
        this.maxAttempt = config.maxAttempt;
        this.useInteraction = config.useInteraction;
        this.taskContext = config.taskContext;
        this.resourceLoaderSession = config.resourceLoaderSession;
        this.monitorBid = config.monitorBid;
        this.engineViewHash = config.engineViewHash;
        this.engineUrl = config.engineUrl;
        this.injectedHttpHeaders = config.injectedHttpHeaders;
        return this;
    }
}
